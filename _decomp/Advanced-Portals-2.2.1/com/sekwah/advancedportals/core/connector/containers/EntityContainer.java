// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.connector.containers;

import com.sekwah.advancedportals.core.serializeddata.Vector;
import com.sekwah.advancedportals.core.serializeddata.BlockLocation;
import com.sekwah.advancedportals.core.serializeddata.PlayerLocation;

public interface EntityContainer
{
    PlayerLocation getLoc();
    
    double getHeight();
    
    BlockLocation getBlockLoc();
    
    boolean teleport(final PlayerLocation p0);
    
    WorldContainer getWorld();
    
    String getName();
    
    String getWorldName();
    
    void setVelocity(final Vector p0);
}
