package com.github.darkpred.nocreativedrift;

import com.github.darkpred.nocreativedrift.compat.BuildersJetpackModCompat;
import com.github.darkpred.nocreativedrift.compat.CreateStuffCompat;
import com.github.darkpred.nocreativedrift.compat.FlightLibCompat;
import com.github.darkpred.nocreativedrift.compat.IronJetpacksCompat;
import com.github.darkpred.nocreativedrift.compat.JetlytraCompat;
import com.github.darkpred.nocreativedrift.compat.MekanismCompat;
import com.github.darkpred.nocreativedrift.compat.ModernIndustrializationCompat;
import com.github.darkpred.nocreativedrift.compat.OritechCompat;
import com.github.darkpred.nocreativedrift.compat.SimplyJetpacksCompat;
import com.github.darkpred.nocreativedrift.compat.SolarJetCompat;
import com.github.darkpred.nocreativedrift.compat.StellarisCompat;
import com.github.darkpred.nocreativedrift.compat.WoodenJetpackCompat;
import com.google.auto.service.AutoService;
import net.neoforged.fml.ModList;

@AutoService(DriftUtil.class)
public class NeoForgeDriftUtil extends DriftUtil {

    public NeoForgeDriftUtil() {
        addJetpackCompat("mekanism", MekanismCompat::new);
        addJetpackCompat("ironjetpacks", IronJetpacksCompat::new);
        addJetpackCompat("modern_industrialization", ModernIndustrializationCompat::new);
        addJetpackCompat("simplyjetpacks", SimplyJetpacksCompat::new);
        addJetpackCompat("flightlib", FlightLibCompat::new);
        addJetpackCompat("create_sa", CreateStuffCompat::new);
        addJetpackCompat("woodenjetpack", WoodenJetpackCompat::new);
        addJetpackCompat("buildersjetpackmod", BuildersJetpackModCompat::new);
        addJetpackCompat("jetlytra", JetlytraCompat::new);
        addJetpackCompat("solarjet", SolarJetCompat::new);
        addJetpackCompat("stellaris", StellarisCompat::new);
        addJetpackCompat("oritech", OritechCompat::new);
    }

    @Override
    protected boolean isModLoaded(String modId) {
        return ModList.get().getModFileById(modId) != null;
    }
}
