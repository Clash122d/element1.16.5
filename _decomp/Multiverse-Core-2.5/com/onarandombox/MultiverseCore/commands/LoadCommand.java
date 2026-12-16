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

public class LoadCommand extends MultiverseCommand
{
    public LoadCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("Load World");
        this.setCommandUsage("/mv load" + ChatColor.GREEN + " {WORLD}");
        this.setArgRange(1, 1);
        this.addKey("mvload");
        this.addKey("mv load");
        this.addCommandExample("/mv load " + ChatColor.GREEN + "MyUnloadedWorld");
        this.setPermission("multiverse.core.load", "Loads a world into Multiverse.", PermissionDefault.OP);
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        if (this.plugin.getMVWorldManager().loadWorld(args.get(0))) {
            org.bukkit.command.Command.broadcastCommandMessage(sender, "Loaded world '" + args.get(0) + "'!");
        }
        else {
            sender.sendMessage("Error trying to load world '" + args.get(0) + "'!");
        }
    }
}
