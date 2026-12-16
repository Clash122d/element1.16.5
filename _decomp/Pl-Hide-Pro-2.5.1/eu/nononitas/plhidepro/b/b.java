// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.b;

import java.util.Iterator;
import java.util.Locale;
import java.util.ArrayList;
import eu.nononitas.plhidepro.api.group.Node;
import eu.nononitas.plhidepro.api.group.Group;
import com.mojang.brigadier.tree.CommandNode;
import eu.nononitas.plhidepro.api.group.GroupMode;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import com.mojang.brigadier.tree.RootCommandNode;

public class b
{
    public static void a(final RootCommandNode rootCommandNode, final PlHidePlayer plHidePlayer) {
        final Group group = plHidePlayer.getGroup();
        if (plHidePlayer.getGroupModeTabcomplete() == GroupMode.BLACKLIST) {
            if (!plHidePlayer.unblockPluginNamedCommandsTabcomplete()) {
                rootCommandNode.getChildren().removeIf(o -> ((CommandNode)o).getName().contains(":"));
            }
            a((CommandNode)rootCommandNode, group.getRootTabNode());
        }
        else {
            b((CommandNode)rootCommandNode, group.getRootTabNode());
        }
    }
    
    private static void a(final CommandNode commandNode, final Node<String> node) {
        for (final CommandNode commandNode2 : new ArrayList(commandNode.getChildren())) {
            final String lowerCase = commandNode2.getName().toLowerCase(Locale.ROOT);
            if (node.containsChildren(lowerCase)) {
                final Node<String> child = node.getChild(lowerCase);
                if (child.hasChildren()) {
                    a(commandNode2, child);
                }
                else {
                    commandNode.getChildren().remove(commandNode2);
                }
            }
        }
    }
    
    private static void b(final CommandNode commandNode, final Node<String> node) {
        for (final CommandNode commandNode2 : new ArrayList(commandNode.getChildren())) {
            final String lowerCase = commandNode2.getName().toLowerCase(Locale.ROOT);
            if (node.isRoot() && !node.containsChildren(lowerCase) && !lowerCase.equals("args")) {
                commandNode.getChildren().remove(commandNode2);
            }
            else {
                if (!node.hasChildren()) {
                    continue;
                }
                if (node.containsChildren(lowerCase)) {
                    b(commandNode2, node.getChild(lowerCase));
                }
                else {
                    if (node.containsChildren("~")) {
                        commandNode.getChildren().clear();
                        break;
                    }
                    if (lowerCase.equals("args")) {
                        continue;
                    }
                    commandNode.getChildren().remove(commandNode2);
                }
            }
        }
    }
}
