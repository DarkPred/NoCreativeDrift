package com.github.darkpred.nocreativedrift.compat;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import pl.siarko.jetlytra.JetlytraSlotHelper;
import pl.siarko.jetlytra.client.ClientJetpackState;
import pl.siarko.jetlytra.item.JetlytraItems;

public class JetlytraCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        ItemStack itemStack = JetlytraSlotHelper.getWornJetlytra(player);
        if (player.isFallFlying() || player.isSwimming() || !JetlytraItems.isJetpackAvailable(itemStack)) {
            return false;
        }
        return switch (ClientJetpackState.getState()) {
            case HOVERING -> true;
            case JETPACK -> itemStack.getOrDefault(JetlytraItems.THRUST_ACTIVE_COMPONENT, false);
            case ELYTRA -> false;
        };
    }
}
