// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.depend.economy;

import org.jetbrains.annotations.Nullable;
import java.util.UUID;
import me.yic.xconomy.data.DataCon;
import me.yic.xconomy.data.DataFormat;
import com.github.sanctum.economy.construct.entity.EconomyEntity;
import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.XConomyLoad;
import com.github.sanctum.economy.construct.EconomyAction;
import java.math.BigDecimal;
import org.bukkit.OfflinePlayer;
import com.github.sanctum.economy.construct.account.PlayerWallet;

public class EnterpriseWallet extends PlayerWallet
{
    public EnterpriseWallet(final OfflinePlayer player) {
        super(player);
    }
    
    public EconomyAction setBalance(final BigDecimal amount) {
        if (XConomyLoad.getSyncData_Enable() & AdapterManager.BanModiftyBalance()) {
            return new EconomyAction((EconomyEntity)this.getHolder(), false, "[BungeeCord] No player in server");
        }
        if (DataFormat.isMAX(amount)) {
            return new EconomyAction((EconomyEntity)this.getHolder(), false, "Max balance!");
        }
        DataCon.changeplayerdata("PLUGIN", this.getPlayer().getUniqueId(), amount, null, null, null);
        return new EconomyAction((EconomyEntity)this.getHolder(), true, "");
    }
    
    public EconomyAction setBalance(final BigDecimal amount, final String s) {
        return this.setBalance(amount);
    }
    
    public boolean exists() {
        return DataCon.getPlayerData(this.getPlayer().getUniqueId()) != null;
    }
    
    public boolean exists(final String s) {
        return this.exists();
    }
    
    @Nullable
    public BigDecimal getBalance() {
        final UUID uuid = this.getPlayer().getUniqueId();
        if (DataCon.getPlayerData(uuid) != null) {
            return DataCon.getPlayerData(uuid).getBalance();
        }
        return BigDecimal.ZERO;
    }
    
    @Nullable
    public BigDecimal getBalance(final String s) {
        return this.getBalance();
    }
    
    public boolean has(final BigDecimal bigDecimal) {
        final BigDecimal bal = this.getBalance();
        return bal != null && this.getBalance().compareTo(this.getBalance()) > 0;
    }
    
    public boolean has(final BigDecimal bigDecimal, final String s) {
        return this.has(bigDecimal);
    }
    
    public EconomyAction withdraw(final BigDecimal amount) {
        if (XConomyLoad.getSyncData_Enable() & AdapterManager.BanModiftyBalance()) {
            return new EconomyAction((EconomyEntity)this.getHolder(), false, "[BungeeCord] No player in server");
        }
        final BigDecimal bal = this.getBalance();
        if (bal.compareTo(amount) < 0) {
            return new EconomyAction((EconomyEntity)this.getHolder(), false, "Insufficient balance!");
        }
        final UUID playeruuid = this.getPlayer().getUniqueId();
        DataCon.changeplayerdata("PLUGIN", playeruuid, amount, false, null, null);
        return new EconomyAction((EconomyEntity)this.getHolder(), true, "");
    }
    
    public EconomyAction withdraw(final BigDecimal amount, final String s) {
        return this.withdraw(amount);
    }
    
    public EconomyAction deposit(final BigDecimal amount) {
        if (XConomyLoad.getSyncData_Enable() & AdapterManager.BanModiftyBalance()) {
            return new EconomyAction((EconomyEntity)this.getHolder(), false, "[BungeeCord] No player in server");
        }
        final BigDecimal bal = this.getBalance();
        if (DataFormat.isMAX(bal.add(amount))) {
            return new EconomyAction((EconomyEntity)this.getHolder(), false, "Max balance!");
        }
        final UUID playerUUID = this.getPlayer().getUniqueId();
        DataCon.changeplayerdata("PLUGIN", playerUUID, amount, true, null, null);
        return new EconomyAction((EconomyEntity)this.getHolder(), true, "");
    }
    
    public EconomyAction deposit(final BigDecimal amount, final String s) {
        return this.deposit(amount);
    }
}
