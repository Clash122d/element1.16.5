// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.bedspawnlocation;

import org.bukkit.Location;
import java.util.concurrent.CompletableFuture;
import org.bukkit.entity.Player;

public interface BedSpawnLocation
{
    CompletableFuture<Location> getBedSpawnLocationAsync(final Player p0, final boolean p1);
}
