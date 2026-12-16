// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.commands;

import com.google.common.collect.ImmutableList;
import me.clip.placeholderapi.commands.impl.local.CommandExpansionUnregister;
import me.clip.placeholderapi.commands.impl.local.CommandExpansionRegister;
import me.clip.placeholderapi.commands.impl.local.CommandVersion;
import me.clip.placeholderapi.commands.impl.local.CommandReload;
import me.clip.placeholderapi.commands.impl.local.CommandParse;
import me.clip.placeholderapi.commands.impl.cloud.CommandECloud;
import me.clip.placeholderapi.commands.impl.local.CommandDump;
import me.clip.placeholderapi.commands.impl.local.CommandList;
import me.clip.placeholderapi.commands.impl.local.CommandInfo;
import me.clip.placeholderapi.commands.impl.local.CommandHelp;
import java.util.stream.Stream;
import java.util.Collection;
import java.util.function.Function;
import java.util.ArrayList;
import java.util.Arrays;
import me.clip.placeholderapi.util.Msg;
import java.util.Collections;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import java.util.List;
import org.bukkit.command.TabCompleter;
import org.bukkit.command.CommandExecutor;

public final class PlaceholderCommandRouter implements CommandExecutor, TabCompleter
{
    private static final List<PlaceholderCommand> COMMANDS;
    @NotNull
    private final PlaceholderAPIPlugin plugin;
    @NotNull
    private final Map<String, PlaceholderCommand> commands;
    
    public PlaceholderCommandRouter(@NotNull final PlaceholderAPIPlugin plugin) {
        this.plugin = plugin;
        final ImmutableMap.Builder<String, PlaceholderCommand> commands = (ImmutableMap.Builder<String, PlaceholderCommand>)ImmutableMap.builder();
        for (final PlaceholderCommand command : PlaceholderCommandRouter.COMMANDS) {
            command.getLabels().forEach(label -> commands.put((Object)label, (Object)command));
        }
        this.commands = (Map<String, PlaceholderCommand>)commands.build();
    }
    
    public boolean onCommand(@NotNull final CommandSender sender, @NotNull final Command command, @NotNull final String alias, @NotNull final String[] args) {
        if (args.length == 0) {
            final PlaceholderCommand fallback = this.commands.get("version");
            if (fallback != null) {
                fallback.evaluate(this.plugin, sender, "", Collections.emptyList());
            }
            return true;
        }
        final String search = args[0].toLowerCase();
        final PlaceholderCommand target = this.commands.get(search);
        if (target == null) {
            Msg.msg(sender, "&cUnknown command &7" + search);
            return true;
        }
        final String permission = target.getPermission();
        if (permission != null && !permission.isEmpty() && !sender.hasPermission(permission)) {
            Msg.msg(sender, "&cYou do not have permission to do this!");
            return true;
        }
        target.evaluate(this.plugin, sender, search, Arrays.asList((String[])Arrays.copyOfRange((T[])args, 1, args.length)));
        return true;
    }
    
    public List<String> onTabComplete(@NotNull final CommandSender sender, @NotNull final Command command, @NotNull final String alias, @NotNull final String[] args) {
        final List<String> suggestions = new ArrayList<String>();
        if (args.length > 1) {
            final PlaceholderCommand target = this.commands.get(args[0].toLowerCase());
            if (target != null) {
                target.complete(this.plugin, sender, args[0].toLowerCase(), Arrays.asList((String[])Arrays.copyOfRange((T[])args, 1, args.length)), suggestions);
            }
            return suggestions;
        }
        final Stream<String> targets = PlaceholderCommand.filterByPermission(sender, this.commands.values().stream()).map((Function<? super PlaceholderCommand, ?>)PlaceholderCommand::getLabels).flatMap((Function<? super Object, ? extends Stream<? extends String>>)Collection::stream);
        PlaceholderCommand.suggestByParameter(targets, suggestions, (args.length == 0) ? null : args[0]);
        return suggestions;
    }
    
    static {
        COMMANDS = (List)ImmutableList.of((Object)new CommandHelp(), (Object)new CommandInfo(), (Object)new CommandList(), (Object)new CommandDump(), (Object)new CommandECloud(), (Object)new CommandParse(), (Object)new CommandReload(), (Object)new CommandVersion(), (Object)new CommandExpansionRegister(), (Object)new CommandExpansionUnregister());
    }
}
