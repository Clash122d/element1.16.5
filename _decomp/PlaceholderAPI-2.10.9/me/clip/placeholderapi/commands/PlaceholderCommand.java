// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands;

import me.clip.placeholderapi.PlaceholderAPIPlugin;
import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import java.util.function.Consumer;
import java.util.List;
import java.util.stream.Stream;
import org.bukkit.command.CommandSender;
import com.google.common.collect.Sets;
import org.jetbrains.annotations.Nullable;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public abstract class PlaceholderCommand
{
    @NotNull
    private final String label;
    @NotNull
    private final Set<String> alias;
    @Nullable
    private String permission;
    
    protected PlaceholderCommand(@NotNull final String label, @NotNull final String... alias) {
        this.label = label;
        this.alias = Sets.newHashSet((Object[])alias);
        this.setPermission("placeholderapi." + label);
    }
    
    @NotNull
    public static Stream<PlaceholderCommand> filterByPermission(@NotNull final CommandSender sender, @NotNull final Stream<PlaceholderCommand> commands) {
        return commands.filter(target -> target.getPermission() == null || sender.hasPermission(target.getPermission()));
    }
    
    public static void suggestByParameter(@NotNull final Stream<String> possible, @NotNull final List<String> suggestions, @Nullable final String parameter) {
        if (parameter == null) {
            possible.forEach(suggestions::add);
        }
        else {
            possible.filter(suggestion -> suggestion.toLowerCase().startsWith(parameter.toLowerCase())).forEach(suggestions::add);
        }
    }
    
    @NotNull
    public final String getLabel() {
        return this.label;
    }
    
    @NotNull
    public final Set<String> getAlias() {
        return (Set<String>)ImmutableSet.copyOf((Collection)this.alias);
    }
    
    @NotNull
    public final Set<String> getLabels() {
        return (Set<String>)ImmutableSet.builder().add((Object)this.label).addAll((Iterable)this.alias).build();
    }
    
    @Nullable
    public final String getPermission() {
        return this.permission;
    }
    
    public void setPermission(@NotNull final String permission) {
        this.permission = permission;
    }
    
    public void evaluate(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params) {
    }
    
    public void complete(@NotNull final PlaceholderAPIPlugin plugin, @NotNull final CommandSender sender, @NotNull final String alias, @NotNull final List<String> params, @NotNull final List<String> suggestions) {
    }
}
