// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.a;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.c.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.regex.Pattern;
import java.util.LinkedList;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import eu.nononitas.plhidepro.bungee.PlHideProBungee;
import java.util.List;
import net.md_5.bungee.config.Configuration;
import eu.nononitas.plhidepro.api.group.Group;

public class a extends Group
{
    private final Configuration a;
    private final String b;
    
    private a(final List<String> groupNameList, final String b, final boolean isLegacy) {
        this.a = PlHideProBungee.c();
        this.groupNameList = groupNameList;
        this.b = b;
        this.isLegacy = isLegacy;
    }
    
    public static a a(final PlHidePlayer plHidePlayer) {
        final ProxiedPlayer proxiedPlayer = plHidePlayer.getHandle();
        final String name = proxiedPlayer.getServer().getInfo().getName();
        final LinkedList list = new LinkedList();
        final Configuration c = PlHideProBungee.c();
        final Configuration section = c.getSection("groups");
        if (proxiedPlayer.hasPermission("*") && section.contains("*")) {
            list.add("*");
        }
        else {
            int n = 0;
            for (final String s : section.getKeys()) {
                if (proxiedPlayer.hasPermission("plhide.group." + s) && (c.getStringList("groups." + s + ".servers").contains("all") || c.getStringList("groups." + s + ".servers").stream().anyMatch(regex -> regex.equalsIgnoreCase(s2) || Pattern.matches(regex, s2)))) {
                    final int int1 = c.getInt("groups." + s + ".priority");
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
        return new a(list, name, proxiedPlayer.getPendingConnection().getVersion() < 393);
    }
    
    @Override
    public List<String> getTabcompleteList() {
        if (this.tabcompleteList == null) {
            this.tabcompleteList = this.getConfigList("tabcomplete");
            if (this.isLegacy) {
                this.tabcompleteList.replaceAll(str -> "/" + str);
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
                        PlHideProBungee.f().getLogger().warning("Can't find commands for plugin " + s.replace("plugin:", ""));
                    }
                    else {
                        list.addAll(a);
                    }
                }
                else if (s.startsWith("list:")) {
                    list.remove(i);
                    final Configuration f = PlHideProBungee.e().f();
                    final String replaceFirst = s.replaceFirst("list:", "");
                    if (!f.contains(replaceFirst)) {
                        PlHidePro.b().c("Couldn't find list \"" + replaceFirst + "\" in lists.yml");
                    }
                    else {
                        list.addAll(f.getStringList(replaceFirst));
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
            this.a.getStringList("groups." + str + ".inherited-groups").forEach(str2 -> {
                this.a.getStringList("groups." + str2 + ".servers");
                final List list5;
                if (list5.contains(this.b) || list5.contains("all")) {
                    final LinkedList list6 = new LinkedList();
                    list6.add(str2);
                    list3.addAll(new a(list6, this.b, this.isLegacy).getInheritedGroups(list4));
                }
                return;
            });
        }
        return list2;
    }
}
