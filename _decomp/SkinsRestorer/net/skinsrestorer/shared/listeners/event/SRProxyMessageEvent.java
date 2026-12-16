// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.listeners.event;

public interface SRProxyMessageEvent
{
    boolean isCancelled();
    
    void setCancelled(final boolean cancelled);
    
    byte[] getData();
    
    boolean isServerConnection();
    
    String getChannel();
}
