package dev.twerkshamer;

/** Все настройки в одном месте. */
public final class Config {
    private Config() {}

    /** Окно подсчёта приседаний, в тиках (20 = 1 секунда). */
    public static final int WINDOW_TICKS = 20;
    /** Минимум приседаний в окне, чтобы считаться тверком. */
    public static final int MIN_PRESSES = 4;
    /** Сколько тиков метка держится после последнего срабатывания. */
    public static final int HOLD_TICKS = 40;
    /** Дальше этого расстояния (в блоках) не реагируем и сирены не слышно. */
    public static final double MAX_DISTANCE = 30.0;
    /** Насколько строго «спиной» (0..1, больше = строже). */
    public static final double BACK_DOT = 0.3;
    /** Общая громкость сирены 0..1. */
    public static final double SIREN_VOLUME = 0.6;

    public static final String LABEL = "ДАЛБАЕБ";
}
