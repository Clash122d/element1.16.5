// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.permission.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import java.util.logging.Logger;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import ru.simsonic.rscPermissions.rscpAPI;
import ru.simsonic.rscPermissions.MainPluginClass;
import org.bukkit.plugin.Plugin;
import net.milkbowl.vault.permission.Permission;

public class Permission_rscPermissions extends Permission
{
    private final Plugin vault;
    private MainPluginClass rscp;
    private rscpAPI rscpAPI;
    
    public Permission_rscPermissions(final Plugin plugin) {
        this.rscp = null;
        this.rscpAPI = null;
        this.vault = plugin;
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PermissionServerListener(this), this.vault);
        if (this.rscp == null) {
            final Plugin perms = plugin.getServer().getPluginManager().getPlugin("rscPermissions");
            if (perms != null && perms.isEnabled()) {
                this.rscp = (MainPluginClass)perms;
                this.rscpAPI = this.rscp.API;
                plugin.getLogger().info(String.format("[%s][Permission] %s hooked.", plugin.getDescription().getName(), "rscPermissions"));
            }
        }
    }
    
    @Override
    public String getName() {
        return "rscPermissions";
    }
    
    @Override
    public boolean isEnabled() {
        return this.rscpAPI != null && this.rscpAPI.isEnabled();
    }
    
    @Override
    public boolean hasSuperPermsCompat() {
        return this.rscpAPI.hasSuperPermsCompat();
    }
    
    @Override
    public boolean hasGroupSupport() {
        return this.rscpAPI.hasGroupSupport();
    }
    
    @Override
    public boolean playerHas(final String world, final String player, final String permission) {
        return this.rscpAPI.playerHas(world, player, permission);
    }
    
    @Override
    public boolean playerAdd(final String world, final String player, final String permission) {
        return this.rscpAPI.playerAdd(world, player, permission);
    }
    
    @Override
    public boolean playerRemove(final String world, final String player, final String permission) {
        return this.rscpAPI.playerRemove(world, player, permission);
    }
    
    @Override
    public boolean groupHas(final String world, final String group, final String permission) {
        return this.rscpAPI.groupHas(world, group, permission);
    }
    
    @Override
    public boolean groupAdd(final String world, final String group, final String permission) {
        return this.rscpAPI.groupAdd(world, group, permission);
    }
    
    @Override
    public boolean groupRemove(final String world, final String group, final String permission) {
        return this.rscpAPI.groupRemove(world, group, permission);
    }
    
    @Override
    public boolean playerInGroup(final String world, final String player, final String group) {
        return this.rscpAPI.playerInGroup(world, player, group);
    }
    
    @Override
    public boolean playerAddGroup(final String world, final String player, final String group) {
        return this.rscpAPI.playerAddGroup(world, player, group);
    }
    
    @Override
    public boolean playerRemoveGroup(final String world, final String player, final String group) {
        return this.rscpAPI.playerRemoveGroup(world, player, group);
    }
    
    @Override
    public String[] getPlayerGroups(final String world, final String player) {
        return this.rscpAPI.getPlayerGroups(world, player);
    }
    
    @Override
    public String getPrimaryGroup(final String world, final String player) {
        return this.rscpAPI.getPrimaryGroup(world, player);
    }
    
    @Override
    public String[] getGroups() {
        return this.rscpAPI.getGroups();
    }
    
    private class PermissionServerListener implements Listener
    {
        private final Permission_rscPermissions bridge;
        
        public PermissionServerListener(final Permission_rscPermissions bridge) {
            this.bridge = bridge;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.bridge.rscp == null) {
                final Plugin plugin = event.getPlugin();
                if (plugin.getDescription().getName().equals("rscPermissions")) {
                    this.bridge.rscp = (MainPluginClass)plugin;
                    this.bridge.rscpAPI = this.bridge.rscp.API;
                    Permission_rscPermissions.log.info(String.format("[%s][Permission] %s hooked.", Permission_rscPermissions.this.vault.getDescription().getName(), "rscPermissions"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.bridge.rscpAPI != null && event.getPlugin().getDescription().getName().equals(this.bridge.rscpAPI.getName())) {
                this.bridge.rscpAPI = null;
                this.bridge.rscp = null;
                Permission_rscPermissions.log.info(String.format("[%s][Permission] %s un-hooked.", Permission_rscPermissions.this.vault.getDescription().getName(), "rscPermissions"));
            }
        }
    }
}
