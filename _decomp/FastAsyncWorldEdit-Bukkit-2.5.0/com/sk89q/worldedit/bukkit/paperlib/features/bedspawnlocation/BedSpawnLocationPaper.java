// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.paperlib.features.bedspawnlocation;

import java.util.concurrent.CompletionStage;
import org.bukkit.Chunk;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import org.bukkit.Location;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;

public class BedSpawnLocationPaper implements BedSpawnLocation
{
    @Override
    public CompletableFuture<Location> getBedSpawnLocationAsync(final Player player, final boolean isUrgent) {
        final Location bedLocation = player.getPotentialBedLocation();
        if (bedLocation == null || bedLocation.getWorld() == null) {
            return CompletableFuture.completedFuture((Location)null);
        }
        return PaperLib.getChunkAtAsync(bedLocation.getWorld(), bedLocation.getBlockX() >> 4, bedLocation.getBlockZ() >> 4, false, isUrgent).thenCompose(chunk -> CompletableFuture.completedFuture(player.getBedSpawnLocation()));
    }
}
