// 
// Decompiled by Procyon v0.6.0
// 

package com.gmail.filoghost.holograms.api;

import org.bukkit.World;
import org.bukkit.Location;

@Deprecated
public interface Hologram
{
    @Deprecated
    boolean update();
    
    @Deprecated
    void hide();
    
    @Deprecated
    void addLine(final String p0);
    
    @Deprecated
    void removeLine(final int p0);
    
    @Deprecated
    void setLine(final int p0, final String p1);
    
    @Deprecated
    void insertLine(final int p0, final String p1);
    
    @Deprecated
    String[] getLines();
    
    @Deprecated
    int getLinesLength();
    
    @Deprecated
    void clearLines();
    
    @Deprecated
    Location getLocation();
    
    @Deprecated
    double getX();
    
    @Deprecated
    double getY();
    
    @Deprecated
    double getZ();
    
    @Deprecated
    World getWorld();
    
    @Deprecated
    void setLocation(final Location p0);
    
    @Deprecated
    void teleport(final Location p0);
    
    @Deprecated
    void setTouchHandler(final TouchHandler p0);
    
    @Deprecated
    TouchHandler getTouchHandler();
    
    @Deprecated
    boolean hasTouchHandler();
    
    @Deprecated
    long getCreationTimestamp();
    
    @Deprecated
    void delete();
    
    @Deprecated
    boolean isDeleted();
}
