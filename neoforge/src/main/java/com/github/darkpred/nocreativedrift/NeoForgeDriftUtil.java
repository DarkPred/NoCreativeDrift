package com.github.darkpred.nocreativedrift;

import com.github.darkpred.nocreativedrift.compat.IronJetpacksCompat;
import com.github.darkpred.nocreativedrift.compat.MekanismCompat;
import com.github.darkpred.nocreativedrift.compat.ModernIndustrializationCompat;
import com.google.auto.service.AutoService;
import net.neoforged.fml.ModList;

@AutoService(DriftUtil.class)
public class NeoForgeDriftUtil extends DriftUtil {

    public NeoForgeDriftUtil() {
        addJetpackCompat("mekanism", MekanismCompat::new);
        addJetpackCompat("ironjetpacks", IronJetpacksCompat::new);
        addJetpackCompat("modern_industrialization", ModernIndustrializationCompat::new);
    }

    @Override
    protected boolean isModLoaded(String modId) {
        return ModList.get().getModFileById(modId) != null;
    }
}
