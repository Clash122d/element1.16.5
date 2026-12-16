// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.platform;

public interface LiteSender
{
    boolean hasPermission(final String p0);
    
    void sendMessage(final String p0);
    
    Object getHandle();
}
