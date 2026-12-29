package com.github.darkpred.nocreativedrift.compat;

import io.github.mrstickypiston.buildersjetpack.items.JetpackItem;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;

/**
 * Builders Jetpack
 */
public class BuildersJetpackCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        //the jetpack uses creative flight
        return player.getAbilities().flying && player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof JetpackItem;
    }
}
