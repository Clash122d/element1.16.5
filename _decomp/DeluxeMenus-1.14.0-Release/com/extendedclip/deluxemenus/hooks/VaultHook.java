// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.hooks;

import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import net.milkbowl.vault.permission.Permission;
import net.milkbowl.vault.economy.Economy;

public class VaultHook
{
    private final Economy economy;
    private final Permission permission;
    
    public VaultHook() {
        final RegisteredServiceProvider<Economy> rspEconomy = (RegisteredServiceProvider<Economy>)Bukkit.getServer().getServicesManager().getRegistration((Class)Economy.class);
        final RegisteredServiceProvider<Permission> rspPermissions = (RegisteredServiceProvider<Permission>)Bukkit.getServer().getServicesManager().getRegistration((Class)Permission.class);
        this.economy = ((rspEconomy == null) ? null : ((Economy)rspEconomy.getProvider()));
        this.permission = ((rspPermissions == null) ? null : ((Permission)rspPermissions.getProvider()));
    }
    
    public boolean hooked() {
        return this.economy != null && this.permission != null;
    }
    
    public boolean hasEnough(@NotNull final Player player, final double amount) {
        return this.economy != null && this.economy.has((OfflinePlayer)player, amount);
    }
    
    public void takeMoney(@NotNull final Player player, final double amount) {
        if (this.economy == null) {
            return;
        }
        this.economy.withdrawPlayer((OfflinePlayer)player, amount);
    }
    
    public void giveMoney(@NotNull final Player player, final double amount) {
        if (this.economy == null) {
            return;
        }
        this.economy.depositPlayer((OfflinePlayer)player, amount);
    }
    
    public boolean hasPermission(@NotNull final Player player, @NotNull final String permissionNode) {
        return this.permission != null && this.permission.has(player, permissionNode);
    }
    
    public void takePermission(@NotNull final Player player, @NotNull final String permissionNode) {
        if (this.permission == null) {
            return;
        }
        this.permission.playerRemove((String)null, (OfflinePlayer)player, permissionNode);
    }
    
    public void givePermission(@NotNull final Player player, @NotNull final String permissionNode) {
        if (this.permission == null) {
            return;
        }
        this.permission.playerAdd((String)null, (OfflinePlayer)player, permissionNode);
    }
}
