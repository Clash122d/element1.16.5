// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.economy.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import java.util.ArrayList;
import java.util.List;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import me.ethan.eWallet.ECO;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_eWallet extends AbstractEconomy
{
    private final Logger log;
    private final String name = "eWallet";
    private Plugin plugin;
    private ECO econ;
    
    public Economy_eWallet(final Plugin plugin) {
        this.plugin = null;
        this.econ = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        if (this.econ == null) {
            final Plugin econ = plugin.getServer().getPluginManager().getPlugin("eWallet");
            if (econ != null && econ.isEnabled()) {
                this.econ = (ECO)econ;
                this.log.info(String.format("[Economy] %s hooked.", "eWallet"));
            }
        }
    }
    
    @Override
    public boolean isEnabled() {
        return this.econ != null;
    }
    
    @Override
    public String getName() {
        return "eWallet";
    }
    
    @Override
    public String format(double amount) {
        amount = Math.ceil(amount);
        if (amount == 1.0) {
            return String.format("%d %s", (int)amount, this.econ.singularCurrency);
        }
        return String.format("%d %s", (int)amount, this.econ.pluralCurrency);
    }
    
    @Override
    public String currencyNameSingular() {
        return this.econ.singularCurrency;
    }
    
    @Override
    public String currencyNamePlural() {
        return this.econ.pluralCurrency;
    }
    
    @Override
    public double getBalance(final String playerName) {
        final Integer i = this.econ.getMoney(playerName);
        return (double)((i == null) ? 0.0 : i);
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        return this.getBalance(playerName) >= Math.ceil(amount);
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, double amount) {
        final double balance = this.getBalance(playerName);
        amount = Math.ceil(amount);
        if (amount < 0.0) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, "Cannot withdraw negative funds");
        }
        if (balance >= amount) {
            final double finalBalance = balance - amount;
            this.econ.takeMoney(playerName, Integer.valueOf((int)amount));
            return new EconomyResponse(amount, finalBalance, EconomyResponse.ResponseType.SUCCESS, null);
        }
        return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, "Insufficient funds");
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, double amount) {
        double balance = this.getBalance(playerName);
        amount = Math.ceil(amount);
        if (amount < 0.0) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, "Cannot deposit negative funds");
        }
        balance += amount;
        this.econ.giveMoney(playerName, Integer.valueOf((int)amount));
        return new EconomyResponse(amount, balance, EconomyResponse.ResponseType.SUCCESS, null);
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "eWallet does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "eWallet does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "eWallet does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "eWallet does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "eWallet does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "eWallet does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "eWallet does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "eWallet does not support bank accounts!");
    }
    
    @Override
    public List<String> getBanks() {
        return new ArrayList<String>();
    }
    
    @Override
    public boolean hasBankSupport() {
        return false;
    }
    
    @Override
    public boolean hasAccount(final String playerName) {
        return this.econ.hasAccount(playerName);
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        if (this.hasAccount(playerName)) {
            return false;
        }
        this.econ.createAccount(playerName, Integer.valueOf(0));
        return true;
    }
    
    @Override
    public int fractionalDigits() {
        return 0;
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
        Economy_eWallet economy;
        
        public EconomyServerListener(final Economy_eWallet economy) {
            this.economy = null;
            this.economy = economy;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.economy.econ == null) {
                final Plugin eco = event.getPlugin();
                if (eco.getDescription().getName().equals("eWallet")) {
                    this.economy.econ = (ECO)eco;
                    Economy_eWallet.this.log.info(String.format("[Economy] %s hooked.", "eWallet"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.economy.econ != null && event.getPlugin().getDescription().getName().equals("eWallet")) {
                this.economy.econ = null;
                Economy_eWallet.this.log.info(String.format("[Economy] %s unhooked.", "eWallet"));
            }
        }
    }
}
