// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill;

import org.bukkit.entity.LivingEntity;

public interface OnHitSkill
{
    boolean trigger();
    
    void apply(final LivingEntity p0);
}
