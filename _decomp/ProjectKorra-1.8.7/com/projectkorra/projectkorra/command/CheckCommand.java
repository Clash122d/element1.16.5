// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.List;
import org.bukkit.command.CommandSender;
import com.projectkorra.projectkorra.configuration.ConfigManager;

public class CheckCommand extends PKCommand
{
    private final String newVersionAvailable;
    private final String curVersion;
    private final String newVersion;
    private final String upToDate;
    
    public CheckCommand() {
        super("check", "/bending check", ConfigManager.languageConfig.get().getString("Commands.Check.Description"), new String[] { "check", "chk" });
        this.newVersionAvailable = ConfigManager.languageConfig.get().getString("Commands.Check.NewVersionAvailable");
        this.curVersion = ConfigManager.languageConfig.get().getString("Commands.Check.CurrentVersion");
        this.newVersion = ConfigManager.languageConfig.get().getString("Commands.Check.LatestVersion");
        this.upToDate = ConfigManager.languageConfig.get().getString("Commands.Check.UpToDate");
    }
    
    @Override
    public void execute(final CommandSender sender, final List<String> args) {
        if (!this.hasPermission(sender)) {
            return;
        }
        if (!args.isEmpty()) {
            this.help(sender, false);
            return;
        }
        if (ProjectKorra.plugin.updater != null && !ProjectKorra.plugin.updater.isEnabled()) {
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + "The update checker has been disabled in the config. Please enable it in order to use this command.");
        }
        else if (ProjectKorra.plugin.updater.updateAvailable()) {
            sender.sendMessage(String.valueOf(ChatColor.GREEN) + this.newVersionAvailable.replace((CharSequence)"ProjectKorra", String.valueOf(ChatColor.GOLD) + "ProjectKorra" + String.valueOf(ChatColor.GREEN)));
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.curVersion.replace((CharSequence)"{version}", String.valueOf(ChatColor.RED) + ProjectKorra.plugin.updater.getCurrentVersion() + String.valueOf(ChatColor.YELLOW)));
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.newVersion.replace((CharSequence)"{version}", String.valueOf(ChatColor.GOLD) + ProjectKorra.plugin.updater.getUpdateVersion() + String.valueOf(ChatColor.YELLOW)));
        }
        else {
            sender.sendMessage(String.valueOf(ChatColor.YELLOW) + this.upToDate.replace((CharSequence)"ProjectKorra", String.valueOf(ChatColor.GOLD) + "ProjectKorra" + String.valueOf(ChatColor.YELLOW)));
        }
    }
}
