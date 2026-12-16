// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.wepif;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import org.bukkit.command.PluginCommand;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;
import com.sk89q.util.yaml.YAMLProcessor;
import com.nijikokun.bukkit.Permissions.Permissions;
import org.bukkit.Server;
import org.apache.logging.log4j.Logger;

public class NijiPermissionsResolver implements PermissionsResolver
{
    private static final Logger LOGGER;
    private final Server server;
    private final Permissions api;
    
    public static PermissionsResolver factory(final Server server, final YAMLProcessor config) {
        final PluginManager pluginManager = server.getPluginManager();
        try {
            Class.forName("com.nijikokun.bukkit.Permissions.Permissions");
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
        final Plugin plugin = pluginManager.getPlugin("Permissions");
        if (!(plugin instanceof Permissions)) {
            return null;
        }
        if (config.getBoolean("ignore-nijiperms-bridges", true) && isFakeNijiPerms(plugin)) {
            return null;
        }
        return new NijiPermissionsResolver(server, (Permissions)plugin);
    }
    
    @Override
    public void load() {
    }
    
    public NijiPermissionsResolver(final Server server, final Permissions plugin) {
        this.server = server;
        this.api = plugin;
    }
    
    @Override
    public boolean hasPermission(final String name, final String permission) {
        try {
            final Player player = this.server.getPlayerExact(name);
            if (player == null) {
                return false;
            }
            try {
                return this.api.getHandler().has(player, permission);
            }
            catch (final Throwable t) {
                return Permissions.Security.permission(player, permission);
            }
        }
        catch (final Throwable t2) {
            NijiPermissionsResolver.LOGGER.warn("Failed to check permissions", t2);
            return false;
        }
    }
    
    @Override
    public boolean hasPermission(final String worldName, final String name, final String permission) {
        try {
            try {
                return this.api.getHandler().has(worldName, name, permission);
            }
            catch (final Throwable t) {
                return this.api.getHandler().has(this.server.getPlayerExact(name), permission);
            }
        }
        catch (final Throwable t) {
            NijiPermissionsResolver.LOGGER.warn("Failed to check permissions", t);
            return false;
        }
    }
    
    @Override
    public boolean inGroup(final String name, final String group) {
        try {
            final Player player = this.server.getPlayerExact(name);
            if (player == null) {
                return false;
            }
            try {
                return this.api.getHandler().inGroup(player.getWorld().getName(), name, group);
            }
            catch (final Throwable t) {
                return Permissions.Security.inGroup(name, group);
            }
        }
        catch (final Throwable t2) {
            NijiPermissionsResolver.LOGGER.warn("Failed to check groups", t2);
            return false;
        }
    }
    
    @Override
    public String[] getGroups(final String name) {
        try {
            final Player player = this.server.getPlayerExact(name);
            if (player == null) {
                return new String[0];
            }
            String[] groups = null;
            try {
                groups = this.api.getHandler().getGroups(player.getWorld().getName(), player.getName());
            }
            catch (final Throwable t) {
                final String group = Permissions.Security.getGroup(player.getWorld().getName(), player.getName());
                if (group != null) {
                    groups = new String[] { group };
                }
            }
            if (groups == null) {
                return new String[0];
            }
            return groups;
        }
        catch (final Throwable t2) {
            NijiPermissionsResolver.LOGGER.warn("Failed to get groups", t2);
            return new String[0];
        }
    }
    
    @Override
    public boolean hasPermission(final OfflinePlayer player, final String permission) {
        return this.hasPermission(player.getName(), permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final OfflinePlayer player, final String permission) {
        return this.hasPermission(worldName, player.getName(), permission);
    }
    
    @Override
    public boolean inGroup(final OfflinePlayer player, final String group) {
        return this.inGroup(player.getName(), group);
    }
    
    @Override
    public String[] getGroups(final OfflinePlayer player) {
        return this.getGroups(player.getName());
    }
    
    public static boolean isFakeNijiPerms(final Plugin plugin) {
        final PluginCommand permsCommand = Bukkit.getServer().getPluginCommand("permissions");
        return permsCommand == null || !permsCommand.getPlugin().equals(plugin);
    }
    
    @Override
    public String getDetectionMessage() {
        return "Permissions plugin detected! Using Permissions plugin for permissions.";
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
