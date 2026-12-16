// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.factory;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.litecommands.command.amount.AmountValidator;
import java.util.function.Function;
import java.util.Collections;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;
import java.util.List;

public class CommandState implements CommandEditor.State
{
    private final String name;
    private final List<Route> routesBefore;
    private final Set<String> aliases;
    private final Set<CommandState> children;
    private final Map<Method, CommandState> executors;
    private final CommandMeta meta;
    private final boolean canceled;
    
    public CommandState() {
        this.routesBefore = new ArrayList<Route>();
        this.aliases = new HashSet<String>();
        this.children = new HashSet<CommandState>();
        this.executors = new HashMap<Method, CommandState>();
        this.name = null;
        this.meta = CommandMeta.create();
        this.canceled = false;
    }
    
    private CommandState(final String name, final List<Route> routesBefore, final Set<String> aliases, final Set<CommandState> children, final Map<Method, CommandState> executors, final CommandMeta meta, final boolean canceled) {
        this.routesBefore = new ArrayList<Route>();
        this.aliases = new HashSet<String>();
        this.children = new HashSet<CommandState>();
        this.executors = new HashMap<Method, CommandState>();
        this.name = name;
        this.meta = meta;
        this.canceled = canceled;
        this.routesBefore.addAll(routesBefore);
        this.aliases.addAll(aliases);
        this.children.addAll(children);
        this.executors.putAll(executors);
    }
    
    @Override
    public CommandState name(final String name) {
        return new CommandState(name, this.routesBefore, this.aliases, this.children, this.executors, this.meta, this.canceled);
    }
    
    public CommandState routeBefore(final Route route) {
        final ArrayList<Route> routes = new ArrayList<Route>(this.routesBefore);
        routes.add(route);
        return new CommandState(this.name, routes, this.aliases, this.children, this.executors, this.meta, this.canceled);
    }
    
    public CommandState alias(final String... alias) {
        final Set<String> aliases = new HashSet<String>(this.aliases);
        Collections.addAll(aliases, alias);
        return new CommandState(this.name, this.routesBefore, aliases, this.children, this.executors, this.meta, this.canceled);
    }
    
    public CommandState child(final CommandState... child) {
        final Set<CommandState> children = new HashSet<CommandState>(this.children);
        Collections.addAll(children, child);
        return new CommandState(this.name, this.routesBefore, this.aliases, children, this.executors, this.meta, this.canceled);
    }
    
    public CommandState executor(final Method method, final CommandState state) {
        final Map<Method, CommandState> executors = new HashMap<Method, CommandState>(this.executors);
        executors.put(method, state);
        return new CommandState(this.name, this.routesBefore, this.aliases, this.children, executors, this.meta, this.canceled);
    }
    
    public CommandState validator(final Function<AmountValidator, AmountValidator> edit) {
        return this.meta(commandMeta -> commandMeta.applyAmountValidator(edit));
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public List<Route> getRoutesBefore() {
        return Collections.unmodifiableList((List<? extends Route>)this.routesBefore);
    }
    
    @Override
    public Set<String> getAliases() {
        return Collections.unmodifiableSet((Set<? extends String>)this.aliases);
    }
    
    public Set<CommandState> getChildren() {
        return Collections.unmodifiableSet((Set<? extends CommandState>)this.children);
    }
    
    public Map<Method, CommandState> getExecutors() {
        return Collections.unmodifiableMap((Map<? extends Method, ? extends CommandState>)this.executors);
    }
    
    public CommandState mergeMethod(final Method method, final CommandState other) {
        return this.mergeMethod(other.routesBefore.iterator(), method, other);
    }
    
    private CommandState mergeMethod(final Iterator<Route> iterator, final Method method, final CommandState last) {
        if (iterator.hasNext()) {
            final Route route = iterator.next();
            CommandState commandState = new CommandState().name(route.getName()).alias(route.getAliases());
            commandState = commandState.mergeMethod(iterator, method, last);
            return this.child(commandState);
        }
        if (last.getName() != null && !last.getName().isEmpty()) {
            final CommandState before = new CommandState().name(last.getName()).alias(last.getAliases());
            final CommandState withExecutor = before.executor(method, last);
            return this.child(withExecutor);
        }
        return this.executor(method, last);
    }
    
    public CommandState alias(final Collection<String> aliases) {
        final Set<String> aliasesSet = new HashSet<String>(this.aliases);
        aliasesSet.addAll(aliases);
        return new CommandState(this.name, this.routesBefore, aliasesSet, this.children, this.executors, this.meta, this.canceled);
    }
    
    public boolean isCanceled() {
        return this.canceled;
    }
    
    @Override
    public CommandEditor.State editChild(final String child, final CommandEditor editor) {
        for (final CommandState state : new HashSet(this.children)) {
            if (!state.name.equalsIgnoreCase(child)) {
                continue;
            }
            final CommandEditor.State edited = editor.edit(state);
            if (!(edited instanceof CommandState)) {
                throw new IllegalStateException("State must be instance of CommandState");
            }
            this.children.remove(state);
            this.children.add((CommandState)edited);
            break;
        }
        return this;
    }
    
    @Override
    public CommandState aliases(final Collection<String> aliases, final boolean removeOld) {
        final Set<String> aliasesSet = removeOld ? new HashSet<String>() : new HashSet<String>(this.aliases);
        aliasesSet.addAll(aliases);
        return new CommandState(this.name, this.routesBefore, aliasesSet, this.children, this.executors, this.meta, this.canceled);
    }
    
    @Override
    public CommandState permission(final Collection<String> permissions, final boolean removeOld) {
        return this.meta(commandMeta -> {
            if (removeOld) {
                commandMeta.clearPermissions();
            }
            commandMeta.addPermission(permissions);
            return commandMeta;
        });
    }
    
    @Override
    public CommandState permissionExcluded(final Collection<String> executedPermissions, final boolean removeOld) {
        return this.meta(commandMeta -> {
            if (removeOld) {
                commandMeta.clearExcludedPermissions();
            }
            commandMeta.addExcludedPermission(executedPermissions);
            return commandMeta;
        });
    }
    
    @Override
    public CommandState cancel(final boolean canceled) {
        return new CommandState(this.name, this.routesBefore, this.aliases, this.children, this.executors, this.meta, canceled);
    }
    
    @Override
    public CommandState meta(final Function<CommandMeta, CommandMeta> edit) {
        final CommandMeta newMeta = CommandMeta.create();
        newMeta.applyCommandMeta(this.meta);
        final CommandMeta metaData = edit.apply(newMeta);
        return new CommandState(this.name, this.routesBefore, this.aliases, this.children, this.executors, metaData, this.canceled);
    }
    
    public CommandMeta getMeta() {
        return this.meta;
    }
    
    public static class Route
    {
        private final String name;
        private final List<String> aliases;
        
        public Route(final String name, final List<String> aliases) {
            this.aliases = new ArrayList<String>();
            this.name = name;
            this.aliases.addAll(aliases);
        }
        
        public String getName() {
            return this.name;
        }
        
        public List<String> getAliases() {
            return Collections.unmodifiableList((List<? extends String>)this.aliases);
        }
    }
}
