package com.example.warfare;

import net.fabricmc.api.ModInitializer;

public class WarfareMod implements ModInitializer {
    public static final String MOD_ID = "warfare";

    @Override
    public void onInitialize() {
        ModItems.init();
        WarfareCommands.register();
    }
}
