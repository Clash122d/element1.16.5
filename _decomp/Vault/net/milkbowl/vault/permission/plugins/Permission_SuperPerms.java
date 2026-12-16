// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.permission.plugins;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import net.milkbowl.vault.permission.Permission;

public class Permission_SuperPerms extends Permission
{
    private final String name = "SuperPerms";
    
    public Permission_SuperPerms(final Plugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public String getName() {
        return "SuperPerms";
    }
    
    @Override
    public boolean isEnabled() {
        return true;
    }
    
    @Override
    public boolean playerHas(final String world, final String player, final String permission) {
        final Player p = this.plugin.getServer().getPlayer(player);
        return p != null && p.hasPermission(permission);
    }
    
    @Override
    public boolean playerAdd(final String world, final String player, final String permission) {
        return false;
    }
    
    @Override
    public boolean playerRemove(final String world, final String player, final String permission) {
        return false;
    }
    
    @Override
    public boolean groupHas(final String world, final String group, final String permission) {
        throw new UnsupportedOperationException(this.getName() + " no group permissions.");
    }
    
    @Override
    public boolean groupAdd(final String world, final String group, final String permission) {
        throw new UnsupportedOperationException(this.getName() + " no group permissions.");
    }
    
    @Override
    public boolean groupRemove(final String world, final String group, final String permission) {
        throw new UnsupportedOperationException(this.getName() + " no group permissions.");
    }
    
    @Override
    public boolean playerInGroup(final String world, final String player, final String group) {
        return this.playerHas(world, player, "groups." + group);
    }
    
    @Override
    public boolean playerAddGroup(final String world, final String player, final String group) {
        throw new UnsupportedOperationException(this.getName() + " no group permissions.");
    }
    
    @Override
    public boolean playerRemoveGroup(final String world, final String player, final String group) {
        throw new UnsupportedOperationException(this.getName() + " no group permissions.");
    }
    
    @Override
    public String[] getPlayerGroups(final String world, final String player) {
        throw new UnsupportedOperationException(this.getName() + " no group permissions.");
    }
    
    @Override
    public String getPrimaryGroup(final String world, final String player) {
        throw new UnsupportedOperationException(this.getName() + " no group permissions.");
    }
    
    @Override
    public String[] getGroups() {
        return new String[0];
    }
    
    @Override
    public boolean hasSuperPermsCompat() {
        return true;
    }
    
    @Override
    public boolean hasGroupSupport() {
        return false;
    }
}
