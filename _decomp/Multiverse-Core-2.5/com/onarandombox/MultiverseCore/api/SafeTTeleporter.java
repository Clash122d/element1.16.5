// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import com.onarandombox.MultiverseCore.enums.TeleportResult;
import org.bukkit.entity.Entity;
import org.bukkit.command.CommandSender;
import org.bukkit.Location;

public interface SafeTTeleporter extends Teleporter
{
    Location getSafeLocation(final Location p0);
    
    Location getSafeLocation(final Location p0, final int p1, final int p2);
    
    TeleportResult safelyTeleport(final CommandSender p0, final Entity p1, final MVDestination p2);
    
    TeleportResult safelyTeleport(final CommandSender p0, final Entity p1, final Location p2, final boolean p3);
    
    Location getSafeLocation(final Entity p0, final MVDestination p1);
    
    Location findPortalBlockNextTo(final Location p0);
}
