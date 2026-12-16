// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.data.syncdata;

import me.yic.xconomy.AdapterManager;
import me.yic.xconomy.info.SyncType;
import java.util.UUID;

public class SyncMessage extends SyncData
{
    private final String name;
    private UUID ruuid;
    private final String message;
    
    public SyncMessage(final SyncType st, final UUID uuid, final String message) {
        super(st, uuid);
        this.message = message;
        this.name = null;
        this.ruuid = null;
    }
    
    public SyncMessage(final SyncType st, final String name, final String message) {
        super(st, null);
        this.message = message;
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public UUID getRUniqueId() {
        return this.ruuid;
    }
    
    public void setRUniqueId(final UUID ruuid) {
        this.ruuid = ruuid;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    @Override
    public void SyncStart() {
        AdapterManager.PLUGIN.broadcastMessage(this.getMessage());
    }
}
