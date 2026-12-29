package com.github.darkpred.nocreativedrift;

import com.github.darkpred.nocreativedrift.compat.BuildersJetpackModCompat;
import com.github.darkpred.nocreativedrift.compat.FlightLibCompat;
import com.github.darkpred.nocreativedrift.compat.ForgeCreateStuffCompat;
import com.github.darkpred.nocreativedrift.compat.IronJetpacksCompat;
import com.github.darkpred.nocreativedrift.compat.MekanismCompat;
import com.github.darkpred.nocreativedrift.compat.SimplyJetpacksCompat;
import com.github.darkpred.nocreativedrift.compat.WoodenJetpackCompat;
import com.google.auto.service.AutoService;
import net.minecraftforge.fml.ModList;

@AutoService(DriftUtil.class)
public class ForgeDriftUtil extends DriftUtil {

    public ForgeDriftUtil() {
        addJetpackCompat("mekanism", MekanismCompat::new);
        addJetpackCompat("ironjetpacks", IronJetpacksCompat::new);
        addJetpackCompat("simplyjetpacks", SimplyJetpacksCompat::new);
        addJetpackCompat("flightlib", FlightLibCompat::new);
        addJetpackCompat("woodenjetpack", WoodenJetpackCompat::new);
        addJetpackCompat("builderjetpackmod", BuildersJetpackModCompat::new);
        addJetpackCompat("create_sa", ForgeCreateStuffCompat::new);
    }

    @Override
    protected boolean isModLoaded(String modId) {
        return ModList.get().getModFileById(modId) != null;
    }
}
