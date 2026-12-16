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
import com.github.zathrus_writer.commandsex.api.economy.Economy;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import com.github.zathrus_writer.commandsex.CommandsEX;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_CommandsEX extends AbstractEconomy
{
    private final Logger log;
    private final String name = "CommandsEX Economy";
    private Plugin plugin;
    private CommandsEX economy;
    
    public Economy_CommandsEX(final Plugin plugin) {
        this.plugin = null;
        this.economy = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        if (this.economy == null) {
            final Plugin commandsex = plugin.getServer().getPluginManager().getPlugin("CommandsEX");
            if (commandsex != null && commandsex.isEnabled()) {
                this.economy = (CommandsEX)commandsex;
                this.log.info(String.format("[Economy] %s hooked.", "CommandsEX Economy"));
            }
        }
    }
    
    @Override
    public boolean isEnabled() {
        return this.economy != null && com.github.zathrus_writer.commandsex.api.economy.Economy.isEnabled();
    }
    
    @Override
    public String getName() {
        return "CommandsEX Economy";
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
        return com.github.zathrus_writer.commandsex.api.economy.Economy.getCurrencySymbol() + amount;
    }
    
    @Override
    public String currencyNamePlural() {
        return com.github.zathrus_writer.commandsex.api.economy.Economy.getCurrencyPlural();
    }
    
    @Override
    public String currencyNameSingular() {
        return com.github.zathrus_writer.commandsex.api.economy.Economy.getCurrencySingular();
    }
    
    @Override
    public boolean hasAccount(final String playerName) {
        return com.github.zathrus_writer.commandsex.api.economy.Economy.hasAccount(playerName);
    }
    
    @Override
    public double getBalance(final String playerName) {
        return com.github.zathrus_writer.commandsex.api.economy.Economy.getBalance(playerName);
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        return com.github.zathrus_writer.commandsex.api.economy.Economy.has(playerName, amount);
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        EconomyResponse.ResponseType rt;
        String message;
        if (com.github.zathrus_writer.commandsex.api.economy.Economy.has(playerName, amount)) {
            com.github.zathrus_writer.commandsex.api.economy.Economy.withdraw(playerName, amount);
            rt = EconomyResponse.ResponseType.SUCCESS;
            message = null;
        }
        else {
            rt = EconomyResponse.ResponseType.FAILURE;
            message = "Not enough money";
        }
        return new EconomyResponse(amount, com.github.zathrus_writer.commandsex.api.economy.Economy.getBalance(playerName), rt, message);
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        com.github.zathrus_writer.commandsex.api.economy.Economy.deposit(playerName, amount);
        return new EconomyResponse(amount, com.github.zathrus_writer.commandsex.api.economy.Economy.getBalance(playerName), EconomyResponse.ResponseType.SUCCESS, "Successfully deposited");
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "CommandsEX Economy does not support bank accounts");
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "CommandsEX Economy does not support bank accounts");
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "CommandsEX Economy does not support bank accounts");
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "CommandsEX Economy does not support bank accounts");
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "CommandsEX Economy does not support bank accounts");
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "CommandsEX Economy does not support bank accounts");
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "CommandsEX Economy does not support bank accounts");
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "CommandsEX Economy does not support bank accounts");
    }
    
    @Override
    public List<String> getBanks() {
        return new ArrayList<String>();
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        if (com.github.zathrus_writer.commandsex.api.economy.Economy.hasAccount(playerName)) {
            return false;
        }
        com.github.zathrus_writer.commandsex.api.economy.Economy.createAccount(playerName);
        return true;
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
        Economy_CommandsEX economy;
        
        public EconomyServerListener(final Economy_CommandsEX economy) {
            this.economy = null;
            this.economy = economy;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.economy.economy == null) {
                final Plugin cex = event.getPlugin();
                if (cex.getDescription().getName().equals("CommandsEX")) {
                    this.economy.economy = (CommandsEX)cex;
                    Economy_CommandsEX.this.log.info(String.format("[Economy] %s hooked.", "CommandsEX Economy"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.economy.economy != null && event.getPlugin().getDescription().getName().equals("CommandsEX")) {
                this.economy.economy = null;
                Economy_CommandsEX.this.log.info(String.format("[Economy] %s unhooked.", "CommandsEX Economy"));
            }
        }
    }
}
