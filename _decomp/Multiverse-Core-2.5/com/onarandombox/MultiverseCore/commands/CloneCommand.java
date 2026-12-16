// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.ChatColor;
import com.onarandombox.MultiverseCore.MultiverseCore;
import com.onarandombox.MultiverseCore.api.MVWorldManager;

public class CloneCommand extends MultiverseCommand
{
    private MVWorldManager worldManager;
    
    public CloneCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("Clone World");
        this.setCommandUsage("/mv clone" + ChatColor.GREEN + " {TARGET} {NAME}" + ChatColor.GOLD + " -g [GENERATOR[:ID]]");
        this.setArgRange(2, 4);
        this.addKey("mvclone");
        this.addKey("mvcl");
        this.addKey("mv cl");
        this.addKey("mv clone");
        this.addCommandExample("/mv clone " + ChatColor.GOLD + "world" + ChatColor.GREEN + " world_backup");
        this.addCommandExample("/mv clone " + ChatColor.GOLD + "skyblock_pristine" + ChatColor.GREEN + " skyblock");
        this.setPermission("multiverse.core.clone", "Clones a world.", PermissionDefault.OP);
        this.worldManager = this.plugin.getMVWorldManager();
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        final String oldName = args.get(0);
        if (!this.worldManager.hasUnloadedWorld(oldName, true)) {
            sender.sendMessage("Sorry, Multiverse doesn't know about world " + oldName + ", so we can't clone it!");
            sender.sendMessage("Check the " + ChatColor.GREEN + "/mv list" + ChatColor.WHITE + " command to verify it is listed.");
            return;
        }
        if (this.plugin.getMVWorldManager().cloneWorld(oldName, args.get(1))) {
            sender.sendMessage(ChatColor.GREEN + "World cloned!");
        }
        else {
            sender.sendMessage(ChatColor.RED + "World could NOT be cloned!");
        }
    }
}
