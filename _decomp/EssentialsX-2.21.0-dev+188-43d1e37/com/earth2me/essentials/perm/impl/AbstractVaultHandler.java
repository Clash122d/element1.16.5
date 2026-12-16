// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.perm.impl;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.entity.Player;
import java.util.Arrays;
import java.util.List;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import net.milkbowl.vault.chat.Chat;
import net.milkbowl.vault.permission.Permission;

public abstract class AbstractVaultHandler extends SuperpermsHandler
{
    protected static Permission perms;
    protected static Chat chat;
    
    private boolean setupProviders() {
        try {
            Class.forName("net.milkbowl.vault.permission.Permission");
            Class.forName("net.milkbowl.vault.chat.Chat");
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
        final RegisteredServiceProvider<Permission> permsProvider = (RegisteredServiceProvider<Permission>)Bukkit.getServer().getServicesManager().getRegistration((Class)Permission.class);
        final RegisteredServiceProvider<Chat> chatProvider = (RegisteredServiceProvider<Chat>)Bukkit.getServer().getServicesManager().getRegistration((Class)Chat.class);
        if (permsProvider == null || chatProvider == null) {
            return false;
        }
        AbstractVaultHandler.perms = (Permission)permsProvider.getProvider();
        AbstractVaultHandler.chat = (Chat)chatProvider.getProvider();
        return AbstractVaultHandler.perms != null && AbstractVaultHandler.chat != null;
    }
    
    @Override
    public String getGroup(final OfflinePlayer base) {
        if (base.isOnline()) {
            return AbstractVaultHandler.perms.getPrimaryGroup(base.getPlayer());
        }
        return AbstractVaultHandler.perms.getPrimaryGroup((String)null, base);
    }
    
    @Override
    public List<String> getGroups(final OfflinePlayer base) {
        if (base.isOnline()) {
            return Arrays.asList(AbstractVaultHandler.perms.getPlayerGroups(base.getPlayer()));
        }
        return Arrays.asList(AbstractVaultHandler.perms.getPlayerGroups((String)null, base));
    }
    
    @Override
    public List<String> getGroups() {
        return Arrays.asList(AbstractVaultHandler.perms.getGroups());
    }
    
    @Override
    public boolean addToGroup(final OfflinePlayer base, final String group) {
        return AbstractVaultHandler.perms.playerAddGroup((String)null, base, group);
    }
    
    @Override
    public boolean removeFromGroup(final OfflinePlayer base, final String group) {
        return AbstractVaultHandler.perms.playerRemoveGroup((String)null, base, group);
    }
    
    @Override
    public boolean inGroup(final Player base, final String group) {
        return AbstractVaultHandler.perms.playerInGroup(base, group);
    }
    
    @Override
    public String getPrefix(final Player base) {
        final String playerPrefix = AbstractVaultHandler.chat.getPlayerPrefix(base);
        if (playerPrefix != null) {
            return playerPrefix;
        }
        final String playerGroup = AbstractVaultHandler.perms.getPrimaryGroup(base);
        if (playerGroup != null) {
            return AbstractVaultHandler.chat.getGroupPrefix(base.getWorld().getName(), playerGroup);
        }
        return null;
    }
    
    @Override
    public String getSuffix(final Player base) {
        final String playerSuffix = AbstractVaultHandler.chat.getPlayerSuffix(base);
        if (playerSuffix != null) {
            return playerSuffix;
        }
        final String playerGroup = AbstractVaultHandler.perms.getPrimaryGroup(base);
        if (playerGroup != null) {
            return AbstractVaultHandler.chat.getGroupSuffix(base.getWorld().getName(), playerGroup);
        }
        return null;
    }
    
    @Override
    public String getBackendName() {
        final String reportedPlugin = AbstractVaultHandler.perms.getName();
        final String classPlugin = JavaPlugin.getProvidingPlugin((Class)AbstractVaultHandler.perms.getClass()).getName();
        if (reportedPlugin.equals(classPlugin)) {
            return reportedPlugin;
        }
        return reportedPlugin + " (" + classPlugin + ")";
    }
    
    boolean canLoad() {
        if (Bukkit.getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        try {
            return this.setupProviders();
        }
        catch (final Throwable t) {
            return false;
        }
    }
    
    static {
        AbstractVaultHandler.perms = null;
        AbstractVaultHandler.chat = null;
    }
}
