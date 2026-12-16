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
@Generated(from = "Caption", generator = "Immutables")
@Immutable
final class CaptionImpl implements Caption
{
    private final String key;
    
    private CaptionImpl(final String key) {
        this.key = Objects.requireNonNull(key, "key");
    }
    
    private CaptionImpl(final CaptionImpl original, final String key) {
        this.key = key;
    }
    
    @Override
    public String key() {
        return this.key;
    }
    
    public final CaptionImpl withKey(final String value) {
        final String newValue = Objects.requireNonNull(value, "key");
        if (this.key.equals(newValue)) {
            return this;
        }
        return new CaptionImpl(this, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof CaptionImpl && this.equalTo(0, (CaptionImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final CaptionImpl another) {
        return this.key.equals(another.key);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.key.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "Caption{key=" + this.key + "}";
    }
    
    public static CaptionImpl of(final String key) {
        return new CaptionImpl(key);
    }
    
    public static CaptionImpl copyOf(final Caption instance) {
        if (instance instanceof CaptionImpl) {
            return (CaptionImpl)instance;
        }
        return of(instance.key());
    }
}
