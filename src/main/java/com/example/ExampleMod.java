package com.zhu.obsessed_snow_leopard;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ObsessedSnowLeopardMod implements ModInitializer {
    public static final String MOD_ID = "obsessed_snow_leopard";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Привет! Снежный Барс проснулся...");
    }
}
