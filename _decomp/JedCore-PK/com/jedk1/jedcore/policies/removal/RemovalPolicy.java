// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.policies.removal;

import org.bukkit.configuration.ConfigurationSection;

public interface RemovalPolicy
{
    boolean shouldRemove();
    
    default void load(final ConfigurationSection config) {
    }
    
    String getName();
}
