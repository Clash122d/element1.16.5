// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import org.bukkit.entity.Vehicle;
import org.bukkit.entity.Minecart;
import org.bukkit.World;
import org.bukkit.Location;

public interface BlockSafety
{
    boolean isBlockAboveAir(final Location p0);
    
    boolean playerCanSpawnHereSafely(final World p0, final double p1, final double p2, final double p3);
    
    boolean playerCanSpawnHereSafely(final Location p0);
    
    Location getSafeBedSpawn(final Location p0);
    
    Location getTopBlock(final Location p0);
    
    Location getBottomBlock(final Location p0);
    
    boolean isEntitiyOnTrack(final Location p0);
    
    boolean canSpawnCartSafely(final Minecart p0);
    
    boolean canSpawnVehicleSafely(final Vehicle p0);
}
