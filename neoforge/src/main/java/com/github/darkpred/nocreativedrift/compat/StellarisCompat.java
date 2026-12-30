package com.github.darkpred.nocreativedrift.compat;

import com.st0x0ef.stellaris.common.data_components.SpaceSuitModules;
import com.st0x0ef.stellaris.common.items.armors.AbstractSpaceArmor;
import com.st0x0ef.stellaris.common.items.armors.JetSuit;
import com.st0x0ef.stellaris.common.items.module.JetModule;
import com.st0x0ef.stellaris.common.registry.ItemsRegistry;
import com.st0x0ef.stellaris.common.utils.Utils;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class StellarisCompat implements JetpackCompat {

    @Override
    public boolean isJetpackOn(LocalPlayer player) {
        if (player.getAbilities().flying || player.isFallFlying() || player.onGround() || player.isInWater()) {
            return false;
        }
        ItemStack itemStack = player.getItemBySlot(EquipmentSlot.CHEST);
        if (!(itemStack.getItem() instanceof AbstractSpaceArmor.AbstractSpaceChestplate chestplate) || chestplate.getFluidTank(itemStack).getFluidInTank(1).isEmpty()) {
            return false;
        }
        return switch (getMode(player, itemStack)) {
            case NORMAL -> player.input.jumping;
            case HOVER -> true;
            default -> false;
        };
    }

    private static JetSuit.ModeType getMode(LocalPlayer player, ItemStack itemStack) {
        if (itemStack.getItem() instanceof JetSuit.Suit jetSuit) {
            boolean canFly = Utils.isLivingInJetSuit(player) && !player.isPassenger() && !player.hasEffect(MobEffects.SLOW_FALLING);
            return canFly ? jetSuit.getModeType(itemStack) : JetSuit.ModeType.DISABLED;
        }
        ItemStack module = SpaceSuitModules.getIfContains(itemStack, ItemsRegistry.MODULE_JET.get());
        return module.getItem() instanceof JetModule jetModule ? jetModule.getModeType(itemStack) : JetSuit.ModeType.DISABLED;
    }
}
