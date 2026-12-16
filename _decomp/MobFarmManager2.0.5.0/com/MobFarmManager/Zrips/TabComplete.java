// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips;

import java.util.Iterator;
import java.util.Collection;
import org.bukkit.util.StringUtil;
import java.util.Map;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;

public class TabComplete implements TabCompleter
{
    private MFM plugin;
    
    public TabComplete(final MFM plugin) {
        this.plugin = plugin;
    }
    
    public List<String> onTabComplete(final CommandSender commandSender, final Command command, final String s, final String[] array) {
        final ArrayList list = new ArrayList();
        final List<String> value = this.get(commandSender, command.getName(), s, array);
        Collections.sort((List<Comparable>)value);
        return value;
    }
    
    public List<String> get(final CommandSender commandSender, final String s, final String s2, final String[] array) {
        final ArrayList list = new ArrayList();
        if (array.length == 1) {
            final String s3 = array[0];
            final ArrayList list2 = new ArrayList();
            final Iterator<Map.Entry<String, Integer>> iterator = this.plugin.getCommandManager().GetCommands(commandSender).entrySet().iterator();
            while (iterator.hasNext()) {
                list2.add(((Map.Entry<Object, V>)iterator.next()).getKey());
            }
            StringUtil.copyPartialMatches(s3, (Iterable)list2, (Collection)list);
        }
        return list;
    }
}
