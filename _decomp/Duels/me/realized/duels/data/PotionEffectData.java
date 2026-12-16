// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.data;

import org.bukkit.potion.PotionEffectType;
import org.bukkit.potion.PotionEffect;

public class PotionEffectData
{
    private String type;
    private int duration;
    private int amplifier;
    
    private PotionEffectData() {
    }
    
    private PotionEffectData(final PotionEffect effect) {
        this.type = effect.getType().getName();
        this.duration = effect.getDuration();
        this.amplifier = effect.getAmplifier();
    }
    
    public static PotionEffectData fromPotionEffect(final PotionEffect effect) {
        return new PotionEffectData(effect);
    }
    
    public PotionEffect toPotionEffect() {
        final PotionEffectType effectType = PotionEffectType.getByName(this.type);
        if (effectType == null) {
            return null;
        }
        return new PotionEffect(effectType, this.duration, this.amplifier);
    }
}
