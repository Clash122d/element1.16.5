// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

import org.bukkit.entity.LivingEntity;

public interface AttackStrategy
{
    boolean handle(final LivingEntity p0, final LivingEntity p1);
}
