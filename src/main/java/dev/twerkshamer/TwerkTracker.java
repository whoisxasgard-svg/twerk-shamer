package dev.twerkshamer;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/** Следит за игроками вокруг и решает, кто сейчас «тверкает» спиной к нам. */
public final class TwerkTracker {
    private static final Map<UUID, Track> TRACKS = new HashMap<>();
    private static long tick;

    private TwerkTracker() {}

    private static final class Track {
        boolean lastSneak;
        final ArrayDeque<Long> presses = new ArrayDeque<>();
        long activeUntil;
    }

    public static void tick() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null) {
            TRACKS.clear();
            SirenPlayer.stop();
            return;
        }
        tick++;
        Set<UUID> seen = new HashSet<>();
        double nearest = Double.MAX_VALUE;

        for (PlayerEntity p : mc.world.playerEntities) {
            if (p == mc.player || p.removed || p.getHealth() <= 0) continue;
            UUID id = p.getUuid();
            seen.add(id);
            Track t = TRACKS.computeIfAbsent(id, k -> new Track());

            boolean sneak = p.isSneaking();
            if (sneak && !t.lastSneak) t.presses.addLast(tick);
            t.lastSneak = sneak;
            while (!t.presses.isEmpty() && tick - t.presses.peekFirst() > Config.WINDOW_TICKS) {
                t.presses.pollFirst();
            }

            double dist = mc.player.distanceTo(p);
            if (t.presses.size() >= Config.MIN_PRESSES
                    && dist <= Config.MAX_DISTANCE
                    && isFacingAway(mc.player, p)) {
                t.activeUntil = tick + Config.HOLD_TICKS;
            }
            if (t.activeUntil > tick && dist < nearest) nearest = dist;
        }
        TRACKS.keySet().retainAll(seen);

        if (nearest == Double.MAX_VALUE) SirenPlayer.stop();
        else SirenPlayer.update(nearest);
    }

    public static boolean isShamed(PlayerEntity p) {
        Track t = TRACKS.get(p.getUuid());
        return t != null && t.activeUntil > tick;
    }

    public static long currentTick() {
        return tick;
    }

    private static boolean isFacingAway(PlayerEntity me, PlayerEntity other) {
        double dx = other.x - me.x, dz = other.z - me.z;
        double len = Math.sqrt(dx * dx + dz * dz);
        if (len < 1.0e-4) return false;
        double yaw = Math.toRadians(other.headYaw);
        double lx = -Math.sin(yaw), lz = Math.cos(yaw);
        return (lx * dx + lz * dz) / len > Config.BACK_DOT;
    }
}
