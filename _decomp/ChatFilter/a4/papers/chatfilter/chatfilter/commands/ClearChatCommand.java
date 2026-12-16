// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.commands;

import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import a4.papers.chatfilter.chatfilter.shared.lang.EnumStrings;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import a4.papers.chatfilter.chatfilter.ChatFilter;
import org.bukkit.command.CommandExecutor;

public class ClearChatCommand implements CommandExecutor
{
    ChatFilter chatFilter;
    
    public ClearChatCommand(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public boolean onCommand(final CommandSender sender, final Command cmd, final String label, final String[] args) {
        this.clearChat(sender);
        return false;
    }
    
    public boolean clearChat(final CommandSender sender) {
        if (!sender.hasPermission("chatfilter.clear")) {
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.NO_PERMISSION.s)));
        }
        else if (sender.hasPermission("chatfilter.clear")) {
            for (final Player noPermissionPlayer : Bukkit.getServer().getOnlinePlayers()) {
                if (!noPermissionPlayer.hasPermission("chatfilter.bypass")) {
                    for (int i = 0; i < 100; ++i) {
                        noPermissionPlayer.sendMessage(" ");
                    }
                }
            }
            for (final Player PermissionPlayer : Bukkit.getServer().getOnlinePlayers()) {
                if (PermissionPlayer.hasPermission("chatfilter.bypass") || PermissionPlayer.hasPermission("chatfilter.view")) {
                    PermissionPlayer.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.clearChatMessage.s).replace("%player%", sender.getName())));
                }
            }
        }
        return false;
    }
}
