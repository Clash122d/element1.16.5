// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.command;

import me.realized.duels.util.StringUtil;
import java.text.MessageFormat;
import org.bukkit.entity.Player;
import lombok.Generated;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import java.util.Iterator;
import java.util.HashMap;
import me.realized.duels.api.command.SubCommand;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.Map;
import java.util.List;
import org.bukkit.command.TabCompleter;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class AbstractCommand<P extends JavaPlugin> implements TabCompleter
{
    protected final P plugin;
    private final String name;
    private final String usage;
    private final String description;
    private final String permission;
    private final boolean playerOnly;
    private final int length;
    private final List<String> aliases;
    private Map<String, AbstractCommand<P>> children;
    
    protected AbstractCommand(final P plugin, final String name, final String usage, final String description, final String permission, final int length, final boolean playerOnly, final String... aliases) {
        this.plugin = plugin;
        this.name = name;
        this.usage = usage;
        this.description = description;
        this.permission = permission;
        this.length = length;
        this.playerOnly = playerOnly;
        final List<String> names = Lists.newArrayList((Object[])aliases);
        names.add(name);
        this.aliases = Collections.unmodifiableList((List<? extends String>)names);
    }
    
    protected AbstractCommand(final P plugin, final SubCommand sub) {
        this(plugin, sub.getName(), sub.getUsage(), sub.getDescription(), sub.getPermission(), sub.getLength(), sub.isPlayerOnly(), sub.getAliases());
    }
    
    @SafeVarargs
    public final void child(final AbstractCommand<P>... commands) {
        if (commands == null || commands.length == 0) {
            return;
        }
        if (this.children == null) {
            this.children = new HashMap<String, AbstractCommand<P>>();
        }
        for (final AbstractCommand<P> child : commands) {
            for (String alias : child.getAliases()) {
                alias = alias.toLowerCase();
                if (this.children.containsKey(alias)) {
                    continue;
                }
                this.children.put(alias, child);
            }
        }
    }
    
    public boolean isChild(final String name) {
        return this.children != null && this.children.get(name.toLowerCase()) != null;
    }
    
    private PluginCommand getCommand() {
        final PluginCommand pluginCommand = this.plugin.getCommand(this.name);
        if (pluginCommand == null) {
            throw new IllegalArgumentException("Command is not registered in plugin.yml");
        }
        return pluginCommand;
    }
    
    public final void register() {
        final PluginCommand pluginCommand = this.getCommand();
        pluginCommand.setExecutor((sender, command, label, args) -> {
            if (this.isPlayerOnly() && !(sender instanceof Player)) {
                this.handleMessage(sender, MessageType.PLAYER_ONLY, new String[0]);
                return true;
            }
            if (this.permission != null && !sender.hasPermission(this.getPermission())) {
                this.handleMessage(sender, MessageType.NO_PERMISSION, this.permission);
                return true;
            }
            if (this.executeFirst(sender, label, args)) {
                return true;
            }
            if (args.length <= 0 || this.children == null) {
                this.execute(sender, label, args);
                return true;
            }
            final AbstractCommand<P> child = this.children.get(args[0].toLowerCase());
            if (child == null) {
                this.handleMessage(sender, MessageType.SUB_COMMAND_INVALID, label, args[0]);
                return true;
            }
            if (child.isPlayerOnly() && !(sender instanceof Player)) {
                this.handleMessage(sender, MessageType.PLAYER_ONLY, new String[0]);
                return true;
            }
            if (child.getPermission() != null && !sender.hasPermission(child.getPermission())) {
                this.handleMessage(sender, MessageType.NO_PERMISSION, child.getPermission());
                return true;
            }
            if (args.length < child.length) {
                this.handleMessage(sender, MessageType.SUB_COMMAND_USAGE, label, child.getUsage(), child.getDescription());
                return true;
            }
            child.execute(sender, label, args);
            return true;
        });
        pluginCommand.setTabCompleter((sender, command, alias, args) -> {
            if (this.children != null && args.length > 1) {
                final AbstractCommand<P> child = this.children.get(args[0].toLowerCase());
                if (child != null) {
                    final List<String> result = child.onTabComplete(sender, command, alias, args);
                    if (result != null) {
                        return result;
                    }
                }
            }
            return this.onTabComplete(sender, command, alias, args);
        });
    }
    
    public List<String> onTabComplete(final CommandSender sender, final Command command, final String alias, final String[] args) {
        if (args.length == 0) {
            return null;
        }
        if (args.length == 1 && this.children != null) {
            return this.children.values().stream().map((Function<? super AbstractCommand<P>, ?>)AbstractCommand::getName).filter(childName -> childName.startsWith(args[0].toLowerCase())).distinct().sorted(String::compareTo).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        }
        return null;
    }
    
    protected boolean executeFirst(final CommandSender sender, final String label, final String[] args) {
        return false;
    }
    
    protected abstract void execute(final CommandSender sender, final String label, final String[] args);
    
    protected void handleMessage(final CommandSender sender, final MessageType type, final String... args) {
        sender.sendMessage(type.defaultMessage.format(args));
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public String getUsage() {
        return this.usage;
    }
    
    @Generated
    public String getDescription() {
        return this.description;
    }
    
    @Generated
    public String getPermission() {
        return this.permission;
    }
    
    @Generated
    public boolean isPlayerOnly() {
        return this.playerOnly;
    }
    
    @Generated
    public int getLength() {
        return this.length;
    }
    
    @Generated
    public List<String> getAliases() {
        return this.aliases;
    }
    
    protected enum MessageType
    {
        PLAYER_ONLY("&cThis command can only be executed by a player!"), 
        NO_PERMISSION("&cYou need the following permission: {0}"), 
        SUB_COMMAND_INVALID("&c''{1}'' is not a valid sub command. Type /{0} for help."), 
        SUB_COMMAND_USAGE("&cUsage: /{0} {1} - {2}");
        
        private final MessageFormat defaultMessage;
        
        private MessageType(final String defaultMessage) {
            this.defaultMessage = new MessageFormat(StringUtil.color(defaultMessage));
        }
    }
}
