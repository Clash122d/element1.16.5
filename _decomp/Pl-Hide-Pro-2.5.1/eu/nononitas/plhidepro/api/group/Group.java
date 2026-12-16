// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.api.group;

import java.util.Iterator;
import java.util.Locale;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Collections;
import java.util.List;

public abstract class Group
{
    protected List<String> groupNameList;
    protected List<String> commandsList;
    protected List<String> tabcompleteList;
    protected List<String> inheritedGroups;
    protected Node<String> rootCommandsNode;
    protected Node<String> rootTabNode;
    protected boolean isLegacy;
    
    public List<String> getGroupNames() {
        return Collections.unmodifiableList((List<? extends String>)this.groupNameList);
    }
    
    protected abstract List<String> getConfigList(final String p0);
    
    public List<String> getTabcompleteList() {
        if (this.tabcompleteList == null) {
            this.tabcompleteList = this.getConfigList("tabcomplete");
        }
        return this.tabcompleteList;
    }
    
    public List<String> getCommandList() {
        if (this.commandsList == null) {
            this.commandsList = this.getConfigList("commands");
        }
        return this.commandsList;
    }
    
    public List<String> getInheritedGroups() {
        if (this.inheritedGroups == null) {
            (this.inheritedGroups = this.getInheritedGroups(new LinkedList<String>())).removeAll(this.groupNameList);
        }
        return this.inheritedGroups;
    }
    
    protected abstract List<String> getInheritedGroups(final List<String> p0);
    
    public Node<String> getRootCommandNode() {
        if (this.rootCommandsNode == null) {
            this.rootCommandsNode = this.getRootNode(this.getCommandList());
        }
        return this.rootCommandsNode;
    }
    
    public Node<String> getRootTabNode() {
        if (this.rootTabNode == null) {
            this.rootTabNode = this.getRootNode(this.getTabcompleteList());
        }
        return this.rootTabNode;
    }
    
    private Node<String> getRootNode(final List<String> list) {
        final Node node = new Node();
        for (final String s : list) {
            Node<String> addChildren = node;
            for (String replace : s.split(" ")) {
                if (replace.contains("%space%")) {
                    replace = replace.replace("%space%", " ");
                }
                addChildren = addChildren.addChildren(replace.toLowerCase(Locale.ROOT));
            }
        }
        return node;
    }
}
