// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.PaperMethods;

import org.bukkit.Chunk;
import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class AsyncTeleportPaper implements AsyncTeleport
{
    @Override
    public CompletableFuture<Boolean> teleportAsync(final Entity entity, final Location location, final PlayerTeleportEvent.TeleportCause cause) {
        return PaperLib.getChunkAtAsync(location.getWorld(), location.getBlockX() >> 4, location.getBlockZ() >> 4, true).thenApply(chunk -> entity.teleport(location, cause));
    }
}
