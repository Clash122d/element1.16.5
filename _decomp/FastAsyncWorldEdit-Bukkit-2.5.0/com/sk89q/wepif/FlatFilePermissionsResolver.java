// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.wepif;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import org.bukkit.OfflinePlayer;
import java.util.Locale;
import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import com.sk89q.util.yaml.YAMLProcessor;
import org.bukkit.Server;
import java.io.File;
import java.util.Set;
import java.util.Map;
import org.apache.logging.log4j.Logger;

public class FlatFilePermissionsResolver implements PermissionsResolver
{
    private static final Logger LOGGER;
    private Map<String, Set<String>> userPermissionsCache;
    private Set<String> defaultPermissionsCache;
    private Map<String, Set<String>> userGroups;
    private final File groupFile;
    private final File userFile;
    
    public static PermissionsResolver factory(final Server server, final YAMLProcessor config) {
        final File groups = new File("perms_groups.txt");
        final File users = new File("perms_users.txt");
        if (!groups.exists() || !users.exists()) {
            return null;
        }
        return new FlatFilePermissionsResolver(groups, users);
    }
    
    public FlatFilePermissionsResolver() {
        this(new File("perms_groups.txt"), new File("perms_users.txt"));
    }
    
    public FlatFilePermissionsResolver(final File groupFile, final File userFile) {
        this.groupFile = groupFile;
        this.userFile = userFile;
    }
    
    public Map<String, Set<String>> loadGroupPermissions() {
        final Map<String, Set<String>> userGroupPermissions = new HashMap<String, Set<String>>();
        BufferedReader buff = null;
        try {
            final FileReader input = new FileReader(this.groupFile);
            buff = new BufferedReader(input);
            String line;
            while ((line = buff.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                if (line.charAt(0) == ';') {
                    continue;
                }
                if (line.charAt(0) == '#') {
                    continue;
                }
                final String[] parts = line.split(":");
                final String key = parts[0];
                if (parts.length <= 1) {
                    continue;
                }
                final String[] perms = parts[1].split(",");
                final Set<String> groupPerms = new HashSet<String>(Arrays.asList(perms));
                userGroupPermissions.put(key, groupPerms);
            }
        }
        catch (final IOException e) {
            FlatFilePermissionsResolver.LOGGER.warn("Failed to load permissions", (Throwable)e);
        }
        finally {
            try {
                if (buff != null) {
                    buff.close();
                }
            }
            catch (final IOException ex) {}
        }
        return userGroupPermissions;
    }
    
    @Override
    public void load() {
        this.userGroups = new HashMap<String, Set<String>>();
        this.userPermissionsCache = new HashMap<String, Set<String>>();
        this.defaultPermissionsCache = new HashSet<String>();
        final Map<String, Set<String>> userGroupPermissions = this.loadGroupPermissions();
        if (userGroupPermissions.containsKey("default")) {
            this.defaultPermissionsCache = userGroupPermissions.get("default");
        }
        BufferedReader buff = null;
        try {
            final FileReader input = new FileReader(this.userFile);
            buff = new BufferedReader(input);
            String line;
            while ((line = buff.readLine()) != null) {
                final Set<String> permsCache = new HashSet<String>();
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                if (line.charAt(0) == ';') {
                    continue;
                }
                if (line.charAt(0) == '#') {
                    continue;
                }
                final String[] parts = line.split(":");
                final String key = parts[0];
                if (parts.length <= 1) {
                    continue;
                }
                final String[] groups = (parts[1] + ",default").split(",");
                final String[] perms = (parts.length > 2) ? parts[2].split(",") : new String[0];
                permsCache.addAll(Arrays.asList(perms));
                for (final String group : groups) {
                    final Set<String> groupPerms = userGroupPermissions.get(group);
                    if (groupPerms != null) {
                        permsCache.addAll(groupPerms);
                    }
                }
                this.userPermissionsCache.put(key.toLowerCase(Locale.ROOT), permsCache);
                this.userGroups.put(key.toLowerCase(Locale.ROOT), new HashSet<String>(Arrays.asList(groups)));
            }
        }
        catch (final IOException e) {
            FlatFilePermissionsResolver.LOGGER.warn("Failed to load permissions", (Throwable)e);
        }
        finally {
            try {
                if (buff != null) {
                    buff.close();
                }
            }
            catch (final IOException ex) {}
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
        return groups.toArray(new String[groups.size()]);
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
        return "perms_groups.txt and perms_users.txt detected! Using flat file permissions.";
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
