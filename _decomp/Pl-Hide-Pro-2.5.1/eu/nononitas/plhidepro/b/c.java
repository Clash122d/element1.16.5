// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.b;

import eu.nononitas.plhidepro.api.group.Node;
import eu.nononitas.plhidepro.api.group.GroupMode;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Arrays;
import java.util.Locale;
import eu.nononitas.plhidepro.api.group.Group;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import java.util.List;

public class c
{
    private final List<String> a;
    private final PlHidePlayer b;
    private final Group c;
    private List<String> d;
    private String e;
    
    public c(final PlHidePlayer b, final String s, final List<String> a) {
        this.b = b;
        this.c = b.getGroup();
        this.e = s.toLowerCase(Locale.ROOT);
        this.a = a;
    }
    
    public c a() {
        if (!this.e.endsWith(" ")) {
            final int lastIndex = this.e.lastIndexOf(" ");
            if (lastIndex == -1) {
                this.e = "";
                final String e = this.e;
            }
            else {
                this.e.substring(lastIndex + 1);
                this.e = this.e.substring(0, lastIndex);
            }
            this.a.removeIf(s -> !s.toLowerCase(Locale.ROOT).startsWith(prefix));
        }
        return this;
    }
    
    public void b() {
        this.e = this.e.replace("  ", " %space%");
        final String[] split = this.e.split(" ");
        for (int i = split.length - 1; i >= 0; --i) {
            split[i] = split[i].replace("%space%", " ");
        }
        this.d = new LinkedList<String>(Arrays.asList(split));
        final Node<String> rootTabNode = this.c.getRootTabNode();
        if (this.d.size() == 1 && !this.b.unblockPluginNamedCommandsTabcomplete()) {
            this.a.removeIf(s -> s.contains(":"));
        }
        if (this.b.getGroupModeTabcomplete() == GroupMode.WHITELIST) {
            this.a(rootTabNode);
        }
        else {
            this.b(rootTabNode);
        }
    }
    
    private void a(final Node<String> node) {
        if (this.d.isEmpty()) {
            if (node.hasChildren() && !node.containsChildren("*")) {
                this.a.removeIf(s2 -> !node2.containsChildren(s2.toLowerCase(Locale.ROOT)));
            }
            return;
        }
        final String s = this.d.remove(0);
        if (node.hasChildren()) {
            if (node.containsChildren("~")) {
                this.a.clear();
            }
            else if (node.containsChildren(s)) {
                this.a(node.getChild(s));
            }
            else if (node.containsChildren("*")) {
                this.a(node.getChild("*"));
            }
            else {
                this.a.removeIf(s3 -> !node3.containsChildren(s3.toLowerCase(Locale.ROOT)));
            }
        }
    }
    
    private void b(final Node<String> node) {
        if (this.d.size() == 0) {
            if (node.hasChildren()) {
                this.c(node);
            }
            else {
                this.a.clear();
            }
            return;
        }
        if (node.isRoot()) {
            if (this.d.size() == 1 && !this.e.endsWith(" ")) {
                if (node.hasChildren()) {
                    this.c(node);
                }
                return;
            }
            if (!node.hasChildren()) {
                return;
            }
        }
        final String s = this.d.remove(0);
        if (node.hasChildren()) {
            if (node.containsChildren(s)) {
                this.b(node.getChild(s));
            }
            else if (this.d.size() == 0) {
                this.c(node);
            }
            else if (node.containsChildren("*")) {
                this.b(node.getChild("*"));
            }
        }
        else {
            this.a.clear();
        }
    }
    
    private void c(final Node<String> node) {
        if (node.containsChildren("*") && !node.getChild("*").hasChildren()) {
            this.a.clear();
            return;
        }
        this.a.removeIf(lowerCase -> {
            lowerCase = lowerCase.toLowerCase(Locale.ROOT);
            if (node2.containsChildren(lowerCase)) {
                return !node2.getChild(lowerCase).hasChildren();
            }
            else {
                return false;
            }
        });
    }
}
