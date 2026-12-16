// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.event;

import net.skinsrestorer.api.property.SkinProperty;

public interface SkinApplyEvent extends SkinsRestorerEvent
{
     <P> P getPlayer(final Class<P> playerClass);
    
    SkinProperty getProperty();
    
    void setProperty(final SkinProperty property);
    
    boolean isCancelled();
    
    void setCancelled(final boolean cancelled);
}
