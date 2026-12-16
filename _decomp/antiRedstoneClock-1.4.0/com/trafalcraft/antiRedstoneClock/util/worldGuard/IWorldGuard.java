// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.util.worldGuard;

import org.bukkit.Location;

public interface IWorldGuard
{
    boolean isAllowedRegion(final Location p0);
    
    String getVersion();
    
    boolean registerFlag();
}
