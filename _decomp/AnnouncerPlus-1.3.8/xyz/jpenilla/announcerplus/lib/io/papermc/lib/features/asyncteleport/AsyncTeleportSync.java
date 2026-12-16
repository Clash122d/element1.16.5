// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncteleport;

import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class AsyncTeleportSync implements AsyncTeleport
{
    @Override
    public CompletableFuture<Boolean> teleportAsync(final Entity entity, final Location location, final PlayerTeleportEvent.TeleportCause cause) {
        return CompletableFuture.completedFuture(entity.teleport(location, cause));
    }
}
