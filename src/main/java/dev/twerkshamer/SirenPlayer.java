package dev.twerkshamer;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

/** Сирена, сгенерированная кодом. Громкость зависит от расстояния. */
public final class SirenPlayer {
    private static final float RATE = 44100f;
    private static Clip clip;
    private static boolean failed;

    private SirenPlayer() {}

    public static void update(double distance) {
        if (failed) return;
        try {
            if (clip == null) clip = createClip();
            double v = Math.max(0.0, 1.0 - distance / Config.MAX_DISTANCE);
            v = Math.max(0.0001, v * v * Config.SIREN_VOLUME);
            FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float db = (float) (20.0 * Math.log10(v));
            gain.setValue(Math.max(gain.getMinimum(), Math.min(gain.getMaximum(), db)));
            if (!clip.isRunning()) clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch (Exception e) {
            failed = true;
            TwerkShamer.LOGGER.error("Siren disabled: audio failure", e);
        }
    }

    public static void stop() {
        if (clip != null && clip.isRunning()) clip.stop();
    }

    private static Clip createClip() throws Exception {
        int n = (int) (RATE * 2.0);
        byte[] data = new byte[n * 2];
        double phase = 0;
        for (int i = 0; i < n; i++) {
            double x = i / (double) n;
            double sweep = 0.5 - 0.5 * Math.cos(2 * Math.PI * x);
            double freq = 600 + 600 * sweep;
            phase += 2 * Math.PI * freq / RATE;
            short s = (short) (Math.sin(phase) * 0.8 * Short.MAX_VALUE);
            data[2 * i] = (byte) (s & 0xFF);
            data[2 * i + 1] = (byte) ((s >> 8) & 0xFF);
        }
        AudioFormat fmt = new AudioFormat(RATE, 16, 1, true, false);
        Clip c = AudioSystem.getClip();
        c.open(fmt, data, 0, data.length);
        return c;
    }
}
