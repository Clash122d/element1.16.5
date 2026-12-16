// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.commands.cm.data;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import fr.k0bus.creativemanager.CreativeManager;
import fr.k0bus.creativemanager.commands.SubCommands;

public class DataConvertorSubCommands extends SubCommands
{
    public DataConvertorSubCommands(final CreativeManager instance) {
        super(instance, "creativemanager.admin", true);
    }
    
    @Override
    protected void run(final CommandSender sender, final String[] args) {
        sender.sendMessage(CreativeManager.TAG + ChatColor.RED + "Not available yet.");
    }
}
