// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.bounceable;

import org.bukkit.event.entity.EntityEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.entity.TNTPrimed;

public interface BounceableTNTPrimed extends Bounceable<TNTPrimed, EntityExplodeEvent>
{
    default Class<TNTPrimed> getEntityClass() {
        return TNTPrimed.class;
    }
    
    default void onExecute(final EntityExplodeEvent event) {
    }
}
