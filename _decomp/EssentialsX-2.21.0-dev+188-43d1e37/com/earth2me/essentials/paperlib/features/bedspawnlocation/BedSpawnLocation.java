// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.paperlib.features.bedspawnlocation;

import org.bukkit.Location;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;

public interface BedSpawnLocation
{
    CompletableFuture<Location> getBedSpawnLocationAsync(final Player p0, final boolean p1);
}
