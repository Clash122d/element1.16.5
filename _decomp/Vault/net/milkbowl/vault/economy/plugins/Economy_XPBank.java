// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.economy.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import java.util.List;
import com.gmail.mirelatrue.xpbank.GroupBank;
import net.milkbowl.vault.economy.EconomyResponse;
import com.gmail.mirelatrue.xpbank.Account;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import com.gmail.mirelatrue.xpbank.API;
import com.gmail.mirelatrue.xpbank.XPBank;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_XPBank extends AbstractEconomy
{
    private final Logger log;
    private final String name = "XPBank";
    private Plugin plugin;
    private XPBank XPB;
    private API api;
    
    public Economy_XPBank(final Plugin plugin) {
        this.plugin = null;
        this.XPB = null;
        this.api = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        if (this.XPB == null) {
            final Plugin economy = plugin.getServer().getPluginManager().getPlugin("XPBank");
            if (economy != null && economy.isEnabled()) {
                this.XPB = (XPBank)economy;
                this.api = this.XPB.getAPI();
                this.log.info(String.format("[Economy] %s hooked.", "XPBank"));
            }
        }
    }
    
    @Override
    public boolean isEnabled() {
        return this.XPB != null;
    }
    
    @Override
    public String getName() {
        return "XPBank";
    }
    
    @Override
    public boolean hasBankSupport() {
        return true;
    }
    
    @Override
    public int fractionalDigits() {
        return 0;
    }
    
    @Override
    public String format(final double amount) {
        return String.format("%d %s", (int)amount, this.api.currencyName((int)amount));
    }
    
    @Override
    public String currencyNamePlural() {
        return this.api.getMsg("CurrencyNamePlural");
    }
    
    @Override
    public String currencyNameSingular() {
        return this.api.getMsg("currencyName");
    }
    
    @Override
    public boolean hasAccount(final String playerName) {
        final Account account = this.api.getAccount(playerName);
        return account != null;
    }
    
    @Override
    public double getBalance(final String playerName) {
        final Account account = this.api.getAccount(playerName);
        return account.getBalance();
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        final Account account = this.api.getAccount(playerName);
        return account.getBalance() >= (int)amount;
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        final Account account = this.api.getAccount(playerName);
        if (account == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("Player doesn't exist."));
        }
        final int value = (int)amount;
        final int balance = account.getBalance();
        if (value < 1) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("LessThanZero"));
        }
        if (value > balance) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, String.format(this.api.getMsg("InsufficientXP"), this.api.currencyName(value)));
        }
        account.modifyBalance(-value);
        return new EconomyResponse(value, balance - value, EconomyResponse.ResponseType.SUCCESS, null);
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        final Account account = this.api.getAccount(playerName);
        if (account == null) {
            this.createPlayerAccount(playerName);
        }
        final int value = (int)amount;
        final int balance = account.getBalance();
        if (value < 1) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("LessThanZero"));
        }
        account.addTaxableIncome(value);
        return new EconomyResponse(value, balance + value, EconomyResponse.ResponseType.SUCCESS, null);
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        GroupBank groupBank = this.api.getGroupBank(name);
        if (groupBank != null) {
            return new EconomyResponse(0.0, groupBank.getBalance(), EconomyResponse.ResponseType.FAILURE, String.format(this.api.getMsg("GroupBankExists"), name));
        }
        final Account account = this.api.getAccount(player);
        groupBank = this.api.createGroupBank(name, account);
        return new EconomyResponse(0.0, groupBank.getBalance(), EconomyResponse.ResponseType.SUCCESS, null);
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        final GroupBank groupBank = this.api.getGroupBank(name);
        if (groupBank == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("GroupBankNotExists"));
        }
        this.api.deleteGroupBank(groupBank, String.format(this.api.getMsg("Disbanded"), groupBank.getName()));
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.SUCCESS, null);
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        final GroupBank groupBank = this.api.getGroupBank(name);
        if (groupBank == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("GroupBankNotExists"));
        }
        return new EconomyResponse(0.0, groupBank.getBalance(), EconomyResponse.ResponseType.SUCCESS, null);
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        final GroupBank groupBank = this.api.getGroupBank(name);
        if (groupBank == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("GroupBankNotExists"));
        }
        final int value = (int)amount;
        final int balance = groupBank.getBalance();
        if (balance >= value) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.SUCCESS, null);
        }
        return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, String.format(this.api.getMsg("InsufficientXP"), this.api.currencyName(value)));
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        final GroupBank groupBank = this.api.getGroupBank(name);
        if (groupBank == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("GroupBankNotExists"));
        }
        final int value = (int)amount;
        final int balance = groupBank.getBalance();
        if (value < 1) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("LessThanZero"));
        }
        if (value > balance) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, String.format(this.api.getMsg("InsufficientXP"), this.api.currencyName(value)));
        }
        groupBank.modifyBalance(-value);
        return new EconomyResponse(value, balance - value, EconomyResponse.ResponseType.SUCCESS, null);
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        final GroupBank groupBank = this.api.getGroupBank(name);
        if (groupBank == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("GroupBankNotExists"));
        }
        final int value = (int)amount;
        final int balance = groupBank.getBalance();
        if (value < 1) {
            return new EconomyResponse(0.0, balance, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("LessThanZero"));
        }
        groupBank.modifyBalance(value);
        return new EconomyResponse(value, balance + value, EconomyResponse.ResponseType.SUCCESS, null);
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        final GroupBank groupBank = this.api.getGroupBank(name);
        if (groupBank == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("GroupBankNotExists"));
        }
        final Account account = this.api.getAccount(name);
        if (account == null) {
            return new EconomyResponse(0.0, groupBank.getBalance(), EconomyResponse.ResponseType.FAILURE, this.api.getMsg("PlayerNotExist"));
        }
        if (groupBank.getOwner().equalsIgnoreCase(name)) {
            return new EconomyResponse(0.0, groupBank.getBalance(), EconomyResponse.ResponseType.SUCCESS, null);
        }
        return new EconomyResponse(0.0, groupBank.getBalance(), EconomyResponse.ResponseType.FAILURE, String.format(this.api.getMsg("PlayerNotOwner"), account.getName(), groupBank.getName()));
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        final GroupBank groupBank = this.api.getGroupBank(name);
        if (groupBank == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, this.api.getMsg("GroupBankNotExists"));
        }
        final Account account = this.api.getAccount(name);
        if (account == null) {
            return new EconomyResponse(0.0, groupBank.getBalance(), EconomyResponse.ResponseType.FAILURE, this.api.getMsg("PlayerNotExist"));
        }
        if (groupBank.groupMembers.getMembers().containsKey(playerName)) {
            return new EconomyResponse(0.0, groupBank.getBalance(), EconomyResponse.ResponseType.SUCCESS, null);
        }
        return new EconomyResponse(0.0, groupBank.getBalance(), EconomyResponse.ResponseType.FAILURE, String.format(this.api.getMsg("NotAMemberOf"), groupBank.getName(), account.getName()));
    }
    
    @Override
    public List<String> getBanks() {
        return this.api.getAllGroupBanks();
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        this.api.createAccount(playerName);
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
        Economy_XPBank economy;
        
        public EconomyServerListener(final Economy_XPBank economy_XPBank) {
            this.economy = null;
            this.economy = economy_XPBank;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.economy.XPB == null) {
                final Plugin eco = event.getPlugin();
                if (eco.getDescription().getName().equals("XPBank")) {
                    this.economy.XPB = (XPBank)eco;
                    Economy_XPBank.this.api = Economy_XPBank.this.XPB.getAPI();
                    Economy_XPBank.this.log.info(String.format("[Economy] %s hooked.", "XPBank"));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.economy.XPB != null && event.getPlugin().getDescription().getName().equals("XPBank")) {
                this.economy.XPB = null;
                Economy_XPBank.this.log.info(String.format("[Economy] %s unhooked.", "XPBank"));
            }
        }
    }
}
