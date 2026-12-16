// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.economy.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import me.mjolnir.mineconomy.exceptions.AccountNameConflictException;
import java.util.ArrayList;
import java.util.List;
import net.milkbowl.vault.economy.EconomyResponse;
import me.mjolnir.mineconomy.exceptions.NoAccountException;
import me.mjolnir.mineconomy.internal.MCCom;
import me.mjolnir.mineconomy.internal.util.MCFormat;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import me.mjolnir.mineconomy.MineConomy;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_MineConomy extends AbstractEconomy
{
    private final Logger log;
    private final String name = "MineConomy";
    private Plugin plugin;
    private MineConomy econ;
    
    public Economy_MineConomy(final Plugin plugin) {
        this.plugin = null;
        this.econ = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        if (this.econ == null) {
            final Plugin econ = plugin.getServer().getPluginManager().getPlugin("MineConomy");
            if (econ != null && econ.isEnabled()) {
                this.econ = (MineConomy)econ;
                this.log.info(String.format("[Economy] %s hooked.", "MineConomy"));
            }
        }
    }
    
    @Override
    public boolean isEnabled() {
        return this.econ != null;
    }
    
    @Override
    public String getName() {
        return "MineConomy";
    }
    
    @Override
    public String format(final double amount) {
        return MCFormat.format(amount);
    }
    
    @Override
    public String currencyNameSingular() {
        return MCCom.getDefaultCurrency();
    }
    
    @Override
    public String currencyNamePlural() {
        return MCCom.getDefaultCurrency();
    }
    
    @Override
    public double getBalance(final String playerName) {
        try {
            return MCCom.getExternalBalance(playerName);
        }
        catch (final NoAccountException e) {
            MCCom.create(playerName);
            return MCCom.getExternalBalance(playerName);
        }
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        try {
            return MCCom.canExternalAfford(playerName, amount);
        }
        catch (final NoAccountException e) {
            MCCom.create(playerName);
            return MCCom.canExternalAfford(playerName, amount);
        }
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        double balance;
        try {
            balance = MCCom.getExternalBalance(playerName);
        }
        catch (final NoAccountException e) {
            MCCom.create(playerName);
            balance = MCCom.getExternalBalance(playerName);
        }
        if (amount < 0.0) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, "Cannot withdraw negative funds");
        }
        if (balance >= amount) {
            final double finalBalance = balance - amount;
            MCCom.setExternalBalance(playerName, finalBalance);
            return new EconomyResponse(amount, finalBalance, EconomyResponse.ResponseType.SUCCESS, null);
        }
        return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, "Insufficient funds");
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        double balance;
        try {
            balance = MCCom.getExternalBalance(playerName);
        }
        catch (final NoAccountException e) {
            MCCom.create(playerName);
            balance = MCCom.getExternalBalance(playerName);
        }
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot deposit negative funds");
        }
        balance += amount;
        MCCom.setExternalBalance(playerName, balance);
        return new EconomyResponse(amount, balance, EconomyResponse.ResponseType.SUCCESS, null);
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MineConomy does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MineConomy does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MineConomy does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MineConomy does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MineConomy does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MineConomy does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MineConomy does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "MineConomy does not support bank accounts!");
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
        return MCCom.exists(playerName);
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        try {
            MCCom.create(playerName);
            return true;
        }
        catch (final AccountNameConflictException e) {
            return false;
        }
    }
    
    @Override
    public int fractionalDigits() {
        return 2;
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
        Economy_MineConomy economy;
        
        public EconomyServerListener(final Economy_MineConomy economy) {
            this.economy = null;
            this.economy = economy;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.economy.econ == null) {
                final Plugin eco = event.getPlugin();
                if (eco.getDescription().getName().equals("MineConomy")) {
                    this.economy.econ = (MineConomy)eco;
                    Economy_MineConomy.this.log.info(String.format("[Economy] %s hooked.", "MineConomy"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.economy.econ != null && event.getPlugin().getDescription().getName().equals("MineConomy")) {
                this.economy.econ = null;
                Economy_MineConomy.this.log.info(String.format("[Economy] %s unhooked.", "MineConomy"));
            }
        }
    }
}
