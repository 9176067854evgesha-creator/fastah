package com.example.fastah;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class FastAhMod implements ClientModInitializer {

    public static KeyMapping quickBuyKey;

    @id86240433 (@Override)
    public void onInitializeClient() {
        quickBuyKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.fastah.quick_buy",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                "category.fastah.main"
        ));

        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (!AhQuickBuyManager.isAuctionScreen(screen)) {
                return;
            }

            Button buyFirstButton = Button.builder(
                    Component.literal("Buy 1st Slot"),
                    button -> AhQuickBuyManager.buyFirstSlot(client)
            )
            .bounds(10, 10, 110, 20)
            .build();

            ScreenEvents.afterRender(screen).register((scr, guiGraphics, mouseX, mouseY, tickDelta) -> {
                buyFirstButton.render(guiGraphics, mouseX, mouseY, tickDelta);
            });

            ScreenMouseEvents.allowMouseClick(screen).register((scr, mouseX, mouseY, button) -> {
                if (button == 0 && buyFirstButton.mouseClicked(mouseX, mouseY, button)) {
                    buyFirstButton.playDownSound(Minecraft.getInstance().getSoundManager());
                    AhQuickBuyManager.buyFirstSlot(Minecraft.getInstance());
                    return false;
                }
                return true;
            });

            ScreenKeyboardEvents.allowKeyPress(screen).register((scr, keyEvent) -> {
                if (quickBuyKey.matches(keyEvent.key(), keyEvent.scancode())) {
                    AhQuickBuyManager.buyFirstSlot(Minecraft.getInstance());
                    return false;
                }
                return true;
            });
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            AhQuickBuyManager.onClientTick(client);
        });
    }
}





