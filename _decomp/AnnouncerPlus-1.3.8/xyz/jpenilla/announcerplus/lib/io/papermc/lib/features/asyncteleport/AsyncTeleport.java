// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.io.papermc.lib.features.asyncteleport;

import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public interface AsyncTeleport
{
    CompletableFuture<Boolean> teleportAsync(final Entity p0, final Location p1, final PlayerTeleportEvent.TeleportCause p2);
}
