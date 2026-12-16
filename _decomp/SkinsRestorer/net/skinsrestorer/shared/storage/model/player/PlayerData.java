// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.storage.model.player;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.api.property.SkinIdentifier;
import java.util.UUID;

public class PlayerData
{
    private final UUID uniqueId;
    @Nullable
    private SkinIdentifier skinIdentifier;
    
    public UUID getUniqueId() {
        return this.uniqueId;
    }
    
    @Nullable
    public SkinIdentifier getSkinIdentifier() {
        return this.skinIdentifier;
    }
    
    public void setSkinIdentifier(@Nullable final SkinIdentifier skinIdentifier) {
        this.skinIdentifier = skinIdentifier;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerData)) {
            return false;
        }
        final PlayerData other = (PlayerData)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$uniqueId = this.getUniqueId();
        final Object other$uniqueId = other.getUniqueId();
        Label_0065: {
            if (this$uniqueId == null) {
                if (other$uniqueId == null) {
                    break Label_0065;
                }
            }
            else if (this$uniqueId.equals(other$uniqueId)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$skinIdentifier = this.getSkinIdentifier();
        final Object other$skinIdentifier = other.getSkinIdentifier();
        if (this$skinIdentifier == null) {
            if (other$skinIdentifier == null) {
                return true;
            }
        }
        else if (this$skinIdentifier.equals(other$skinIdentifier)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(@Nullable final Object other) {
        return other instanceof PlayerData;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $uniqueId = this.getUniqueId();
        result = result * 59 + (($uniqueId == null) ? 43 : $uniqueId.hashCode());
        final Object $skinIdentifier = this.getSkinIdentifier();
        result = result * 59 + (($skinIdentifier == null) ? 43 : $skinIdentifier.hashCode());
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "PlayerData(uniqueId=" + this.getUniqueId() + ", skinIdentifier=" + this.getSkinIdentifier() + ")";
    }
    
    private PlayerData(final UUID uniqueId, @Nullable final SkinIdentifier skinIdentifier) {
        this.uniqueId = uniqueId;
        this.skinIdentifier = skinIdentifier;
    }
    
    @NotNull
    public static PlayerData of(final UUID uniqueId, @Nullable final SkinIdentifier skinIdentifier) {
        return new PlayerData(uniqueId, skinIdentifier);
    }
}
