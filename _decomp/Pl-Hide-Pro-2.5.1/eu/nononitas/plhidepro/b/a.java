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
import java.util.List;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;

public class a
{
    private final PlHidePlayer a;
    private final List<String> b;
    
    public a(final PlHidePlayer a, final String s) {
        this.a = a;
        this.b = new LinkedList<String>(Arrays.asList(s.toLowerCase(Locale.ROOT).split(" ")));
    }
    
    public boolean a() {
        final Node<String> rootCommandNode = this.a.getGroup().getRootCommandNode();
        if (this.a.getGroupModeCommands() != GroupMode.BLACKLIST) {
            return this.a(rootCommandNode);
        }
        if (this.b.get(0).contains(":")) {
            return !this.a.unblockPluginNamedCommandsExecution() || !this.a(rootCommandNode);
        }
        return !this.a(rootCommandNode);
    }
    
    private boolean a(final Node<String> node) {
        if (this.b.isEmpty()) {
            return node.hasChildren() && !node.containsChildren("~");
        }
        final String s = this.b.remove(0);
        if (node.isRoot() && !node.containsChildren(s)) {
            return true;
        }
        if (!node.hasChildren()) {
            return false;
        }
        if (node.containsChildren("~") && node.getChildren().size() == 1) {
            return true;
        }
        if (node.containsChildren(s)) {
            return this.a(node.getChild(s));
        }
        return !node.containsChildren("*") || this.a(node.getChild("*"));
    }
}
