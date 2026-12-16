// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.syncdata;

import me.yic.xconomy.data.caches.Cache;
import me.yic.xconomy.info.SyncType;
import java.util.UUID;
import java.math.BigDecimal;

public class PlayerData extends SyncData
{
    private final String name;
    private BigDecimal balance;
    
    public PlayerData(final UUID uuid, final String name, final BigDecimal balance) {
        super(SyncType.UPDATEPLAYER, uuid);
        this.name = name;
        this.balance = balance;
    }
    
    protected PlayerData(final SyncType sycn, final UUID uuid, final String name, final BigDecimal balance) {
        super(sycn, uuid);
        this.name = name;
        this.balance = balance;
    }
    
    public String getName() {
        return this.name;
    }
    
    public BigDecimal getBalance() {
        return this.balance;
    }
    
    public void setBalance(final BigDecimal balance) {
        this.balance = balance;
    }
    
    @Override
    public void SyncStart() {
        Cache.insertIntoCache(this.getUniqueId(), this);
    }
}
