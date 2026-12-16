// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.potion.PotionEffect;
import org.bukkit.entity.LivingEntity;
import java.util.Map;

public class TempPotionEffect
{
    private static final Map<LivingEntity, TempPotionEffect> instances;
    private static final long tick = 21L;
    private final Map<Integer, PotionInfo> infos;
    private final LivingEntity entity;
    private int ID;
    
    public TempPotionEffect(final LivingEntity entity, final PotionEffect effect) {
        this(entity, effect, System.currentTimeMillis());
    }
    
    public TempPotionEffect(final LivingEntity entity, final PotionEffect effect, final long starttime) {
        this.infos = new ConcurrentHashMap<Integer, PotionInfo>();
        this.ID = Integer.MIN_VALUE;
        this.entity = entity;
        if (TempPotionEffect.instances.containsKey(entity)) {
            final TempPotionEffect instance = TempPotionEffect.instances.get(entity);
            instance.infos.put(instance.ID++, new PotionInfo(starttime, effect));
            TempPotionEffect.instances.put(entity, instance);
        }
        else {
            this.infos.put(this.ID++, new PotionInfo(starttime, effect));
            TempPotionEffect.instances.put(entity, this);
        }
    }
    
    public static void progressAll() {
        for (final LivingEntity entity : TempPotionEffect.instances.keySet()) {
            TempPotionEffect.instances.get(entity).progress();
        }
    }
    
    private void addEffect(final PotionEffect effect) {
        for (final PotionEffect peffect : this.entity.getActivePotionEffects()) {
            if (peffect.getType().equals((Object)effect.getType())) {
                if (peffect.getAmplifier() > effect.getAmplifier()) {
                    if (peffect.getDuration() > effect.getDuration()) {
                        return;
                    }
                    final int dt = effect.getDuration() - peffect.getDuration();
                    final PotionEffect neweffect = new PotionEffect(effect.getType(), dt, effect.getAmplifier());
                    new TempPotionEffect(this.entity, neweffect, System.currentTimeMillis() + peffect.getDuration() * 21L);
                    return;
                }
                else {
                    if (peffect.getDuration() > effect.getDuration()) {
                        this.entity.removePotionEffect(peffect.getType());
                        this.entity.addPotionEffect(effect);
                        final int dt = peffect.getDuration() - effect.getDuration();
                        final PotionEffect neweffect = new PotionEffect(peffect.getType(), dt, peffect.getAmplifier());
                        new TempPotionEffect(this.entity, neweffect, System.currentTimeMillis() + effect.getDuration() * 21L);
                        return;
                    }
                    this.entity.removePotionEffect(peffect.getType());
                    this.entity.addPotionEffect(effect);
                    return;
                }
            }
        }
        this.entity.addPotionEffect(effect);
    }
    
    private void progress() {
        for (final int id : this.infos.keySet()) {
            final PotionInfo info = this.infos.get(id);
            if (info.getTime() < System.currentTimeMillis()) {
                this.addEffect(info.getEffect());
                this.infos.remove(id);
            }
        }
        if (this.infos.isEmpty()) {
            TempPotionEffect.instances.remove(this.entity);
        }
    }
    
    static {
        instances = new ConcurrentHashMap<LivingEntity, TempPotionEffect>();
    }
    
    private class PotionInfo
    {
        private final long starttime;
        private final PotionEffect effect;
        
        public PotionInfo(final long starttime, final PotionEffect effect) {
            this.starttime = starttime;
            this.effect = effect;
        }
        
        public long getTime() {
            return this.starttime;
        }
        
        public PotionEffect getEffect() {
            return this.effect;
        }
    }
}
