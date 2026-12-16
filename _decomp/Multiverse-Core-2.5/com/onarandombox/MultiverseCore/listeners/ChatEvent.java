// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.listeners;

import org.bukkit.entity.Player;

public interface ChatEvent
{
    boolean isCancelled();
    
    String getFormat();
    
    void setFormat(final String p0);
    
    Player getPlayer();
}
