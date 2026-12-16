// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import javax.annotation.concurrent.NotThreadSafe;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.Collections;
import javax.annotation.Nullable;
import java.util.Map;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.STABLE, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "ConstantCaptionProvider", generator = "Immutables")
@Immutable
public final class ImmutableConstantCaptionProvider<C> extends ConstantCaptionProvider<C>
{
    private final Map<Caption, String> captions;
    
    private ImmutableConstantCaptionProvider(final Map<? extends Caption, ? extends String> captions) {
        this.captions = createUnmodifiableMap(true, false, captions);
    }
    
    private ImmutableConstantCaptionProvider(final ImmutableConstantCaptionProvider<C> original, final Map<Caption, String> captions) {
        this.captions = captions;
    }
    
    @Override
    public Map<Caption, String> captions() {
        return this.captions;
    }
    
    public final ImmutableConstantCaptionProvider<C> withCaptions(final Map<? extends Caption, ? extends String> entries) {
        if (this.captions == entries) {
            return this;
        }
        final Map<Caption, String> newValue = createUnmodifiableMap(true, false, entries);
        return new ImmutableConstantCaptionProvider<C>(this, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof ImmutableConstantCaptionProvider && this.equalTo(0, (ImmutableConstantCaptionProvider<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final ImmutableConstantCaptionProvider<?> another) {
        return this.captions.equals(another.captions);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.captions.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "ConstantCaptionProvider{captions=" + this.captions + "}";
    }
    
    public static <C> ImmutableConstantCaptionProvider<C> of(final Map<? extends Caption, ? extends String> captions) {
        return new ImmutableConstantCaptionProvider<C>(captions);
    }
    
    public static <C> ImmutableConstantCaptionProvider<C> copyOf(final ConstantCaptionProvider<C> instance) {
        if (instance instanceof ImmutableConstantCaptionProvider) {
            return (ImmutableConstantCaptionProvider)instance;
        }
        return builder().from(instance).build();
    }
    
    public static <C> Builder<C> builder() {
        return new Builder<C>();
    }
    
    private static <K, V> Map<K, V> createUnmodifiableMap(final boolean checkNulls, final boolean skipNulls, final Map<? extends K, ? extends V> map) {
        switch (map.size()) {
            case 0: {
                return Collections.emptyMap();
            }
            case 1: {
                final Map.Entry<? extends K, ? extends V> e = map.entrySet().iterator().next();
                final K k = (K)e.getKey();
                final V v = (V)e.getValue();
                if (checkNulls) {
                    Objects.requireNonNull(k, "key");
                    final V obj;
                    Objects.requireNonNull(obj, ((obj = v) == null) ? ("value for key: " + k) : null);
                }
                if (skipNulls && (k == null || v == null)) {
                    return Collections.emptyMap();
                }
                return Collections.singletonMap(k, v);
            }
            default: {
                final Map<K, V> linkedMap = new LinkedHashMap<K, V>(map.size() * 4 / 3 + 1);
                if (skipNulls || checkNulls) {
                    for (final Map.Entry<? extends K, ? extends V> e2 : map.entrySet()) {
                        final K i = (K)e2.getKey();
                        final V v2 = (V)e2.getValue();
                        if (skipNulls) {
                            if (i == null) {
                                continue;
                            }
                            if (v2 == null) {
                                continue;
                            }
                        }
                        else if (checkNulls) {
                            Objects.requireNonNull(i, "key");
                            final V obj2;
                            Objects.requireNonNull(obj2, ((obj2 = v2) == null) ? ("value for key: " + i) : null);
                        }
                        linkedMap.put(i, v2);
                    }
                }
                else {
                    linkedMap.putAll(map);
                }
                return Collections.unmodifiableMap((Map<? extends K, ? extends V>)linkedMap);
            }
        }
    }
    
    @Generated(from = "ConstantCaptionProvider", generator = "Immutables")
    @NotThreadSafe
    public static final class Builder<C>
    {
        private Map<Caption, String> captions;
        
        private Builder() {
            this.captions = null;
        }
        
        @CanIgnoreReturnValue
        public final Builder<C> from(final ConstantCaptionProvider<C> instance) {
            Objects.requireNonNull(instance, "instance");
            this.putAllCaptions(instance.captions());
            return this;
        }
        
        @CanIgnoreReturnValue
        public final Builder<C> putCaption(final Caption key, final String value) {
            if (this.captions == null) {
                this.captions = new LinkedHashMap<Caption, String>();
            }
            this.captions.put(Objects.requireNonNull(key, "captions key"), Objects.requireNonNull(value, (value == null) ? ("captions value for key: " + key) : null));
            return this;
        }
        
        @CanIgnoreReturnValue
        public final Builder<C> putCaption(final Map.Entry<? extends Caption, ? extends String> entry) {
            if (this.captions == null) {
                this.captions = new LinkedHashMap<Caption, String>();
            }
            final Caption k = (Caption)entry.getKey();
            final String v = (String)entry.getValue();
            final String obj;
            this.captions.put(Objects.requireNonNull(k, "captions key"), Objects.requireNonNull(obj, ((obj = v) == null) ? ("captions value for key: " + k) : null));
            return this;
        }
        
        @CanIgnoreReturnValue
        public final Builder<C> captions(final Map<? extends Caption, ? extends String> entries) {
            this.captions = new LinkedHashMap<Caption, String>();
            return this.putAllCaptions(entries);
        }
        
        @CanIgnoreReturnValue
        public final Builder<C> putAllCaptions(final Map<? extends Caption, ? extends String> entries) {
            if (this.captions == null) {
                this.captions = new LinkedHashMap<Caption, String>();
            }
            for (final Map.Entry<? extends Caption, ? extends String> e : entries.entrySet()) {
                final Caption k = (Caption)e.getKey();
                final String v = (String)e.getValue();
                final String obj;
                this.captions.put(Objects.requireNonNull(k, "captions key"), Objects.requireNonNull(obj, ((obj = v) == null) ? ("captions value for key: " + k) : null));
            }
            return this;
        }
        
        public ImmutableConstantCaptionProvider<C> build() {
            return new ImmutableConstantCaptionProvider<C>(null, (this.captions == null) ? Collections.emptyMap() : createUnmodifiableMap(false, false, (Map<?, ?>)this.captions), null);
        }
    }
}
