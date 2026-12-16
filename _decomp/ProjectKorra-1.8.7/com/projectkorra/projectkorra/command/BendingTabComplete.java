// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.command;

import org.bukkit.command.Command;
import java.util.Collections;
import org.bukkit.command.CommandSender;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.TabCompleter;

public class BendingTabComplete implements TabCompleter
{
    public static List<String> getPossibleCompletions(final String[] args, final List<String> possibilitiesOfCompletion) {
        final String argumentToFindCompletionFor = args[args.length - 1];
        final List<String> listOfPossibleCompletions = new ArrayList<String>();
        for (final String foundString : possibilitiesOfCompletion) {
            if (foundString.regionMatches(true, 0, argumentToFindCompletionFor, 0, argumentToFindCompletionFor.length())) {
                listOfPossibleCompletions.add(foundString);
            }
        }
        return listOfPossibleCompletions;
    }
    
    public static List<String> getPossibleCompletions(final String[] args, final String[] possibilitiesOfCompletion) {
        return getPossibleCompletions(args, Arrays.asList(possibilitiesOfCompletion));
    }
    
    public static List<String> getCommandsForUser(final CommandSender sender) {
        final List<String> list = new ArrayList<String>();
        for (String cmd : PKCommand.instances.keySet()) {
            if (sender.hasPermission("bending.command." + cmd.toLowerCase())) {
                list.add(cmd);
            }
        }
        Collections.sort(list);
        return list;
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 0 || args.length == 1) {
            return getPossibleCompletions(args, getCommandsForUser(sender));
        }
        if (args.length > 1) {
            for (PKCommand cmd : PKCommand.instances.values()) {
                if (Arrays.asList(cmd.getAliases()).contains(args[0].toLowerCase()) && sender.hasPermission("bending.command." + cmd.getName())) {
                    final List<String> newargs = new ArrayList<String>();
                    for (int i = 1; i < args.length - 1; ++i) {
                        if (!args[i].equals("") && !args[i].equals(" ") && args.length >= 1) {
                            newargs.add(args[i]);
                        }
                    }
                    return getPossibleCompletions(args, cmd.getTabCompletion(sender, newargs));
                }
            }
        }
        return new ArrayList<String>();
    }
}
