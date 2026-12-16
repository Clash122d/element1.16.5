// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.commands;

import org.bukkit.ChatColor;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.command.CommandExecutor;

public class ReloadCommand implements CommandExecutor
{
    ChatFilter chatFilter;
    
    public ReloadCommand(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        if (args[0].equalsIgnoreCase("reload")) {
            if (sender.hasPermission("chatfilter.reload")) {
                try {
                    this.chatFilter.reloadConfig();
                    this.chatFilter.saveConfig();
                    this.chatFilter.byPassWords.clear();
                    this.chatFilter.byPassDNS.clear();
                    this.chatFilter.regexWords.clear();
                    this.chatFilter.regexAdvert.clear();
                    this.chatFilter.reloadConfigs();
                    this.chatFilter.getFilters().loadAdvertFilter();
                    this.chatFilter.getFilters().loadWordFilter();
                    this.chatFilter.byPassWords = this.chatFilter.getWhitelistConfig().getStringList("bypassWords");
                    this.chatFilter.byPassDNS = this.chatFilter.getWhitelistConfig().getStringList("bypassIP");
                    this.chatFilter.loadVariables();
                    sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.CONFIG_RELOADED.s)));
                }
                catch (final Exception e) {
                    sender.sendMessage(ChatColor.RED + "Reload failed.");
                    sender.sendMessage(e.toString());
                }
            }
            else {
                sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.NO_PERMISSION.s)));
            }
        }
        return false;
    }
}
