// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import com.onarandombox.MultiverseCore.enums.TeleportResult;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;

public interface Teleporter
{
    TeleportResult teleport(final CommandSender p0, final Player p1, final MVDestination p2);
}
