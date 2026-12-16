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
import boardinggamer.mcmoney.McMoneyAPI;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_McMoney extends AbstractEconomy
{
    private final Logger log;
    private final String name = "McMoney";
    private Plugin plugin;
    private McMoneyAPI economy;
    
    public Economy_McMoney(final Plugin plugin) {
        this.plugin = null;
        this.economy = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        if (this.economy == null) {
            final Plugin econ = plugin.getServer().getPluginManager().getPlugin("McMoney");
            if (econ != null && econ.isEnabled()) {
                this.economy = McMoneyAPI.getInstance();
                this.log.info(String.format("[Economy] %s hooked.", "McMoney"));
            }
        }
    }
    
    @Override
    public String getName() {
        return "McMoney";
    }
    
    @Override
    public boolean isEnabled() {
        return this.economy != null;
    }
    
    @Override
    public double getBalance(final String playerName) {
        return this.economy.getMoney(playerName);
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        final double balance = this.economy.getMoney(playerName);
        if (amount < 0.0) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, "Cannot withdraw negative funds");
        }
        if (balance - amount < 0.0) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, "Insufficient funds");
        }
        this.economy.removeMoney(playerName, amount);
        return new EconomyResponse(amount, this.economy.getMoney(playerName), EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        final double balance = this.economy.getMoney(playerName);
        if (amount < 0.0) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, "Cannot deposit negative funds");
        }
        this.economy.addMoney(playerName, amount);
        return new EconomyResponse(amount, this.economy.getMoney(playerName), EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    @Override
    public String currencyNamePlural() {
        return this.economy.moneyNamePlural();
    }
    
    @Override
    public String currencyNameSingular() {
        return this.economy.moneyNameSingle();
    }
    
    @Override
    public String format(double amount) {
        amount = Math.ceil(amount);
        if (amount == 1.0) {
            return String.format("%d %s", (int)amount, this.currencyNameSingular());
        }
        return String.format("%d %s", (int)amount, this.currencyNamePlural());
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "McMoney does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "McMoney does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "McMoney does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "McMoney does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "McMoney does not support bank accounts!");
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        return this.getBalance(playerName) >= amount;
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "McMoney does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "McMoney does not support bank accounts!");
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "McMoney does not support bank accounts!");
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
        return this.economy.playerExists(playerName);
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        if (!this.hasAccount(playerName)) {
            this.economy.setMoney(playerName, 0.0);
            return true;
        }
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
        Economy_McMoney economy;
        
        public EconomyServerListener(final Economy_McMoney economy) {
            this.economy = null;
            this.economy = economy;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.economy.economy == null) {
                final Plugin eco = event.getPlugin();
                if (eco.getDescription().getName().equals("McMoney")) {
                    this.economy.economy = McMoneyAPI.getInstance();
                    Economy_McMoney.this.log.info(String.format("[Economy] %s hooked.", "McMoney"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.economy.economy != null && event.getPlugin().getDescription().getName().equals("McMoney")) {
                this.economy.economy = null;
                Economy_McMoney.this.log.info(String.format("[Economy] %s unhooked.", "McMoney"));
            }
        }
    }
}
