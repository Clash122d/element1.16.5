// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import lombok.Generated;
import net.minecraft.server.v1_16_R3.MobEffectList;
import net.minecraft.server.v1_16_R3.MobEffect;

public class PriorityMobEffect extends MobEffect
{
    private transient int priority;
    
    public PriorityMobEffect(final MobEffectList mobEffectList) {
        super(mobEffectList);
        this.priority = 0;
    }
    
    public PriorityMobEffect(final MobEffectList mobEffectList, final int i) {
        super(mobEffectList, i);
        this.priority = 0;
    }
    
    public PriorityMobEffect(final MobEffectList mobEffectList, final int i, final int i1) {
        super(mobEffectList, i, i1);
        this.priority = 0;
    }
    
    public PriorityMobEffect(final MobEffectList mobEffectList, final int i, final int i1, final boolean b, final boolean b1) {
        super(mobEffectList, i, i1, b, b1);
        this.priority = 0;
    }
    
    public PriorityMobEffect(final MobEffect mobEffect) {
        super(mobEffect);
        this.priority = 0;
    }
    
    @Generated
    public int getPriority() {
        return this.priority;
    }
    
    @Generated
    public void setPriority(final int priority) {
        this.priority = priority;
    }
}
