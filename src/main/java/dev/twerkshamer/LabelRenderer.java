package dev.twerkshamer;

import com.mojang.blaze3d.platform.GlStateManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.TextRenderer;
import net.minecraft.entity.player.PlayerEntity;

/** Рисует стрелку и надпись над головой игрока (видно сквозь стены). */
public final class LabelRenderer {
    private static final String ARROW = "\u25BC";

    private LabelRenderer() {}

    /** x, y, z — позиция игрока относительно камеры. */
    public static void render(PlayerEntity p, double x, double y, double z) {
        if (!TwerkTracker.isShamed(p)) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        TextRenderer font = mc.textRenderer;

        boolean blink = (TwerkTracker.currentTick() / 5) % 2 == 0;
        int color = blink ? 0xFFFF2020 : 0xFFFFFFFF;

        GlStateManager.pushMatrix();
        GlStateManager.translatef((float) x, (float) y + p.height + 1.1f, (float) z);
        GlStateManager.normal3f(0, 1, 0);
        GlStateManager.rotatef(-mc.getEntityRenderDispatcher().yaw, 0, 1, 0);
        GlStateManager.rotatef(mc.getEntityRenderDispatcher().pitch, 1, 0, 0);
        GlStateManager.scalef(-0.03f, -0.03f, 0.03f);
        GlStateManager.disableLighting();
        GlStateManager.disableDepthTest();
        GlStateManager.enableBlend();

        font.draw(Config.LABEL, -font.getStringWidth(Config.LABEL) / 2, 0, color);
        GlStateManager.scalef(2f, 2f, 2f);
        font.draw(ARROW, -font.getStringWidth(ARROW) / 2, 6, color);

        GlStateManager.enableDepthTest();
        GlStateManager.enableLighting();
        GlStateManager.disableBlend();
        GlStateManager.popMatrix();
    }
}
