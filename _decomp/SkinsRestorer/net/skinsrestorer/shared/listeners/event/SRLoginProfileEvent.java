// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.listeners.event;

import net.skinsrestorer.api.property.SkinProperty;
import java.util.UUID;

public interface SRLoginProfileEvent<R>
{
    boolean hasOnlineProperties();
    
    UUID getPlayerUniqueId();
    
    String getPlayerName();
    
    boolean isCancelled();
    
    void setResultProperty(final SkinProperty property);
    
    R runAsync(final Runnable runnable);
}
