package com.github.darkpred.nocreativedrift.compat;

import net.furtitwo.createstuffadditions.compat.curios.Curios;
import net.furtitwo.createstuffadditions.fuel.FuelStorage;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.fml.ModList;

import java.nio.file.Files;

public class ForgeCreateStuffCompat extends CreateStuffCompat {
    private final boolean curiosSupported = Files.exists(ModList.get().getModFileById("create_sa").getFile()
            .findResource("net/furtitwo/createstuffadditions/compat/curios/Curios.class"));

    @Override
    protected boolean isBackJetpackOn(LocalPlayer player) {
        return curiosSupported && !Curios.findFirst(player, FuelStorage::isFlying).isEmpty();
    }
}
