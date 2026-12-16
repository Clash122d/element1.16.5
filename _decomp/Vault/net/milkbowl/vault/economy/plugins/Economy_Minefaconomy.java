// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.economy.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import java.util.List;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import me.coniin.plugins.minefaconomy.Minefaconomy;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_Minefaconomy extends AbstractEconomy
{
    private final Logger log;
    private final String name = "Minefaconomy";
    private Plugin plugin;
    private Minefaconomy economy;
    
    public Economy_Minefaconomy(final Plugin plugin) {
        this.plugin = null;
        this.economy = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        Plugin econ = null;
        if (this.economy == null) {
            econ = plugin.getServer().getPluginManager().getPlugin("Minefaconomy");
            this.log.info("Loading Minefaconomy");
        }
        if (econ != null && econ.isEnabled()) {
            this.economy = (Minefaconomy)econ;
            final Logger log = this.log;
            final String format = "[Economy] %s hooked.";
            final Object[] args = { null };
            final int n = 0;
            this.getClass();
            args[n] = "Minefaconomy";
            log.info(String.format(format, args));
            return;
        }
        this.log.info("Error Loading Minefaconomy");
    }
    
    @Override
    public boolean isEnabled() {
        return this.economy != null && this.economy.isEnabled();
    }
    
    @Override
    public String getName() {
        return "Minefaconomy";
    }
    
    @Override
    public int fractionalDigits() {
        return Minefaconomy.vaultLayer.fractionalDigits();
    }
    
    @Override
    public String format(final double amount) {
        return Minefaconomy.vaultLayer.format(amount);
    }
    
    @Override
    public String currencyNamePlural() {
        return Minefaconomy.vaultLayer.currencyNamePlural();
    }
    
    @Override
    public String currencyNameSingular() {
        return Minefaconomy.vaultLayer.currencyNameSingular();
    }
    
    @Override
    public boolean hasAccount(final String playerName) {
        return Minefaconomy.vaultLayer.hasAccount(playerName);
    }
    
    @Override
    public boolean hasAccount(final String playerName, final String worldName) {
        return Minefaconomy.vaultLayer.hasAccount(playerName);
    }
    
    @Override
    public double getBalance(final String playerName) {
        return Minefaconomy.vaultLayer.getBalance(playerName);
    }
    
    @Override
    public double getBalance(final String playerName, final String world) {
        return Minefaconomy.vaultLayer.getBalance(playerName);
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        return Minefaconomy.vaultLayer.has(playerName, amount);
    }
    
    @Override
    public boolean has(final String playerName, final String worldName, final double amount) {
        return Minefaconomy.vaultLayer.has(playerName, amount);
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        return Minefaconomy.vaultLayer.withdrawPlayer(playerName, amount);
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final String worldName, final double amount) {
        return Minefaconomy.vaultLayer.withdrawPlayer(playerName, amount);
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        return Minefaconomy.vaultLayer.depositPlayer(playerName, amount);
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final String worldName, final double amount) {
        return Minefaconomy.vaultLayer.depositPlayer(playerName, amount);
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        return Minefaconomy.vaultLayer.createPlayerAccount(playerName);
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName, final String worldName) {
        return Minefaconomy.vaultLayer.createPlayerAccount(playerName);
    }
    
    @Override
    public boolean hasBankSupport() {
        return Minefaconomy.vaultLayer.hasBankSupport();
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        return Minefaconomy.vaultLayer.createBank(name, player);
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        return Minefaconomy.vaultLayer.deleteBank(name);
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        return Minefaconomy.vaultLayer.bankBalance(name);
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        return Minefaconomy.vaultLayer.bankHas(name, amount);
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        return Minefaconomy.vaultLayer.bankWithdraw(name, amount);
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        return Minefaconomy.vaultLayer.bankDeposit(name, amount);
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return Minefaconomy.vaultLayer.isBankOwner(name, playerName);
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return Minefaconomy.vaultLayer.isBankMember(name, playerName);
    }
    
    @Override
    public List<String> getBanks() {
        return Minefaconomy.vaultLayer.getBanks();
    }
    
    public class EconomyServerListener implements Listener
    {
        Economy_Minefaconomy economy_minefaconomy;
        
        public EconomyServerListener(final Economy_Minefaconomy economy_minefaconomy) {
            this.economy_minefaconomy = null;
            this.economy_minefaconomy = economy_minefaconomy;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.economy_minefaconomy.economy == null) {
                final Plugin mfc = event.getPlugin();
                if (mfc.getDescription().getName().equals("Minefaconomy")) {
                    this.economy_minefaconomy.economy = Economy_Minefaconomy.this.economy;
                    Economy_Minefaconomy.this.log.info(String.format("[Economy] %s hooked.", "Minefaconomy"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.economy_minefaconomy.economy != null && event.getPlugin().getDescription().getName().equals("Minefaconomy")) {
                this.economy_minefaconomy.economy = null;
                Economy_Minefaconomy.this.log.info(String.format("[Economy] %s unhooked.", "Minefaconomy"));
            }
        }
    }
}
