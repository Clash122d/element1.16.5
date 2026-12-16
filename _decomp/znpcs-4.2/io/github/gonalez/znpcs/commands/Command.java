// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.commands;

import org.bukkit.Bukkit;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Field;
import java.util.Optional;
import com.google.common.collect.Iterables;
import com.google.common.collect.ImmutableList;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import java.util.Set;
import java.lang.reflect.Method;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.command.CommandMap;
import org.bukkit.command.defaults.BukkitCommand;

public class Command extends BukkitCommand
{
    private static final String WHITESPACE = " ";
    private static final CommandMap COMMAND_MAP;
    private final Map<CommandInformation, CommandInvoker> subCommands;
    
    public Command(final String name) {
        super(name);
        this.subCommands = new HashMap<CommandInformation, CommandInvoker>();
        this.load();
    }
    
    private void load() {
        Command.COMMAND_MAP.register(this.getName(), (org.bukkit.command.Command)this);
        for (final Method method : this.getClass().getMethods()) {
            if (method.isAnnotationPresent(CommandInformation.class)) {
                final CommandInformation cmdInfo = method.getAnnotation(CommandInformation.class);
                this.subCommands.put(cmdInfo, new CommandInvoker(this, method, cmdInfo.permission()));
            }
        }
    }
    
    public Set<CommandInformation> getCommands() {
        return this.subCommands.keySet();
    }
    
    public boolean execute(final CommandSender sender, final String commandLabel, final String[] args) {
        final Optional<Map.Entry<CommandInformation, CommandInvoker>> subCommandOptional = this.subCommands.entrySet().stream().filter(command -> command.getKey().name().contentEquals((args.length > 0) ? args[0] : "")).findFirst();
        if (!subCommandOptional.isPresent()) {
            sender.sendMessage(ChatColor.RED + "Unknown subcommand for arguments.");
            return false;
        }
        try {
            final ImmutableList<String> list = (ImmutableList<String>)ImmutableList.copyOf((Object[])args);
            final Map.Entry<CommandInformation, CommandInvoker> subCommand = subCommandOptional.get();
            subCommand.getValue().execute(sender, ImmutableList.copyOf(Iterables.skip((Iterable)list, 1)));
        }
        catch (final CommandExecuteException e) {
            sender.sendMessage(ChatColor.RED + "Failed to execute command.");
            e.printStackTrace();
        }
        catch (final CommandPermissionException e2) {
            sender.sendMessage(ChatColor.RED + "No permission.");
        }
        return true;
    }
    
    static {
        try {
            COMMAND_MAP = (CommandMap)CacheRegistry.BUKKIT_COMMAND_MAP.load().get(Bukkit.getServer());
        }
        catch (final IllegalAccessException exception) {
            throw new IllegalStateException("can't access bukkit command map.");
        }
    }
}
