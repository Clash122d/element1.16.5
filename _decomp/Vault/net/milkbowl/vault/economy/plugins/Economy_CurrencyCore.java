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
import is.currency.syst.AccountContext;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import is.currency.Currency;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_CurrencyCore extends AbstractEconomy
{
    private Currency currency;
    private final Logger log;
    private final Plugin plugin;
    private final String name = "CurrencyCore";
    
    public Economy_CurrencyCore(final Plugin plugin) {
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        if (this.currency == null) {
            final Plugin currencyPlugin = plugin.getServer().getPluginManager().getPlugin("CurrencyCore");
            if (currencyPlugin != null && currencyPlugin.getClass().getName().equals("is.currency.Currency")) {
                this.currency = (Currency)currencyPlugin;
                this.log.info(String.format("[Economy] %s hooked.", "CurrencyCore"));
            }
        }
    }
    
    @Override
    public boolean isEnabled() {
        return this.currency != null;
    }
    
    @Override
    public String getName() {
        return "CurrencyCore";
    }
    
    @Override
    public String format(final double amount) {
        return this.currency.getFormatHelper().format(amount);
    }
    
    @Override
    public String currencyNamePlural() {
        return this.currency.getCurrencyConfig().getCurrencyMajor().get(1);
    }
    
    @Override
    public String currencyNameSingular() {
        return this.currency.getCurrencyConfig().getCurrencyMajor().get(0);
    }
    
    @Override
    public double getBalance(final String playerName) {
        final AccountContext account = this.currency.getAccountManager().getAccount(playerName);
        if (account == null) {
            return 0.0;
        }
        return account.getBalance();
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        final AccountContext account = this.currency.getAccountManager().getAccount(playerName);
        return account != null && account.hasBalance(amount);
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot withdraw negative funds");
        }
        final AccountContext account = this.currency.getAccountManager().getAccount(playerName);
        if (account == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "That account does not exist");
        }
        if (!account.hasBalance(amount)) {
            return new EconomyResponse(0.0, account.getBalance(), EconomyResponse.ResponseType.FAILURE, "Insufficient funds");
        }
        account.subtractBalance(amount);
        return new EconomyResponse(amount, account.getBalance(), EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot desposit negative funds");
        }
        final AccountContext account = this.currency.getAccountManager().getAccount(playerName);
        if (account == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "That account does not exist");
        }
        account.addBalance(amount);
        return new EconomyResponse(amount, account.getBalance(), EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        if (this.currency.getAccountManager().hasAccount(name)) {
            return new EconomyResponse(0.0, this.currency.getAccountManager().getAccount(name).getBalance(), EconomyResponse.ResponseType.FAILURE, "That account already exists.");
        }
        this.currency.getAccountManager().createAccount(name);
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        if (this.currency.getAccountManager().hasAccount(name)) {
            this.currency.getAccountManager().deleteAccount(name);
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.SUCCESS, "");
        }
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "That account does not exist!");
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        final AccountContext account = this.currency.getAccountManager().getAccount(name);
        if (account == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "That account does not exists.");
        }
        return new EconomyResponse(0.0, account.getBalance(), EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        final AccountContext account = this.currency.getAccountManager().getAccount(name);
        if (account == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "That account does not exist!");
        }
        if (!account.hasBalance(amount)) {
            return new EconomyResponse(0.0, account.getBalance(), EconomyResponse.ResponseType.FAILURE, "That account does not have enough!");
        }
        return new EconomyResponse(0.0, account.getBalance(), EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot withdraw negative funds");
        }
        final AccountContext account = this.currency.getAccountManager().getAccount(name);
        if (account == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "That account does not exist!");
        }
        if (!account.hasBalance(amount)) {
            return new EconomyResponse(0.0, account.getBalance(), EconomyResponse.ResponseType.FAILURE, "That account does not have enough!");
        }
        account.subtractBalance(amount);
        return new EconomyResponse(amount, account.getBalance(), EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot desposit negative funds");
        }
        final AccountContext account = this.currency.getAccountManager().getAccount(name);
        if (account == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "That account does not exist!");
        }
        account.addBalance(amount);
        return new EconomyResponse(amount, account.getBalance(), EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Currency does not support Bank members.");
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Currency does not support Bank members.");
    }
    
    @Override
    public List<String> getBanks() {
        return this.currency.getAccountManager().getAccountList();
    }
    
    @Override
    public boolean hasBankSupport() {
        return true;
    }
    
    @Override
    public boolean hasAccount(final String playerName) {
        return this.currency.getAccountManager().getAccount(playerName) != null;
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        if (this.currency.getAccountManager().getAccount(playerName) != null) {
            return false;
        }
        this.currency.getAccountManager().createAccount(playerName);
        return true;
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
        private Economy_CurrencyCore economy;
        
        public EconomyServerListener(final Economy_CurrencyCore economy) {
            this.economy = null;
            this.economy = economy;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.economy.currency == null) {
                final Plugin currencyPlugin = event.getPlugin();
                if (currencyPlugin.getDescription().getName().equals("CurrencyCore") && currencyPlugin.getClass().getName().equals("is.currency.Currency")) {
                    this.economy.currency = (Currency)currencyPlugin;
                    Economy_CurrencyCore.this.log.info(String.format("[Economy] %s hooked.", this.economy.getName()));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.economy.currency != null && event.getPlugin().getDescription().getName().equals("CurrencyCore")) {
                this.economy.currency = null;
                Economy_CurrencyCore.this.log.info(String.format("[Economy] %s unhooked.", this.economy.getName()));
            }
        }
    }
}
