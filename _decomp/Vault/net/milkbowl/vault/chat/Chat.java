// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.chat;

import org.bukkit.entity.Player;
import org.bukkit.World;
import org.bukkit.OfflinePlayer;
import net.milkbowl.vault.permission.Permission;

public abstract class Chat
{
    private Permission perms;
    
    public Chat(final Permission perms) {
        this.perms = perms;
    }
    
    public abstract String getName();
    
    public abstract boolean isEnabled();
    
    @Deprecated
    public abstract String getPlayerPrefix(final String p0, final String p1);
    
    public String getPlayerPrefix(final String world, final OfflinePlayer player) {
        return this.getPlayerPrefix(world, player.getName());
    }
    
    @Deprecated
    public String getPlayerPrefix(final World world, final String player) {
        return this.getPlayerPrefix(world.getName(), player);
    }
    
    public String getPlayerPrefix(final Player player) {
        return this.getPlayerPrefix(player.getWorld().getName(), (OfflinePlayer)player);
    }
    
    @Deprecated
    public abstract void setPlayerPrefix(final String p0, final String p1, final String p2);
    
    public void setPlayerPrefix(final String world, final OfflinePlayer player, final String prefix) {
        this.setPlayerPrefix(world, player.getName(), prefix);
    }
    
    @Deprecated
    public void setPlayerPrefix(final World world, final String player, final String prefix) {
        this.setPlayerPrefix(world.getName(), player, prefix);
    }
    
    public void setPlayerPrefix(final Player player, final String prefix) {
        this.setPlayerPrefix(player.getWorld().getName(), (OfflinePlayer)player, prefix);
    }
    
    @Deprecated
    public abstract String getPlayerSuffix(final String p0, final String p1);
    
    public String getPlayerSuffix(final String world, final OfflinePlayer player) {
        return this.getPlayerSuffix(world, player.getName());
    }
    
    @Deprecated
    public String getPlayerSuffix(final World world, final String player) {
        return this.getPlayerSuffix(world.getName(), player);
    }
    
    public String getPlayerSuffix(final Player player) {
        return this.getPlayerSuffix(player.getWorld().getName(), (OfflinePlayer)player);
    }
    
    @Deprecated
    public abstract void setPlayerSuffix(final String p0, final String p1, final String p2);
    
    public void setPlayerSuffix(final String world, final OfflinePlayer player, final String suffix) {
        this.setPlayerSuffix(world, player.getName(), suffix);
    }
    
    @Deprecated
    public void setPlayerSuffix(final World world, final String player, final String suffix) {
        this.setPlayerSuffix(world.getName(), player, suffix);
    }
    
    public void setPlayerSuffix(final Player player, final String suffix) {
        this.setPlayerSuffix(player.getWorld().getName(), (OfflinePlayer)player, suffix);
    }
    
    public abstract String getGroupPrefix(final String p0, final String p1);
    
    public String getGroupPrefix(final World world, final String group) {
        return this.getGroupPrefix(world.getName(), group);
    }
    
    public abstract void setGroupPrefix(final String p0, final String p1, final String p2);
    
    public void setGroupPrefix(final World world, final String group, final String prefix) {
        this.setGroupPrefix(world.getName(), group, prefix);
    }
    
    public abstract String getGroupSuffix(final String p0, final String p1);
    
    public String getGroupSuffix(final World world, final String group) {
        return this.getGroupSuffix(world.getName(), group);
    }
    
    public abstract void setGroupSuffix(final String p0, final String p1, final String p2);
    
    public void setGroupSuffix(final World world, final String group, final String suffix) {
        this.setGroupSuffix(world.getName(), group, suffix);
    }
    
    public int getPlayerInfoInteger(final String world, final OfflinePlayer player, final String node, final int defaultValue) {
        return this.getPlayerInfoInteger(world, player.getName(), node, defaultValue);
    }
    
    @Deprecated
    public abstract int getPlayerInfoInteger(final String p0, final String p1, final String p2, final int p3);
    
    @Deprecated
    public int getPlayerInfoInteger(final World world, final String player, final String node, final int defaultValue) {
        return this.getPlayerInfoInteger(world.getName(), player, node, defaultValue);
    }
    
    public int getPlayerInfoInteger(final Player player, final String node, final int defaultValue) {
        return this.getPlayerInfoInteger(player.getWorld().getName(), (OfflinePlayer)player, node, defaultValue);
    }
    
    public void setPlayerInfoInteger(final String world, final OfflinePlayer player, final String node, final int value) {
        this.setPlayerInfoInteger(world, player.getName(), node, value);
    }
    
    @Deprecated
    public abstract void setPlayerInfoInteger(final String p0, final String p1, final String p2, final int p3);
    
    @Deprecated
    public void setPlayerInfoInteger(final World world, final String player, final String node, final int value) {
        this.setPlayerInfoInteger(world.getName(), player, node, value);
    }
    
    public void setPlayerInfoInteger(final Player player, final String node, final int value) {
        this.setPlayerInfoInteger(player.getWorld().getName(), (OfflinePlayer)player, node, value);
    }
    
    public abstract int getGroupInfoInteger(final String p0, final String p1, final String p2, final int p3);
    
    public int getGroupInfoInteger(final World world, final String group, final String node, final int defaultValue) {
        return this.getGroupInfoInteger(world.getName(), group, node, defaultValue);
    }
    
    public abstract void setGroupInfoInteger(final String p0, final String p1, final String p2, final int p3);
    
    public void setGroupInfoInteger(final World world, final String group, final String node, final int value) {
        this.setGroupInfoInteger(world.getName(), group, node, value);
    }
    
    public double getPlayerInfoDouble(final String world, final OfflinePlayer player, final String node, final double defaultValue) {
        return this.getPlayerInfoDouble(world, player.getName(), node, defaultValue);
    }
    
    @Deprecated
    public abstract double getPlayerInfoDouble(final String p0, final String p1, final String p2, final double p3);
    
    @Deprecated
    public double getPlayerInfoDouble(final World world, final String player, final String node, final double defaultValue) {
        return this.getPlayerInfoDouble(world.getName(), player, node, defaultValue);
    }
    
    public double getPlayerInfoDouble(final Player player, final String node, final double defaultValue) {
        return this.getPlayerInfoDouble(player.getWorld().getName(), (OfflinePlayer)player, node, defaultValue);
    }
    
    public void setPlayerInfoDouble(final String world, final OfflinePlayer player, final String node, final double value) {
        this.setPlayerInfoDouble(world, player.getName(), node, value);
    }
    
    @Deprecated
    public abstract void setPlayerInfoDouble(final String p0, final String p1, final String p2, final double p3);
    
    @Deprecated
    public void setPlayerInfoDouble(final World world, final String player, final String node, final double value) {
        this.setPlayerInfoDouble(world.getName(), player, node, value);
    }
    
    public void setPlayerInfoDouble(final Player player, final String node, final double value) {
        this.setPlayerInfoDouble(player.getWorld().getName(), (OfflinePlayer)player, node, value);
    }
    
    public abstract double getGroupInfoDouble(final String p0, final String p1, final String p2, final double p3);
    
    public double getGroupInfoDouble(final World world, final String group, final String node, final double defaultValue) {
        return this.getGroupInfoDouble(world.getName(), group, node, defaultValue);
    }
    
    public abstract void setGroupInfoDouble(final String p0, final String p1, final String p2, final double p3);
    
    public void setGroupInfoDouble(final World world, final String group, final String node, final double value) {
        this.setGroupInfoDouble(world.getName(), group, node, value);
    }
    
    public boolean getPlayerInfoBoolean(final String world, final OfflinePlayer player, final String node, final boolean defaultValue) {
        return this.getPlayerInfoBoolean(world, player.getName(), node, defaultValue);
    }
    
    @Deprecated
    public abstract boolean getPlayerInfoBoolean(final String p0, final String p1, final String p2, final boolean p3);
    
    @Deprecated
    public boolean getPlayerInfoBoolean(final World world, final String player, final String node, final boolean defaultValue) {
        return this.getPlayerInfoBoolean(world.getName(), player, node, defaultValue);
    }
    
    public boolean getPlayerInfoBoolean(final Player player, final String node, final boolean defaultValue) {
        return this.getPlayerInfoBoolean(player.getWorld().getName(), (OfflinePlayer)player, node, defaultValue);
    }
    
    public void setPlayerInfoBoolean(final String world, final OfflinePlayer player, final String node, final boolean value) {
        this.setPlayerInfoBoolean(world, player.getName(), node, value);
    }
    
    @Deprecated
    public abstract void setPlayerInfoBoolean(final String p0, final String p1, final String p2, final boolean p3);
    
    @Deprecated
    public void setPlayerInfoBoolean(final World world, final String player, final String node, final boolean value) {
        this.setPlayerInfoBoolean(world.getName(), player, node, value);
    }
    
    public void setPlayerInfoBoolean(final Player player, final String node, final boolean value) {
        this.setPlayerInfoBoolean(player.getWorld().getName(), (OfflinePlayer)player, node, value);
    }
    
    public abstract boolean getGroupInfoBoolean(final String p0, final String p1, final String p2, final boolean p3);
    
    public boolean getGroupInfoBoolean(final World world, final String group, final String node, final boolean defaultValue) {
        return this.getGroupInfoBoolean(world.getName(), group, node, defaultValue);
    }
    
    public abstract void setGroupInfoBoolean(final String p0, final String p1, final String p2, final boolean p3);
    
    public void setGroupInfoBoolean(final World world, final String group, final String node, final boolean value) {
        this.setGroupInfoBoolean(world.getName(), group, node, value);
    }
    
    public String getPlayerInfoString(final String world, final OfflinePlayer player, final String node, final String defaultValue) {
        return this.getPlayerInfoString(world, player.getName(), node, defaultValue);
    }
    
    @Deprecated
    public abstract String getPlayerInfoString(final String p0, final String p1, final String p2, final String p3);
    
    @Deprecated
    public String getPlayerInfoString(final World world, final String player, final String node, final String defaultValue) {
        return this.getPlayerInfoString(world.getName(), player, node, defaultValue);
    }
    
    public String getPlayerInfoString(final Player player, final String node, final String defaultValue) {
        return this.getPlayerInfoString(player.getWorld().getName(), (OfflinePlayer)player, node, defaultValue);
    }
    
    public void setPlayerInfoString(final String world, final OfflinePlayer player, final String node, final String value) {
        this.setPlayerInfoString(world, player.getName(), node, value);
    }
    
    @Deprecated
    public abstract void setPlayerInfoString(final String p0, final String p1, final String p2, final String p3);
    
    @Deprecated
    public void setPlayerInfoString(final World world, final String player, final String node, final String value) {
        this.setPlayerInfoString(world.getName(), player, node, value);
    }
    
    public void setPlayerInfoString(final Player player, final String node, final String value) {
        this.setPlayerInfoString(player.getWorld().getName(), (OfflinePlayer)player, node, value);
    }
    
    public abstract String getGroupInfoString(final String p0, final String p1, final String p2, final String p3);
    
    public String getGroupInfoString(final World world, final String group, final String node, final String defaultValue) {
        return this.getGroupInfoString(world.getName(), group, node, defaultValue);
    }
    
    public abstract void setGroupInfoString(final String p0, final String p1, final String p2, final String p3);
    
    public void setGroupInfoString(final World world, final String group, final String node, final String value) {
        this.setGroupInfoString(world.getName(), group, node, value);
    }
    
    public boolean playerInGroup(final String world, final OfflinePlayer player, final String group) {
        return this.perms.playerInGroup(world, player, group);
    }
    
    @Deprecated
    public boolean playerInGroup(final String world, final String player, final String group) {
        return this.perms.playerInGroup(world, player, group);
    }
    
    @Deprecated
    public boolean playerInGroup(final World world, final String player, final String group) {
        return this.playerInGroup(world.getName(), player, group);
    }
    
    public boolean playerInGroup(final Player player, final String group) {
        return this.playerInGroup(player.getWorld().getName(), (OfflinePlayer)player, group);
    }
    
    public String[] getPlayerGroups(final String world, final OfflinePlayer player) {
        return this.perms.getPlayerGroups(world, player);
    }
    
    @Deprecated
    public String[] getPlayerGroups(final String world, final String player) {
        return this.perms.getPlayerGroups(world, player);
    }
    
    @Deprecated
    public String[] getPlayerGroups(final World world, final String player) {
        return this.getPlayerGroups(world.getName(), player);
    }
    
    public String[] getPlayerGroups(final Player player) {
        return this.getPlayerGroups(player.getWorld().getName(), (OfflinePlayer)player);
    }
    
    public String getPrimaryGroup(final String world, final OfflinePlayer player) {
        return this.perms.getPrimaryGroup(world, player);
    }
    
    @Deprecated
    public String getPrimaryGroup(final String world, final String player) {
        return this.perms.getPrimaryGroup(world, player);
    }
    
    @Deprecated
    public String getPrimaryGroup(final World world, final String player) {
        return this.getPrimaryGroup(world.getName(), player);
    }
    
    public String getPrimaryGroup(final Player player) {
        return this.getPrimaryGroup(player.getWorld().getName(), (OfflinePlayer)player);
    }
    
    public String[] getGroups() {
        return this.perms.getGroups();
    }
}
