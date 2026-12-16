// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.paperlib.features.asyncteleport;

import org.bukkit.Chunk;
import com.sk89q.worldedit.bukkit.paperlib.PaperLib;
import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class AsyncTeleportPaper implements AsyncTeleport
{
    @Override
    public CompletableFuture<Boolean> teleportAsync(final Entity entity, final Location location, final PlayerTeleportEvent.TeleportCause cause) {
        final int x = location.getBlockX() >> 4;
        final int z = location.getBlockZ() >> 4;
        return PaperLib.getChunkAtAsyncUrgently(location.getWorld(), x, z, true).thenApply(chunk -> entity.teleport(location, cause));
    }
}
