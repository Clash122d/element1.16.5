// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.wepif;

import org.bukkit.OfflinePlayer;
import java.util.Iterator;
import java.util.Locale;
import java.util.Collection;
import java.util.List;
import com.sk89q.util.yaml.YAMLNode;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;
import com.sk89q.util.yaml.YAMLProcessor;

public class ConfigurationPermissionsResolver implements PermissionsResolver
{
    private final YAMLProcessor config;
    private final Map<String, Set<String>> userPermissionsCache;
    private final Set<String> defaultPermissionsCache;
    private final Map<String, Set<String>> userGroups;
    
    public ConfigurationPermissionsResolver(final YAMLProcessor config) {
        this.userPermissionsCache = new HashMap<String, Set<String>>();
        this.defaultPermissionsCache = new HashSet<String>();
        this.userGroups = new HashMap<String, Set<String>>();
        this.config = config;
    }
    
    public static YAMLNode generateDefaultPerms(final YAMLNode section) {
        section.setProperty("groups.default.permissions", new String[] { "worldedit.reload", "worldedit.selection", "worlds.creative.worldedit.region" });
        section.setProperty("groups.admins.permissions", new String[] { "*" });
        section.setProperty("users.sk89q.permissions", new String[] { "worldedit" });
        section.setProperty("users.sk89q.groups", new String[] { "admins" });
        return section;
    }
    
    @Override
    public void load() {
        this.userGroups.clear();
        this.userPermissionsCache.clear();
        this.defaultPermissionsCache.clear();
        final Map<String, Set<String>> userGroupPermissions = new HashMap<String, Set<String>>();
        final List<String> groupKeys = this.config.getKeys("permissions.groups");
        if (groupKeys != null) {
            for (String key : groupKeys) {
                final List<String> permissions = this.config.getStringList("permissions.groups." + key + ".permissions", (List<String>)null);
                if (!permissions.isEmpty()) {
                    final Set<String> groupPerms = new HashSet<String>(permissions);
                    userGroupPermissions.put(key, groupPerms);
                    if (!key.equals("default")) {
                        continue;
                    }
                    this.defaultPermissionsCache.addAll(permissions);
                }
            }
        }
        final List<String> userKeys = this.config.getKeys("permissions.users");
        if (userKeys != null) {
            for (String key2 : userKeys) {
                final Set<String> permsCache = new HashSet<String>();
                final List<String> permissions2 = this.config.getStringList("permissions.users." + key2 + ".permissions", (List<String>)null);
                if (!permissions2.isEmpty()) {
                    permsCache.addAll(permissions2);
                }
                final List<String> groups = this.config.getStringList("permissions.users." + key2 + ".groups", (List<String>)null);
                groups.add("default");
                if (!groups.isEmpty()) {
                    for (final String group : groups) {
                        final Set<String> groupPerms2 = userGroupPermissions.get(group);
                        if (groupPerms2 != null) {
                            permsCache.addAll(groupPerms2);
                        }
                    }
                }
                this.userPermissionsCache.put(key2.toLowerCase(Locale.ROOT), permsCache);
                this.userGroups.put(key2.toLowerCase(Locale.ROOT), new HashSet<String>(groups));
            }
        }
    }
    
    @Override
    public boolean hasPermission(final String player, final String permission) {
        final int dotPos = permission.lastIndexOf(".");
        if (dotPos > -1 && this.hasPermission(player, permission.substring(0, dotPos))) {
            return true;
        }
        final Set<String> perms = this.userPermissionsCache.get(player.toLowerCase(Locale.ROOT));
        if (perms == null) {
            return this.defaultPermissionsCache.contains(permission) || this.defaultPermissionsCache.contains("*");
        }
        return perms.contains("*") || perms.contains(permission);
    }
    
    @Override
    public boolean hasPermission(final String worldName, final String player, final String permission) {
        return this.hasPermission(player, "worlds." + worldName + "." + permission) || this.hasPermission(player, permission);
    }
    
    @Override
    public boolean inGroup(final String player, final String group) {
        final Set<String> groups = this.userGroups.get(player.toLowerCase(Locale.ROOT));
        return groups != null && groups.contains(group);
    }
    
    @Override
    public String[] getGroups(final String player) {
        final Set<String> groups = this.userGroups.get(player.toLowerCase(Locale.ROOT));
        if (groups == null) {
            return new String[0];
        }
        return groups.toArray(new String[0]);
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
    
    @Override
    public String getDetectionMessage() {
        return "No known permissions plugin detected. Using configuration file for permissions.";
    }
}
