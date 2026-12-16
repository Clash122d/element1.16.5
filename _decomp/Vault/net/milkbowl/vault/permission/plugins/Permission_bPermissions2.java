// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.permission.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import java.util.logging.Logger;
import java.util.Iterator;
import java.util.Set;
import de.bananaco.bpermissions.api.Calculable;
import de.bananaco.bpermissions.api.WorldManager;
import java.util.HashSet;
import de.bananaco.bpermissions.api.ApiLayer;
import de.bananaco.bpermissions.api.CalculableType;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import net.milkbowl.vault.permission.Permission;

public class Permission_bPermissions2 extends Permission
{
    private final String name = "bPermissions2";
    private boolean hooked;
    
    public Permission_bPermissions2(final Plugin plugin) {
        this.hooked = false;
        this.plugin = plugin;
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PermissionServerListener(), plugin);
        if (!this.hooked) {
            final Plugin p = plugin.getServer().getPluginManager().getPlugin("bPermissions");
            if (p != null) {
                this.hooked = true;
                Permission_bPermissions2.log.info(String.format("[%s][Permission] %s hooked.", plugin.getDescription().getName(), "bPermissions2"));
            }
        }
    }
    
    @Override
    public String getName() {
        return "bPermissions2";
    }
    
    @Override
    public boolean isEnabled() {
        return this.hooked;
    }
    
    @Override
    public boolean has(final Player player, final String permission) {
        return this.playerHas(player.getWorld().getName(), player.getName(), permission);
    }
    
    @Override
    public boolean has(final String world, final String player, final String permission) {
        return this.playerHas(world, player, permission);
    }
    
    @Override
    public boolean has(final CommandSender sender, final String permission) {
        if (sender instanceof Player) {
            final Player player = (Player)sender;
            return this.has(player, permission);
        }
        return sender.hasPermission(permission);
    }
    
    @Override
    public boolean has(final World world, final String player, final String permission) {
        return this.playerHas(world.getName(), player, permission);
    }
    
    @Override
    public boolean playerHas(final String world, final String player, final String permission) {
        return ApiLayer.hasPermission(world, CalculableType.USER, player, permission);
    }
    
    @Override
    public boolean playerAdd(final String world, final String player, final String permission) {
        ApiLayer.addPermission(world, CalculableType.USER, player, de.bananaco.bpermissions.api.Permission.loadFromString(permission));
        return true;
    }
    
    @Override
    public boolean playerRemove(final String world, final String player, final String permission) {
        ApiLayer.removePermission(world, CalculableType.USER, player, permission);
        return true;
    }
    
    @Override
    public boolean groupHas(final String world, final String group, final String permission) {
        return ApiLayer.hasPermission(world, CalculableType.GROUP, group, permission);
    }
    
    @Override
    public boolean groupAdd(final String world, final String group, final String permission) {
        ApiLayer.addPermission(world, CalculableType.GROUP, group, de.bananaco.bpermissions.api.Permission.loadFromString(permission));
        return true;
    }
    
    @Override
    public boolean groupRemove(final String world, final String group, final String permission) {
        ApiLayer.removePermission(world, CalculableType.GROUP, group, permission);
        return true;
    }
    
    @Override
    public boolean playerInGroup(final String world, final String player, final String group) {
        return ApiLayer.hasGroup(world, CalculableType.USER, player, group);
    }
    
    @Override
    public boolean playerAddGroup(final String world, final String player, final String group) {
        ApiLayer.addGroup(world, CalculableType.USER, player, group);
        return true;
    }
    
    @Override
    public boolean playerRemoveGroup(final String world, final String player, final String group) {
        ApiLayer.removeGroup(world, CalculableType.USER, player, group);
        return true;
    }
    
    @Override
    public String[] getPlayerGroups(final String world, final String player) {
        return ApiLayer.getGroups(world, CalculableType.USER, player);
    }
    
    @Override
    public String getPrimaryGroup(final String world, final String player) {
        final String[] groups = this.getPlayerGroups(world, player);
        return (groups != null && groups.length > 0) ? groups[0] : null;
    }
    
    @Override
    public String[] getGroups() {
        String[] groups = null;
        final Set<String> gSet = new HashSet<String>();
        for (final de.bananaco.bpermissions.api.World world : WorldManager.getInstance().getAllWorlds()) {
            final Set<Calculable> gr = world.getAll(CalculableType.GROUP);
            for (final Calculable c : gr) {
                gSet.add(c.getNameLowerCase());
            }
        }
        groups = gSet.toArray(new String[gSet.size()]);
        return groups;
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
            if (!Permission_bPermissions2.this.hooked) {
                final Plugin p = event.getPlugin();
                if (p.getDescription().getName().equals("bPermissions")) {
                    Permission_bPermissions2.this.hooked = true;
                    Permission_bPermissions2.log.info(String.format("[%s][Permission] %s hooked.", Permission_bPermissions2.this.plugin.getDescription().getName(), "bPermissions2"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (Permission_bPermissions2.this.hooked && event.getPlugin().getDescription().getName().equals("bPermissions")) {
                Permission_bPermissions2.this.hooked = false;
                Permission_bPermissions2.log.info(String.format("[%s][Permission] %s un-hooked.", Permission_bPermissions2.this.plugin.getDescription().getName(), "bPermissions2"));
            }
        }
    }
}
