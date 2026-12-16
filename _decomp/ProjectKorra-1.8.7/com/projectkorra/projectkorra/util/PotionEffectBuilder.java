// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import java.time.Duration;
import org.bukkit.potion.PotionEffectType;

public class PotionEffectBuilder
{
    private final PotionEffectType effectType;
    private int duration;
    private int amplifier;
    private boolean ambient;
    private boolean particles;
    
    public PotionEffectBuilder(final PotionEffectType effectType) {
        this.duration = 2000;
        this.amplifier = 1;
        this.ambient = true;
        this.particles = true;
        this.effectType = effectType;
    }
    
    public PotionEffectBuilder duration(final int duration) {
        this.duration = duration;
        return this;
    }
    
    public PotionEffectBuilder duration(final Duration duration) {
        this.duration = (int)(duration.toMillis() / 50L);
        return this;
    }
    
    public PotionEffectBuilder amplifier(final int amplifier) {
        this.amplifier = amplifier;
        return this;
    }
    
    public PotionEffectBuilder ambient(final boolean ambient) {
        this.ambient = ambient;
        return this;
    }
    
    public PotionEffectBuilder particles(final boolean particles) {
        this.particles = particles;
        return this;
    }
    
    public PotionEffectBuilder endless() {
        return this.duration(Integer.MAX_VALUE);
    }
    
    public PotionEffectBuilder invisible() {
        return this.ambient(false).particles(false);
    }
    
    public PotionEffect build() {
        return new PotionEffect(this.effectType, this.duration, this.amplifier, this.ambient, this.particles);
    }
    
    public boolean apply(final LivingEntity entity) {
        return this.build().apply(entity);
    }
}
