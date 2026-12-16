// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.property;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import java.util.Locale;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.UUID;
import lombok.NonNull;

public class SkinIdentifier
{
    @NonNull
    private final String identifier;
    private final SkinVariant skinVariant;
    @NonNull
    private final SkinType skinType;
    
    public static SkinIdentifier ofPlayer(final UUID uuid) {
        return new SkinIdentifier(uuid.toString(), null, SkinType.PLAYER);
    }
    
    public static SkinIdentifier ofURL(final String url, @Nullable final SkinVariant skinVariant) {
        return new SkinIdentifier(url, skinVariant, SkinType.URL);
    }
    
    public static SkinIdentifier ofCustom(final String skinName) {
        return new SkinIdentifier(skinName.toLowerCase(Locale.ROOT), null, SkinType.CUSTOM);
    }
    
    @ApiStatus.Internal
    public static SkinIdentifier of(final String skinIdentifier, final SkinVariant skinVariant, final SkinType skinType) {
        return new SkinIdentifier(skinIdentifier, skinVariant, skinType);
    }
    
    @NonNull
    public String getIdentifier() {
        return this.identifier;
    }
    
    public SkinVariant getSkinVariant() {
        return this.skinVariant;
    }
    
    @NonNull
    public SkinType getSkinType() {
        return this.skinType;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SkinIdentifier)) {
            return false;
        }
        final SkinIdentifier other = (SkinIdentifier)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$identifier = this.getIdentifier();
        final Object other$identifier = other.getIdentifier();
        Label_0065: {
            if (this$identifier == null) {
                if (other$identifier == null) {
                    break Label_0065;
                }
            }
            else if (this$identifier.equals(other$identifier)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$skinVariant = this.getSkinVariant();
        final Object other$skinVariant = other.getSkinVariant();
        Label_0102: {
            if (this$skinVariant == null) {
                if (other$skinVariant == null) {
                    break Label_0102;
                }
            }
            else if (this$skinVariant.equals(other$skinVariant)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$skinType = this.getSkinType();
        final Object other$skinType = other.getSkinType();
        if (this$skinType == null) {
            if (other$skinType == null) {
                return true;
            }
        }
        else if (this$skinType.equals(other$skinType)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(@Nullable final Object other) {
        return other instanceof SkinIdentifier;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $identifier = this.getIdentifier();
        result = result * 59 + (($identifier == null) ? 43 : $identifier.hashCode());
        final Object $skinVariant = this.getSkinVariant();
        result = result * 59 + (($skinVariant == null) ? 43 : $skinVariant.hashCode());
        final Object $skinType = this.getSkinType();
        result = result * 59 + (($skinType == null) ? 43 : $skinType.hashCode());
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "SkinIdentifier(identifier=" + (Object)this.getIdentifier() + ", skinVariant=" + this.getSkinVariant() + ", skinType=" + this.getSkinType() + ")";
    }
    
    private SkinIdentifier(@NonNull final String identifier, final SkinVariant skinVariant, @NonNull final SkinType skinType) {
        if (identifier == null) {
            throw new NullPointerException("identifier is marked non-null but is null");
        }
        if (skinType == null) {
            throw new NullPointerException("skinType is marked non-null but is null");
        }
        this.identifier = identifier;
        this.skinVariant = skinVariant;
        this.skinType = skinType;
    }
}
