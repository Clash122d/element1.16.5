// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.syncdata;

import me.yic.xconomy.info.RecordInfo;
import me.yic.xconomy.data.DataLink;
import me.yic.xconomy.data.caches.Cache;
import java.util.UUID;
import me.yic.xconomy.info.SyncType;
import java.math.BigDecimal;

public class SyncBalanceAll extends SyncData
{
    private final boolean isall;
    private final Boolean c;
    private final BigDecimal amount;
    
    public SyncBalanceAll(final boolean isall, final Boolean c, final BigDecimal amount) {
        super(SyncType.BALANCEALL, null);
        this.isall = isall;
        this.c = c;
        this.amount = amount;
    }
    
    public boolean getisOnline() {
        return !this.isall;
    }
    
    public Boolean getC() {
        return this.c;
    }
    
    public BigDecimal getAmount() {
        return this.amount;
    }
    
    @Override
    public void SyncStart() {
        Cache.clearCache();
        if (this.getisOnline()) {
            DataLink.saveall("online", this.getAmount(), this.getC(), null);
        }
    }
}
