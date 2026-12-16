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
import org.gestern.gringotts.Account;
import org.gestern.gringotts.AccountHolder;
import org.gestern.gringotts.Configuration;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import org.gestern.gringotts.Gringotts;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_Gringotts extends AbstractEconomy
{
    private final Logger log;
    private final String name = "Gringotts";
    private Plugin plugin;
    private Gringotts gringotts;
    
    public Economy_Gringotts(final Plugin plugin) {
        this.plugin = null;
        this.gringotts = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        if (this.gringotts == null) {
            final Plugin grngts = plugin.getServer().getPluginManager().getPlugin("Gringotts");
            if (grngts != null && grngts.isEnabled()) {
                this.gringotts = (Gringotts)grngts;
                this.log.info(String.format("[Economy] %s hooked.", "Gringotts"));
            }
        }
    }
    
    @Override
    public boolean isEnabled() {
        return this.gringotts != null && this.gringotts.isEnabled();
    }
    
    @Override
    public String getName() {
        return "Gringotts";
    }
    
    @Override
    public boolean hasBankSupport() {
        return false;
    }
    
    @Override
    public int fractionalDigits() {
        return 2;
    }
    
    @Override
    public String format(final double amount) {
        return Double.toString(amount);
    }
    
    @Override
    public String currencyNamePlural() {
        return Configuration.config.currencyNamePlural;
    }
    
    @Override
    public String currencyNameSingular() {
        return Configuration.config.currencyNameSingular;
    }
    
    @Override
    public boolean hasAccount(final String playerName) {
        final AccountHolder owner = this.gringotts.accountHolderFactory.getAccount(playerName);
        return owner != null && this.gringotts.accounting.getAccount(owner) != null;
    }
    
    @Override
    public double getBalance(final String playerName) {
        final AccountHolder owner = this.gringotts.accountHolderFactory.getAccount(playerName);
        if (owner == null) {
            return 0.0;
        }
        final Account account = this.gringotts.accounting.getAccount(owner);
        return account.balance();
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        return this.getBalance(playerName) >= amount;
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot withdraw a negative amount.");
        }
        final AccountHolder accountHolder = this.gringotts.accountHolderFactory.getAccount(playerName);
        if (accountHolder == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, playerName + " is not a valid account holder.");
        }
        final Account account = this.gringotts.accounting.getAccount(accountHolder);
        if (account.balance() >= amount && account.remove(amount)) {
            return new EconomyResponse(amount, account.balance(), EconomyResponse.ResponseType.SUCCESS, null);
        }
        return new EconomyResponse(0.0, account.balance(), EconomyResponse.ResponseType.FAILURE, "Insufficient funds");
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot desposit negative funds");
        }
        final AccountHolder accountHolder = this.gringotts.accountHolderFactory.getAccount(playerName);
        if (accountHolder == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, playerName + " is not a valid account holder.");
        }
        final Account account = this.gringotts.accounting.getAccount(accountHolder);
        if (account.add(amount)) {
            return new EconomyResponse(amount, account.balance(), EconomyResponse.ResponseType.SUCCESS, null);
        }
        return new EconomyResponse(0.0, account.balance(), EconomyResponse.ResponseType.FAILURE, "Not enough capacity to store that amount!");
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Gringotts does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Gringotts does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Gringotts does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Gringotts does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Gringotts does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Gringotts does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Gringotts does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "Gringotts does not support bank accounts!");
    }
    
    @Override
    public List<String> getBanks() {
        return new ArrayList<String>();
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        return this.hasAccount(playerName);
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
        Economy_Gringotts economy;
        
        public EconomyServerListener(final Economy_Gringotts economy_Gringotts) {
            this.economy = null;
            this.economy = economy_Gringotts;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.economy.gringotts == null) {
                final Plugin grngts = event.getPlugin();
                if (grngts.getDescription().getName().equals("Gringotts")) {
                    this.economy.gringotts = (Gringotts)grngts;
                    Economy_Gringotts.this.log.info(String.format("[Economy] %s hooked.", "Gringotts"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.economy.gringotts != null && event.getPlugin().getDescription().getName().equals("Gringotts")) {
                this.economy.gringotts = null;
                Economy_Gringotts.this.log.info(String.format("[Economy] %s unhooked.", "Gringotts"));
            }
        }
    }
}
