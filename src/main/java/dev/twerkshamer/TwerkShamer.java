package dev.twerkshamer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TwerkShamer {
    public static final Logger LOGGER = LogManager.getLogger("TwerkShamer");

    public static void initialize() {
        LOGGER.info("Twerk Shamer loaded");
    }
}
