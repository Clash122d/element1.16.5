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
import co.uk.silvania.cities.digicoin.DigiCoin;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_DigiCoin extends AbstractEconomy
{
    private final Logger log;
    private final String name = "DigiCoin";
    private Plugin plugin;
    private DigiCoin economy;
    
    public Economy_DigiCoin(final Plugin plugin) {
        this.plugin = null;
        this.economy = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        if (this.economy == null) {
            final Plugin digicoin = plugin.getServer().getPluginManager().getPlugin("DigiCoin");
            if (digicoin != null && digicoin.isEnabled()) {
                this.economy = (DigiCoin)digicoin;
                this.log.info(String.format("[Economy] %s hooked.", "DigiCoin"));
            }
        }
    }
    
    @Override
    public boolean isEnabled() {
        return this.economy != null;
    }
    
    @Override
    public String getName() {
        return "DigiCoin";
    }
    
    @Override
    public boolean hasBankSupport() {
        return false;
    }
    
    @Override
    public int fractionalDigits() {
        return -1;
    }
    
    @Override
    public String format(final double amount) {
        if (amount == 1.0) {
            return String.format("%d %s", amount, this.currencyNameSingular());
        }
        return String.format("%d %s", amount, this.currencyNamePlural());
    }
    
    @Override
    public String currencyNamePlural() {
        return "coins";
    }
    
    @Override
    public String currencyNameSingular() {
        return "coin";
    }
    
    @Override
    public boolean hasAccount(final String playerName) {
        return true;
    }
    
    @Override
    public double getBalance(final String playerName) {
        return this.economy.getBalance(playerName);
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        return this.getBalance(playerName) >= amount;
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        EconomyResponse.ResponseType rt;
        String message;
        if (this.economy.removeBalance(playerName, amount)) {
            rt = EconomyResponse.ResponseType.SUCCESS;
            message = null;
        }
        else {
            rt = EconomyResponse.ResponseType.FAILURE;
            message = "Not enough money.";
        }
        return new EconomyResponse(amount, this.getBalance(playerName), rt, message);
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        EconomyResponse.ResponseType rt;
        String message;
        if (this.economy.addBalance(playerName, amount)) {
            rt = EconomyResponse.ResponseType.SUCCESS;
            message = null;
        }
        else {
            rt = EconomyResponse.ResponseType.FAILURE;
            message = "Failed to deposit balance.";
        }
        return new EconomyResponse(amount, this.getBalance(playerName), rt, message);
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "DigiCoin does not support bank accounts");
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "DigiCoin does not support bank accounts");
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "DigiCoin does not support bank accounts");
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "DigiCoin does not support bank accounts");
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "DigiCoin does not support bank accounts");
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "DigiCoin does not support bank accounts");
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "DigiCoin does not support bank accounts");
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "DigiCoin does not support bank accounts");
    }
    
    @Override
    public List<String> getBanks() {
        return new ArrayList<String>();
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        return false;
    }
    
    @Override
    public boolean hasAccount(final String playerName, final String worldName) {
        return true;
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
        return false;
    }
    
    public class EconomyServerListener implements Listener
    {
        Economy_DigiCoin economy;
        
        public EconomyServerListener(final Economy_DigiCoin economy) {
            this.economy = null;
            this.economy = economy;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.economy.economy == null) {
                final Plugin digicoin = event.getPlugin();
                if (digicoin.getDescription().getName().equals("DigiCoin")) {
                    this.economy.economy = (DigiCoin)digicoin;
                    Economy_DigiCoin.this.log.info(String.format("[Economy] %s hooked.", "DigiCoin"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.economy.economy != null && event.getPlugin().getDescription().getName().equals("DigiCoin")) {
                this.economy.economy = null;
                Economy_DigiCoin.this.log.info(String.format("[Economy] %s unhooked.", "DigiCoin"));
            }
        }
    }
}
