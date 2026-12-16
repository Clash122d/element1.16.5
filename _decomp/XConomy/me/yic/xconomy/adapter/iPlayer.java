// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.adapter;

import java.util.UUID;

public interface iPlayer
{
    boolean isOp();
    
    void kickPlayer(final String p0);
    
    void sendMessage(final String p0);
    
    void sendMessage(final String[] p0);
    
    boolean hasPermission(final String p0);
    
    UUID getUniqueId();
    
    String getName();
    
    boolean isOnline();
}
