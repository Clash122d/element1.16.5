// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.registry;

import java.util.HashMap;
import com.sekwah.advancedportals.core.util.InfoLogger;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.AdvancedPortalsCore;
import com.sekwah.advancedportals.core.effect.WarpEffect;
import java.util.Map;

public class WarpEffectRegistry
{
    private Map<String, WarpEffect> warpEffects;
    @Inject
    private AdvancedPortalsCore portalsCore;
    @Inject
    private InfoLogger infoLogger;
    
    public WarpEffectRegistry() {
        this.warpEffects = new HashMap<String, WarpEffect>();
    }
    
    public void registerEffect(final String name, final WarpEffect effect) {
        if (name == null) {
            this.infoLogger.warning("Effect name cannot be null");
            return;
        }
        if (this.warpEffects.containsKey(name)) {
            this.infoLogger.warning("Effect with the name: " + name + " already exists");
            return;
        }
        this.warpEffects.put(name, effect);
    }
    
    public WarpEffect.Visual getVisualEffect(final String name) {
        if (!this.warpEffects.containsKey(name.toLowerCase())) {
            this.infoLogger.warning("No effect called " + name + " is registered");
            return null;
        }
        final WarpEffect warpEffect;
        final WarpEffect effect = warpEffect = this.warpEffects.get(name);
        if (warpEffect instanceof final WarpEffect.Visual visual) {
            return visual;
        }
        this.infoLogger.warning("Effect called " + name + " is not a visual effect");
        return null;
    }
    
    public WarpEffect.Sound getSoundEffect(final String name) {
        if (!this.warpEffects.containsKey(name)) {
            this.infoLogger.warning("No effect called " + name + " is registered");
            return null;
        }
        final WarpEffect warpEffect;
        final WarpEffect effect = warpEffect = this.warpEffects.get(name);
        if (warpEffect instanceof final WarpEffect.Sound sound) {
            return sound;
        }
        this.infoLogger.warning("Effect called " + name + " is not a sound effect");
        return null;
    }
}
