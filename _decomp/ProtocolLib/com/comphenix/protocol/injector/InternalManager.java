// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.injector;

import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import com.comphenix.protocol.ProtocolManager;

public interface InternalManager extends ProtocolManager
{
    void registerEvents(final PluginManager p0, final Plugin p1);
    
    void close();
    
    boolean isDebug();
    
    void setDebug(final boolean p0);
}
