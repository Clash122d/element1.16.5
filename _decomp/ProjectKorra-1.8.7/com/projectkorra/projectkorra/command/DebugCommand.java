// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class DebugCommand extends PKCommand
{
    public DebugCommand() {
        super("debug", "/bending debug", ConfigManager.languageConfig.get().getString("Commands.Debug.Description"), new String[] { "debug", "de" });
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender)) {
            return;
        }
        if (args.size() != 0) {
            this.help(sender, false);
            return;
        }
        GeneralMethods.runDebug();
        sender.sendMessage(String.valueOf(ChatColor.GREEN) + ConfigManager.languageConfig.get().getString("Commands.Debug.SuccessfullyExported"));
    }
    
    public boolean hasPermission(final CommandSender sender) {
        if (!sender.hasPermission("bending.admin." + this.getName())) {
            sender.sendMessage(super.noPermissionMessage);
            return false;
        }
        return true;
    }
}
