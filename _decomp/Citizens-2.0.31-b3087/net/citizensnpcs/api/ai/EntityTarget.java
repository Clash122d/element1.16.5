// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

import org.bukkit.entity.Entity;

public interface EntityTarget
{
    Entity getTarget();
    
    boolean isAggressive();
}
