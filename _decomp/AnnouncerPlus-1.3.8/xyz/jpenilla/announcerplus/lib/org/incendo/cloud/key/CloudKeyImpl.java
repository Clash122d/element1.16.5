// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "CloudKey", generator = "Immutables")
@Immutable
final class CloudKeyImpl<T> extends CloudKey<T>
{
    private final String name;
    private final TypeToken<T> type;
    
    private CloudKeyImpl(final String name, final TypeToken<T> type) {
        this.name = Objects.requireNonNull(name, "name");
        this.type = Objects.requireNonNull(type, "type");
    }
    
    private CloudKeyImpl(final CloudKeyImpl<T> original, final String name, final TypeToken<T> type) {
        this.name = name;
        this.type = type;
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public TypeToken<T> type() {
        return this.type;
    }
    
    public final CloudKeyImpl<T> withName(final String value) {
        final String newValue = Objects.requireNonNull(value, "name");
        if (this.name.equals(newValue)) {
            return this;
        }
        return new CloudKeyImpl<T>(this, newValue, this.type);
    }
    
    public final CloudKeyImpl<T> withType(final TypeToken<T> value) {
        if (this.type == value) {
            return this;
        }
        final TypeToken<T> newValue = Objects.requireNonNull(value, "type");
        return new CloudKeyImpl<T>(this, this.name, newValue);
    }
    
    @Override
    public String toString() {
        return "CloudKey{name=" + this.name + ", type=" + this.type + "}";
    }
    
    public static <T> CloudKeyImpl<T> of(final String name, final TypeToken<T> type) {
        return new CloudKeyImpl<T>(name, type);
    }
    
    public static <T> CloudKeyImpl<T> copyOf(final CloudKey<T> instance) {
        if (instance instanceof CloudKeyImpl) {
            return (CloudKeyImpl)instance;
        }
        return of(instance.name(), instance.type());
    }
}
