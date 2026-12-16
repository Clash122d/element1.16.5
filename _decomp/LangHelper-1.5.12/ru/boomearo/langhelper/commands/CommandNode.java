// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.langhelper.commands;

import lombok.Generated;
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

public abstract class CommandNode<T, D>
{
    protected final CommandNode<T, D> rootNode;
    protected final String name;
    protected final List<String> aliases;
    protected final Map<String, CommandNode<T, D>> nodes;
    protected final Map<String, CommandNode<T, D>> withAliasesNodes;
    
    public CommandNode(final CommandNode<T, D> rootNode, final String name) {
        this(rootNode, name, Collections.emptyList());
    }
    
    public CommandNode(final CommandNode<T, D> rootNode, final String name, final List<String> aliases) {
        this.nodes = new LinkedHashMap<String, CommandNode<T, D>>();
        this.withAliasesNodes = new LinkedHashMap<String, CommandNode<T, D>>();
        this.rootNode = rootNode;
        this.name = name;
        this.aliases = aliases;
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
        final CommandNode<T, D> nextNode = this.withAliasesNodes.get(args[0].toLowerCase());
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
        final CommandNode<T, D> nextNode = this.withAliasesNodes.get(args[0].toLowerCase());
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
    
    public void addNode(final CommandNode<T, D> node) {
        this.nodes.put(node.getName().toLowerCase(), node);
        this.withAliasesNodes.put(node.getName().toLowerCase(), node);
        for (final String alias : node.getAliases()) {
            this.withAliasesNodes.put(alias.toLowerCase(), node);
        }
    }
    
    public List<D> getDescriptionList(final T sender) {
        final List<D> tmp = new ArrayList<D>();
        if (this.hasPermission(sender)) {
            final List<D> description = this.getDescription(sender);
            if (description != null) {
                tmp.addAll((Collection<? extends D>)description);
            }
        }
        for (final CommandNode<T, D> node : this.nodes.values()) {
            tmp.addAll((Collection<? extends D>)node.getDescriptionList(sender));
        }
        return tmp;
    }
    
    public Collection<D> getDescriptionListFromRoot(final T sender) {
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
        for (final Map.Entry<String, CommandNode<T, D>> entry : this.withAliasesNodes.entrySet()) {
            if (entry.getValue().hasPermission((Object)sender) && entry.getKey().toLowerCase().startsWith(search)) {
                matches.add(entry.getKey());
            }
        }
        return matches;
    }
    
    public abstract List<D> getDescription(final T p0);
    
    public abstract void onExecute(final T p0, final String[] p1);
    
    public abstract void onExecuteException(final T p0, final String[] p1, final Exception p2);
    
    public abstract Collection<String> onSuggestException(final T p0, final String[] p1, final Exception p2);
    
    public abstract void onPermissionFailedExecute(final T p0, final String[] p1);
    
    public abstract Collection<String> onPermissionFailedSuggest(final T p0, final String[] p1);
    
    @Generated
    public CommandNode<T, D> getRootNode() {
        return this.rootNode;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public List<String> getAliases() {
        return this.aliases;
    }
    
    @Generated
    public Map<String, CommandNode<T, D>> getNodes() {
        return this.nodes;
    }
    
    @Generated
    public Map<String, CommandNode<T, D>> getWithAliasesNodes() {
        return this.withAliasesNodes;
    }
}
