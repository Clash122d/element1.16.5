// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.property;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import lombok.NonNull;

public class SkinProperty
{
    public static final String TEXTURES_NAME = "textures";
    @NonNull
    private final String value;
    @NonNull
    private final String signature;
    
    @NonNull
    public String getValue() {
        return this.value;
    }
    
    @NonNull
    public String getSignature() {
        return this.signature;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SkinProperty)) {
            return false;
        }
        final SkinProperty other = (SkinProperty)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$value = this.getValue();
        final Object other$value = other.getValue();
        Label_0065: {
            if (this$value == null) {
                if (other$value == null) {
                    break Label_0065;
                }
            }
            else if (this$value.equals(other$value)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$signature = this.getSignature();
        final Object other$signature = other.getSignature();
        if (this$signature == null) {
            if (other$signature == null) {
                return true;
            }
        }
        else if (this$signature.equals(other$signature)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(@Nullable final Object other) {
        return other instanceof SkinProperty;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $value = this.getValue();
        result = result * 59 + (($value == null) ? 43 : $value.hashCode());
        final Object $signature = this.getSignature();
        result = result * 59 + (($signature == null) ? 43 : $signature.hashCode());
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "SkinProperty(value=" + (Object)this.getValue() + ", signature=" + (Object)this.getSignature() + ")";
    }
    
    private SkinProperty(@NonNull final String value, @NonNull final String signature) {
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        if (signature == null) {
            throw new NullPointerException("signature is marked non-null but is null");
        }
        this.value = value;
        this.signature = signature;
    }
    
    @NotNull
    public static SkinProperty of(@NonNull final String value, @NonNull final String signature) {
        if (value == null) {
            throw new NullPointerException("value is marked non-null but is null");
        }
        if (signature == null) {
            throw new NullPointerException("signature is marked non-null but is null");
        }
        return new SkinProperty(value, signature);
    }
}
