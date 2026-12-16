// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault.economy.plugins;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import java.util.List;
import com.iCo6.system.Holdings;
import net.milkbowl.vault.economy.EconomyResponse;
import com.iCo6.Constants;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import com.iCo6.system.Accounts;
import com.iCo6.iConomy;
import org.bukkit.plugin.Plugin;
import java.util.logging.Logger;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Economy_iConomy6 extends AbstractEconomy
{
    private final Logger log;
    private String name;
    private Plugin plugin;
    protected iConomy economy;
    private Accounts accounts;
    
    public Economy_iConomy6(final Plugin plugin) {
        this.name = "iConomy ";
        this.plugin = null;
        this.economy = null;
        this.plugin = plugin;
        this.log = plugin.getLogger();
        Bukkit.getServer().getPluginManager().registerEvents((Listener)new EconomyServerListener(this), plugin);
        this.log.warning("iConomy - If you are using Flatfile storage be aware that versions 6, 7 and 8 have a CRITICAL bug which can wipe ALL iconomy data.");
        this.log.warning("if you're using Votifier, or any other plugin which handles economy data in a threaded manner your server is at risk!");
        this.log.warning("it is highly suggested to use SQL with iCo6 or to use an alternative economy plugin!");
        if (this.economy == null) {
            final Plugin ec = plugin.getServer().getPluginManager().getPlugin("iConomy");
            if (ec != null && ec.isEnabled() && ec.getClass().getName().equals("com.iCo6.iConomy")) {
                final String version = ec.getDescription().getVersion().split("\\.")[0];
                this.name += version;
                this.economy = (iConomy)ec;
                this.accounts = new Accounts();
                this.log.info(String.format("[Economy] %s hooked.", this.name));
            }
        }
    }
    
    @Override
    public boolean isEnabled() {
        return this.economy != null && this.economy.isEnabled();
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String format(final double amount) {
        return iConomy.format(amount);
    }
    
    @Override
    public String currencyNameSingular() {
        return Constants.Nodes.Major.getStringList().get(0);
    }
    
    @Override
    public String currencyNamePlural() {
        return Constants.Nodes.Major.getStringList().get(1);
    }
    
    @Override
    public double getBalance(final String playerName) {
        if (this.accounts.exists(playerName)) {
            return this.accounts.get(playerName).getHoldings().getBalance();
        }
        return 0.0;
    }
    
    @Override
    public EconomyResponse withdrawPlayer(final String playerName, final double amount) {
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot withdraw negative funds");
        }
        final Holdings holdings = this.accounts.get(playerName).getHoldings();
        if (holdings.hasEnough(amount)) {
            holdings.subtract(amount);
            return new EconomyResponse(amount, holdings.getBalance(), EconomyResponse.ResponseType.SUCCESS, null);
        }
        return new EconomyResponse(0.0, holdings.getBalance(), EconomyResponse.ResponseType.FAILURE, "Insufficient funds");
    }
    
    @Override
    public EconomyResponse depositPlayer(final String playerName, final double amount) {
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot desposit negative funds");
        }
        final Holdings holdings = this.accounts.get(playerName).getHoldings();
        holdings.add(amount);
        return new EconomyResponse(amount, holdings.getBalance(), EconomyResponse.ResponseType.SUCCESS, null);
    }
    
    @Override
    public boolean has(final String playerName, final double amount) {
        return this.getBalance(playerName) >= amount;
    }
    
    @Override
    public EconomyResponse createBank(final String name, final String player) {
        if (this.accounts.exists(name)) {
            return new EconomyResponse(0.0, this.accounts.get(name).getHoldings().getBalance(), EconomyResponse.ResponseType.FAILURE, "That account already exists.");
        }
        final boolean created = this.accounts.create(name);
        if (created) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.SUCCESS, "");
        }
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "There was an error creating the account");
    }
    
    @Override
    public EconomyResponse deleteBank(final String name) {
        if (this.accounts.exists(name)) {
            this.accounts.remove(new String[] { name });
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.SUCCESS, "");
        }
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "That bank account does not exist.");
    }
    
    @Override
    public EconomyResponse bankHas(final String name, final double amount) {
        if (this.has(name, amount)) {
            return new EconomyResponse(0.0, amount, EconomyResponse.ResponseType.SUCCESS, "");
        }
        return new EconomyResponse(0.0, this.accounts.get(name).getHoldings().getBalance(), EconomyResponse.ResponseType.FAILURE, "The account does not have enough!");
    }
    
    @Override
    public EconomyResponse bankWithdraw(final String name, final double amount) {
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot withdraw negative funds");
        }
        return this.withdrawPlayer(name, amount);
    }
    
    @Override
    public EconomyResponse bankDeposit(final String name, final double amount) {
        if (amount < 0.0) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "Cannot desposit negative funds");
        }
        return this.depositPlayer(name, amount);
    }
    
    @Override
    public EconomyResponse isBankOwner(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "iConomy 6 does not support Bank owners.");
    }
    
    @Override
    public EconomyResponse isBankMember(final String name, final String playerName) {
        return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.NOT_IMPLEMENTED, "iConomy 6 does not support Bank members.");
    }
    
    @Override
    public EconomyResponse bankBalance(final String name) {
        if (!this.accounts.exists(name)) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "There is no bank account with that name");
        }
        return new EconomyResponse(0.0, this.accounts.get(name).getHoldings().getBalance(), EconomyResponse.ResponseType.SUCCESS, null);
    }
    
    @Override
    public List<String> getBanks() {
        throw new UnsupportedOperationException("iConomy does not support listing of bank accounts");
    }
    
    @Override
    public boolean hasBankSupport() {
        return true;
    }
    
    @Override
    public boolean hasAccount(final String playerName) {
        return this.accounts.exists(playerName);
    }
    
    @Override
    public boolean createPlayerAccount(final String playerName) {
        return !this.hasAccount(playerName) && this.accounts.create(playerName);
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
        Economy_iConomy6 economy;
        
        public EconomyServerListener(final Economy_iConomy6 economy) {
            this.economy = null;
            this.economy = economy;
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginEnable(final PluginEnableEvent event) {
            if (this.economy.economy == null) {
                final Plugin ec = event.getPlugin();
                if (ec.getClass().getName().equals("com.iCo6.iConomy")) {
                    final String version = ec.getDescription().getVersion().split("\\.")[0];
                    Economy_iConomy6.this.name += version;
                    this.economy.economy = (iConomy)ec;
                    Economy_iConomy6.this.accounts = new Accounts();
                    Economy_iConomy6.this.log.info(String.format("[Economy] %s hooked.", this.economy.name));
                }
            }
        }
        
        @EventHandler(priority = EventPriority.MONITOR)
        public void onPluginDisable(final PluginDisableEvent event) {
            if (this.economy.economy != null && event.getPlugin().getDescription().getName().equals("iConomy")) {
                this.economy.economy = null;
                Economy_iConomy6.this.log.info(String.format("[Economy] %s unhooked.", this.economy.name));
            }
        }
    }
}
