// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.ChatColor;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class VersionCommand extends PKCommand
{
    public VersionCommand() {
        super("version", "/bending version", ConfigManager.languageConfig.get().getString("Commands.Version.Description"), new String[] { "version", "v" });
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender) || !this.correctLength(sender, args.size(), 0, 0)) {
            return;
        }
        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "Core Version: " + String.valueOf(ChatColor.RED) + ProjectKorra.plugin.getDescription().getVersion());
        if (GeneralMethods.hasRPG()) {
            sender.sendMessage(String.valueOf(ChatColor.GREEN) + "RPG Version: " + String.valueOf(ChatColor.RED) + GeneralMethods.getRPG().getDescription().getVersion());
        }
        if (GeneralMethods.hasItems()) {
            sender.sendMessage(String.valueOf(ChatColor.GREEN) + "Items Version: " + String.valueOf(ChatColor.RED) + GeneralMethods.getItems().getDescription().getVersion());
        }
        if (GeneralMethods.hasSpirits()) {
            sender.sendMessage(String.valueOf(ChatColor.GREEN) + "Spirits Version: " + String.valueOf(ChatColor.RED) + GeneralMethods.getSpirits().getDescription().getVersion());
        }
        if (GeneralMethods.hasProbending()) {
            sender.sendMessage(String.valueOf(ChatColor.GREEN) + "Probending Version: " + String.valueOf(ChatColor.RED) + GeneralMethods.getProbending().getDescription().getVersion());
        }
        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "Founded by: " + String.valueOf(ChatColor.RED) + "MistPhizzle");
        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "Special thanks to " + String.valueOf(ChatColor.RED) + "Orion304 " + String.valueOf(ChatColor.GREEN) + "for establishing this great community.");
        sender.sendMessage(String.valueOf(ChatColor.GREEN) + "Learn More: " + String.valueOf(ChatColor.RED) + "http://projectkorra.com");
    }
}
