// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.paperlib.features.bedspawnlocation;

import org.bukkit.Location;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;

public class BedSpawnLocationSync implements BedSpawnLocation
{
    @Override
    public CompletableFuture<Location> getBedSpawnLocationAsync(final Player player, final boolean isUrgent) {
        return CompletableFuture.completedFuture(player.getBedSpawnLocation());
    }
}
