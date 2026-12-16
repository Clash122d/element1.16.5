// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.adapter;

import me.yic.xconomy.adapter.comp.CPlayer;

public interface iSender
{
    boolean isOp();
    
    boolean isPlayer();
    
    CPlayer toPlayer();
    
    String getName();
    
    boolean hasPermission(final String p0);
    
    void sendMessage(final String p0);
    
    void sendMessage(final String[] p0);
}
