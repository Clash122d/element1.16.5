// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class ReloadCommand extends PKCommand
{
    public ReloadCommand() {
        super("reload", "/bending reload", ConfigManager.languageConfig.get().getString("Commands.Reload.Description"), new String[] { "reload", "r" });
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 0, 0)) {
            return;
        }
        GeneralMethods.reloadPlugin(sender);
        sender.sendMessage(String.valueOf(ChatColor.AQUA) + ConfigManager.languageConfig.get().getString("Commands.Reload.SuccessfullyReloaded"));
    }
}
