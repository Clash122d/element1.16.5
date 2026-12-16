// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.Teleporters;

import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public interface CMIBaseTeleportImpl
{
    @NotNull
    boolean teleport(final Entity p0, final Location p1);
    
    @NotNull
    boolean teleport(final Entity p0, final Location p1, final PlayerTeleportEvent.TeleportCause p2);
    
    @NotNull
    CompletableFuture<Boolean> teleportAsync(final Entity p0, final Location p1);
    
    @NotNull
    CompletableFuture<Boolean> teleportAsync(final Entity p0, final Location p1, final PlayerTeleportEvent.TeleportCause p2);
}
