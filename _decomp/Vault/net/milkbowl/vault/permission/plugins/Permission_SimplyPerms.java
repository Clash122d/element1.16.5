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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import net.crystalyx.bukkit.simplyperms.SimplyPlugin;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import net.crystalyx.bukkit.simplyperms.SimplyAPI;
import net.milkbowl.vault.permission.Permission;

public class Permission_SimplyPerms extends Permission
{
    private final String name = "SimplyPerms";
    private SimplyAPI perms;
    
    public Permission_SimplyPerms(final Plugin plugin) {
        this.plugin = plugin;
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PermissionServerListener(this), plugin);
        if (this.perms == null) {
            final Plugin perms = plugin.getServer().getPluginManager().getPlugin("SimplyPerms");
            if (perms != null && perms.isEnabled()) {
                this.perms = ((SimplyPlugin)perms).getAPI();
                Permission_SimplyPerms.log.info(String.format("[%s][Permission] %s hooked.", plugin.getDescription().getName(), "SimplyPerms"));
            }
        }
    }
    
    @Override
    public String getName() {
        return "SimplyPerms";
    }
    
    @Override
    public boolean isEnabled() {
        return this.perms != null;
    }
    
    @Override
    public boolean hasSuperPermsCompat() {
        return true;
    }
    
    @Override
    public boolean playerHas(final String world, final String player, String permission) {
        permission = permission.toLowerCase();
        final Map<String, Boolean> playerPermissions = this.perms.getPlayerPermissions(player, world);
        return playerPermissions.containsKey(permission) && playerPermissions.get(permission);
    }
    
    @Override
    public boolean playerAdd(final String world, final String player, String permission) {
        permission = permission.toLowerCase();
        if (world != null) {
            this.perms.addPlayerPermission(player, world, permission, true);
        }
        else {
            this.perms.addPlayerPermission(player, permission, true);
        }
        return true;
    }
    
    @Override
    public boolean playerRemove(final String world, final String player, String permission) {
        permission = permission.toLowerCase();
        if (world != null) {
            this.perms.removePlayerPermission(player, world, permission);
        }
        else {
            this.perms.removePlayerPermission(player, permission);
        }
        return true;
    }
    
    @Override
    public boolean groupHas(final String world, final String group, String permission) {
        permission = permission.toLowerCase();
        final Map<String, Boolean> groupPermissions = this.perms.getGroupPermissions(group, world);
        return groupPermissions.containsKey(permission) && groupPermissions.get(permission);
    }
    
    @Override
    public boolean groupAdd(final String world, final String group, String permission) {
        permission = permission.toLowerCase();
        if (world != null) {
            this.perms.addGroupPermission(group, world, permission, true);
        }
        else {
            this.perms.addGroupPermission(group, permission, true);
        }
        return true;
    }
    
    @Override
    public boolean groupRemove(final String world, final String group, String permission) {
        permission = permission.toLowerCase();
        if (world != null) {
            permission = world + ":" + permission;
            this.perms.removeGroupPermission(group, world, permission);
        }
        else {
            this.perms.removeGroupPermission(group, permission);
        }
        return true;
    }
    
    @Override
    public boolean playerInGroup(final String world, final String player, final String group) {
        if (world != null) {
            for (final String g : this.perms.getPlayerGroups(player)) {
                if (g.equals(group)) {
                    return this.perms.getGroupWorlds(group).contains(world);
                }
            }
            return false;
        }
        return this.perms.getAllGroups().contains(group) && this.perms.getPlayerGroups(player).contains(group);
    }
    
    @Override
    public boolean playerAddGroup(final String world, final String player, String group) {
        group = group.toLowerCase();
        this.perms.addPlayerGroup(player, group);
        return true;
    }
    
    @Override
    public boolean playerRemoveGroup(final String world, final String player, String group) {
        group = group.toLowerCase();
        this.perms.removePlayerGroup(player, group);
        return true;
    }
    
    @Override
    public String[] getPlayerGroups(final String world, final String player) {
        final List<String> groupList = new ArrayList<String>();
        if (world != null && this.perms.isPlayerInDB(player)) {
            for (final String group : this.perms.getPlayerGroups(player)) {
                if (this.perms.getGroupWorlds(group).contains(world)) {
                    groupList.add(group);
                }
            }
            return groupList.toArray(new String[0]);
        }
        if (this.perms.isPlayerInDB(player)) {
            for (final String group : this.perms.getPlayerGroups(player)) {
                groupList.add(group);
            }
        }
        return groupList.toArray(new String[0]);
    }
    
    @Override
    public String getPrimaryGroup(final String world, final String player) {
        if (!this.perms.isPlayerInDB(player)) {
            return null;
        }
        if (this.perms.getPlayerGroups(player) != null && !this.perms.getPlayerGroups(player).isEmpty()) {
            return this.perms.getPlayerGroups(player).get(0);
        }
        return null;
    }
    
    @Override
    public String[] getGroups() {
        return this.perms.getAllGroups().toArray(new String[0]);
    }
    
    @Override
    public boolean hasGroupSupport() {
        return true;
    }
    
    public class PermissionServerListener implements Listener
    {
        Permission_SimplyPerms permission;
        
        public PermissionServerListener(final Permission_SimplyPerms permission) {
            this.permission = null;
            this.permission = permission;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.permission.perms == null) {
                final Plugin perms = event.getPlugin();
                if (perms.getDescription().getName().equals("SimplyPerms")) {
                    this.permission.perms = ((SimplyPlugin)perms).getAPI();
                    Permission_SimplyPerms.log.info(String.format("[%s][Permission] %s hooked.", Permission_SimplyPerms.this.plugin.getDescription().getName(), "SimplyPerms"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.permission.perms != null && event.getPlugin().getDescription().getName().equals("SimplyPerms")) {
                this.permission.perms = null;
                Permission_SimplyPerms.log.info(String.format("[%s][Permission] %s un-hooked.", Permission_SimplyPerms.this.plugin.getDescription().getName(), "SimplyPerms"));
            }
        }
    }
}
