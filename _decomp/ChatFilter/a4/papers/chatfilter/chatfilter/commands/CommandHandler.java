// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.commands;

import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;
import a4.papers.chatfilter.chatfilter.shared.FilterWrapper;
import org.bukkit.entity.Player;
import a4.papers.chatfilter.chatfilter.ChatFilter;

public class CommandHandler
{
    ChatFilter chatFilter;
    
    public CommandHandler(final ChatFilter instance) {
        this.chatFilter = instance;
    }
    
    public void runCommand(final Player p, final String[] word, final FilterWrapper filterWrapper) {
        if (word != null && word.length > 0) {
            final String firstWord = word[0];
            if (filterWrapper.getActionList() != null) {
                for (final String s : filterWrapper.getActionList()) {
                    if (s.contains("<SendMessage>")) {
                        p.sendMessage(this.chatFilter.colour(s.replace("<SendMessage>", "").replace("%player%", p.getName()).replace("%item%", firstWord)));
                    }
                    if (s.contains("<RunCommand>")) {
                        new BukkitRunnable() {
                            public void run() {
                                Bukkit.getServer().dispatchCommand((CommandSender)Bukkit.getServer().getConsoleSender(), s.replace("<RunCommand>", "").replace("%player%", p.getName()).replace("%item%", firstWord));
                            }
                        }.runTask((Plugin)this.chatFilter);
                    }
                }
            }
        }
    }
}
