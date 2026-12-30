package com.github.darkpred.nocreativedrift.compat;

import net.damarvinci.buildersjetpackmod.utils.Utils;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;

/**
 * Builders' Jetpack Mod
 */
public class BuildersJetpackModCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        if (!Utils.isJetpackEquipped(player)) {
            return false;
        }
        ItemStack itemStack = Utils.getJetpackItemStack(player);
        return itemStack != null && Utils.isFlightEnabled(itemStack);
    }
}
