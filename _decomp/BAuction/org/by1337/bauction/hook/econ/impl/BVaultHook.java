// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.hook.econ.impl;

import java.util.UUID;
import java.util.Objects;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import org.by1337.blib.configuration.YamlContext;
import org.by1337.bvault.api.BEconomy;
import org.by1337.bauction.hook.econ.EconomyHook;

public class BVaultHook implements EconomyHook
{
    private final BEconomy economy;
    private final String bank;
    
    public BVaultHook(final YamlContext config) {
        final RegisteredServiceProvider<BEconomy> rsp = (RegisteredServiceProvider<BEconomy>)Bukkit.getServer().getServicesManager().getRegistration((Class)BEconomy.class);
        this.economy = (BEconomy)Objects.requireNonNull(rsp, "Economy provider not found!").getProvider();
        this.bank = config.getAsString("BVault-setting.current-bank");
    }
    
    @Override
    public double getBalance(final UUID uuid) {
        return this.economy.getBalance(this.bank, uuid).join();
    }
    
    @Override
    public void withdrawPlayer(final UUID uuid, final double count) {
        this.economy.withdraw(this.bank, uuid, count);
    }
    
    @Override
    public void depositPlayer(final UUID uuid, final double count) {
        this.economy.deposit(this.bank, uuid, count);
    }
}
