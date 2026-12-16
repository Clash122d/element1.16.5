// 
// Decompiled by Procyon v0.6.0
// 

package net.milkbowl.vault;

import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.Plugin;
import net.milkbowl.vault.economy.Economy;
import com.nijikokun.register.payment.Method;

public class VaultEco implements Method
{
    private Vault vault;
    private Economy economy;
    
    public Vault getPlugin() {
        return this.vault;
    }
    
    public boolean createAccount(final String name, final Double amount) {
        return this.economy.createBank(name, "").transactionSuccess() && this.economy.bankDeposit(name, amount).transactionSuccess();
    }
    
    public String getName() {
        return this.vault.getDescription().getName();
    }
    
    public String getVersion() {
        return this.vault.getDescription().getVersion();
    }
    
    public int fractionalDigits() {
        return this.economy.fractionalDigits();
    }
    
    public String format(final double amount) {
        return this.economy.format(amount);
    }
    
    public boolean hasBanks() {
        return this.economy.hasBankSupport();
    }
    
    public boolean hasBank(final String bank) {
        return this.economy.getBanks().contains(bank);
    }
    
    public boolean hasAccount(final String name) {
        return this.economy.hasAccount(name);
    }
    
    public boolean hasBankAccount(final String bank, final String name) {
        return this.economy.isBankOwner(bank, name).transactionSuccess() || this.economy.isBankMember(bank, name).transactionSuccess();
    }
    
    public boolean createAccount(final String name) {
        return this.economy.createPlayerAccount(name);
    }
    
    public Method.MethodAccount getAccount(final String name) {
        if (!this.hasAccount(name)) {
            return null;
        }
        return (Method.MethodAccount)new VaultAccount(name, this.economy);
    }
    
    public Method.MethodBankAccount getBankAccount(final String bank, final String name) {
        if (!this.hasBankAccount(bank, name)) {
            return null;
        }
        return (Method.MethodBankAccount)new VaultBankAccount(bank, this.economy);
    }
    
    public boolean isCompatible(final Plugin plugin) {
        return plugin instanceof Vault;
    }
    
    public void setPlugin(final Plugin plugin) {
        this.vault = (Vault)plugin;
        final RegisteredServiceProvider<Economy> economyProvider = (RegisteredServiceProvider<Economy>)this.vault.getServer().getServicesManager().getRegistration((Class)Economy.class);
        if (economyProvider != null) {
            this.economy = (Economy)economyProvider.getProvider();
        }
    }
    
    public class VaultAccount implements Method.MethodAccount
    {
        private final String name;
        private final Economy economy;
        
        public VaultAccount(final String name, final Economy economy) {
            this.name = name;
            this.economy = economy;
        }
        
        public double balance() {
            return this.economy.getBalance(this.name);
        }
        
        public boolean set(final double amount) {
            return this.economy.withdrawPlayer(this.name, this.balance()).transactionSuccess() && (amount == 0.0 || this.economy.depositPlayer(this.name, amount).transactionSuccess());
        }
        
        public boolean add(final double amount) {
            return this.economy.depositPlayer(this.name, amount).transactionSuccess();
        }
        
        public boolean subtract(final double amount) {
            return this.economy.withdrawPlayer(this.name, amount).transactionSuccess();
        }
        
        public boolean multiply(final double amount) {
            final double balance = this.balance();
            return this.set(balance * amount);
        }
        
        public boolean divide(final double amount) {
            final double balance = this.balance();
            return this.set(balance / amount);
        }
        
        public boolean hasEnough(final double amount) {
            return this.balance() >= amount;
        }
        
        public boolean hasOver(final double amount) {
            return this.balance() > amount;
        }
        
        public boolean hasUnder(final double amount) {
            return this.balance() < amount;
        }
        
        public boolean isNegative() {
            return this.balance() < 0.0;
        }
        
        public boolean remove() {
            return this.set(0.0);
        }
    }
    
    public class VaultBankAccount implements Method.MethodBankAccount
    {
        private final String bank;
        private final Economy economy;
        
        public VaultBankAccount(final String bank, final Economy economy) {
            this.bank = bank;
            this.economy = economy;
        }
        
        public String getBankName() {
            return this.bank;
        }
        
        public int getBankId() {
            return -1;
        }
        
        public double balance() {
            return this.economy.bankBalance(this.bank).balance;
        }
        
        public boolean set(final double amount) {
            return this.economy.bankWithdraw(this.bank, this.balance()).transactionSuccess() && (amount == 0.0 || this.economy.bankDeposit(this.bank, amount).transactionSuccess());
        }
        
        public boolean add(final double amount) {
            return this.economy.bankDeposit(this.bank, amount).transactionSuccess();
        }
        
        public boolean subtract(final double amount) {
            return this.economy.bankWithdraw(this.bank, amount).transactionSuccess();
        }
        
        public boolean multiply(final double amount) {
            final double balance = this.balance();
            return this.set(balance * amount);
        }
        
        public boolean divide(final double amount) {
            final double balance = this.balance();
            return this.set(balance / amount);
        }
        
        public boolean hasEnough(final double amount) {
            return this.balance() >= amount;
        }
        
        public boolean hasOver(final double amount) {
            return this.balance() > amount;
        }
        
        public boolean hasUnder(final double amount) {
            return this.balance() < amount;
        }
        
        public boolean isNegative() {
            return this.balance() < 0.0;
        }
        
        public boolean remove() {
            return this.set(0.0);
        }
    }
}
