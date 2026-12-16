// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.a;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import eu.nononitas.plhidepro.PlHidePro;
import java.util.Collection;
import java.util.logging.Logger;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import java.util.LinkedList;
import org.bukkit.entity.Player;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import eu.nononitas.plhidepro.spigot.PlHideProSpigot;
import java.util.List;
import org.bukkit.configuration.file.FileConfiguration;
import eu.nononitas.plhidepro.api.group.Group;

public class b extends Group
{
    private final FileConfiguration a;
    
    private b(final List<String> groupNameList) {
        this.a = PlHideProSpigot.e().getConfig();
        super.groupNameList = groupNameList;
    }
    
    public static b a(final PlHidePlayer plHidePlayer) {
        final Player player = plHidePlayer.getHandle();
        final LinkedList list = new LinkedList();
        final FileConfiguration config = PlHideProSpigot.e().getConfig();
        final ConfigurationSection configurationSection = config.getConfigurationSection("groups");
        if (player.isOp() && configurationSection.isSet("op")) {
            list.add("op");
        }
        else if (player.hasPermission("*") && configurationSection.isSet("*")) {
            list.add("*");
        }
        else {
            int n = 0;
            for (final String s : configurationSection.getKeys(false)) {
                if (player.hasPermission("plhide.group." + s)) {
                    final int int1 = config.getInt("groups." + s + ".priority");
                    if (int1 > n) {
                        n = int1;
                        list.clear();
                        list.add(s);
                    }
                    else {
                        if (int1 != n) {
                            continue;
                        }
                        list.add(s);
                    }
                }
            }
            if (list.isEmpty()) {
                list.add("default");
            }
        }
        return new b(list);
    }
    
    public static boolean a() {
        final ConfigurationSection configurationSection = PlHideProSpigot.e().getConfig().getConfigurationSection("groups");
        final Logger logger = PlHideProSpigot.e().getLogger();
        boolean b = true;
        if (!configurationSection.isSet("default")) {
            logger.severe("default group is missing");
            b = false;
        }
        for (final String s : configurationSection.getKeys(false)) {
            if (!configurationSection.isSet(s + ".commands")) {
                logger.severe("The list commands is missing for the group " + s);
                b = false;
            }
            if (!configurationSection.isSet(s + ".tabcomplete")) {
                logger.severe("The list tabcomplete is missing for the group " + s);
                b = false;
            }
            if (!configurationSection.isSet(s + ".priority")) {
                logger.severe("The option priority is missing for the group " + s);
                b = false;
            }
            if (!configurationSection.isSet(s + ".blocked-command-message")) {
                logger.severe("The option blocked-command-message is missing for the group " + s);
                b = false;
            }
            if (!configurationSection.isSet(s + ".inherited-groups")) {
                logger.severe("The option inherited-groups is missing for the group " + s);
                b = false;
            }
        }
        return b;
    }
    
    @Override
    public List<String> getTabcompleteList() {
        if (this.tabcompleteList == null) {
            this.tabcompleteList = this.getConfigList("tabcomplete");
            if (PlHideProSpigot.d()) {
                for (int i = 0; i < this.tabcompleteList.size(); ++i) {
                    this.tabcompleteList.set(i, "/" + this.tabcompleteList.get(i));
                }
            }
        }
        return this.tabcompleteList;
    }
    
    @Override
    protected List<String> getConfigList(final String str) {
        final LinkedList list = new LinkedList();
        final Iterator<String> iterator = this.groupNameList.iterator();
        while (iterator.hasNext()) {
            list.addAll(this.a.getStringList("groups." + iterator.next() + "." + str));
            this.getInheritedGroups().forEach(str3 -> list2.addAll(this.a.getStringList("groups." + str3 + "." + str2)));
            for (int i = list.size() - 1; i >= 0; --i) {
                final String s = (String)list.get(i);
                if (s.startsWith("plugin:")) {
                    list.remove(i);
                    final List<String> a = eu.nononitas.plhidepro.c.b.a(s.replace("plugin:", ""));
                    if (a.isEmpty()) {
                        PlHideProSpigot.e().getLogger().warning("Can't find commands for plugin " + s.replace("plugin:", ""));
                    }
                    else {
                        list.addAll(a);
                    }
                }
                else if (s.startsWith("list:")) {
                    list.remove(i);
                    final FileConfiguration h = PlHideProSpigot.e().h();
                    final String replaceFirst = s.replaceFirst("list:", "");
                    if (!h.isList(replaceFirst)) {
                        PlHidePro.b().c("Couldn't find list \"" + replaceFirst + "\" in lists.yml");
                    }
                    else {
                        list.addAll(h.getStringList(replaceFirst));
                    }
                }
            }
        }
        return (List)list.stream().distinct().collect(Collectors.toList());
    }
    
    @Override
    protected List<String> getInheritedGroups(final List<String> list) {
        final LinkedList list2 = new LinkedList();
        for (final String str : this.groupNameList) {
            if (list.contains(str)) {
                continue;
            }
            list.add(str);
            list2.add(str);
            this.a.getStringList("groups." + str + ".inherited-groups").forEach(s -> {
                final LinkedList list5 = new LinkedList();
                list5.add(s);
                list3.addAll(new b(list5).getInheritedGroups(list4));
                return;
            });
        }
        return list2;
    }
}
