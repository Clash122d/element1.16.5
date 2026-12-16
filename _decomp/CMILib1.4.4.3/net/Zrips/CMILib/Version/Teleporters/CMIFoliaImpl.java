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

public class CMIFoliaImpl implements CMIBaseTeleportImpl
{
    private final JavaPlugin plugin;
    
    public CMIFoliaImpl(final CMILib plugin) {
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
        return ent.teleportAsync(loc);
    }
    
    @NotNull
    @Override
    public CompletableFuture<Boolean> teleportAsync(final Entity ent, final Location loc, final PlayerTeleportEvent.TeleportCause cause) {
        return ent.teleportAsync(loc, cause);
    }
}
