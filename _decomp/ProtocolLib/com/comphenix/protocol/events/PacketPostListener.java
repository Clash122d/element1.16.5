// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.events;

import org.bukkit.plugin.Plugin;

public interface PacketPostListener
{
    Plugin getPlugin();
    
    void onPostEvent(final PacketEvent p0);
}
