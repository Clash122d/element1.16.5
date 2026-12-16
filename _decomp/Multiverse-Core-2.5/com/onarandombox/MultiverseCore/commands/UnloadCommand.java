// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import org.bukkit.command.Command;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.ChatColor;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class UnloadCommand extends MultiverseCommand
{
    public UnloadCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("Unload World");
        this.setCommandUsage("/mv unload" + ChatColor.GREEN + " {WORLD}");
        this.setArgRange(1, 1);
        this.addKey("mvunload");
        this.addKey("mv unload");
        this.setPermission("multiverse.core.unload", "Unloads a world from Multiverse. This does NOT remove the world folder. This does NOT remove it from the config file.", PermissionDefault.OP);
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        if (this.plugin.getMVWorldManager().unloadWorld(args.get(0))) {
            org.bukkit.command.Command.broadcastCommandMessage(sender, "Unloaded world '" + args.get(0) + "'!");
        }
        else {
            sender.sendMessage("Error trying to unload world '" + args.get(0) + "'!");
        }
    }
}
