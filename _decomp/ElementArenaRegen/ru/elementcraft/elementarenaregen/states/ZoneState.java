// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.states;

import lombok.Generated;
import ru.elementcraft.elementarenaregen.region.Zone;

public abstract class ZoneState
{
    protected final long creationTime;
    protected final Zone zone;
    
    public abstract void onAdded();
    
    public abstract void onRemove();
    
    public abstract void handle();
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName();
    }
    
    @Generated
    public ZoneState(final Zone zone) {
        this.creationTime = System.currentTimeMillis();
        this.zone = zone;
    }
    
    @Generated
    public long getCreationTime() {
        return this.creationTime;
    }
    
    @Generated
    public Zone getZone() {
        return this.zone;
    }
}
