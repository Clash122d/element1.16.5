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

public class PauseCommand implements CommandExecutor
{
    ChatFilter chatFilter;
    
    public PauseCommand(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        if (!sender.hasPermission("chatfilter.pause")) {
            sender.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.NO_PERMISSION.s)));
            return true;
        }
        if (sender.hasPermission("chatfilter.pause")) {
            if (!this.chatFilter.chatPause) {
                for (final Player permplayer : Bukkit.getServer().getOnlinePlayers()) {
                    if (permplayer.hasPermission("chatfilter.bypass") || permplayer.hasPermission("chatfilter.pause") || permplayer.hasPermission("chatfilter.view")) {
                        permplayer.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.PAUSE_CHAT.s).replace("%player%", sender.getName())));
                    }
                }
                this.chatFilter.chatPause = true;
            }
            else {
                for (final Player permplayer : Bukkit.getServer().getOnlinePlayers()) {
                    if (permplayer.hasPermission("chatfilter.bypass") || permplayer.hasPermission("chatfilter.pause") || permplayer.hasPermission("chatfilter.view")) {
                        permplayer.sendMessage(this.chatFilter.colour(this.chatFilter.getLang().mapToString(EnumStrings.UNPAUSE_CHAT.s).replace("%player%", sender.getName())));
                    }
                }
                this.chatFilter.chatPause = false;
            }
        }
        return false;
    }
}
