// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop.commands;

import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Map;
import java.util.List;

public abstract class CommandNode<T>
{
    protected final CommandNode<T> rootNode;
    protected final String name;
    protected final List<String> aliases;
    protected final Map<String, CommandNode<T>> nodes;
    protected final Map<String, CommandNode<T>> withAliasesNodes;
    
    public CommandNode(final CommandNode<T> rootNode, final String name) {
        this(rootNode, name, Collections.emptyList());
    }
    
    public CommandNode(final CommandNode<T> rootNode, final String name, final List<String> aliases) {
        this.nodes = new LinkedHashMap<String, CommandNode<T>>();
        this.withAliasesNodes = new LinkedHashMap<String, CommandNode<T>>();
        this.rootNode = rootNode;
        this.name = name;
        this.aliases = aliases;
    }
    
    public CommandNode<T> getRootNode() {
        return this.rootNode;
    }
    
    public String getName() {
        return this.name;
    }
    
    public List<String> getAliases() {
        return this.aliases;
    }
    
    public Map<String, CommandNode<T>> getNodes() {
        return this.nodes;
    }
    
    public Map<String, CommandNode<T>> getWithAliasesNodes() {
        return this.withAliasesNodes;
    }
    
    public void execute(final T sender, final String[] args) {
        if (!this.hasPermission(sender)) {
            this.onPermissionFailedExecute(sender, args);
            return;
        }
        if (args.length == 0) {
            this.onExecuteSafe(sender, args);
            return;
        }
        final CommandNode<T> nextNode = this.withAliasesNodes.get(args[0].toLowerCase());
        if (nextNode == null) {
            this.onExecuteSafe(sender, args);
            return;
        }
        final String[] newArgs = Arrays.copyOfRange(args, 1, args.length);
        nextNode.execute(sender, newArgs);
    }
    
    public void onExecuteSafe(final T sender, final String[] args) {
        try {
            this.onExecute(sender, args);
        }
        catch (final Exception e) {
            this.onExecuteException(sender, args, e);
        }
    }
    
    public Collection<String> suggest(final T sender, final String[] args) {
        if (!this.hasPermission(sender)) {
            return this.onPermissionFailedSuggest(sender, args);
        }
        if (args.length == 0) {
            return this.onSuggestSafe(sender, args);
        }
        final CommandNode<T> nextNode = this.withAliasesNodes.get(args[0].toLowerCase());
        if (nextNode == null) {
            return this.onSuggestSafe(sender, args);
        }
        final String[] newArgs = Arrays.copyOfRange(args, 1, args.length);
        return nextNode.suggest(sender, newArgs);
    }
    
    public Collection<String> onSuggestSafe(final T sender, final String[] args) {
        try {
            return this.onSuggest(sender, args);
        }
        catch (final Exception e) {
            return this.onSuggestException(sender, args, e);
        }
    }
    
    public void addNode(final CommandNode<T> node) {
        this.nodes.put(node.getName().toLowerCase(), node);
        this.withAliasesNodes.put(node.getName().toLowerCase(), node);
        for (final String alias : node.getAliases()) {
            this.withAliasesNodes.put(alias.toLowerCase(), node);
        }
    }
    
    public List<String> getDescriptionList(final T sender) {
        final List<String> tmp = new ArrayList<String>();
        if (this.hasPermission(sender)) {
            final List<String> descs = this.getDescription();
            if (descs != null) {
                tmp.addAll(descs);
            }
        }
        for (final CommandNode<T> node : this.nodes.values()) {
            tmp.addAll(node.getDescriptionList(sender));
        }
        return tmp;
    }
    
    public Collection<String> getDescriptionListFromRoot(final T sender) {
        if (this.rootNode == null) {
            return this.getDescriptionList(sender);
        }
        return this.rootNode.getDescriptionList(sender);
    }
    
    public boolean hasPermission(final T sender) {
        return true;
    }
    
    public Collection<String> onSuggest(final T sender, final String[] args) {
        if (args.length != 1) {
            return (Collection<String>)Collections.emptyList();
        }
        final Set<String> matches = new HashSet<String>();
        final String search = args[0].toLowerCase();
        for (final Map.Entry<String, CommandNode<T>> entry : this.withAliasesNodes.entrySet()) {
            if (entry.getValue().hasPermission((Object)sender) && entry.getKey().toLowerCase().startsWith(search)) {
                matches.add(entry.getKey());
            }
        }
        return matches;
    }
    
    public abstract List<String> getDescription();
    
    public abstract void onExecute(final T sender, final String[] args);
    
    public abstract void onExecuteException(final T sender, final String[] args, final Exception e);
    
    public abstract Collection<String> onSuggestException(final T sender, final String[] args, final Exception e);
    
    public abstract void onPermissionFailedExecute(final T sender, final String[] args);
    
    public abstract Collection<String> onPermissionFailedSuggest(final T sender, final String[] args);
}
