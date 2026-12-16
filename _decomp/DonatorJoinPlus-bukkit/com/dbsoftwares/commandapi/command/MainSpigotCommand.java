// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.commandapi.command;

import org.bukkit.ChatColor;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.List;

public abstract class MainSpigotCommand extends SpigotCommand
{
    protected final List<SubCommand> subCommands;
    
    public MainSpigotCommand(final String name) {
        this(name, Lists.newArrayList());
    }
    
    public MainSpigotCommand(final String name, final String... aliases) {
        this(name, Lists.newArrayList((Object[])aliases));
    }
    
    public MainSpigotCommand(final String name, final List<String> aliases) {
        this(name, aliases, null);
    }
    
    public MainSpigotCommand(final String name, final List<String> aliases, final String permission) {
        this(name, aliases, permission, Lists.newArrayList());
    }
    
    public MainSpigotCommand(final String name, final List<String> aliases, final String permission, final List<SubCommand> subCommands) {
        super(name, aliases, permission);
        this.subCommands = subCommands;
    }
    
    @Override
    public List<String> onTabComplete(final Player player, final String[] args) {
        return this.onTabComplete((CommandSender)player, args);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender sender, final String[] args) {
        List<String> completions = null;
        if (args.length == 0) {
            completions = this.subCommands.stream().map((Function<? super Object, ?>)SubCommand::getName).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        else if (args.length == 1) {
            completions = this.subCommands.stream().filter(subCommand -> subCommand.getName().toLowerCase().startsWith(args[0].toLowerCase())).map((Function<? super Object, ?>)SubCommand::getName).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        else {
            final SubCommand command = this.findSubCommand(args[0]);
            if (command != null) {
                return command.getCompletions(sender, args);
            }
        }
        return completions;
    }
    
    @Override
    public void onExecute(final Player player, final String[] args) {
        this.onExecute((CommandSender)player, args);
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length == 0) {
            this.sendHelpList(sender);
            return;
        }
        for (final SubCommand subCommand : this.subCommands) {
            if (subCommand.execute(sender, args, this.getMessageConfig())) {
                return;
            }
        }
        this.sendHelpList(sender);
    }
    
    private void sendHelpList(final CommandSender sender) {
        sender.sendMessage(ChatColor.translateAlternateColorCodes('&', this.getMessageConfig().getHelpHeaderMessage().replace("{commandName}", this.getName())));
        this.subCommands.forEach(cmd -> sender.sendMessage(ChatColor.translateAlternateColorCodes('&', this.getMessageConfig().getHelpFormat().replace("{usage}", cmd.getUsage()))));
    }
    
    protected SubCommand findSubCommand(final String name) {
        return this.subCommands.stream().filter(subCommand -> subCommand.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
    
    public List<SubCommand> getSubCommands() {
        return this.subCommands;
    }
}
