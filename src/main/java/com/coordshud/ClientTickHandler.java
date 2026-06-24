package com.coordshud;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class ClientTickHandler {

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (CoordsHudMod.openGuiKey.wasPressed()) {
                if (client.player != null) {
                    MinecraftClient.getInstance().setScreen(new CoordsScreen());
                }
            }
        });
    }
}
