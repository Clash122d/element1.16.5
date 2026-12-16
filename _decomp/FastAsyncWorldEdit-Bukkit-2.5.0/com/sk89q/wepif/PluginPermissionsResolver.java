// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.wepif;

import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.RegisteredServiceProvider;
import com.sk89q.util.yaml.YAMLProcessor;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;

public class PluginPermissionsResolver implements PermissionsResolver
{
    protected PermissionsProvider resolver;
    protected Plugin plugin;
    
    public static PermissionsResolver factory(final Server server, final YAMLProcessor config) {
        final RegisteredServiceProvider<PermissionsProvider> serviceProvider = (RegisteredServiceProvider<PermissionsProvider>)server.getServicesManager().getRegistration((Class)PermissionsProvider.class);
        if (serviceProvider != null) {
            return new PluginPermissionsResolver((PermissionsProvider)serviceProvider.getProvider(), serviceProvider.getPlugin());
        }
        for (final Plugin plugin : server.getPluginManager().getPlugins()) {
            if (plugin instanceof final PermissionsProvider permissionsProvider) {
                return new PluginPermissionsResolver(permissionsProvider, plugin);
            }
        }
        return null;
    }
    
    public PluginPermissionsResolver(final PermissionsProvider resolver, final Plugin permissionsPlugin) {
        this.resolver = resolver;
        this.plugin = permissionsPlugin;
    }
    
    @Override
    public void load() {
    }
    
    @Override
    public boolean hasPermission(final String name, final String permission) {
        return this.resolver.hasPermission(name, permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final String name, final String permission) {
        return this.resolver.hasPermission(worldName, name, permission);
    }
    
    @Override
    public boolean inGroup(final String player, final String group) {
        return this.resolver.inGroup(player, group);
    }
    
    @Override
    public String[] getGroups(final String player) {
        return this.resolver.getGroups(player);
    }
    
    @Override
    public boolean hasPermission(final OfflinePlayer player, final String permission) {
        return this.resolver.hasPermission(player, permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final OfflinePlayer player, final String permission) {
        return this.resolver.hasPermission(worldName, player, permission);
    }
    
    @Override
    public boolean inGroup(final OfflinePlayer player, final String group) {
        return this.resolver.inGroup(player, group);
    }
    
    @Override
    public String[] getGroups(final OfflinePlayer player) {
        return this.resolver.getGroups(player);
    }
    
    @Override
    public String getDetectionMessage() {
        return "Using plugin '" + this.plugin.getDescription().getName() + "' for permissions.";
    }
}
