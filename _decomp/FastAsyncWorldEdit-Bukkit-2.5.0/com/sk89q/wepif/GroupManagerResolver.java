// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.wepif;

import org.bukkit.permissions.Permissible;
import org.bukkit.OfflinePlayer;
import org.anjocaido.groupmanager.permissions.AnjoPermissionsHandler;
import org.bukkit.World;
import com.sk89q.util.yaml.YAMLProcessor;
import org.bukkit.Server;
import org.anjocaido.groupmanager.dataholder.worlds.WorldsHolder;

public class GroupManagerResolver extends DinnerPermsResolver
{
    private final WorldsHolder worldsHolder;
    
    public static PermissionsResolver factory(final Server server, final YAMLProcessor config) {
        try {
            final WorldsHolder worldsHolder = (WorldsHolder)server.getServicesManager().load((Class)WorldsHolder.class);
            if (worldsHolder == null) {
                return null;
            }
            return new GroupManagerResolver(server, worldsHolder);
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    public GroupManagerResolver(final Server server, final WorldsHolder worldsHolder) {
        super(server);
        this.worldsHolder = worldsHolder;
    }
    
    @Override
    public void load() {
    }
    
    private boolean nameNotSafe(final String perm) {
        return perm == null || perm.isEmpty();
    }
    
    private AnjoPermissionsHandler getPermissionHandler(final World world) {
        if (world != null) {
            return this.worldsHolder.getWorldPermissions(world.getName());
        }
        return this.worldsHolder.getDefaultWorld().getPermissionsHandler();
    }
    
    @Override
    public String[] getGroups(final String name) {
        final AnjoPermissionsHandler permissionHandler = this.getPermissionHandler(null);
        if (permissionHandler == null) {
            return new String[0];
        }
        return permissionHandler.getGroups(name);
    }
    
    @Override
    public boolean hasPermission(final OfflinePlayer player, final String permission) {
        if (this.nameNotSafe(permission)) {
            return false;
        }
        final Permissible permissible = this.getPermissible(player);
        if (permissible == null) {
            return this.getPermissionHandler(player.getPlayer().getWorld()).permission(player.getName(), permission);
        }
        return permissible.hasPermission(permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final OfflinePlayer player, final String permission) {
        if (this.nameNotSafe(permission)) {
            return false;
        }
        final String name = player.getName();
        final World world = (worldName != null) ? this.server.getWorld(worldName) : player.getPlayer().getWorld();
        final AnjoPermissionsHandler permissionHandler = this.getPermissionHandler(world);
        return permissionHandler != null && permissionHandler.permission(name, permission);
    }
    
    @Override
    public boolean inGroup(final OfflinePlayer player, final String group) {
        if (super.inGroup(player, group)) {
            return true;
        }
        if (this.nameNotSafe(group)) {
            return false;
        }
        final AnjoPermissionsHandler permissionHandler = this.getPermissionHandler(null);
        return permissionHandler != null && permissionHandler.inGroup(player.getName(), group);
    }
    
    @Override
    public String[] getGroups(final OfflinePlayer player) {
        return this.getGroups(player.getName());
    }
    
    @Override
    public String getDetectionMessage() {
        return "GroupManager detected! Using GroupManager for permissions.";
    }
}
