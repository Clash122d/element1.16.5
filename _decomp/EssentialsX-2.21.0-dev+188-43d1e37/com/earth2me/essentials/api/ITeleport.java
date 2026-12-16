// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.api;

import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.Location;

public interface ITeleport
{
    @Deprecated
    void now(final Location loc, final boolean cooldown, final PlayerTeleportEvent.TeleportCause cause) throws Exception;
    
    @Deprecated
    void now(final Player entity, final boolean cooldown, final PlayerTeleportEvent.TeleportCause cause) throws Exception;
    
    @Deprecated
    void teleport(final Location loc, final Trade chargeFor) throws Exception;
    
    @Deprecated
    void teleport(final Location loc, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause) throws Exception;
    
    @Deprecated
    void teleport(final Player entity, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause) throws Exception;
    
    @Deprecated
    void teleportPlayer(final IUser otherUser, final Location loc, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause) throws Exception;
    
    @Deprecated
    void teleportPlayer(final IUser otherUser, final Player entity, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause) throws Exception;
    
    @Deprecated
    void respawn(final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause) throws Exception;
    
    @Deprecated
    void warp(final IUser otherUser, final String warp, final Trade chargeFor, final PlayerTeleportEvent.TeleportCause cause) throws Exception;
    
    @Deprecated
    void back(final Trade chargeFor) throws Exception;
    
    @Deprecated
    void back(final IUser teleporter, final Trade chargeFor) throws Exception;
    
    @Deprecated
    void back() throws Exception;
}
