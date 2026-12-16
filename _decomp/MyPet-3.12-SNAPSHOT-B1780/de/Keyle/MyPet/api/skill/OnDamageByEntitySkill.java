// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill;

import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.entity.LivingEntity;

public interface OnDamageByEntitySkill
{
    boolean trigger();
    
    void apply(final LivingEntity p0, final EntityDamageByEntityEvent p1);
}
