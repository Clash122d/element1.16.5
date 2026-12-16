// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Version.Teleporters;

import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.Version.Version;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class CMITeleporter
{
    private static final CMIBaseTeleportImpl implementation;
    
    public static CMIBaseTeleportImpl get() {
        return CMITeleporter.implementation;
    }
    
    public static boolean teleport(final Entity ent, final Location loc) {
        return CMITeleporter.implementation.teleport(ent, loc);
    }
    
    @NotNull
    public static CompletableFuture<Boolean> teleportAsync(final Entity ent, final Location loc) {
        return CMITeleporter.implementation.teleportAsync(ent, loc);
    }
    
    public static boolean teleport(final Entity ent, final Location loc, final PlayerTeleportEvent.TeleportCause cause) {
        return CMITeleporter.implementation.teleport(ent, loc, cause);
    }
    
    @NotNull
    public static CompletableFuture<Boolean> teleportAsync(final Entity ent, final Location loc, final PlayerTeleportEvent.TeleportCause cause) {
        return CMITeleporter.implementation.teleportAsync(ent, loc, cause);
    }
    
    static {
        switch (Version.getPlatform()) {
            case folia: {
                implementation = new CMIFoliaImpl(CMILib.getInstance());
                break;
            }
            default: {
                implementation = new CMIBukkitTeleportImpl(CMILib.getInstance());
                break;
            }
        }
    }
}
