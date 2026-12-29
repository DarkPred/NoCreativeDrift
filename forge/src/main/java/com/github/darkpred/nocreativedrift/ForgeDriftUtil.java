package com.github.darkpred.nocreativedrift;

import com.google.auto.service.AutoService;
import net.minecraftforge.fml.ModList;

@AutoService(DriftUtil.class)
public class ForgeDriftUtil extends DriftUtil {

    @Override
    protected boolean isModLoaded(String modId) {
        return ModList.get().getModFileById(modId) != null;
    }
}
