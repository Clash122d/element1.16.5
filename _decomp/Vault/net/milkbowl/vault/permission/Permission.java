// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.permission;

import org.bukkit.permissions.PermissionAttachment;
import java.util.Iterator;
import org.bukkit.permissions.PermissionAttachmentInfo;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;

public abstract class Permission
{
    protected static final Logger log;
    protected Plugin plugin;
    
    public Permission() {
        this.plugin = null;
    }
    
    public abstract String getName();
    
    public abstract boolean isEnabled();
    
    public abstract boolean hasSuperPermsCompat();
    
    @Deprecated
    public boolean has(final String world, final String player, final String permission) {
        if (world == null) {
            return this.playerHas((String)null, player, permission);
        }
        return this.playerHas(world, player, permission);
    }
    
    @Deprecated
    public boolean has(final World world, final String player, final String permission) {
        if (world == null) {
            return this.playerHas((String)null, player, permission);
        }
        return this.playerHas(world.getName(), player, permission);
    }
    
    public boolean has(final CommandSender sender, final String permission) {
        return sender.hasPermission(permission);
    }
    
    public boolean has(final Player player, final String permission) {
        return player.hasPermission(permission);
    }
    
    @Deprecated
    public abstract boolean playerHas(final String p0, final String p1, final String p2);
    
    @Deprecated
    public boolean playerHas(final World world, final String player, final String permission) {
        if (world == null) {
            return this.playerHas((String)null, player, permission);
        }
        return this.playerHas(world.getName(), player, permission);
    }
    
    public boolean playerHas(final String world, final OfflinePlayer player, final String permission) {
        if (world == null) {
            return this.has((String)null, player.getName(), permission);
        }
        return this.has(world, player.getName(), permission);
    }
    
    public boolean playerHas(final Player player, final String permission) {
        return this.has(player, permission);
    }
    
    @Deprecated
    public abstract boolean playerAdd(final String p0, final String p1, final String p2);
    
    @Deprecated
    public boolean playerAdd(final World world, final String player, final String permission) {
        if (world == null) {
            return this.playerAdd((String)null, player, permission);
        }
        return this.playerAdd(world.getName(), player, permission);
    }
    
    public boolean playerAdd(final String world, final OfflinePlayer player, final String permission) {
        if (world == null) {
            return this.playerAdd((String)null, player.getName(), permission);
        }
        return this.playerAdd(world, player.getName(), permission);
    }
    
    public boolean playerAdd(final Player player, final String permission) {
        return this.playerAdd(player.getWorld().getName(), (OfflinePlayer)player, permission);
    }
    
    public boolean playerAddTransient(final OfflinePlayer player, final String permission) throws UnsupportedOperationException {
        if (player.isOnline()) {
            return this.playerAddTransient((Player)player, permission);
        }
        throw new UnsupportedOperationException(this.getName() + " does not support offline player transient permissions!");
    }
    
    public boolean playerAddTransient(final Player player, final String permission) {
        for (final PermissionAttachmentInfo paInfo : player.getEffectivePermissions()) {
            if (paInfo.getAttachment() != null && paInfo.getAttachment().getPlugin().equals(this.plugin)) {
                paInfo.getAttachment().setPermission(permission, true);
                return true;
            }
        }
        final PermissionAttachment attach = player.addAttachment(this.plugin);
        attach.setPermission(permission, true);
        return true;
    }
    
    public boolean playerAddTransient(final String worldName, final OfflinePlayer player, final String permission) {
        return this.playerAddTransient(player, permission);
    }
    
    public boolean playerAddTransient(final String worldName, final Player player, final String permission) {
        return this.playerAddTransient(player, permission);
    }
    
    public boolean playerRemoveTransient(final String worldName, final OfflinePlayer player, final String permission) {
        return this.playerRemoveTransient(player, permission);
    }
    
    public boolean playerRemoveTransient(final String worldName, final Player player, final String permission) {
        return this.playerRemoveTransient((OfflinePlayer)player, permission);
    }
    
    @Deprecated
    public abstract boolean playerRemove(final String p0, final String p1, final String p2);
    
    public boolean playerRemove(final String world, final OfflinePlayer player, final String permission) {
        if (world == null) {
            return this.playerRemove((String)null, player.getName(), permission);
        }
        return this.playerRemove(world, player.getName(), permission);
    }
    
    @Deprecated
    public boolean playerRemove(final World world, final String player, final String permission) {
        if (world == null) {
            return this.playerRemove((String)null, player, permission);
        }
        return this.playerRemove(world.getName(), player, permission);
    }
    
    public boolean playerRemove(final Player player, final String permission) {
        return this.playerRemove(player.getWorld().getName(), (OfflinePlayer)player, permission);
    }
    
    public boolean playerRemoveTransient(final OfflinePlayer player, final String permission) {
        return player.isOnline() && this.playerRemoveTransient((Player)player, permission);
    }
    
    public boolean playerRemoveTransient(final Player player, final String permission) {
        for (final PermissionAttachmentInfo paInfo : player.getEffectivePermissions()) {
            if (paInfo.getAttachment() != null && paInfo.getAttachment().getPlugin().equals(this.plugin)) {
                paInfo.getAttachment().unsetPermission(permission);
                return true;
            }
        }
        return false;
    }
    
    public abstract boolean groupHas(final String p0, final String p1, final String p2);
    
    public boolean groupHas(final World world, final String group, final String permission) {
        if (world == null) {
            return this.groupHas((String)null, group, permission);
        }
        return this.groupHas(world.getName(), group, permission);
    }
    
    public abstract boolean groupAdd(final String p0, final String p1, final String p2);
    
    public boolean groupAdd(final World world, final String group, final String permission) {
        if (world == null) {
            return this.groupAdd((String)null, group, permission);
        }
        return this.groupAdd(world.getName(), group, permission);
    }
    
    public abstract boolean groupRemove(final String p0, final String p1, final String p2);
    
    public boolean groupRemove(final World world, final String group, final String permission) {
        if (world == null) {
            return this.groupRemove((String)null, group, permission);
        }
        return this.groupRemove(world.getName(), group, permission);
    }
    
    @Deprecated
    public abstract boolean playerInGroup(final String p0, final String p1, final String p2);
    
    @Deprecated
    public boolean playerInGroup(final World world, final String player, final String group) {
        if (world == null) {
            return this.playerInGroup((String)null, player, group);
        }
        return this.playerInGroup(world.getName(), player, group);
    }
    
    public boolean playerInGroup(final String world, final OfflinePlayer player, final String group) {
        if (world == null) {
            return this.playerInGroup((String)null, player.getName(), group);
        }
        return this.playerInGroup(world, player.getName(), group);
    }
    
    public boolean playerInGroup(final Player player, final String group) {
        return this.playerInGroup(player.getWorld().getName(), (OfflinePlayer)player, group);
    }
    
    @Deprecated
    public abstract boolean playerAddGroup(final String p0, final String p1, final String p2);
    
    @Deprecated
    public boolean playerAddGroup(final World world, final String player, final String group) {
        if (world == null) {
            return this.playerAddGroup((String)null, player, group);
        }
        return this.playerAddGroup(world.getName(), player, group);
    }
    
    public boolean playerAddGroup(final String world, final OfflinePlayer player, final String group) {
        if (world == null) {
            return this.playerAddGroup((String)null, player.getName(), group);
        }
        return this.playerAddGroup(world, player.getName(), group);
    }
    
    public boolean playerAddGroup(final Player player, final String group) {
        return this.playerAddGroup(player.getWorld().getName(), (OfflinePlayer)player, group);
    }
    
    @Deprecated
    public abstract boolean playerRemoveGroup(final String p0, final String p1, final String p2);
    
    @Deprecated
    public boolean playerRemoveGroup(final World world, final String player, final String group) {
        if (world == null) {
            return this.playerRemoveGroup((String)null, player, group);
        }
        return this.playerRemoveGroup(world.getName(), player, group);
    }
    
    public boolean playerRemoveGroup(final String world, final OfflinePlayer player, final String group) {
        if (world == null) {
            return this.playerRemoveGroup((String)null, player.getName(), group);
        }
        return this.playerRemoveGroup(world, player.getName(), group);
    }
    
    public boolean playerRemoveGroup(final Player player, final String group) {
        return this.playerRemoveGroup(player.getWorld().getName(), (OfflinePlayer)player, group);
    }
    
    @Deprecated
    public abstract String[] getPlayerGroups(final String p0, final String p1);
    
    @Deprecated
    public String[] getPlayerGroups(final World world, final String player) {
        if (world == null) {
            return this.getPlayerGroups((String)null, player);
        }
        return this.getPlayerGroups(world.getName(), player);
    }
    
    public String[] getPlayerGroups(final String world, final OfflinePlayer player) {
        return this.getPlayerGroups(world, player.getName());
    }
    
    public String[] getPlayerGroups(final Player player) {
        return this.getPlayerGroups(player.getWorld().getName(), (OfflinePlayer)player);
    }
    
    @Deprecated
    public abstract String getPrimaryGroup(final String p0, final String p1);
    
    @Deprecated
    public String getPrimaryGroup(final World world, final String player) {
        if (world == null) {
            return this.getPrimaryGroup((String)null, player);
        }
        return this.getPrimaryGroup(world.getName(), player);
    }
    
    public String getPrimaryGroup(final String world, final OfflinePlayer player) {
        return this.getPrimaryGroup(world, player.getName());
    }
    
    public String getPrimaryGroup(final Player player) {
        return this.getPrimaryGroup(player.getWorld().getName(), (OfflinePlayer)player);
    }
    
    public abstract String[] getGroups();
    
    public abstract boolean hasGroupSupport();
    
    static {
        log = Logger.getLogger("Minecraft");
    }
}
