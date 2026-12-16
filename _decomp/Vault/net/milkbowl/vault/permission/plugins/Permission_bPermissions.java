// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.permission.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import java.util.logging.Logger;
import java.util.List;
import de.bananaco.permissions.interfaces.PermissionSet;
import de.bananaco.permissions.worlds.HasPermission;
import de.bananaco.permissions.Permissions;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import de.bananaco.permissions.worlds.WorldPermissionsManager;
import net.milkbowl.vault.permission.Permission;

public class Permission_bPermissions extends Permission
{
    private final String name = "bPermissions";
    private WorldPermissionsManager perms;
    
    public Permission_bPermissions(final Plugin plugin) {
        this.plugin = plugin;
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PermissionServerListener(), plugin);
        if (this.perms == null) {
            final Plugin p = plugin.getServer().getPluginManager().getPlugin("bPermissions");
            if (p != null) {
                this.perms = Permissions.getWorldPermissionsManager();
                Permission_bPermissions.log.info(String.format("[%s][Permission] %s hooked.", plugin.getDescription().getName(), "bPermissions"));
            }
        }
    }
    
    @Override
    public String getName() {
        return "bPermissions";
    }
    
    @Override
    public boolean isEnabled() {
        return this.perms != null;
    }
    
    @Override
    public boolean playerHas(final String world, final String player, final String permission) {
        return HasPermission.has(player, world, permission);
    }
    
    @Override
    public boolean playerAdd(final String world, final String player, final String permission) {
        if (world == null) {
            return false;
        }
        final PermissionSet set = this.perms.getPermissionSet(world);
        if (set == null) {
            return false;
        }
        set.addPlayerNode(permission, player);
        return true;
    }
    
    @Override
    public boolean playerRemove(final String world, final String player, final String permission) {
        if (world == null) {
            return false;
        }
        final PermissionSet set = this.perms.getPermissionSet(world);
        if (set == null) {
            return false;
        }
        set.removePlayerNode(permission, player);
        return true;
    }
    
    @Override
    public boolean groupHas(final String world, final String group, final String permission) {
        if (world == null) {
            return false;
        }
        final PermissionSet set = this.perms.getPermissionSet(world);
        return set != null && set.getGroupNodes(group) != null && set.getGroupNodes(group).contains(permission);
    }
    
    @Override
    public boolean groupAdd(final String world, final String group, final String permission) {
        if (world == null) {
            return false;
        }
        final PermissionSet set = this.perms.getPermissionSet(world);
        if (set == null) {
            return false;
        }
        if (set.getGroupNodes(group) == null) {
            return false;
        }
        set.addNode(permission, group);
        return true;
    }
    
    @Override
    public boolean groupRemove(final String world, final String group, final String permission) {
        if (world == null) {
            return false;
        }
        final PermissionSet set = this.perms.getPermissionSet(world);
        if (set == null) {
            return false;
        }
        if (set.getGroupNodes(group) == null) {
            return false;
        }
        set.removeNode(permission, group);
        return true;
    }
    
    @Override
    public boolean playerInGroup(final String world, final String player, final String group) {
        if (world == null) {
            return false;
        }
        final PermissionSet set = this.perms.getPermissionSet(world);
        return set != null && set.getGroups(player) != null && set.getGroups(player).contains(group);
    }
    
    @Override
    public boolean playerAddGroup(final String world, final String player, final String group) {
        if (world == null) {
            return false;
        }
        final PermissionSet set = this.perms.getPermissionSet(world);
        if (set == null) {
            return false;
        }
        if (set.getGroupNodes(group) == null) {
            return false;
        }
        set.addGroup(player, group);
        return true;
    }
    
    @Override
    public boolean playerRemoveGroup(final String world, final String player, final String group) {
        if (world == null) {
            return false;
        }
        final PermissionSet set = this.perms.getPermissionSet(world);
        if (set == null) {
            return false;
        }
        set.removeGroup(player, group);
        return true;
    }
    
    @Override
    public String[] getPlayerGroups(final String world, final String player) {
        if (world == null) {
            return null;
        }
        final PermissionSet set = this.perms.getPermissionSet(world);
        if (set == null) {
            return null;
        }
        final List<String> groups = set.getGroups(player);
        return (String[])((groups == null) ? null : ((String[])groups.toArray(new String[0])));
    }
    
    @Override
    public String getPrimaryGroup(final String world, final String player) {
        if (world == null) {
            return null;
        }
        final PermissionSet set = this.perms.getPermissionSet(world);
        if (set == null) {
            return null;
        }
        final List<String> groups = set.getGroups(player);
        if (groups == null || groups.isEmpty()) {
            return null;
        }
        return groups.get(0);
    }
    
    @Override
    public String[] getGroups() {
        throw new UnsupportedOperationException("bPermissions does not support server-wide groups");
    }
    
    @Override
    public boolean hasSuperPermsCompat() {
        return true;
    }
    
    @Override
    public boolean hasGroupSupport() {
        return true;
    }
    
    public class PermissionServerListener implements Listener
    {
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (Permission_bPermissions.this.perms == null) {
                final Plugin p = event.getPlugin();
                if (p.getDescription().getName().equals("bPermissions") && p.isEnabled()) {
                    Permission_bPermissions.this.perms = Permissions.getWorldPermissionsManager();
                    Permission_bPermissions.log.info(String.format("[%s][Permission] %s hooked.", Permission_bPermissions.this.plugin.getDescription().getName(), "bPermissions"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (Permission_bPermissions.this.perms != null && event.getPlugin().getDescription().getName().equals("bPermissions")) {
                Permission_bPermissions.this.perms = null;
                Permission_bPermissions.log.info(String.format("[%s][Permission] %s un-hooked.", Permission_bPermissions.this.plugin.getDescription().getName(), "bPermissions"));
            }
        }
    }
}
