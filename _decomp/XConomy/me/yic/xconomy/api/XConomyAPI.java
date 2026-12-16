// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.api;

import me.yic.xconomy.info.PermissionINFO;
import me.yic.xconomy.data.caches.Cache;
import java.util.List;
import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.data.syncdata.PlayerData;
import me.yic.xconomy.data.DataLink;
import java.util.UUID;
import me.yic.xconomy.data.DataFormat;
import java.math.BigDecimal;
import me.yic.xconomy.info.SyncChannalType;
import me.yic.xconomy.XConomyLoad;
import me.yic.xconomy.XConomy;

public class XConomyAPI
{
    public String getversion() {
        return XConomy.PVersion;
    }
    
    @Deprecated
    public boolean isbungeecordmode() {
        return XConomyLoad.Config.SYNCDATA_TYPE.equals(SyncChannalType.BUNGEECORD);
    }
    
    public SyncChannalType getSyncChannalType() {
        return XConomyLoad.Config.SYNCDATA_TYPE;
    }
    
    public BigDecimal formatdouble(final String amount) {
        return DataFormat.formatString(amount);
    }
    
    public String getdisplay(final BigDecimal balance) {
        return DataFormat.shown(balance);
    }
    
    public boolean createPlayerData(final UUID uid, final String name) {
        return DataLink.newPlayer(uid, name);
    }
    
    public PlayerData getPlayerData(final UUID uid) {
        return DataCon.getPlayerData(uid);
    }
    
    public PlayerData getPlayerData(final String name) {
        return DataCon.getPlayerData(name);
    }
    
    public BigDecimal getorcreateAccountBalance(final String account) {
        return DataCon.getAccountBalance(account);
    }
    
    public boolean ismaxnumber(final BigDecimal amount) {
        return DataFormat.isMAX(amount);
    }
    
    public int changePlayerBalance(final UUID u, final String playername, final BigDecimal amount, final Boolean isadd) {
        return this.changePlayerBalance(u, playername, amount, isadd, null);
    }
    
    public int changePlayerBalance(final UUID u, final String playername, final BigDecimal amount, final Boolean isadd, final String pluginname) {
        if (XConomyLoad.getSyncData_Enable() & AdapterManager.BanModiftyBalance()) {
            return 1;
        }
        final BigDecimal bal = this.getPlayerData(u).getBalance();
        if (isadd != null) {
            if (isadd) {
                if (this.ismaxnumber(bal.add(amount))) {
                    return 3;
                }
            }
            else if (bal.compareTo(amount) < 0) {
                return 2;
            }
        }
        DataCon.changeplayerdata("PLUGIN_API", u, amount, isadd, pluginname, null);
        return 0;
    }
    
    public int changeAccountBalance(final String account, final BigDecimal amount, final Boolean isadd) {
        return this.changeAccountBalance(account, amount, isadd, null);
    }
    
    public int changeAccountBalance(final String account, final BigDecimal amount, final Boolean isadd, final String pluginname) {
        final BigDecimal bal = this.getorcreateAccountBalance(account);
        if (isadd != null) {
            if (isadd) {
                if (this.ismaxnumber(bal.add(amount))) {
                    return 3;
                }
            }
            else if (bal.compareTo(amount) < 0) {
                return 2;
            }
        }
        DataCon.changeaccountdata("PLUGIN_API", account, amount, isadd, pluginname);
        return 0;
    }
    
    public List<String> getbalancetop() {
        return Cache.baltop_papi;
    }
    
    public BigDecimal getsumbalance() {
        return Cache.sumbalance;
    }
    
    public boolean getglobalpermission(final String permission) {
        return !permission.equalsIgnoreCase("pay") || PermissionINFO.getGlobalPayment();
    }
    
    public void setglobalpermission(final String permission, final boolean vaule) {
        PermissionINFO.globalpayment = vaule;
    }
    
    public Boolean getpaymentpermission(final UUID uid) {
        return PermissionINFO.getPaymentPermission(uid);
    }
    
    public void setpaymentpermission(final UUID uid, final Boolean vaule) {
        PermissionINFO.setPaymentPermission(uid, vaule);
    }
    
    public Boolean getpaytoggle(final UUID uid) {
        return PermissionINFO.getRPaymentPermission(uid);
    }
    
    public void setpaytoggle(final UUID uid, final boolean vaule) {
        PermissionINFO.setRPaymentPermission(uid, vaule);
    }
}
