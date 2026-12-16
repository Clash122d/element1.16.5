// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption;

import javax.annotation.Nullable;
import java.util.Objects;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "CaptionVariable", generator = "Immutables")
@Immutable
final class CaptionVariableImpl implements CaptionVariable
{
    private final String key;
    private final String value;
    
    private CaptionVariableImpl(final String key, final String value) {
        this.key = Objects.requireNonNull(key, "key");
        this.value = Objects.requireNonNull(value, "value");
    }
    
    private CaptionVariableImpl(final CaptionVariableImpl original, final String key, final String value) {
        this.key = key;
        this.value = value;
    }
    
    @Override
    public String key() {
        return this.key;
    }
    
    @Override
    public String value() {
        return this.value;
    }
    
    public final CaptionVariableImpl withKey(final String value) {
        final String newValue = Objects.requireNonNull(value, "key");
        if (this.key.equals(newValue)) {
            return this;
        }
        return new CaptionVariableImpl(this, newValue, this.value);
    }
    
    public final CaptionVariableImpl withValue(final String value) {
        final String newValue = Objects.requireNonNull(value, "value");
        if (this.value.equals(newValue)) {
            return this;
        }
        return new CaptionVariableImpl(this, this.key, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof CaptionVariableImpl && this.equalTo(0, (CaptionVariableImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final CaptionVariableImpl another) {
        return this.key.equals(another.key) && this.value.equals(another.value);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.key.hashCode();
        h += (h << 5) + this.value.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "CaptionVariable{key=" + this.key + ", value=" + this.value + "}";
    }
    
    public static CaptionVariableImpl of(final String key, final String value) {
        return new CaptionVariableImpl(key, value);
    }
    
    public static CaptionVariableImpl copyOf(final CaptionVariable instance) {
        if (instance instanceof CaptionVariableImpl) {
            return (CaptionVariableImpl)instance;
        }
        return of(instance.key(), instance.value());
    }
}
