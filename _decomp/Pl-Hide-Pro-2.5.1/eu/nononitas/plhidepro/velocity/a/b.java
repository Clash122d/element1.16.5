// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity.a;

import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import eu.nononitas.plhidepro.PlHidePro;
import java.util.Collection;
import org.slf4j.Logger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.Optional;
import java.util.regex.Pattern;
import ninja.leaping.configurate.objectmapping.ObjectMappingException;
import com.google.common.reflect.TypeToken;
import com.velocitypowered.api.proxy.ServerConnection;
import java.util.LinkedList;
import com.velocitypowered.api.proxy.Player;
import eu.nononitas.plhidepro.velocity.PlHideProVelocity;
import java.util.List;
import ninja.leaping.configurate.ConfigurationNode;
import eu.nononitas.plhidepro.api.group.Group;

public class b extends Group
{
    private final ConfigurationNode a;
    private final String b;
    
    private b(final List<String> groupNameList, final String b, final boolean isLegacy) {
        this.a = PlHideProVelocity.e();
        this.groupNameList = groupNameList;
        this.b = b;
        this.isLegacy = isLegacy;
    }
    
    public static b a(final a a) {
        final Player player = a.getHandle();
        final LinkedList list = new LinkedList();
        final ConfigurationNode e = PlHideProVelocity.e();
        final Optional currentServer = player.getCurrentServer();
        String name;
        if (!currentServer.isPresent()) {
            name = PlHideProVelocity.h().m().get(player.getUniqueId());
        }
        else {
            name = currentServer.get().getServerInfo().getName();
        }
        if (a.a("*") && !e.getNode(new Object[] { "groups" }).getNode(new Object[] { "*" }).isVirtual()) {
            list.add("*");
        }
        else {
            final int[] array = { 0 };
            e.getNode(new Object[] { "groups" }).getChildrenMap().forEach((obj, configurationNode) -> {
                List list3;
                try {
                    list3 = configurationNode.getNode(new Object[] { "servers" }).getList(TypeToken.of((Class)String.class));
                }
                catch (final ObjectMappingException ex) {
                    ex.printStackTrace();
                    return;
                }
                if (a2.a("plhide.group." + obj) && (list3.contains("all") || list3.stream().anyMatch(regex -> regex.equalsIgnoreCase(s) || Pattern.matches(regex, s)))) {
                    configurationNode.getNode(new Object[] { "priority" }).getInt();
                    final int n;
                    if (n > array2[0]) {
                        array2[0] = n;
                        list2.clear();
                        list2.add(obj);
                    }
                    else if (n == array2[0]) {
                        list2.add(obj);
                    }
                }
                return;
            });
            if (list.isEmpty()) {
                list.add("default");
            }
        }
        return new b(list, name, player.getProtocolVersion().getProtocol() < 393);
    }
    
    public static boolean a() {
        final ConfigurationNode node = PlHideProVelocity.e().getNode(new Object[] { "groups" });
        final Logger c = PlHideProVelocity.c();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        if (node.getNode(new Object[] { "default" }).isVirtual()) {
            c.error("default group is missing");
            atomicBoolean.set(false);
        }
        node.getChildrenMap().forEach((o, configurationNode) -> {
            if (configurationNode.getNode(new Object[] { "commands" }).isVirtual()) {
                logger.error("The list commands is missing for the group " + o);
                atomicBoolean2.set((boolean)(0 != 0));
            }
            if (configurationNode.getNode(new Object[] { "tabcomplete" }).isVirtual()) {
                logger.error("The list tabcomplete is missing for the group " + o);
                atomicBoolean2.set((boolean)(0 != 0));
            }
            if (configurationNode.getNode(new Object[] { "priority" }).isVirtual()) {
                logger.error("The option priority is missing for the group " + o);
                atomicBoolean2.set((boolean)(0 != 0));
            }
            if (configurationNode.getNode(new Object[] { "blocked-command-message" }).isVirtual()) {
                logger.error("The option blocked-command-message is missing for the group " + o);
                atomicBoolean2.set((boolean)(0 != 0));
            }
            if (configurationNode.getNode(new Object[] { "servers" }).isVirtual()) {
                logger.error("The list servers is missing for the group " + o);
                atomicBoolean2.set((boolean)(0 != 0));
            }
            if (configurationNode.getNode(new Object[] { "inherited-groups" }).isVirtual()) {
                logger.error("The option inherited-groups is missing for the group " + o);
                atomicBoolean2.set((boolean)(0 != 0));
            }
            return;
        });
        return atomicBoolean.get();
    }
    
    public String b() {
        return this.b;
    }
    
    @Override
    public List<String> getTabcompleteList() {
        if (this.tabcompleteList == null) {
            this.tabcompleteList = this.getConfigList("tabcomplete");
            if (this.isLegacy) {
                for (int i = 0; i < this.tabcompleteList.size(); ++i) {
                    this.tabcompleteList.set(i, "/" + this.tabcompleteList.get(i));
                }
            }
        }
        return this.tabcompleteList;
    }
    
    @Override
    protected List<String> getConfigList(final String s) {
        final LinkedList list = new LinkedList();
        for (final String s2 : this.groupNameList) {
            try {
                list.addAll(this.a.getNode(new Object[] { "groups", s2, s }).getList(TypeToken.of((Class)String.class)));
            }
            catch (final ObjectMappingException ex) {
                ex.printStackTrace();
                return new LinkedList<String>();
            }
            this.getInheritedGroups().forEach(s5 -> {
                try {
                    list2.addAll(this.a.getNode(new Object[] { "groups", s5, s4 }).getList(TypeToken.of((Class)String.class)));
                }
                catch (final ObjectMappingException ex3) {
                    ex3.printStackTrace();
                }
                return;
            });
            for (int i = list.size() - 1; i >= 0; --i) {
                final String s3 = (String)list.get(i);
                if (s3.startsWith("plugin:")) {
                    list.remove(i);
                    list.addAll(eu.nononitas.plhidepro.c.b.a(s3.replace("plugin:", "")));
                }
                else if (s3.startsWith("list:")) {
                    list.remove(i);
                    final String replace = s3.replace("list:", "");
                    final ConfigurationNode node = PlHideProVelocity.h().j().getNode(new Object[0]);
                    if (node.getNode(new Object[] { replace }).isVirtual() || !node.getNode(new Object[] { replace }).isList()) {
                        PlHidePro.b().c("Couldn't find list \"" + replace + "\" in lists.yml");
                    }
                    else {
                        try {
                            list.addAll(node.getNode(new Object[] { replace }).getList(TypeToken.of((Class)String.class)));
                        }
                        catch (final ObjectMappingException ex2) {
                            ex2.printStackTrace();
                        }
                    }
                }
            }
        }
        return (List)list.stream().distinct().collect(Collectors.toList());
    }
    
    @Override
    protected List<String> getInheritedGroups(final List<String> list) {
        final LinkedList list2 = new LinkedList();
        for (final String s : this.groupNameList) {
            if (list.contains(s)) {
                continue;
            }
            list.add(s);
            list2.add(s);
            try {
                this.a.getNode(new Object[] { "groups", s, "inherited-groups" }).getList(TypeToken.of((Class)String.class)).forEach(s2 -> {
                    try {
                        this.a.getNode(new Object[] { "groups", s2, "servers" }).getList(TypeToken.of((Class)String.class));
                        final List list5;
                        if (list5.contains(this.b) || list5.contains("all")) {
                            final LinkedList list6 = new LinkedList();
                            list6.add(s2);
                            list3.addAll(new b(list6, this.b, this.isLegacy).getInheritedGroups(list4));
                        }
                    }
                    catch (final ObjectMappingException ex2) {
                        ex2.printStackTrace();
                    }
                    return;
                });
            }
            catch (final ObjectMappingException ex) {
                ex.printStackTrace();
            }
        }
        return list2;
    }
}
