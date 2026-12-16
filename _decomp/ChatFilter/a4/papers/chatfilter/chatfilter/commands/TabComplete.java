// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.commands;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class TabComplete implements TabCompleter
{
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 1) {
            final List<String> arguments1 = new ArrayList<String>();
            if (sender.hasPermission("chatfilter.whitelist")) {
                arguments1.add("whitelist");
            }
            if (sender.hasPermission("chatfilter.blacklist")) {
                arguments1.add("blacklist");
            }
            if (sender.hasPermission("chatfilter.reload")) {
                arguments1.add("reload");
            }
            if (sender.hasPermission("chatfilter.pause")) {
                arguments1.add("pause");
            }
            if (sender.hasPermission("chatfilter.clear")) {
                arguments1.add("clear");
            }
            arguments1.add("help");
            return arguments1;
        }
        if (args.length == 2) {
            final List<String> arguments2 = new ArrayList<String>();
            arguments2.add("add");
            arguments2.add("list");
            arguments2.add("remove");
            return arguments2;
        }
        if (args.length == 3) {
            final List<String> arguments3 = new ArrayList<String>();
            arguments3.add("word");
            arguments3.add("ip");
            return arguments3;
        }
        return Collections.emptyList();
    }
}
