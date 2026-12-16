// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.PermissionDefault;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class SleepCommand extends MultiverseCommand
{
    public SleepCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("Go to Sleep");
        this.setCommandUsage("/mv sleep");
        this.setArgRange(0, 0);
        this.addKey("mv sleep");
        this.setPermission("multiverse.core.sleep", "Takes you the latest bed you've slept in (Currently BROKEN).", PermissionDefault.OP);
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        Player p = null;
        if (sender instanceof Player) {
            p = (Player)sender;
        }
        if (p == null) {
            return;
        }
    }
}
