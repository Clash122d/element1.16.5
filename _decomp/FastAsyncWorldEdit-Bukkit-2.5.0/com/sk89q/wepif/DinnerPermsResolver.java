// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.wepif;

import org.bukkit.permissions.Permission;
import org.bukkit.entity.Player;
import java.util.Iterator;
import java.util.List;
import org.bukkit.permissions.PermissionAttachmentInfo;
import java.util.ArrayList;
import org.bukkit.permissions.Permissible;
import org.bukkit.OfflinePlayer;
import com.sk89q.util.yaml.YAMLProcessor;
import org.bukkit.Server;

public class DinnerPermsResolver implements PermissionsResolver
{
    public static final String GROUP_PREFIX = "group.";
    protected final Server server;
    
    public DinnerPermsResolver(final Server server) {
        this.server = server;
    }
    
    public static PermissionsResolver factory(final Server server, final YAMLProcessor config) {
        return new DinnerPermsResolver(server);
    }
    
    @Override
    public void load() {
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
    public boolean inGroup(final String name, final String group) {
        return this.inGroup(this.server.getOfflinePlayer(name), group);
    }
    
    @Override
    public String[] getGroups(final String name) {
        return this.getGroups(this.server.getOfflinePlayer(name));
    }
    
    @Override
    public boolean hasPermission(final OfflinePlayer player, final String permission) {
        final Permissible perms = this.getPermissible(player);
        if (perms == null) {
            return false;
        }
        switch (this.internalHasPermission(perms, permission)) {
            case -1: {
                return false;
            }
            case 1: {
                return true;
            }
            default: {
                int dotPos = permission.lastIndexOf(".");
                while (dotPos > -1) {
                    switch (this.internalHasPermission(perms, permission.substring(0, dotPos + 1))) {
                        case -1: {
                            return false;
                        }
                        case 1: {
                            return true;
                        }
                        default: {
                            dotPos = permission.lastIndexOf(".", dotPos - 1);
                            continue;
                        }
                    }
                }
                return this.internalHasPermission(perms, "*") == 1;
            }
        }
    }
    
    @Override
    public boolean hasPermission(final String worldName, final OfflinePlayer player, final String permission) {
        return this.hasPermission(player, permission);
    }
    
    @Override
    public boolean inGroup(final OfflinePlayer player, final String group) {
        final Permissible perms = this.getPermissible(player);
        if (perms == null) {
            return false;
        }
        final String perm = "group." + group;
        return perms.isPermissionSet(perm) && perms.hasPermission(perm);
    }
    
    @Override
    public String[] getGroups(final OfflinePlayer player) {
        final Permissible perms = this.getPermissible(player);
        if (perms == null) {
            return new String[0];
        }
        final List<String> groupNames = new ArrayList<String>();
        for (final PermissionAttachmentInfo permAttach : perms.getEffectivePermissions()) {
            final String perm = permAttach.getPermission();
            if (perm.startsWith("group.")) {
                if (!permAttach.getValue()) {
                    continue;
                }
                groupNames.add(perm.substring("group.".length()));
            }
        }
        return groupNames.toArray(new String[groupNames.size()]);
    }
    
    public Permissible getPermissible(final OfflinePlayer offline) {
        if (offline == null) {
            return null;
        }
        Permissible perm = null;
        if (offline instanceof final Permissible permissible) {
            perm = permissible;
        }
        else {
            final Player player = offline.getPlayer();
            if (player != null) {
                perm = (Permissible)player;
            }
        }
        return perm;
    }
    
    public int internalHasPermission(final Permissible perms, final String permission) {
        if (perms.isPermissionSet(permission)) {
            return perms.hasPermission(permission) ? 1 : -1;
        }
        final Permission perm = this.server.getPluginManager().getPermission(permission);
        return (perm != null && perm.getDefault().getValue(perms.isOp())) ? 1 : 0;
    }
    
    @Override
    public String getDetectionMessage() {
        return "Using the Bukkit Permissions API.";
    }
}
