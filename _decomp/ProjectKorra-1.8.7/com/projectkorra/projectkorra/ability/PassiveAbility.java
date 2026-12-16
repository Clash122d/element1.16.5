// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

public interface PassiveAbility
{
    boolean isInstantiable();
    
    boolean isProgressable();
    
    default boolean canProgress(final CoreAbility ability) {
        return this.isProgressable() && ability.getBendingPlayer().canUsePassive(ability);
    }
}
