// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.depend.economy;

import java.util.List;
import com.github.sanctum.economy.construct.EconomyAction;
import org.bukkit.Bukkit;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.data.DataCon;
import com.github.sanctum.economy.construct.account.Wallet;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import com.github.sanctum.economy.construct.account.permissive.AccountType;
import com.github.sanctum.economy.construct.account.Account;
import java.util.Locale;
import me.yic.xconomy.data.DataFormat;
import java.math.BigDecimal;
import com.github.sanctum.economy.construct.EconomyPriority;
import com.github.sanctum.economy.construct.currency.normal.EconomyCurrency;
import me.yic.xconomy.XConomy;
import org.bukkit.plugin.Plugin;
import com.github.sanctum.economy.construct.implement.AdvancedEconomy;

public class Enterprise implements AdvancedEconomy
{
    public Plugin getPlugin() {
        return (Plugin)XConomy.getInstance();
    }
    
    public String getVersion() {
        return XConomy.getInstance().getDescription().getVersion();
    }
    
    public EconomyCurrency getCurrency() {
        return null;
    }
    
    public EconomyCurrency getCurrency(final String s) {
        return null;
    }
    
    public EconomyPriority getPriority() {
        return null;
    }
    
    public String format(final BigDecimal bigDecimal) {
        return DataFormat.shown(bigDecimal);
    }
    
    public String format(final BigDecimal bigDecimal, final Locale locale) {
        return DataFormat.shown(bigDecimal);
    }
    
    public BigDecimal getMaxWalletSize() {
        return DataFormat.maxNumber;
    }
    
    public boolean isMultiWorld() {
        return false;
    }
    
    public boolean isMultiCurrency() {
        return false;
    }
    
    public boolean hasMultiAccountSupport() {
        return false;
    }
    
    public boolean hasWalletSizeLimit() {
        return false;
    }
    
    public Account getAccount(final String s) {
        return null;
    }
    
    public Account getAccount(final String s, final AccountType accountType) {
        return null;
    }
    
    public Account getAccount(final String s, final String s1) {
        return null;
    }
    
    public Account getAccount(final OfflinePlayer offlinePlayer, final AccountType accountType) {
        return null;
    }
    
    public Account getAccount(final OfflinePlayer offlinePlayer) {
        return null;
    }
    
    public Account getAccount(final String s, final OfflinePlayer offlinePlayer) {
        return null;
    }
    
    public Account getAccount(final UUID uuid) {
        return null;
    }
    
    public Account getAccount(final UUID uuid, final AccountType accountType) {
        return null;
    }
    
    public Account getAccount(final String s, final UUID uuid) {
        return null;
    }
    
    public Wallet getWallet(final String name) {
        final PlayerData pd = DataCon.getPlayerData(name);
        if (pd != null) {
            return this.getWallet(pd.getUniqueId());
        }
        return null;
    }
    
    public Wallet getWallet(final OfflinePlayer offlinePlayer) {
        return (Wallet)new EnterpriseWallet(offlinePlayer);
    }
    
    public Wallet getWallet(final UUID uuid) {
        return (Wallet)new EnterpriseWallet(Bukkit.getOfflinePlayer(uuid));
    }
    
    public EconomyAction createAccount(final AccountType accountType, final String s) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final String s, final String s1) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final String s, final BigDecimal bigDecimal) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final String s, final String s1, final String s2) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final String s, final String s1, final String s2, final BigDecimal bigDecimal) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final OfflinePlayer offlinePlayer) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final OfflinePlayer offlinePlayer, final String s) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final OfflinePlayer offlinePlayer, final BigDecimal bigDecimal) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final OfflinePlayer offlinePlayer, final String s, final String s1) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final OfflinePlayer offlinePlayer, final String s, final String s1, final BigDecimal bigDecimal) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final UUID uuid) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final UUID uuid, final String s) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final UUID uuid, final BigDecimal bigDecimal) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final UUID uuid, final String s, final String s1) {
        return null;
    }
    
    public EconomyAction createAccount(final AccountType accountType, final UUID uuid, final String s, final String s1, final BigDecimal bigDecimal) {
        return null;
    }
    
    public EconomyAction deleteWalletAccount(final Wallet wallet) {
        return null;
    }
    
    public EconomyAction deleteWalletAccount(final Wallet wallet, final String s) {
        return null;
    }
    
    public EconomyAction deleteAccount(final String s) {
        return null;
    }
    
    public EconomyAction deleteAccount(final String s, final String s1) {
        return null;
    }
    
    public EconomyAction deleteAccount(final Account account) {
        return null;
    }
    
    public EconomyAction deleteAccount(final Account account, final String s) {
        return null;
    }
    
    public List<Account> getAccounts() {
        return null;
    }
    
    public List<String> getAccountList() {
        return null;
    }
}
