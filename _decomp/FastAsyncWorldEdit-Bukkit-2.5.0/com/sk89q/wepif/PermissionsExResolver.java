// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.wepif;

import ru.tehkode.permissions.PermissionUser;
import org.bukkit.permissions.Permissible;
import org.bukkit.OfflinePlayer;
import com.sk89q.util.yaml.YAMLProcessor;
import org.bukkit.Server;
import ru.tehkode.permissions.PermissionManager;

public class PermissionsExResolver extends DinnerPermsResolver
{
    private final PermissionManager manager;
    
    public static PermissionsResolver factory(final Server server, final YAMLProcessor config) {
        try {
            final PermissionManager manager = (PermissionManager)server.getServicesManager().load((Class)PermissionManager.class);
            if (manager == null) {
                return null;
            }
            return new PermissionsExResolver(server, manager);
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    public PermissionsExResolver(final Server server, final PermissionManager manager) {
        super(server);
        this.manager = manager;
    }
    
    @Override
    public boolean hasPermission(final String worldName, final String name, final String permission) {
        return this.manager.has(name, permission, worldName);
    }
    
    @Override
    public boolean hasPermission(final OfflinePlayer player, final String permission) {
        final Permissible permissible = this.getPermissible(player);
        if (permissible == null) {
            return this.manager.has(player.getUniqueId(), permission, (String)null);
        }
        return permissible.hasPermission(permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final OfflinePlayer player, final String permission) {
        return this.manager.has(player.getUniqueId(), permission, worldName);
    }
    
    @Override
    public boolean inGroup(final OfflinePlayer player, final String group) {
        return super.inGroup(player, group) || this.manager.getUser(player.getUniqueId()).inGroup(group);
    }
    
    @Override
    public String[] getGroups(final OfflinePlayer player) {
        if (this.getPermissible(player) != null) {
            return super.getGroups(player);
        }
        final PermissionUser user = this.manager.getUser(player.getUniqueId());
        if (user == null) {
            return new String[0];
        }
        return user.getGroupsNames();
    }
    
    @Override
    public String getDetectionMessage() {
        return "PermissionsEx detected! Using PermissionsEx for permissions.";
    }
}
