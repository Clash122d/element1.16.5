// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.permissions.PermissionDefault;
import com.onarandombox.MultiverseCore.MultiverseCore;

public class ConfirmCommand extends MultiverseCommand
{
    public ConfirmCommand(final MultiverseCore plugin) {
        super(plugin);
        this.setName("Confirms a command that could destroy life, the universe and everything.");
        this.setCommandUsage("/mv confirm");
        this.setArgRange(0, 0);
        this.addKey("mvconfirm");
        this.addKey("mv confirm");
        this.addCommandExample("/mv confirm");
        this.setPermission("multiverse.core.confirm", "If you have not been prompted to use this, it will not do anything.", PermissionDefault.OP);
    }
    
    @Override
    public void runCommand(final CommandSender sender, final List<String> args) {
        this.plugin.getCommandHandler().confirmQueuedCommand(sender);
    }
}
