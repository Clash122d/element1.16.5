// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.hook.econ.impl;

import org.bukkit.OfflinePlayer;
import java.util.UUID;
import java.util.Objects;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import net.milkbowl.vault.economy.Economy;
import org.by1337.bauction.hook.econ.EconomyHook;

public class VaultHook implements EconomyHook
{
    private final Economy econ;
    
    public VaultHook() {
        final RegisteredServiceProvider<Economy> rsp = (RegisteredServiceProvider<Economy>)Bukkit.getServer().getServicesManager().getRegistration((Class)Economy.class);
        this.econ = (Economy)Objects.requireNonNull(rsp, "Economy not found!").getProvider();
    }
    
    @Override
    public double getBalance(final UUID uuid) {
        return this.getBalance(Bukkit.getOfflinePlayer(uuid));
    }
    
    @Override
    public void withdrawPlayer(final UUID uuid, final double count) {
        this.withdrawPlayer(Bukkit.getOfflinePlayer(uuid), count);
    }
    
    @Override
    public void depositPlayer(final UUID uuid, final double count) {
        this.depositPlayer(Bukkit.getOfflinePlayer(uuid), count);
    }
    
    @Override
    public double getBalance(final OfflinePlayer offlinePlayer) {
        return this.econ.getBalance(offlinePlayer);
    }
    
    @Override
    public void withdrawPlayer(final OfflinePlayer offlinePlayer, final double count) {
        this.econ.withdrawPlayer(offlinePlayer, count);
    }
    
    @Override
    public void depositPlayer(final OfflinePlayer offlinePlayer, final double count) {
        this.econ.depositPlayer(offlinePlayer, count);
    }
}
