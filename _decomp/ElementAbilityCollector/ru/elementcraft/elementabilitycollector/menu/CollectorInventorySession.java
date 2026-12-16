// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.menu;

import lombok.Generated;
import ru.elementcraft.elementabilitycollector.repository.entity.CollectedSlotsEntity;
import java.util.UUID;
import ru.elementcraft.elementabilitycollector.repository.WrappedCache;
import com.projectkorra.projectkorra.BendingPlayer;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;

public class CollectorInventorySession extends InventorySessionImpl
{
    private final BendingPlayer bendingPlayer;
    private final WrappedCache<UUID, CollectedSlotsEntity> wrappedCache;
    private boolean edit;
    private boolean changed;
    
    @Generated
    public BendingPlayer getBendingPlayer() {
        return this.bendingPlayer;
    }
    
    @Generated
    public WrappedCache<UUID, CollectedSlotsEntity> getWrappedCache() {
        return this.wrappedCache;
    }
    
    @Generated
    public boolean isEdit() {
        return this.edit;
    }
    
    @Generated
    public boolean isChanged() {
        return this.changed;
    }
    
    @Generated
    public void setEdit(final boolean edit) {
        this.edit = edit;
    }
    
    @Generated
    public void setChanged(final boolean changed) {
        this.changed = changed;
    }
    
    @Generated
    public String toString() {
        return "CollectorInventorySession(bendingPlayer=" + String.valueOf(this.getBendingPlayer()) + ", wrappedCache=" + String.valueOf(this.getWrappedCache()) + ", edit=" + this.isEdit() + ", changed=" + this.isChanged();
    }
    
    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CollectorInventorySession)) {
            return false;
        }
        final CollectorInventorySession other = (CollectorInventorySession)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isEdit() != other.isEdit()) {
            return false;
        }
        if (this.isChanged() != other.isChanged()) {
            return false;
        }
        final Object this$bendingPlayer = this.getBendingPlayer();
        final Object other$bendingPlayer = other.getBendingPlayer();
        Label_0091: {
            if (this$bendingPlayer == null) {
                if (other$bendingPlayer == null) {
                    break Label_0091;
                }
            }
            else if (this$bendingPlayer.equals(other$bendingPlayer)) {
                break Label_0091;
            }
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
        return other instanceof CollectorInventorySession;
    }
    
    @Generated
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isEdit() ? 79 : 97);
        result = result * 59 + (this.isChanged() ? 79 : 97);
        final Object $bendingPlayer = this.getBendingPlayer();
        result = result * 59 + (($bendingPlayer == null) ? 43 : $bendingPlayer.hashCode());
        final Object $wrappedCache = this.getWrappedCache();
        result = result * 59 + (($wrappedCache == null) ? 43 : $wrappedCache.hashCode());
        return result;
    }
    
    @Generated
    public CollectorInventorySession(final BendingPlayer bendingPlayer, final WrappedCache<UUID, CollectedSlotsEntity> wrappedCache) {
        this.edit = false;
        this.changed = false;
        this.bendingPlayer = bendingPlayer;
        this.wrappedCache = wrappedCache;
    }
}
