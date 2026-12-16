// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.Teleporters;

import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.jetbrains.annotations.NotNull;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import net.Zrips.CMILib.CMILib;
import org.bukkit.plugin.java.JavaPlugin;

public class CMIBukkitTeleportImpl implements CMIBaseTeleportImpl
{
    private final JavaPlugin plugin;
    
    public CMIBukkitTeleportImpl(final CMILib plugin) {
        this.plugin = plugin;
    }
    
    @NotNull
    @Override
    public boolean teleport(final Entity ent, final Location loc) {
        return ent.teleport(loc);
    }
    
    @NotNull
    @Override
    public boolean teleport(final Entity ent, final Location loc, final PlayerTeleportEvent.TeleportCause cause) {
        return ent.teleport(loc, cause);
    }
    
    @NotNull
    @Override
    public CompletableFuture<Boolean> teleportAsync(final Entity ent, final Location loc) {
        final CompletableFuture<Boolean> completableFuture = new CompletableFuture<Boolean>();
        completableFuture.complete(ent.teleport(loc));
        return completableFuture;
    }
    
    @NotNull
    @Override
    public CompletableFuture<Boolean> teleportAsync(final Entity ent, final Location loc, final PlayerTeleportEvent.TeleportCause cause) {
        final CompletableFuture<Boolean> completableFuture = new CompletableFuture<Boolean>();
        completableFuture.complete(ent.teleport(loc, cause));
        return completableFuture;
    }
}
