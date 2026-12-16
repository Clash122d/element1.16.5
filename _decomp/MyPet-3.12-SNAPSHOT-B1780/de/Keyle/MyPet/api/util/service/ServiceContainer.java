// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.service;

import de.Keyle.MyPet.api.Util;
import org.bukkit.event.Listener;

public interface ServiceContainer extends Listener
{
    default boolean onEnable() {
        return true;
    }
    
    default void onDisable() {
    }
    
    default String getServiceName() {
        final ServiceName sn = Util.getClassAnnotation(this.getClass(), ServiceName.class);
        if (sn != null) {
            return sn.value();
        }
        return this.getClass().getName();
    }
}
