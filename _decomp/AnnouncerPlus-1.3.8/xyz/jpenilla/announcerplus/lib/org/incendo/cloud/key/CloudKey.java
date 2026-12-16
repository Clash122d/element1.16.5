// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public abstract class CloudKey<T>
{
    @API(status = API.Status.STABLE)
    public static <T> CloudKey<T> of(final String name, final TypeToken<T> type) {
        return CloudKeyImpl.of(name, type);
    }
    
    @API(status = API.Status.STABLE)
    public static <T> CloudKey<T> of(final String name, final Class<T> type) {
        return (CloudKey<T>)CloudKeyImpl.of(name, (TypeToken<Object>)TypeToken.get((Class<T>)type));
    }
    
    @API(status = API.Status.STABLE)
    public static CloudKey<Void> of(final String name) {
        return (CloudKey<Void>)CloudKeyImpl.of(name, (TypeToken<Object>)TypeToken.get((Class<T>)Void.TYPE));
    }
    
    @API(status = API.Status.STABLE)
    public static <T> CloudKey<T> cloudKey(final String name, final TypeToken<T> type) {
        return CloudKeyImpl.of(name, type);
    }
    
    @API(status = API.Status.STABLE)
    public static <T> CloudKey<T> cloudKey(final String name, final Class<T> type) {
        return (CloudKey<T>)CloudKeyImpl.of(name, (TypeToken<Object>)TypeToken.get((Class<T>)type));
    }
    
    @API(status = API.Status.STABLE)
    public static CloudKey<Void> cloudKey(final String name) {
        return (CloudKey<Void>)CloudKeyImpl.of(name, (TypeToken<Object>)TypeToken.get((Class<T>)Void.TYPE));
    }
    
    public abstract String name();
    
    public abstract TypeToken<T> type();
    
    @Override
    public final boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final CloudKey<?> that = (CloudKey<?>)other;
        return Objects.equals(this.name(), that.name());
    }
    
    @Override
    public final int hashCode() {
        return Objects.hashCode(this.name());
    }
}
