// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.syncdata;

import me.yic.xconomy.data.caches.Cache;
import me.yic.xconomy.info.SyncType;
import java.util.UUID;

public class SyncUUID extends SyncData
{
    private final String newname;
    private final String oldname;
    
    public SyncUUID(final UUID newUUID, final String newname, final String oldname) {
        super(SyncType.SYNCONLINEUUID, newUUID);
        this.newname = newname;
        this.oldname = oldname;
    }
    
    public String getNewname() {
        return this.newname;
    }
    
    public String getOldname() {
        return this.oldname;
    }
    
    @Override
    public void SyncStart() {
        Cache.syncOnlineUUIDCache(this.getOldname(), this.getNewname(), this.getUniqueId());
    }
}
