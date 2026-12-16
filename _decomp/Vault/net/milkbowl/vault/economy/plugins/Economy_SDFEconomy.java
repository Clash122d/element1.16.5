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
import com.github.omwah.SDFEconomy.SDFEconomy;
import org.bukkit.event.Listener;
import com.github.omwah.SDFEconomy.SDFEconomyAPI;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_SDFEconomy extends AbstractEconomy
{
    private final Logger log;
    private final String name = "SDFEconomy";
    private Plugin plugin;
    private SDFEconomyAPI api;
    
    public Economy_SDFEconomy(final Plugin plugin) {
        this.plugin = null;
        this.api = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        plugin.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        this.load_api();
    }
    
    public void load_api() {
        final SDFEconomy pluginSDF = (SDFEconomy)this.plugin.getServer().getPluginManager().getPlugin("SDFEconomy");
        if (!this.isEnabled() && pluginSDF != null) {
            this.api = pluginSDF.getAPI();
            this.log.info(String.format("[Economy] %s hooked.", "SDFEconomy"));
        }
    }
    
    public void unload_api() {
        final SDFEconomy pluginSDF = (SDFEconomy)this.plugin.getServer().getPluginManager().getPlugin("SDFEconomy");
        if (this.isEnabled() && pluginSDF != null) {
            this.api = null;
            this.log.info(String.format("[Economy] %s unhooked.", "SDFEconomy"));
        }
    }
    
    @Override
    public boolean isEnabled() {
        return this.api != null;
    }
    
    @Override
    public String getName() {
        return "SDFEconomy";
    }
    
    @Override
    public boolean hasBankSupport() {
        return this.api.hasBankSupport();
    }
    
    @Override
    public int fractionalDigits() {
        return this.api.fractionalDigits();
    }
    
    @Override
    public String format(final double amount) {
        return this.api.format(amount);
    }
    
    @Override
    public String currencyNamePlural() {
        return this.api.currencyNamePlural();
    }
    
    @Override
    public String currencyNameSingular() {
        return this.api.currencyNameSingular();
    }
    
    @Override
    public boolean hasAccount(final String playerName) {
        return this.api.hasAccount(playerName);
    }
    
    @Override
    public double getBalance(final String playerName) {
        return this.api.getBalance(playerName);
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        return this.api.has(playerName, amount);
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        return this.api.withdrawPlayer(playerName, amount);
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        return this.api.depositPlayer(playerName, amount);
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        return this.api.createBank(name, player);
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        return this.api.deleteBank(name);
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        return this.api.bankBalance(name);
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        return this.api.bankHas(name, amount);
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        return this.api.bankWithdraw(name, amount);
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        return this.api.bankDeposit(name, amount);
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return this.api.isBankOwner(name, playerName);
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return this.api.isBankMember(name, playerName);
    }
    
    @Override
    public List<String> getBanks() {
        return this.api.getBankNames();
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        return this.api.createPlayerAccount(playerName);
    }
    
    @Override
    public boolean hasAccount(final String playerName, final String worldName) {
        return this.hasAccount(playerName);
    }
    
    @Override
    public double getBalance(final String playerName, final String world) {
        return this.getBalance(playerName);
    }
    
    @Override
    public boolean has(final String playerName, final String worldName, final double amount) {
        return this.has(playerName, amount);
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final String worldName, final double amount) {
        return this.withdrawPlayer(playerName, amount);
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final String worldName, final double amount) {
        return this.depositPlayer(playerName, amount);
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName, final String worldName) {
        return this.createPlayerAccount(playerName);
    }
    
    public class EconomyServerListener implements Listener
    {
        Economy_SDFEconomy economy;
        
        public EconomyServerListener(final Economy_SDFEconomy economy) {
            this.economy = null;
            this.economy = economy;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (event.getPlugin().getDescription().getName().equals("SDFEconomy")) {
                this.economy.load_api();
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (event.getPlugin().getDescription().getName().equals("SDFEconomy")) {
                this.economy.unload_api();
            }
        }
    }
}
