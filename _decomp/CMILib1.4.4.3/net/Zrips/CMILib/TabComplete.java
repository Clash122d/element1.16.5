// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib;

import org.bukkit.ChatColor;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.util.StringUtil;
import java.util.Map;
import net.Zrips.CMILib.commands.CommandsHandler;
import java.util.ArrayList;
import java.util.Collections;
import net.Zrips.CMILib.Container.CMICommandSender;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import net.Zrips.CMILib.Container.CMITabComplete;
import net.Zrips.CMILib.Container.TabAction;
import java.util.HashMap;
import org.bukkit.command.TabCompleter;

public class TabComplete implements TabCompleter
{
    private CMILib plugin;
    public static HashMap<String, TabAction> map;
    public static CMITabComplete tabs;
    
    public TabComplete(final CMILib plugin) {
        this.plugin = plugin;
        for (final TabAction one : TabAction.values()) {
            if (!one.equals(TabAction.na)) {
                TabComplete.map.put("[" + one.name().toLowerCase() + "]", one);
            }
        }
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String label, final String[] args) {
        final List<String> completionList = this.get(new CMICommandSender(sender), command.getName(), label, args);
        Collections.sort(completionList);
        return completionList;
    }
    
    public List<Object> getTabCompleteList(final String[] args) {
        return TabComplete.tabs.getTabCompleteList(args);
    }
    
    public String getTabComplete(final String tab) {
        return TabComplete.tabs.getTabComplete(tab);
    }
    
    public void addTabComplete(final String tab) {
        TabComplete.tabs.addTabComplete(tab);
    }
    
    public List<String> get(final CMICommandSender sender, final String command, final String label, final String[] args) {
        final List<String> completionList = new ArrayList<String>();
        if (args.length > 1 && args[args.length - 2].isEmpty()) {
            return completionList;
        }
        final String orCommand = command;
        final String or2Command = command;
        if (args.length == 1) {
            final String PartOfCommand = args[0];
            final List<String> temp = new ArrayList<String>();
            for (final Map.Entry<String, Integer> BCmd : CommandsHandler.getCommands(sender).entrySet()) {
                temp.add(BCmd.getKey());
            }
            StringUtil.copyPartialMatches(PartOfCommand, (Iterable)temp, (Collection)completionList);
        }
        if (args.length == 0) {
            return completionList;
        }
        final int i = args.length - 1;
        final String PartOfCommand2 = args[i];
        List<Object> ArgsList = new ArrayList<Object>();
        ArgsList = this.getTabCompleteList(args);
        if (ArgsList.size() < i) {
            return completionList;
        }
        if (ArgsList.isEmpty() || i < 1) {
            return completionList;
        }
        String SAction = null;
        final List<TabAction> actions = new ArrayList<TabAction>();
        if (i - 1 < ArgsList.size()) {
            final Object arg = ArgsList.get(i - 1);
            if (arg instanceof TabAction) {
                actions.add((TabAction)arg);
            }
            else {
                SAction = (String)arg;
            }
        }
        final List<String> temp2 = new ArrayList<String>();
        if (SAction != null) {
            if (SAction.contains("%%")) {
                final String[] split2;
                final String[] split = split2 = SAction.split("%%");
                for (String oneS : split2) {
                    if (TabAction.getAction(oneS) != TabAction.na) {
                        actions.add(TabAction.getAction(oneS));
                    }
                    else if (oneS.equalsIgnoreCase("colors")) {
                        temp2.addAll(this.getColorNames());
                    }
                    else {
                        if (oneS.startsWith("_")) {
                            oneS = oneS.substring(1);
                        }
                        temp2.add(oneS);
                    }
                }
            }
            else {
                final TabAction action = TabAction.getAction(SAction);
                if (action != TabAction.na) {
                    actions.add(action);
                }
                else {
                    temp2.add(SAction);
                }
            }
        }
        for (final TabAction action2 : actions) {
            temp2.addAll(this.getByAction(sender, action2, args, i));
        }
        StringUtil.copyPartialMatches(PartOfCommand2, (Iterable)temp2, (Collection)completionList);
        return completionList;
    }
    
    public List<String> getByAction(final CMICommandSender sender, final TabAction action, final String[] args, final int i) {
        final List<String> temp = new ArrayList<String>();
        final int maxEntries = 800;
        switch (action) {
        }
        return temp;
    }
    
    private List<String> getColorNames() {
        final List<String> list = new ArrayList<String>();
        for (final ChatColor one : ChatColor.values()) {
            if (one != null && one.name() != null && one != ChatColor.ITALIC && one != ChatColor.BOLD && one != ChatColor.MAGIC && one != ChatColor.STRIKETHROUGH && one != ChatColor.UNDERLINE) {
                if (one != ChatColor.RESET) {
                    list.add(one.name().toLowerCase());
                }
            }
        }
        return list;
    }
    
    static {
        TabComplete.map = new HashMap<String, TabAction>();
        TabComplete.tabs = new CMITabComplete();
    }
}
