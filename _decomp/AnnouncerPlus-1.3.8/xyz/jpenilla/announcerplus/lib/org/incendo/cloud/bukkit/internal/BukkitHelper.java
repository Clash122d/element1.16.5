// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.internal;

import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.Executor;
import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.PluginHolder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.CommandDescription;
import java.util.Optional;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.BukkitCommandMeta;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
public final class BukkitHelper
{
    private BukkitHelper() {
    }
    
    public static String description(final Command<?> command) {
        final Optional<String> bukkitDescription = command.commandMeta().optional(BukkitCommandMeta.BUKKIT_DESCRIPTION);
        if (bukkitDescription.isPresent()) {
            return bukkitDescription.get();
        }
        final CommandDescription description = command.commandDescription();
        if (!description.isEmpty()) {
            return description.description().textDescription();
        }
        return command.rootComponent().description().textDescription();
    }
    
    public static String namespacedLabel(final PluginHolder manager, final String label) {
        return namespacedLabel(manager.owningPlugin().getName(), label);
    }
    
    public static String namespacedLabel(final String pluginName, final String label) {
        return (pluginName + ':' + label).toLowerCase(Locale.ROOT);
    }
    
    public static String stripNamespace(final PluginHolder manager, final String command) {
        return stripNamespace(manager.owningPlugin().getName(), command);
    }
    
    public static String stripNamespace(final String pluginName, final String command) {
        final String[] split = command.split(" ");
        if (!split[0].contains(":")) {
            return command;
        }
        final String token = split[0];
        final String[] splitToken = token.split(":");
        if (namespacedLabel(pluginName, splitToken[1]).equals(token)) {
            split[0] = splitToken[1];
            return String.join(" ", (CharSequence[])split);
        }
        return command;
    }
    
    public static Executor mainThreadExecutor(final PluginHolder pluginHolder) {
        final Plugin plugin = pluginHolder.owningPlugin();
        final Server server = plugin.getServer();
        return task -> {
            if (server.isPrimaryThread()) {
                task.run();
            }
            else {
                server.getScheduler().runTask(plugin, task);
            }
        };
    }
}
