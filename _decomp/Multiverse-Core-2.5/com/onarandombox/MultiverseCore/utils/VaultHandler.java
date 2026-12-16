// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import org.bukkit.plugin.RegisteredServiceProvider;
import com.dumptruckman.minecraft.util.Logging;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.event.Listener;

public class VaultHandler implements Listener
{
    private Economy economy;
    
    public VaultHandler(final Plugin plugin) {
        Bukkit.getPluginManager().registerEvents((Listener)new VaultListener((VaultListener)null), plugin);
        this.setupVaultEconomy();
    }
    
    private boolean setupVaultEconomy() {
        if (Bukkit.getPluginManager().getPlugin("Vault") != null) {
            final RegisteredServiceProvider<Economy> economyProvider = (RegisteredServiceProvider<Economy>)Bukkit.getServicesManager().getRegistration((Class)Economy.class);
            if (economyProvider != null) {
                Logging.fine("Vault economy enabled.", new Object[0]);
                this.economy = (Economy)economyProvider.getProvider();
            }
            else {
                Logging.finer("Vault economy not detected.", new Object[0]);
                this.economy = null;
            }
        }
        else {
            Logging.finer("Vault was not found.", new Object[0]);
            this.economy = null;
        }
        return this.economy != null;
    }
    
    public boolean hasEconomy() {
        return this.economy != null;
    }
    
    public Economy getEconomy() {
        return this.economy;
    }
    
    static /* synthetic */ void access$1(final VaultHandler vaultHandler, final Economy economy) {
        vaultHandler.economy = economy;
    }
    
    private class VaultListener implements Listener
    {
        @EventHandler
        private void vaultEnabled(final PluginEnableEvent event) {
            if (event.getPlugin() != null && event.getPlugin().getName().equals("Vault")) {
                VaultHandler.this.setupVaultEconomy();
            }
        }
        
        @EventHandler
        private void vaultDisabled(final PluginDisableEvent event) {
            if (event.getPlugin() != null && event.getPlugin().getName().equals("Vault")) {
                Logging.fine("Vault economy disabled", new Object[0]);
                VaultHandler.access$1(VaultHandler.this, null);
            }
        }
    }
}
