// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.commands.data;

import com.google.common.collect.Lists;
import org.bukkit.util.StringUtil;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Arrays;
import me.jasperjh.animatedscoreboard.enums.Messages;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import com.google.common.collect.Maps;
import java.util.Map;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public class SubCommand
{
    private static final String[] EMPTY_ARRAY;
    private SubCommand parent;
    private final AnimatedScoreboard plugin;
    private final String label;
    private final String permission;
    private SubCommandExecutor executor;
    protected final Map<String, SubCommand> arguments;
    
    protected SubCommand(final AnimatedScoreboard plugin, final String label, final String permission, final SubCommandExecutor executor) {
        this.arguments = Maps.newHashMap();
        this.plugin = plugin;
        this.label = label;
        this.permission = permission;
        this.executor = executor;
    }
    
    public boolean routeCommand(final CommandSender sender, final Command command, final String label, final String[] args, final PlaceholderData placeholderData) {
        if (!this.hasPermission(sender)) {
            Messages.NO_PERMISSION.send(sender, new String[0]);
            return true;
        }
        if (args.length >= 1) {
            final String lowerCaseArgument = args[0].toLowerCase();
            final SubCommand subCommand = this.arguments.get(lowerCaseArgument);
            if (subCommand != null && subCommand.isValid(lowerCaseArgument)) {
                subCommand.routeCommand(sender, command, label, Arrays.copyOfRange(args, 1, args.length), placeholderData);
                return true;
            }
            if (this.arguments.size() >= 1) {
                final List<SubCommand> placeholders = this.listUnique().stream().filter(sub -> sub.isValid(lowerCaseArgument)).collect((Collector<? super Object, ?, List<SubCommand>>)Collectors.toList());
                if (placeholders.size() >= 1) {
                    placeholders.get(0).routeCommand(sender, command, label, args, placeholderData);
                    return true;
                }
                for (final SubCommand errorOverriding : this.listUnique()) {
                    if (errorOverriding.overrideError(lowerCaseArgument)) {
                        errorOverriding.routeCommand(sender, command, label, args, placeholderData);
                        return true;
                    }
                }
            }
            Messages.INVALID_COMMAND.send(sender, "%command%", this.getLabelTree(label, args).stream().collect((Collector<? super Object, ?, String>)Collectors.joining(" ")));
            return true;
        }
        else {
            if (this.executor != null) {
                this.executor.run(sender, label, SubCommand.EMPTY_ARRAY, placeholderData);
                return true;
            }
            Messages.INVALID_COMMAND.send(sender, "%command%", this.getLabelTree(label, args).stream().collect((Collector<? super Object, ?, String>)Collectors.joining(" ")));
            return true;
        }
    }
    
    public List<String> routeTab(final CommandSender sender, final Command command, final String[] args) {
        if (!this.hasPermission(sender) || args.length == 0) {
            return Collections.emptyList();
        }
        if (args.length >= 1) {
            final String lowerCaseArgument = args[0].toLowerCase();
            final SubCommand subCommand = this.arguments.get(lowerCaseArgument);
            if (subCommand != null && subCommand.isValid(lowerCaseArgument)) {
                return subCommand.routeTab(sender, command, Arrays.copyOfRange(args, 1, args.length));
            }
            final List<SubCommand> placeholders = this.listUnique().stream().filter(sub -> sub.isValid(lowerCaseArgument)).collect((Collector<? super Object, ?, List<SubCommand>>)Collectors.toList());
            if (placeholders.size() == 1) {
                return placeholders.get(0).routeTab(sender, command, args);
            }
        }
        if (args.length <= 1) {
            final String actualArgument = (args.length == 0) ? "" : args[0];
            final List<String> results = this.compileTabCompletions(sender, actualArgument);
            Collections.sort(results);
            return results;
        }
        return Collections.emptyList();
    }
    
    public boolean isValid(final String argument) {
        return this.label.equalsIgnoreCase(argument);
    }
    
    public String getLabel() {
        return this.label;
    }
    
    public List<SubCommand> listUnique() {
        return this.arguments.values().stream().distinct().collect((Collector<? super SubCommand, ?, List<SubCommand>>)Collectors.toList());
    }
    
    public Collection<SubCommand> getArguments() {
        return this.arguments.values();
    }
    
    public List<String> getLabelTree(final String label, final String... arguments) {
        final List<SubCommand> commandTree = this.getCommandTree();
        final List<String> labelTree = new LinkedList<String>();
        labelTree.add(label);
        commandTree.remove(0);
        for (final SubCommand command : commandTree) {
            labelTree.add(command.getLabel());
        }
        Collections.addAll(labelTree, arguments);
        return labelTree;
    }
    
    public List<String> compileTabCompletions(final CommandSender sender, final String argument) {
        final List<String> completions = new ArrayList<String>();
        for (final SubCommand subCommand : this.listUnique()) {
            if (subCommand.hasPermission(sender)) {
                subCommand.addTabCompletion(completions, argument);
            }
        }
        return completions;
    }
    
    public void addTabCompletion(final List<String> tabCompletion, final String argument) {
        if (StringUtil.startsWithIgnoreCase(this.label, argument)) {
            tabCompletion.add(this.label);
        }
    }
    
    public List<SubCommand> getCommandTree() {
        if (this.parent == null) {
            final List<SubCommand> commands = Lists.newLinkedList();
            commands.add(this);
            return commands;
        }
        final List<SubCommand> commands = this.parent.getCommandTree();
        commands.add(this);
        return commands;
    }
    
    protected boolean hasPermission(final CommandSender sender) {
        return this.permission == null || this.permission.isEmpty() || sender.hasPermission(this.permission);
    }
    
    protected boolean overrideError(final String argument) {
        if (argument == null) {}
        return false;
    }
    
    public SubCommand getParent() {
        return this.parent;
    }
    
    public AnimatedScoreboard getPlugin() {
        return this.plugin;
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public SubCommandExecutor getExecutor() {
        return this.executor;
    }
    
    public void setParent(final SubCommand parent) {
        this.parent = parent;
    }
    
    public void setExecutor(final SubCommandExecutor executor) {
        this.executor = executor;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SubCommand)) {
            return false;
        }
        final SubCommand other = (SubCommand)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$parent = this.getParent();
        final Object other$parent = other.getParent();
        Label_0065: {
            if (this$parent == null) {
                if (other$parent == null) {
                    break Label_0065;
                }
            }
            else if (this$parent.equals(other$parent)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$plugin = this.getPlugin();
        final Object other$plugin = other.getPlugin();
        Label_0102: {
            if (this$plugin == null) {
                if (other$plugin == null) {
                    break Label_0102;
                }
            }
            else if (this$plugin.equals(other$plugin)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$label = this.getLabel();
        final Object other$label = other.getLabel();
        Label_0139: {
            if (this$label == null) {
                if (other$label == null) {
                    break Label_0139;
                }
            }
            else if (this$label.equals(other$label)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$permission = this.getPermission();
        final Object other$permission = other.getPermission();
        Label_0176: {
            if (this$permission == null) {
                if (other$permission == null) {
                    break Label_0176;
                }
            }
            else if (this$permission.equals(other$permission)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$executor = this.getExecutor();
        final Object other$executor = other.getExecutor();
        Label_0213: {
            if (this$executor == null) {
                if (other$executor == null) {
                    break Label_0213;
                }
            }
            else if (this$executor.equals(other$executor)) {
                break Label_0213;
            }
            return false;
        }
        final Object this$arguments = this.getArguments();
        final Object other$arguments = other.getArguments();
        if (this$arguments == null) {
            if (other$arguments == null) {
                return true;
            }
        }
        else if (this$arguments.equals(other$arguments)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof SubCommand;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $parent = this.getParent();
        result = result * 59 + (($parent == null) ? 43 : $parent.hashCode());
        final Object $plugin = this.getPlugin();
        result = result * 59 + (($plugin == null) ? 43 : $plugin.hashCode());
        final Object $label = this.getLabel();
        result = result * 59 + (($label == null) ? 43 : $label.hashCode());
        final Object $permission = this.getPermission();
        result = result * 59 + (($permission == null) ? 43 : $permission.hashCode());
        final Object $executor = this.getExecutor();
        result = result * 59 + (($executor == null) ? 43 : $executor.hashCode());
        final Object $arguments = this.getArguments();
        result = result * 59 + (($arguments == null) ? 43 : $arguments.hashCode());
        return result;
    }
    
    @Override
    public String toString() {
        return "SubCommand(plugin=" + this.getPlugin() + ", label=" + this.getLabel() + ", permission=" + this.getPermission() + ", executor=" + this.getExecutor() + ")";
    }
    
    static {
        EMPTY_ARRAY = new String[0];
    }
}
