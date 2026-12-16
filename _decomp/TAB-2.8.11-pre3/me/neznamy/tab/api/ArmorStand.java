// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.api;

import me.neznamy.tab.shared.Property;

public interface ArmorStand
{
    boolean hasStaticOffset();
    
    void setOffset(final double p0);
    
    double getOffset();
    
    Property getProperty();
    
    void teleport();
    
    void teleport(final TabPlayer p0);
    
    void sneak(final boolean p0);
    
    void destroy();
    
    void destroy(final TabPlayer p0);
    
    void refresh();
    
    void updateVisibility();
    
    void removeFromRegistered(final TabPlayer p0);
    
    int getEntityId();
    
    void spawn(final TabPlayer p0);
}
