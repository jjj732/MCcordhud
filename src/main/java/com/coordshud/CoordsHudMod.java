package com.coordshud;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class CoordsHudMod implements ClientModInitializer {

    public static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.coordshud.open",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_KP_6,
            "category.coordshud"
        ));

        ClientTickHandler.register();

        System.out.println("[CoordsHUD] Mod loaded! Press Keypad 6 to open coordinates.");
    }
}
