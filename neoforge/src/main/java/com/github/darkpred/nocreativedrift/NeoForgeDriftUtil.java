package com.github.darkpred.nocreativedrift;

import com.google.auto.service.AutoService;
import net.neoforged.fml.ModList;

@AutoService(DriftUtil.class)
public class NeoForgeDriftUtil extends DriftUtil {

    public NeoForgeDriftUtil() {
    }

    @Override
    protected boolean isModLoaded(String modId) {
        return ModList.get().getModFileById(modId) != null;
    }
}
