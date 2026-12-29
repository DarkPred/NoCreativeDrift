package com.github.darkpred.nocreativedrift.compat;

import net.marvinluckas.builderjetpackmod.utils.Utils;
import net.minecraft.client.player.LocalPlayer;

/**
 * Builders' Jetpack Mod
 */
public class BuildersJetpackModCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        return Utils.isJetpackEquipped(player) && Utils.isFlightEnabled(Utils.getJetpackItemStack(player));
    }
}
