package com.github.darkpred.nocreativedrift.compat;

import net.fabricmc.loader.api.FabricLoader;
import net.furtitwo.createstuffadditions.compat.BackSlot;
import net.furtitwo.createstuffadditions.fuel.FuelStorage;
import net.minecraft.client.player.LocalPlayer;

public class FabricCreateStuffCompat extends CreateStuffCompat {
    private final boolean backSlotSupported = FabricLoader.getInstance().getModContainer("create_sa")
            .flatMap(mod -> mod.findPath("net/furtitwo/createstuffadditions/compat/BackSlot.class")).isPresent();

    @Override
    protected boolean isBackJetpackOn(LocalPlayer player) {
        return backSlotSupported && !BackSlot.findFirst(player, FuelStorage::isFlying).isEmpty();
    }
}
