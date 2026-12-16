// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.wepif;

import org.bukkit.entity.Player;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.RegisteredServiceProvider;
import com.sk89q.util.yaml.YAMLProcessor;
import org.bukkit.Server;
import net.milkbowl.vault.permission.Permission;

public class VaultResolver implements PermissionsResolver
{
    public static Permission perms;
    private final Server server;
    
    public static PermissionsResolver factory(final Server server, final YAMLProcessor config) {
        if (server.getPluginManager().getPlugin("Vault") == null) {
            return null;
        }
        final RegisteredServiceProvider<Permission> rsp = (RegisteredServiceProvider<Permission>)server.getServicesManager().getRegistration((Class)Permission.class);
        if (rsp == null) {
            return null;
        }
        VaultResolver.perms = (Permission)rsp.getProvider();
        if (VaultResolver.perms == null) {
            return null;
        }
        return new VaultResolver(server);
    }
    
    public VaultResolver(final Server server) {
        this.server = server;
    }
    
    @Override
    public void load() {
    }
    
    @Override
    public String getDetectionMessage() {
        return "Vault detected! Using Vault for permissions";
    }
    
    @Override
    public boolean hasPermission(final String name, final String permission) {
        return this.hasPermission(this.server.getOfflinePlayer(name), permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final String name, final String permission) {
        return this.hasPermission(worldName, this.server.getOfflinePlayer(name), permission);
    }
    
    @Override
    public boolean inGroup(final String player, final String group) {
        return this.inGroup(this.server.getOfflinePlayer(player), group);
    }
    
    @Override
    public String[] getGroups(final String player) {
        return this.getGroups(this.server.getOfflinePlayer(player));
    }
    
    @Override
    public boolean hasPermission(final OfflinePlayer player, final String permission) {
        final Player onlinePlayer = player.getPlayer();
        if (onlinePlayer == null) {
            return VaultResolver.perms.playerHas((String)null, player, permission);
        }
        return VaultResolver.perms.playerHas(onlinePlayer.getWorld().getName(), player, permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final OfflinePlayer player, final String permission) {
        return VaultResolver.perms.playerHas(worldName, player, permission);
    }
    
    @Override
    public boolean inGroup(final OfflinePlayer player, final String group) {
        final Player onlinePlayer = player.getPlayer();
        if (onlinePlayer == null) {
            return VaultResolver.perms.playerInGroup((String)null, player, group);
        }
        return VaultResolver.perms.playerInGroup(onlinePlayer, group);
    }
    
    @Override
    public String[] getGroups(final OfflinePlayer player) {
        final Player onlinePlayer = player.getPlayer();
        if (onlinePlayer == null) {
            return VaultResolver.perms.getPlayerGroups((String)null, player);
        }
        return VaultResolver.perms.getPlayerGroups(onlinePlayer);
    }
    
    static {
        VaultResolver.perms = null;
    }
}
