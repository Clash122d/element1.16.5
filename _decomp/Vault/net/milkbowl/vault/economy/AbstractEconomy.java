// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.economy;

import org.bukkit.OfflinePlayer;

public abstract class AbstractEconomy implements Economy
{
    @Override
    public boolean hasAccount(final OfflinePlayer player) {
        return player.getName() != null && this.hasAccount(player.getName());
    }
    
    @Override
    public boolean hasAccount(final OfflinePlayer player, final String worldName) {
        return player.getName() != null && this.hasAccount(player.getName(), worldName);
    }
    
    @Override
    public double getBalance(final OfflinePlayer player) {
        return this.getBalance(player.getName());
    }
    
    @Override
    public double getBalance(final OfflinePlayer player, final String world) {
        return this.getBalance(player.getName(), world);
    }
    
    @Override
    public boolean has(final OfflinePlayer player, final double amount) {
        return player.getName() != null && this.has(player.getName(), amount);
    }
    
    @Override
    public boolean has(final OfflinePlayer player, final String worldName, final double amount) {
        return player.getName() != null && this.has(player.getName(), worldName, amount);
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final OfflinePlayer player, final double amount) {
        return this.withdrawPlayer(player.getName(), amount);
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final OfflinePlayer player, final String worldName, final double amount) {
        return this.withdrawPlayer(player.getName(), worldName, amount);
    }
    
    @Override
    public EconomyResponse depositPlayer(final OfflinePlayer player, final double amount) {
        return this.depositPlayer(player.getName(), amount);
    }
    
    @Override
    public EconomyResponse depositPlayer(final OfflinePlayer player, final String worldName, final double amount) {
        return this.depositPlayer(player.getName(), worldName, amount);
    }
    
    @Override
    public EconomyResponse createBank(final String name, final OfflinePlayer player) {
        return this.createBank(name, player.getName());
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final OfflinePlayer player) {
        return this.isBankOwner(name, player.getName());
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final OfflinePlayer player) {
        return this.isBankMember(name, player.getName());
    }
    
    @Override
    public boolean createPlayerAccount(final OfflinePlayer player) {
        return this.createPlayerAccount(player.getName());
    }
    
    @Override
    public boolean createPlayerAccount(final OfflinePlayer player, final String worldName) {
        return this.createPlayerAccount(player.getName(), worldName);
    }
}
