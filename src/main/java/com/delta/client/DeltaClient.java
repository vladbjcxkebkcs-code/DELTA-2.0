package com.delta.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.text.Text;

public class DeltaClient implements ClientModInitializer {

    public static final String MOD_NAME = "DELTA 2.0";

    @Override
    public void onInitializeClient() {
        System.out.println("DELTA 2.0 loaded!");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null && client.currentScreen == null) {
                // DELTA client tick
            }
        });
    }
}
