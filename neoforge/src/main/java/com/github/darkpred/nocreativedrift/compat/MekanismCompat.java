package com.github.darkpred.nocreativedrift.compat;

import mekanism.client.ClientTickHandler;
import mekanism.common.item.interfaces.IJetpackItem;
import net.minecraft.client.player.LocalPlayer;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.item.ItemResource;

public class MekanismCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        ItemAccess jetpack = IJetpackItem.getActiveJetpack(player);
        if (player.isFallFlying() || !ClientTickHandler.isJetpackInUse(player, jetpack)) {
            return false;
        }
        ItemResource resource = jetpack.getResource();
        return ((IJetpackItem) resource.getItem()).getJetpackMode(resource) != IJetpackItem.JetpackMode.VECTOR;
    }
}
