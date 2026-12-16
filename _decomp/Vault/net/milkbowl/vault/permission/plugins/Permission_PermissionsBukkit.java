// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.permission.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import java.util.logging.Logger;
import com.platymuus.bukkit.permissions.PermissionInfo;
import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import com.platymuus.bukkit.permissions.Group;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import com.platymuus.bukkit.permissions.PermissionsPlugin;
import net.milkbowl.vault.permission.Permission;

public class Permission_PermissionsBukkit extends Permission
{
    private final String name = "PermissionsBukkit";
    private PermissionsPlugin perms;
    
    public Permission_PermissionsBukkit(final Plugin plugin) {
        this.perms = null;
        this.plugin = plugin;
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PermissionServerListener(this), plugin);
        if (this.perms == null) {
            final Plugin perms = plugin.getServer().getPluginManager().getPlugin("PermissionsBukkit");
            if (perms != null) {
                this.perms = (PermissionsPlugin)perms;
                Permission_PermissionsBukkit.log.info(String.format("[%s][Permission] %s hooked.", plugin.getDescription().getName(), "PermissionsBukkit"));
            }
        }
    }
    
    @Override
    public String getName() {
        return "PermissionsBukkit";
    }
    
    @Override
    public boolean isEnabled() {
        return this.perms != null && this.perms.isEnabled();
    }
    
    @Override
    public boolean playerHas(final String world, final String player, final String permission) {
        return Bukkit.getPlayer(player) != null && Bukkit.getPlayer(player).hasPermission(permission);
    }
    
    @Override
    public boolean playerAdd(final String world, final String player, String permission) {
        if (world != null) {
            permission = world + ":" + permission;
        }
        return this.plugin.getServer().dispatchCommand((CommandSender)Bukkit.getServer().getConsoleSender(), "permissions player setperm " + player + " " + permission + " true");
    }
    
    @Override
    public boolean playerRemove(final String world, final String player, String permission) {
        if (world != null) {
            permission = world + ":" + permission;
        }
        return this.plugin.getServer().dispatchCommand((CommandSender)Bukkit.getServer().getConsoleSender(), "permissions player unsetperm " + player + " " + permission);
    }
    
    @Override
    public boolean groupHas(final String world, final String group, final String permission) {
        if (world != null && !world.isEmpty()) {
            return this.perms.getGroup(group).getInfo().getWorldPermissions(world).get(permission) != null && this.perms.getGroup(group).getInfo().getWorldPermissions(world).get(permission);
        }
        return this.perms.getGroup(group) != null && this.perms.getGroup(group).getInfo() != null && this.perms.getGroup(group).getInfo().getPermissions() != null && this.perms.getGroup(group).getInfo().getPermissions().get(permission);
    }
    
    @Override
    public boolean groupAdd(final String world, final String group, String permission) {
        if (world != null) {
            permission = world + ":" + permission;
        }
        return this.plugin.getServer().dispatchCommand((CommandSender)Bukkit.getServer().getConsoleSender(), "permissions group setperm " + group + " " + permission + " true");
    }
    
    @Override
    public boolean groupRemove(final String world, final String group, String permission) {
        if (world != null) {
            permission = world + ":" + permission;
        }
        return this.plugin.getServer().dispatchCommand((CommandSender)Bukkit.getServer().getConsoleSender(), "permissions group unsetperm " + group + " " + permission);
    }
    
    @Override
    public boolean playerInGroup(final String world, final String player, final String group) {
        if (world != null) {
            for (final Group g : this.perms.getPlayerInfo(player).getGroups()) {
                if (g.getName().equals(group)) {
                    return g.getInfo().getWorlds().contains(world);
                }
            }
            return false;
        }
        final Group g2 = this.perms.getGroup(group);
        return g2 != null && g2.getPlayers().contains(player);
    }
    
    @Override
    public boolean playerAddGroup(final String world, final String player, final String group) {
        return world == null && this.plugin.getServer().dispatchCommand((CommandSender)Bukkit.getServer().getConsoleSender(), "permissions player addgroup " + player + " " + group);
    }
    
    @Override
    public boolean playerRemoveGroup(final String world, final String player, final String group) {
        return world == null && this.plugin.getServer().dispatchCommand((CommandSender)Bukkit.getServer().getConsoleSender(), "permissions player removegroup " + player + " " + group);
    }
    
    @Override
    public String[] getPlayerGroups(final String world, final String player) {
        final List<String> groupList = new ArrayList<String>();
        final PermissionInfo info = this.perms.getPlayerInfo(player);
        if (world != null && info != null) {
            for (final Group group : this.perms.getPlayerInfo(player).getGroups()) {
                if (group.getInfo().getWorlds().contains(world)) {
                    groupList.add(group.getName());
                }
            }
            return groupList.toArray(new String[0]);
        }
        if (info != null) {
            for (final Group group : info.getGroups()) {
                groupList.add(group.getName());
            }
        }
        return groupList.toArray(new String[0]);
    }
    
    @Override
    public String getPrimaryGroup(final String world, final String player) {
        if (this.perms.getPlayerInfo(player) == null) {
            return null;
        }
        if (this.perms.getPlayerInfo(player).getGroups() != null && !this.perms.getPlayerInfo(player).getGroups().isEmpty()) {
            return this.perms.getPlayerInfo(player).getGroups().get(0).getName();
        }
        return null;
    }
    
    @Override
    public String[] getGroups() {
        final List<String> groupNames = new ArrayList<String>();
        for (final Group group : this.perms.getAllGroups()) {
            groupNames.add(group.getName());
        }
        return groupNames.toArray(new String[0]);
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
        Permission_PermissionsBukkit permission;
        
        public PermissionServerListener(final Permission_PermissionsBukkit permission) {
            this.permission = null;
            this.permission = permission;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.permission.perms == null) {
                final Plugin perms = event.getPlugin();
                if (perms.getDescription().getName().equals("PermissionsBukkit")) {
                    this.permission.perms = (PermissionsPlugin)perms;
                    Permission_PermissionsBukkit.log.info(String.format("[%s][Permission] %s hooked.", Permission_PermissionsBukkit.this.plugin.getDescription().getName(), "PermissionsBukkit"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.permission.perms != null && event.getPlugin().getDescription().getName().equals("PermissionsBukkit")) {
                this.permission.perms = null;
                Permission_PermissionsBukkit.log.info(String.format("[%s][Permission] %s un-hooked.", Permission_PermissionsBukkit.this.plugin.getDescription().getName(), "PermissionsBukkit"));
            }
        }
    }
}
