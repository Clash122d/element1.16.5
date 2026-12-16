// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.base;

import java.util.Iterator;
import java.util.Collections;
import java.util.Arrays;
import java.util.Locale;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

public abstract class BaseCommand
{
    private String name;
    private final List<SubCommand> subCommands;
    private final List<String> aliases;
    private final String permission;
    private final String description;
    boolean showInTabComplete;
    
    public BaseCommand(final String name, final List<String> aliases, final String permission, final String description) {
        this.subCommands = new ArrayList<SubCommand>();
        this.showInTabComplete = true;
        this.name = name;
        this.aliases = aliases;
        this.permission = permission;
        this.description = description;
    }
    
    public void setShowInTabComplete(final boolean showInTabComplete) {
        this.showInTabComplete = showInTabComplete;
    }
    
    public String getName() {
        return this.name;
    }
    
    public ImmutableList<String> getAliases() {
        return (ImmutableList<String>)ImmutableList.copyOf((Collection)this.aliases);
    }
    
    public ImmutableList<SubCommand> getSubCommands() {
        return (ImmutableList<SubCommand>)ImmutableList.copyOf((Collection)this.subCommands);
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public boolean showInTabComplete() {
        return this.showInTabComplete;
    }
    
    public void addSubCommand(final SubCommand subCommand) {
        this.subCommands.add(subCommand);
    }
    
    public boolean checkPermission(final CommandSender sender) {
        return this.getPermission() == null || sender.hasPermission(this.getPermission());
    }
    
    public List<String> filterCompletion(final List<String> in, final String current) {
        final List<String> out = new ArrayList<String>(in);
        out.removeIf(t -> !t.toLowerCase(Locale.ROOT).contains(current.toLowerCase(Locale.ROOT)));
        return out;
    }
    
    public List<String> subCommandAutoComplete(final CommandSender sender, final String[] args) {
        if (args.length > 1) {
            for (final SubCommand subCommand : this.subCommands) {
                if (args[0].equalsIgnoreCase(subCommand.getName()) || subCommand.getAliases().contains((Object)args[0].toLowerCase(Locale.ROOT))) {
                    if (!sender.hasPermission(subCommand.getPermission())) {
                        continue;
                    }
                    final List<String> subCommandCompleted = subCommand.autoComplete(sender, Arrays.copyOfRange(args, 1, args.length));
                    if (subCommandCompleted != null) {
                        subCommandCompleted.removeAll(Collections.singletonList((Object)null));
                    }
                    return subCommandCompleted;
                }
            }
            return new ArrayList<String>();
        }
        final List<String> commands = new ArrayList<String>();
        for (final SubCommand subCommand2 : this.subCommands) {
            if (!subCommand2.showInTabComplete()) {
                continue;
            }
            if (!sender.hasPermission(subCommand2.getPermission())) {
                continue;
            }
            commands.add(subCommand2.getName());
            if (subCommand2.getAliases() == null) {
                continue;
            }
            commands.addAll((Collection<? extends String>)subCommand2.getAliases());
        }
        commands.removeAll(Collections.singleton((Object)null));
        return commands;
    }
    
    public boolean subCommandExecute(final CommandSender sender, final String[] args, final String label) {
        if (args.length < 1) {
            return false;
        }
        for (final SubCommand subCommand : this.subCommands) {
            if (args[0].equalsIgnoreCase(subCommand.getName()) || subCommand.getAliases().contains((Object)args[0].toLowerCase(Locale.ROOT))) {
                subCommand.execute(sender, Arrays.copyOfRange(args, 1, args.length), label);
                return true;
            }
        }
        return false;
    }
    
    public abstract List<String> autoComplete(final CommandSender p0, final String[] p1);
    
    public abstract void execute(final CommandSender p0, final String[] p1, final String p2);
}
