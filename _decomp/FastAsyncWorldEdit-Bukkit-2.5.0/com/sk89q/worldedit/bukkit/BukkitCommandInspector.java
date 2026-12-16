// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import org.enginehub.piston.inject.InjectedValueStore;
import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.inject.MapBackedValueStore;
import org.bukkit.command.CommandSender;
import java.util.Optional;
import com.sk89q.worldedit.util.formatting.WorldEditText;
import com.sk89q.worldedit.WorldEdit;
import org.bukkit.command.Command;
import com.google.common.base.Preconditions;
import org.enginehub.piston.CommandManager;
import org.apache.logging.log4j.Logger;
import com.sk89q.bukkit.util.CommandInspector;

class BukkitCommandInspector implements CommandInspector
{
    private static final Logger LOGGER;
    private final WorldEditPlugin plugin;
    private final CommandManager dispatcher;
    
    BukkitCommandInspector(final WorldEditPlugin plugin, final CommandManager dispatcher) {
        Preconditions.checkNotNull((Object)plugin);
        Preconditions.checkNotNull((Object)dispatcher);
        this.plugin = plugin;
        this.dispatcher = dispatcher;
    }
    
    @Override
    public String getShortText(final Command command) {
        final Optional<org.enginehub.piston.Command> mapping = this.dispatcher.getCommand(command.getName());
        if (mapping.isPresent()) {
            return WorldEditText.reduceToText(mapping.get().getDescription(), WorldEdit.getInstance().getConfiguration().defaultLocale);
        }
        BukkitCommandInspector.LOGGER.warn("BukkitCommandInspector doesn't know how about the command '" + command);
        return "Help text not available";
    }
    
    @Override
    public String getFullText(final Command command) {
        final Optional<org.enginehub.piston.Command> mapping = this.dispatcher.getCommand(command.getName());
        if (mapping.isPresent()) {
            return WorldEditText.reduceToText(mapping.get().getFullHelp(), WorldEdit.getInstance().getConfiguration().defaultLocale);
        }
        BukkitCommandInspector.LOGGER.warn("BukkitCommandInspector doesn't know how about the command '" + command);
        return "Help text not available";
    }
    
    @Override
    public boolean testPermission(final CommandSender sender, final Command command) {
        final Optional<org.enginehub.piston.Command> mapping = this.dispatcher.getCommand(command.getName());
        if (mapping.isPresent()) {
            final InjectedValueStore store = MapBackedValueStore.create();
            store.injectValue((Key<Object>)Key.of((Class<T>)Actor.class), context -> Optional.of(this.plugin.wrapCommandSender(sender)));
            return mapping.get().getCondition().satisfied(store);
        }
        BukkitCommandInspector.LOGGER.warn("BukkitCommandInspector doesn't know how about the command '" + command);
        return false;
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
