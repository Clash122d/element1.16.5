// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.boost;

import org.by1337.blib.util.NameKey;

public class Boost
{
    private final NameKey id;
    private final String permission;
    private final int externalSlots;
    private final long externalSellTime;
    
    public Boost(final NameKey id, final String permission, final int externalSlots, final long externalSellTime) {
        this.id = id;
        this.permission = permission;
        this.externalSlots = externalSlots;
        this.externalSellTime = externalSellTime;
    }
    
    public NameKey getId() {
        return this.id;
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public int getExternalSlots() {
        return this.externalSlots;
    }
    
    public long getExternalSellTime() {
        return this.externalSellTime;
    }
}
