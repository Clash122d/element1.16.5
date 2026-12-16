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
import org.bukkit.entity.Player;
import ru.tehkode.permissions.PermissionGroup;
import ru.tehkode.permissions.PermissionUser;
import org.bukkit.OfflinePlayer;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import ru.tehkode.permissions.bukkit.PermissionsEx;
import net.milkbowl.vault.permission.Permission;

public class Permission_PermissionsEx extends Permission
{
    private final String name = "PermissionsEx";
    private PermissionsEx permission;
    
    public Permission_PermissionsEx(final Plugin plugin) {
        this.permission = null;
        this.plugin = plugin;
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new PermissionServerListener(this), plugin);
        if (this.permission == null) {
            final Plugin perms = plugin.getServer().getPluginManager().getPlugin("PermissionsEx");
            if (perms != null && perms.isEnabled()) {
                try {
                    if (Double.valueOf(perms.getDescription().getVersion()) < 1.16) {
                        Permission_PermissionsEx.log.info(String.format("[%s][Permission] %s below 1.16 is not compatible with Vault! Falling back to SuperPerms only mode. PLEASE UPDATE!", plugin.getDescription().getName(), "PermissionsEx"));
                    }
                }
                catch (final NumberFormatException ex) {}
                this.permission = (PermissionsEx)perms;
                Permission_PermissionsEx.log.info(String.format("[%s][Permission] %s hooked.", plugin.getDescription().getName(), "PermissionsEx"));
            }
        }
    }
    
    @Override
    public boolean isEnabled() {
        return this.permission != null && this.permission.isEnabled();
    }
    
    @Override
    public String getName() {
        return "PermissionsEx";
    }
    
    @Override
    public boolean playerInGroup(final String worldName, final OfflinePlayer op, final String groupName) {
        final PermissionUser user = this.getUser(op);
        return user != null && user.inGroup(groupName, worldName);
    }
    
    @Override
    public boolean playerInGroup(final String worldName, final String playerName, final String groupName) {
        return PermissionsEx.getPermissionManager().getUser(playerName).inGroup(groupName, worldName);
    }
    
    @Override
    public boolean playerAddGroup(final String worldName, final OfflinePlayer op, final String groupName) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        final PermissionUser user = this.getUser(op);
        if (group == null || user == null) {
            return false;
        }
        user.addGroup(groupName, worldName);
        return true;
    }
    
    @Override
    public boolean playerAddGroup(final String worldName, final String playerName, final String groupName) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        final PermissionUser user = PermissionsEx.getPermissionManager().getUser(playerName);
        if (group == null || user == null) {
            return false;
        }
        user.addGroup(groupName, worldName);
        return true;
    }
    
    @Override
    public boolean playerRemoveGroup(final String worldName, final OfflinePlayer op, final String groupName) {
        final PermissionUser user = this.getUser(op);
        user.removeGroup(groupName, worldName);
        return true;
    }
    
    @Override
    public boolean playerRemoveGroup(final String worldName, final String playerName, final String groupName) {
        PermissionsEx.getPermissionManager().getUser(playerName).removeGroup(groupName, worldName);
        return true;
    }
    
    @Override
    public boolean playerAdd(final String worldName, final OfflinePlayer op, final String permission) {
        final PermissionUser user = this.getUser(op);
        if (user == null) {
            return false;
        }
        user.addPermission(permission, worldName);
        return true;
    }
    
    @Override
    public boolean playerAdd(final String worldName, final String playerName, final String permission) {
        final PermissionUser user = this.getUser(playerName);
        if (user == null) {
            return false;
        }
        user.addPermission(permission, worldName);
        return true;
    }
    
    @Override
    public boolean playerRemove(final String worldName, final OfflinePlayer op, final String permission) {
        final PermissionUser user = this.getUser(op);
        if (user == null) {
            return false;
        }
        user.removePermission(permission, worldName);
        return true;
    }
    
    @Override
    public boolean playerRemove(final String worldName, final String playerName, final String permission) {
        final PermissionUser user = this.getUser(playerName);
        if (user == null) {
            return false;
        }
        user.removePermission(permission, worldName);
        return true;
    }
    
    @Override
    public boolean groupAdd(final String worldName, final String groupName, final String permission) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        if (group == null) {
            return false;
        }
        group.addPermission(permission, worldName);
        return true;
    }
    
    @Override
    public boolean groupRemove(final String worldName, final String groupName, final String permission) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        if (group == null) {
            return false;
        }
        group.removePermission(permission, worldName);
        return true;
    }
    
    @Override
    public boolean groupHas(final String worldName, final String groupName, final String permission) {
        final PermissionGroup group = PermissionsEx.getPermissionManager().getGroup(groupName);
        return group != null && group.has(permission, worldName);
    }
    
    private PermissionUser getUser(final OfflinePlayer op) {
        return PermissionsEx.getPermissionManager().getUser(op.getUniqueId());
    }
    
    private PermissionUser getUser(final String playerName) {
        return PermissionsEx.getPermissionManager().getUser(playerName);
    }
    
    @Override
    public String[] getPlayerGroups(final String world, final OfflinePlayer op) {
        final PermissionUser user = this.getUser(op);
        return (String[])((user == null) ? null : ((String[])user.getParentIdentifiers(world).toArray(new String[0])));
    }
    
    @Override
    public String[] getPlayerGroups(final String world, final String playerName) {
        final PermissionUser user = this.getUser(playerName);
        return (String[])((user == null) ? null : ((String[])user.getParentIdentifiers(world).toArray(new String[0])));
    }
    
    @Override
    public String getPrimaryGroup(final String world, final OfflinePlayer op) {
        final PermissionUser user = this.getUser(op);
        if (user == null) {
            return null;
        }
        if (user.getParentIdentifiers(world).size() > 0) {
            return user.getParentIdentifiers(world).get(0);
        }
        return null;
    }
    
    @Override
    public String getPrimaryGroup(final String world, final String playerName) {
        final PermissionUser user = PermissionsEx.getPermissionManager().getUser(playerName);
        if (user == null) {
            return null;
        }
        if (user.getParentIdentifiers(world).size() > 0) {
            return user.getParentIdentifiers(world).get(0);
        }
        return null;
    }
    
    @Override
    public boolean playerHas(final String worldName, final OfflinePlayer op, final String permission) {
        final PermissionUser user = this.getUser(op);
        return user != null && user.has(permission, worldName);
    }
    
    @Override
    public boolean playerHas(final String worldName, final String playerName, final String permission) {
        final PermissionUser user = this.getUser(playerName);
        return user != null && user.has(permission, worldName);
    }
    
    @Override
    public boolean playerAddTransient(final String worldName, final Player player, final String permission) {
        final PermissionUser pPlayer = this.getUser((OfflinePlayer)player);
        if (pPlayer != null) {
            pPlayer.addTimedPermission(permission, worldName, 0);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean playerAddTransient(final Player player, final String permission) {
        return this.playerAddTransient(null, player, permission);
    }
    
    @Override
    public boolean playerRemoveTransient(final Player player, final String permission) {
        return this.playerRemoveTransient(null, player, permission);
    }
    
    @Override
    public boolean playerRemoveTransient(final String worldName, final Player player, final String permission) {
        final PermissionUser pPlayer = this.getUser((OfflinePlayer)player);
        if (pPlayer != null) {
            pPlayer.removeTimedPermission(permission, worldName);
            return true;
        }
        return false;
    }
    
    @Override
    public String[] getGroups() {
        final List<PermissionGroup> groups = PermissionsEx.getPermissionManager().getGroupList();
        if (groups == null || groups.isEmpty()) {
            return null;
        }
        final String[] groupNames = new String[groups.size()];
        for (int i = 0; i < groups.size(); ++i) {
            groupNames[i] = groups.get(i).getName();
        }
        return groupNames;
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
        Permission_PermissionsEx permission;
        
        public PermissionServerListener(final Permission_PermissionsEx permission) {
            this.permission = null;
            this.permission = permission;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.permission.permission == null) {
                final Plugin perms = event.getPlugin();
                if (perms.getDescription().getName().equals("PermissionsEx")) {
                    try {
                        if (Double.valueOf(perms.getDescription().getVersion()) < 1.16) {
                            Permission_PermissionsEx.log.info(String.format("[%s][Permission] %s below 1.16 is not compatible with Vault! Falling back to SuperPerms only mode. PLEASE UPDATE!", Permission_PermissionsEx.this.plugin.getDescription().getName(), "PermissionsEx"));
                            return;
                        }
                    }
                    catch (final NumberFormatException ex) {}
                    this.permission.permission = (PermissionsEx)perms;
                    Permission_PermissionsEx.log.info(String.format("[%s][Permission] %s hooked.", Permission_PermissionsEx.this.plugin.getDescription().getName(), "PermissionsEx"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.permission.permission != null && event.getPlugin().getDescription().getName().equals("PermissionsEx")) {
                this.permission.permission = null;
                Permission_PermissionsEx.log.info(String.format("[%s][Permission] %s un-hooked.", Permission_PermissionsEx.this.plugin.getDescription().getName(), "PermissionsEx"));
            }
        }
    }
}
