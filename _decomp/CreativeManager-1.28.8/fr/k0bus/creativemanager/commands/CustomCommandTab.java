// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.commands;

import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class CustomCommandTab implements TabCompleter
{
    SubCommands commands;
    
    public CustomCommandTab(final SubCommands commands) {
        this.commands = commands;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        final List cmdList = new ArrayList();
        if (args.length == 1) {
            for (final Map.Entry<String, SubCommands> entry : this.commands.getSubCommands().entrySet()) {
                if (entry.getValue().canUse(sender, false)) {
                    cmdList.add(entry.getKey());
                }
            }
        }
        return cmdList;
    }
}
