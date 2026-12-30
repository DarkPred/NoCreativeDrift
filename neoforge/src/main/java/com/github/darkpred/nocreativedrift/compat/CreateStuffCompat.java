package com.github.darkpred.nocreativedrift.compat;

import java.nio.file.Files;
import net.furtitwo.createstuffadditions.compat.curios.Curios;
import net.furtitwo.createstuffadditions.fuel.FuelStorage;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.neoforged.fml.ModList;

/**
 * Create Stuff'N Additions
 */
public class CreateStuffCompat implements JetpackCompat {
    private final boolean curiosSupported = Files.exists(ModList.get().getModFileById("create_sa").getFile()
            .findResource("net/furtitwo/createstuffadditions/compat/curios/Curios.class"));

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        if (player.isFallFlying() || player.isSwimming()) {
            return false;
        }
        return isChestJetpackOn(player) || curiosSupported && !Curios.findFirst(player, FuelStorage::isFlying).isEmpty();
    }

    private static boolean isChestJetpackOn(LocalPlayer player) {
        ItemStack itemStack = player.getItemBySlot(EquipmentSlot.CHEST);
        return itemStack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getBoolean("isFlying")
                && BuiltInRegistries.ITEM.getKey(itemStack.getItem()).getNamespace().equals("create_sa");
    }
}
