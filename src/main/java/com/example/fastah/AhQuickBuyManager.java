package com.example.fastah;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;

public class AhQuickBuyManager {

    private static final int FIRST_SLOT_INDEX = 0;

    public static boolean isAuctionScreen(Screen screen) {
        return screen instanceof ContainerScreen;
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

        // ClickType.QUICK_MOVE — это точный аналог Shift + ЛКМ (мгновенная покупка на FunTime)
        client.gameMode.handleInventoryMouseClick(
                containerId,
                FIRST_SLOT_INDEX,
                0,
                ClickType.QUICK_MOVE,
                client.player
        );
    }

    public static void onClientTick(Minecraft client) {
        // Больше не нужно, покупка происходит мгновенно через Shift-клик
    }
}





