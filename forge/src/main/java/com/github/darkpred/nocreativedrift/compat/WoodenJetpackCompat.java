package com.github.darkpred.nocreativedrift.compat;

import net.messer.woodenjetpack.item.WoodenJetpackItem;
import net.messer.woodenjetpack.network.WoodenjetpackModVariables;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.EquipmentSlot;

public class WoodenJetpackCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        return player.getItemBySlot(EquipmentSlot.CHEST).getItem() instanceof WoodenJetpackItem && player.getCapability(WoodenjetpackModVariables.PLAYER_VARIABLES_CAPABILITY)
                .map(variables -> variables.isJumping).orElse(false);
    }
}
