// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.api;

import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import org.bukkit.entity.Player;
import java.util.concurrent.CompletableFuture;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;

public interface IAsyncTeleport
{
    void now(final Location loc, final boolean cooldown, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future);
    
    void now(final Player entity, final boolean cooldown, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future);
    
    void nowUnsafe(final Location loc, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future);
    
    void teleport(final Location loc, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future);
    
    void teleport(final Player entity, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future);
    
    void teleportPlayer(final IUser otherUser, final Location loc, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future);
    
    void teleportPlayer(final IUser otherUser, final Player entity, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future);
    
    void respawn(final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future);
    
    void warp(final IUser otherUser, final String warp, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause, final CompletableFuture<Boolean> future);
    
    void back(final Trade chargeFor, final CompletableFuture<Boolean> future);
    
    void back(final IUser teleporter, final Trade chargeFor, final CompletableFuture<Boolean> future);
    
    void back(final CompletableFuture<Boolean> future);
}
