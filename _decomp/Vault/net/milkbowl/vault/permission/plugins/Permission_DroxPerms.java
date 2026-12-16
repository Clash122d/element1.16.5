// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.permission.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import java.util.logging.Logger;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import de.hydrox.bukkit.DroxPerms.DroxPerms;
import org.bukkit.plugin.Plugin;
import de.hydrox.bukkit.DroxPerms.DroxPermsAPI;
import net.milkbowl.vault.permission.Permission;

public class Permission_DroxPerms extends Permission
{
    private final String name = "DroxPerms";
    private DroxPermsAPI API;
    private boolean useOnlySubgroups;
    
    public Permission_DroxPerms(final Plugin plugin) {
        this.plugin = plugin;
        if (this.API == null) {
            final DroxPerms p = (DroxPerms)plugin.getServer().getPluginManager().getPlugin("DroxPerms");
            if (p != null) {
                this.API = p.getAPI();
                Permission_DroxPerms.log.info(String.format("[%s][Permission] %s hooked.", plugin.getDescription().getName(), "DroxPerms"));
                this.useOnlySubgroups = p.getConfig().getBoolean("Vault.useOnlySubgroups", true);
                Permission_DroxPerms.log.info(String.format("[%s][Permission] Vault.useOnlySubgroups: %s", plugin.getDescription().getName(), this.useOnlySubgroups));
            }
        }
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PermissionServerListener(), plugin);
    }
    
    @Override
    public String getName() {
        this.getClass();
        return "DroxPerms";
    }
    
    @Override
    public boolean isEnabled() {
        return true;
    }
    
    @Override
    public boolean hasSuperPermsCompat() {
        return true;
    }
    
    @Override
    public boolean playerHas(final String world, final String player, final String permission) {
        final Player p = this.plugin.getServer().getPlayer(player);
        return p != null && p.hasPermission(permission);
    }
    
    @Override
    public boolean playerAdd(final String world, final String player, final String permission) {
        return this.API.addPlayerPermission(player, world, permission);
    }
    
    @Override
    public boolean playerRemove(final String world, final String player, final String permission) {
        return this.API.removePlayerPermission(player, world, permission);
    }
    
    @Override
    public boolean groupHas(final String world, final String group, final String permission) {
        return false;
    }
    
    @Override
    public boolean groupAdd(final String world, final String group, final String permission) {
        return this.API.addGroupPermission(group, world, permission);
    }
    
    @Override
    public boolean groupRemove(final String world, final String group, final String permission) {
        return this.API.removeGroupPermission(group, world, permission);
    }
    
    @Override
    public boolean playerInGroup(final String world, final String player, final String group) {
        return this.API.getPlayerGroup(player).equalsIgnoreCase(group) || this.API.getPlayerSubgroups(player).contains(group);
    }
    
    @Override
    public boolean playerAddGroup(final String world, final String player, final String group) {
        if (this.useOnlySubgroups) {
            return this.API.addPlayerSubgroup(player, group);
        }
        if ("default".equalsIgnoreCase(this.API.getPlayerGroup(player))) {
            return this.API.setPlayerGroup(player, group);
        }
        return this.API.addPlayerSubgroup(player, group);
    }
    
    @Override
    public boolean playerRemoveGroup(final String world, final String player, final String group) {
        if (this.useOnlySubgroups) {
            return this.API.removePlayerSubgroup(player, group);
        }
        if (group.equalsIgnoreCase(this.API.getPlayerGroup(player))) {
            return this.API.setPlayerGroup(player, "default");
        }
        return this.API.removePlayerSubgroup(player, group);
    }
    
    @Override
    public String[] getPlayerGroups(final String world, final String player) {
        final ArrayList<String> array = this.API.getPlayerSubgroups(player);
        array.add(this.API.getPlayerGroup(player));
        return array.toArray(new String[0]);
    }
    
    @Override
    public String getPrimaryGroup(final String world, final String player) {
        return this.API.getPlayerGroup(player);
    }
    
    @Override
    public String[] getGroups() {
        return this.API.getGroupNames();
    }
    
    @Override
    public boolean hasGroupSupport() {
        return true;
    }
    
    public class PermissionServerListener implements Listener
    {
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (Permission_DroxPerms.this.API == null) {
                final Plugin permPlugin = event.getPlugin();
                if (permPlugin.getDescription().getName().equals("DroxPerms")) {
                    Permission_DroxPerms.this.API = ((DroxPerms)permPlugin).getAPI();
                    Permission_DroxPerms.log.info(String.format("[%s][Permission] %s hooked.", Permission_DroxPerms.this.plugin.getDescription().getName(), "DroxPerms"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (Permission_DroxPerms.this.API != null && event.getPlugin().getDescription().getName().equals("DroxPerms")) {
                Permission_DroxPerms.this.API = null;
                Permission_DroxPerms.log.info(String.format("[%s][Permission] %s un-hooked.", Permission_DroxPerms.this.plugin.getDescription().getName(), "DroxPerms"));
            }
        }
    }
}
