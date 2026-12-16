// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.depend.economy;

import me.yic.xconomy.depend.NonPlayerPlugin;
import java.util.List;
import java.util.UUID;
import me.yic.xconomy.data.syncdata.PlayerData;
import java.math.BigDecimal;
import me.yic.xconomy.data.DataFormat;
import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.data.DataLink;
import org.bukkit.OfflinePlayer;
import net.milkbowl.vault.economy.EconomyResponse;
import net.milkbowl.vault.economy.AbstractEconomy;

public class Vault extends AbstractEconomy
{
    public EconomyResponse bankBalance(final String arg0) {
        return null;
    }
    
    public EconomyResponse bankDeposit(final String arg0, final double arg1) {
        return null;
    }
    
    public EconomyResponse bankHas(final String arg0, final double arg1) {
        return null;
    }
    
    public EconomyResponse bankWithdraw(final String arg0, final double arg1) {
        return null;
    }
    
    public EconomyResponse createBank(final String arg0, final String arg1) {
        return null;
    }
    
    public boolean createPlayerAccount(final String name) {
        return true;
    }
    
    public boolean createPlayerAccount(final String name, final String arg1) {
        return this.createPlayerAccount(name);
    }
    
    public boolean createPlayerAccount(final OfflinePlayer pp) {
        if (pp.getName() == null) {
            return false;
        }
        try {
            return DataLink.newPlayer(pp.getUniqueId(), pp.getName()) && DataCon.getPlayerData(pp.getUniqueId()) != null;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public boolean createPlayerAccount(final OfflinePlayer pp, final String arg1) {
        return this.createPlayerAccount(pp);
    }
    
    public String currencyNamePlural() {
        return XConomyLoad.Config.PLURAL_NAME;
    }
    
    public String currencyNameSingular() {
        return XConomyLoad.Config.SINGULAR_NAME;
    }
    
    public EconomyResponse deleteBank(final String arg0) {
        return null;
    }
    
    public EconomyResponse depositPlayer(final String name, final double amount) {
        if (AdapterManager.BanModiftyBalance()) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "[BungeeCord] No player in server");
        }
        final double bal = this.getBalance(name);
        final BigDecimal amountFormatted = DataFormat.formatdouble(amount);
        if (DataFormat.isMAX(DataFormat.formatdouble(bal).add(amountFormatted))) {
            return new EconomyResponse(0.0, bal, EconomyResponse.ResponseType.FAILURE, "Max balance!");
        }
        if (this.isNonPlayerAccount(name)) {
            DataCon.changeaccountdata("PLUGIN", name, amountFormatted, true, null);
            return new EconomyResponse(amount, bal, EconomyResponse.ResponseType.SUCCESS, "");
        }
        final PlayerData pd = DataCon.getPlayerData(name);
        if (pd == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "No Account!");
        }
        DataCon.changeplayerdata("PLUGIN", pd.getUniqueId(), amountFormatted, true, null, null);
        return new EconomyResponse(amount, bal, EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    public EconomyResponse depositPlayer(final OfflinePlayer pp, final double amount) {
        if (AdapterManager.BanModiftyBalance()) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "[BungeeCord] No player in server");
        }
        if (DataCon.getPlayerData(pp.getUniqueId()) == null && !this.createPlayerAccount(pp)) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "No Account!");
        }
        final double bal = this.getBalance(pp);
        final BigDecimal amountFormatted = DataFormat.formatdouble(amount);
        if (DataFormat.isMAX(DataFormat.formatdouble(bal).add(amountFormatted))) {
            return new EconomyResponse(0.0, bal, EconomyResponse.ResponseType.FAILURE, "Max balance!");
        }
        DataCon.changeplayerdata("PLUGIN", pp.getUniqueId(), amountFormatted, true, null, null);
        return new EconomyResponse(amount, bal, EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    public EconomyResponse depositPlayer(final String name, final String arg1, final double amount) {
        return this.depositPlayer(name, amount);
    }
    
    public EconomyResponse depositPlayer(final OfflinePlayer pp, final String arg1, final double amount) {
        return this.depositPlayer(pp, amount);
    }
    
    public String format(final double sum) {
        return DataFormat.shown(sum);
    }
    
    public int fractionalDigits() {
        if (DataFormat.isint) {
            return 0;
        }
        return 2;
    }
    
    public double getBalance(final String name) {
        if (this.isNonPlayerAccount(name)) {
            return DataCon.getAccountBalance(name).doubleValue();
        }
        if (this.hasAccount(name)) {
            return DataCon.getPlayerData(name).getBalance().doubleValue();
        }
        return 0.0;
    }
    
    public double getBalance(final OfflinePlayer aa) {
        final UUID uuid = aa.getUniqueId();
        final PlayerData pd = DataCon.getPlayerData(uuid);
        if (pd != null) {
            return pd.getBalance().doubleValue();
        }
        return 0.0;
    }
    
    public double getBalance(final String name, final String arg1) {
        return this.getBalance(name);
    }
    
    public double getBalance(final OfflinePlayer aa, final String arg1) {
        return this.getBalance(aa);
    }
    
    public List<String> getBanks() {
        return null;
    }
    
    public String getName() {
        return "XConomy";
    }
    
    public boolean has(final String name, final double amount) {
        return this.getBalance(name) >= amount;
    }
    
    public boolean has(final String name, final String arg1, final double amount) {
        return this.has(name, amount);
    }
    
    public boolean has(final OfflinePlayer pp, final double amount) {
        return this.getBalance(pp) >= amount;
    }
    
    public boolean has(final OfflinePlayer pp, final String arg1, final double amount) {
        return this.has(pp, amount);
    }
    
    public boolean hasAccount(final String name) {
        return this.isNonPlayerAccount(name) || DataCon.getPlayerData(name) != null;
    }
    
    public boolean hasAccount(final String name, final String arg1) {
        return this.hasAccount(name);
    }
    
    public boolean hasAccount(final OfflinePlayer pp) {
        return DataCon.getPlayerData(pp.getUniqueId()) != null;
    }
    
    public boolean hasAccount(final OfflinePlayer pp, final String arg1) {
        return this.hasAccount(pp);
    }
    
    public boolean hasBankSupport() {
        return false;
    }
    
    public EconomyResponse isBankMember(final String arg0, final String arg1) {
        return null;
    }
    
    public EconomyResponse isBankOwner(final String arg0, final String arg1) {
        return null;
    }
    
    public boolean isEnabled() {
        return true;
    }
    
    public EconomyResponse withdrawPlayer(final String name, final double amount) {
        if (AdapterManager.BanModiftyBalance()) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "[BungeeCord] No player in server");
        }
        final double bal = this.getBalance(name);
        final BigDecimal amountFormatted = DataFormat.formatdouble(amount);
        if (bal < amount) {
            return new EconomyResponse(0.0, bal, EconomyResponse.ResponseType.FAILURE, "Insufficient balance!");
        }
        if (this.isNonPlayerAccount(name)) {
            DataCon.changeaccountdata("PLUGIN", name, amountFormatted, false, null);
            return new EconomyResponse(amount, bal, EconomyResponse.ResponseType.SUCCESS, "");
        }
        final PlayerData pd = DataCon.getPlayerData(name);
        if (pd == null) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "No Account!");
        }
        DataCon.changeplayerdata("PLUGIN", pd.getUniqueId(), amountFormatted, false, null, null);
        return new EconomyResponse(amount, bal, EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    public EconomyResponse withdrawPlayer(final OfflinePlayer pp, final double amount) {
        if (AdapterManager.BanModiftyBalance()) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "[BungeeCord] No player in server");
        }
        if (DataCon.getPlayerData(pp.getUniqueId()) == null && !this.createPlayerAccount(pp)) {
            return new EconomyResponse(0.0, 0.0, EconomyResponse.ResponseType.FAILURE, "No Account!");
        }
        final double bal = this.getBalance(pp);
        final BigDecimal amountFormatted = DataFormat.formatdouble(amount);
        if (bal < amount) {
            return new EconomyResponse(0.0, bal, EconomyResponse.ResponseType.FAILURE, "Insufficient balance!");
        }
        DataCon.changeplayerdata("PLUGIN", pp.getUniqueId(), amountFormatted, false, null, null);
        return new EconomyResponse(amount, bal, EconomyResponse.ResponseType.SUCCESS, "");
    }
    
    public EconomyResponse withdrawPlayer(final String name, final String arg1, final double amount) {
        return this.withdrawPlayer(name, amount);
    }
    
    public EconomyResponse withdrawPlayer(final OfflinePlayer pp, final String arg1, final double amount) {
        return this.withdrawPlayer(pp, amount);
    }
    
    private boolean isNonPlayerAccount(final String name) {
        if (NonPlayerPlugin.containinfields(name)) {
            return true;
        }
        if (!XConomyLoad.Config.NON_PLAYER_ACCOUNT) {
            return false;
        }
        if (name.length() >= 17) {
            return true;
        }
        if (XConomyLoad.Config.NON_PLAYER_ACCOUNT_SUBSTRING == null) {
            return DataCon.hasaccountdatacache(name) || DataCon.getPlayerData(name) == null;
        }
        return DataCon.containinfieldslist(name);
    }
}
