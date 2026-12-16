// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmission.menu;

import lombok.Generated;
import ru.elementcraft.elementmission.repository.WrappedCache;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;

public class MissionInventorySession extends InventorySessionImpl
{
    private final WrappedCache wrappedCache;
    private boolean changed;
    
    @Generated
    public WrappedCache getWrappedCache() {
        return this.wrappedCache;
    }
    
    @Generated
    public boolean isChanged() {
        return this.changed;
    }
    
    @Generated
    public void setChanged(final boolean changed) {
        this.changed = changed;
    }
    
    @Generated
    public String toString() {
        return "MissionInventorySession(wrappedCache=" + String.valueOf(this.getWrappedCache()) + ", changed=" + this.isChanged();
    }
    
    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MissionInventorySession)) {
            return false;
        }
        final MissionInventorySession other = (MissionInventorySession)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isChanged() != other.isChanged()) {
            return false;
        }
        final Object this$wrappedCache = this.getWrappedCache();
        final Object other$wrappedCache = other.getWrappedCache();
        if (this$wrappedCache == null) {
            if (other$wrappedCache == null) {
                return true;
            }
        }
        else if (this$wrappedCache.equals(other$wrappedCache)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof MissionInventorySession;
    }
    
    @Generated
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isChanged() ? 79 : 97);
        final Object $wrappedCache = this.getWrappedCache();
        result = result * 59 + (($wrappedCache == null) ? 43 : $wrappedCache.hashCode());
        return result;
    }
    
    @Generated
    public MissionInventorySession(final WrappedCache wrappedCache) {
        this.changed = false;
        this.wrappedCache = wrappedCache;
    }
}
