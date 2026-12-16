// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.menu;

import lombok.Generated;
import me.realized.duels.repository.entites.DuelEntity;
import java.util.UUID;
import me.realized.duels.repository.WrappedCache;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;

public class RatingInventorySession extends InventorySessionImpl
{
    private final WrappedCache<UUID, DuelEntity> wrappedCache;
    private boolean changed;
    
    @Generated
    public WrappedCache<UUID, DuelEntity> getWrappedCache() {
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
        return "RatingInventorySession(wrappedCache=" + String.valueOf(this.getWrappedCache()) + ", changed=" + this.isChanged();
    }
    
    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RatingInventorySession)) {
            return false;
        }
        final RatingInventorySession other = (RatingInventorySession)o;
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
        return other instanceof RatingInventorySession;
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
    public RatingInventorySession(final WrappedCache<UUID, DuelEntity> wrappedCache) {
        this.changed = false;
        this.wrappedCache = wrappedCache;
    }
}
