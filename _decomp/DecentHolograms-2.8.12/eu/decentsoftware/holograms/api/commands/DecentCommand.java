// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.commands;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import eu.decentsoftware.holograms.api.Lang;
import eu.decentsoftware.holograms.api.utils.Common;
import org.bukkit.command.CommandSender;
import org.apache.commons.lang.Validate;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.List;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import eu.decentsoftware.holograms.api.DecentHolograms;
import org.bukkit.command.Command;

public abstract class DecentCommand extends Command implements CommandBase
{
    protected static final DecentHolograms PLUGIN;
    protected final Map<String, CommandBase> subCommands;
    protected final CommandInfo info;
    
    protected DecentCommand(final String name) {
        super(name);
        this.subCommands = new LinkedHashMap<String, CommandBase>();
        this.info = this.getClass().getAnnotation(CommandInfo.class);
        if (this.info == null) {
            throw new RuntimeException(String.format("Command %s is not annotated with @CommandInfo.", name));
        }
        this.setAliases((List)Arrays.asList(this.info.aliases()));
    }
    
    public Set<String> getSubCommandNames() {
        return Collections.emptySet();
    }
    
    public Collection<CommandBase> getSubCommands() {
        return this.subCommands.values();
    }
    
    public CommandBase getSubCommand(final String name) {
        Validate.notNull((Object)name);
        return this.subCommands.get(name);
    }
    
    public CommandBase addSubCommand(final CommandBase commandBase) {
        this.subCommands.put(commandBase.getName(), commandBase);
        return this;
    }
    
    public boolean execute(final CommandSender sender, final String s, final String[] args) {
        try {
            return this.handle(sender, args);
        }
        catch (final DecentCommandException e) {
            Common.tell(sender, e.getMessage());
            return true;
        }
    }
    
    public List<String> tabComplete(final CommandSender sender, final String alias, final String[] args) throws IllegalArgumentException {
        return this.handleTabComplete(sender, args);
    }
    
    public String[] getPermissions() {
        return this.info.permissions();
    }
    
    public boolean isPlayerOnly() {
        return this.info.playerOnly();
    }
    
    public int getMinArgs() {
        return this.info.minArgs();
    }
    
    public String getUsage() {
        return this.info.usage();
    }
    
    public String getDescription() {
        return this.info.description();
    }
    
    protected final boolean handle(final CommandSender sender, final String[] args) throws DecentCommandException {
        if (!CommandValidator.canExecute(sender, this)) {
            return true;
        }
        if (args.length != 0) {
            for (final CommandBase subCommand : this.getSubCommands()) {
                if (CommandValidator.isIdentifier(args[0], subCommand)) {
                    final String[] subCommandArgs = Arrays.copyOfRange(args, 1, args.length);
                    if (subCommandArgs.length < subCommand.getMinArgs()) {
                        Lang.COMMAND_USAGE.send(sender, subCommand.getUsage());
                        return true;
                    }
                    return ((DecentCommand)subCommand).handle(sender, subCommandArgs);
                }
            }
        }
        else if (this.getMinArgs() > 0) {
            Lang.COMMAND_USAGE.send(sender, this.getUsage());
            return false;
        }
        return this.getCommandHandler().handle(sender, args);
    }
    
    @Deprecated
    protected final List<String> handeTabComplete(final CommandSender sender, final String[] args) {
        return this.handleTabComplete(sender, args);
    }
    
    protected final List<String> handleTabComplete(final CommandSender sender, final String[] args) {
        if (this.getPermission() != null && !sender.hasPermission(this.getPermission())) {
            return (List<String>)ImmutableList.of();
        }
        if (args.length == 1) {
            final List<String> subs = new ArrayList<String>();
            this.getSubCommands().forEach(cmd -> {
                subs.add(cmd.getName());
                subs.addAll(Lists.newArrayList((Iterable)cmd.getAliases()));
                return;
            });
            final List<String> matches = TabCompleteHandler.getPartialMatches(args[0], subs);
            if (!matches.isEmpty()) {
                Collections.sort(matches);
                return matches;
            }
        }
        else if (args.length > 1) {
            for (final CommandBase subCommand : this.getSubCommands()) {
                if (CommandValidator.isIdentifier(args[0], subCommand)) {
                    return ((DecentCommand)subCommand).handleTabComplete(sender, Arrays.copyOfRange(args, 1, args.length));
                }
            }
        }
        if (this.getTabCompleteHandler() == null) {
            return (List<String>)ImmutableList.of();
        }
        return this.getTabCompleteHandler().handleTabComplete(sender, args);
    }
    
    static {
        PLUGIN = DecentHologramsAPI.get();
    }
}
