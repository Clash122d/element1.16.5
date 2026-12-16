// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.warpeffects;

import com.sekwah.advancedportals.core.effect.WarpEffect;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.registry.WarpEffectRegistry;

public class SpigotWarpEffects
{
    @Inject
    private WarpEffectRegistry warpEffectRegistry;
    
    public void registerEffects() {
        this.warpEffectRegistry.registerEffect("ender", new EnderWarpEffect());
    }
}
