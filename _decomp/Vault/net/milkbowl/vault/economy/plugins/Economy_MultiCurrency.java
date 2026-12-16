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
import me.ashtheking.currency.CurrencyList;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import me.ashtheking.currency.Currency;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_MultiCurrency extends AbstractEconomy
{
    private final Logger log;
    private final String name = "MultiCurrency";
    private Plugin plugin;
    private Currency economy;
    
    public Economy_MultiCurrency(final Plugin plugin) {
        this.plugin = null;
        this.economy = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        if (this.economy == null) {
            final Plugin multiCurrency = plugin.getServer().getPluginManager().getPlugin("MultiCurrency");
            if (multiCurrency != null && multiCurrency.isEnabled()) {
                this.economy = (Currency)multiCurrency;
                this.log.info(String.format("[Economy] %s hooked.", "MultiCurrency"));
            }
        }
    }
    
    @Override
    public String getName() {
        return "MultiCurrency";
    }
    
    @Override
    public boolean isEnabled() {
        return this.economy != null && this.economy.isEnabled();
    }
    
    @Override
    public double getBalance(final String playerName) {
        final double fBalance;
        final double balance = fBalance = CurrencyList.getValue((String)CurrencyList.maxCurrency(playerName)[0], playerName);
        return fBalance;
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, double amount) {
        String errorMessage = null;
        if (amount < 0.0) {
            errorMessage = "Cannot withdraw negative funds";
            final EconomyResponse.ResponseType type = EconomyResponse.ResponseType.FAILURE;
            amount = 0.0;
            final double balance = CurrencyList.getValue((String)CurrencyList.maxCurrency(playerName)[0], playerName);
            return new EconomyResponse(amount, balance, type, errorMessage);
        }
        if (!CurrencyList.hasEnough(playerName, amount)) {
            errorMessage = "Insufficient funds";
            final EconomyResponse.ResponseType type = EconomyResponse.ResponseType.FAILURE;
            amount = 0.0;
            final double balance = CurrencyList.getValue((String)CurrencyList.maxCurrency(playerName)[0], playerName);
            return new EconomyResponse(amount, balance, type, errorMessage);
        }
        if (CurrencyList.subtract(playerName, amount)) {
            final EconomyResponse.ResponseType type = EconomyResponse.ResponseType.SUCCESS;
            final double balance = CurrencyList.getValue((String)CurrencyList.maxCurrency(playerName)[0], playerName);
            return new EconomyResponse(amount, balance, type, errorMessage);
        }
        errorMessage = "Error withdrawing funds";
        final EconomyResponse.ResponseType type = EconomyResponse.ResponseType.FAILURE;
        amount = 0.0;
        final double balance = CurrencyList.getValue((String)CurrencyList.maxCurrency(playerName)[0], playerName);
        return new EconomyResponse(amount, balance, type, errorMessage);
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, double amount) {
        String errorMessage = null;
        if (amount < 0.0) {
            errorMessage = "Cannot deposit negative funds";
            final EconomyResponse.ResponseType type = EconomyResponse.ResponseType.FAILURE;
            amount = 0.0;
            final double balance = CurrencyList.getValue((String)CurrencyList.maxCurrency(playerName)[0], playerName);
            return new EconomyResponse(amount, balance, type, errorMessage);
        }
        if (CurrencyList.add(playerName, amount)) {
            final EconomyResponse.ResponseType type = EconomyResponse.ResponseType.SUCCESS;
            final double balance = CurrencyList.getValue((String)CurrencyList.maxCurrency(playerName)[0], playerName);
            return new EconomyResponse(amount, balance, type, errorMessage);
        }
        errorMessage = "Error withdrawing funds";
        final EconomyResponse.ResponseType type = EconomyResponse.ResponseType.FAILURE;
        amount = 0.0;
        final double balance = CurrencyList.getValue((String)CurrencyList.maxCurrency(playerName)[0], playerName);
        return new EconomyResponse(amount, balance, type, errorMessage);
    }
    
    @Override
    public String format(final double amount) {
        return String.format("%.2f %s", amount, "currency");
    }
    
    @Override
    public String currencyNameSingular() {
        return "currency";
    }
    
    @Override
    public String currencyNamePlural() {
        return "currency";
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        return this.getBalance(playerName) >= amount;
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MultiCurrency does not support bank accounts");
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MultiCurrency does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MultiCurrency does not support bank accounts");
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MultiCurrency does not support bank accounts");
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MultiCurrency does not support bank accounts");
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MultiCurrency does not support bank accounts");
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MultiCurrency does not support bank accounts");
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MultiCurrency does not support bank accounts");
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
        return true;
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        return false;
    }
    
    @Override
    public int fractionalDigits() {
        return -1;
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
        Economy_MultiCurrency economy;
        
        public EconomyServerListener(final Economy_MultiCurrency economy) {
            this.economy = null;
            this.economy = economy;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.economy.economy == null) {
                final Plugin mcur = event.getPlugin();
                if (mcur.getDescription().getName().equals("MultiCurrency")) {
                    this.economy.economy = (Currency)mcur;
                    Economy_MultiCurrency.this.log.info(String.format("[Economy] %s hooked.", "MultiCurrency"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.economy.economy != null && event.getPlugin().getDescription().getName().equals("MultiCurrency")) {
                this.economy.economy = null;
                Economy_MultiCurrency.this.log.info(String.format("[Economy] %s unhooked.", "MultiCurrency"));
            }
        }
    }
}
