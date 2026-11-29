package com.example.fastah;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;

public class AhQuickBuyManager {

    private static final int FIRST_SLOT_INDEX = 0;
    private static final boolean AUTO_CONFIRM = false;
    private static final int CONFIRM_SLOT_INDEX = 11;

    private static int confirmDelayTicks = -1;

    public static boolean isAuctionScreen(Screen screen) {
        if (!(screen instanceof ContainerScreen containerScreen)) {
            return false;
        }
        String title = containerScreen.getTitle().getString().toLowerCase();
        return title.contains("\u0430\u0443\u043a\u0446\u0438\u043e\u043d") || title.contains("auction") || title.contains("ah");
    }

    public static void buyFirstSlot(Minecraft client) {
        if (client.player == null || client.gameMode == null) {
            return;
        }
        if (!(client.screen instanceof ContainerScreen containerScreen)) {
            return;
        }

        int containerId = containerScreen.getMenu().containerId;
        if (containerScreen.getMenu().slots.size() <= FIRST_SLOT_INDEX) {
            return;
        }

        ItemStack stack = containerScreen.getMenu().getSlot(FIRST_SLOT_INDEX).getItem();
        if (stack.isEmpty()) {
            return;
        }

        client.gameMode.handleInventoryMouseClick(
                containerId,
                FIRST_SLOT_INDEX,
                0,
                ClickType.PICKUP,
                client.player
        );

        if (AUTO_CONFIRM) {
            confirmDelayTicks = 2;
        }
    }

    public static void onClientTick(Minecraft client) {
        if (!AUTO_CONFIRM || confirmDelayTicks < 0) {
            return;
        }

        if (confirmDelayTicks == 0) {
            confirmDelayTicks = -1;
            if (client.player != null && client.gameMode != null && client.screen instanceof ContainerScreen confirmScreen) {
                if (confirmScreen.getMenu().slots.size() > CONFIRM_SLOT_INDEX) {
                    client.gameMode.handleInventoryMouseClick(
                            confirmScreen.getMenu().containerId,
                            CONFIRM_SLOT_INDEX,
                            0,
                            ClickType.PICKUP,
                            client.player
                    );
                }
            }
            return;
        }

        confirmDelayTicks--;
    }
}
