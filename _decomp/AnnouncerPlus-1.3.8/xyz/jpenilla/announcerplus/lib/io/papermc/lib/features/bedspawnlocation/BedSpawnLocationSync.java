// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.bedspawnlocation;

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
