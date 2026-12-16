// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import org.apiguardian.api.API;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import java.lang.reflect.Type;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import java.util.Collections;
import java.util.logging.Level;
import org.bukkit.plugin.Plugin;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestions;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.StringUtils;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import org.bukkit.command.CommandSender;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal.BukkitHelper;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.bukkit.command.PluginIdentifiableCommand;
import org.bukkit.command.Command;

final class BukkitCommand<C> extends Command implements PluginIdentifiableCommand
{
    private final CommandComponent<C> command;
    private final BukkitCommandManager<C> manager;
    private final xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command<C> cloudCommand;
    private boolean disabled;
    
    BukkitCommand(final String label, final List<String> aliases, final xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command<C> cloudCommand, final CommandComponent<C> command, final BukkitCommandManager<C> manager) {
        super(label, BukkitHelper.description(cloudCommand), "", (List)aliases);
        this.command = command;
        this.manager = manager;
        this.cloudCommand = cloudCommand;
        this.disabled = false;
    }
    
    public List<String> tabComplete(final CommandSender sender, final String alias, final String[] args) throws IllegalArgumentException {
        final StringBuilder builder = new StringBuilder(this.command.name());
        for (final String string : args) {
            builder.append(" ").append(string);
        }
        final Suggestions<C, ?> result = this.manager.suggestionFactory().suggestImmediately(this.manager.senderMapper().map(sender), builder.toString());
        return result.list().stream().map((Function<? super Object, ?>)Suggestion::suggestion).map(suggestion -> StringUtils.trimBeforeLastSpace(suggestion, result.commandInput())).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    public boolean execute(final CommandSender commandSender, final String commandLabel, final String[] strings) {
        final StringBuilder builder = new StringBuilder(this.command.name());
        for (final String string : strings) {
            builder.append(" ").append(string);
        }
        final C sender = this.manager.senderMapper().map(commandSender);
        this.manager.commandExecutor().executeCommand(sender, builder.toString());
        return true;
    }
    
    public String getDescription() {
        return BukkitHelper.description(this.cloudCommand);
    }
    
    public Plugin getPlugin() {
        return this.manager.owningPlugin();
    }
    
    public String getUsage() {
        final CommandNode<C> node = this.namedNode();
        if (node == null) {
            this.getPlugin().getLogger().log(Level.WARNING, "Node does not exist in tree for command " + this.getLabel() + ".");
            return "";
        }
        return this.manager.commandSyntaxFormatter().apply(null, Collections.singletonList((CommandComponent<Object>)Objects.requireNonNull((T)node.component())), (CommandNode<Object>)node);
    }
    
    public boolean testPermissionSilent(final CommandSender target) {
        final CommandNode<C> node = this.namedNode();
        if (this.disabled || node == null) {
            return false;
        }
        final Map<Type, Permission> accessMap = node.nodeMeta().getOrDefault(CommandNode.META_KEY_ACCESS, Collections.emptyMap());
        final C cloudSender = this.manager.senderMapper().map(target);
        for (final Map.Entry<Type, Permission> entry : accessMap.entrySet()) {
            if (GenericTypeReflector.isSuperType(entry.getKey(), cloudSender.getClass()) && this.manager.testPermission(cloudSender, entry.getValue()).allowed()) {
                return true;
            }
        }
        return false;
    }
    
    @API(status = API.Status.INTERNAL, since = "1.7.0")
    void disable() {
        this.disabled = true;
    }
    
    public boolean isRegistered() {
        return !this.disabled;
    }
    
    private CommandNode<C> namedNode() {
        return this.manager.commandTree().getNamedNode(this.command.name());
    }
}
