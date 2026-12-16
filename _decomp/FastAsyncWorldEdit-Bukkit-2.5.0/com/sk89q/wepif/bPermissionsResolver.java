// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.wepif;

import org.bukkit.entity.Player;
import org.bukkit.OfflinePlayer;
import de.bananaco.bpermissions.api.ApiLayer;
import de.bananaco.bpermissions.api.util.CalculableType;
import com.sk89q.util.yaml.YAMLProcessor;
import org.bukkit.Server;

public class bPermissionsResolver implements PermissionsResolver
{
    private final Server server;
    
    public static PermissionsResolver factory(final Server server, final YAMLProcessor config) {
        try {
            Class.forName("de.bananaco.bpermissions.api.ApiLayer");
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
        return new bPermissionsResolver(server);
    }
    
    public bPermissionsResolver(final Server server) {
        this.server = server;
    }
    
    @Override
    public void load() {
    }
    
    @Override
    public String getDetectionMessage() {
        return "bPermissions detected! Using bPermissions for permissions";
    }
    
    @Override
    public boolean hasPermission(final String name, final String permission) {
        return this.hasPermission(this.server.getOfflinePlayer(name), permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final String name, final String permission) {
        return ApiLayer.hasPermission(worldName, CalculableType.USER, name, permission);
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
            return ApiLayer.hasPermission((String)null, CalculableType.USER, player.getName(), permission);
        }
        return ApiLayer.hasPermission(onlinePlayer.getWorld().getName(), CalculableType.USER, player.getName(), permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final OfflinePlayer player, final String permission) {
        return this.hasPermission(worldName, player.getName(), permission);
    }
    
    @Override
    public boolean inGroup(final OfflinePlayer player, final String group) {
        final Player onlinePlayer = player.getPlayer();
        if (onlinePlayer == null) {
            return ApiLayer.hasGroupRecursive((String)null, CalculableType.USER, player.getName(), group);
        }
        return ApiLayer.hasGroupRecursive(onlinePlayer.getWorld().getName(), CalculableType.USER, player.getName(), group);
    }
    
    @Override
    public String[] getGroups(final OfflinePlayer player) {
        final Player onlinePlayer = player.getPlayer();
        if (onlinePlayer == null) {
            return ApiLayer.getGroups((String)null, CalculableType.USER, player.getName());
        }
        return ApiLayer.getGroups(onlinePlayer.getWorld().getName(), CalculableType.USER, player.getName());
    }
}
