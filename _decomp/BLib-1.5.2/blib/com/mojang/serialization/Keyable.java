// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.serialization;

import java.util.function.Function;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.stream.Stream;

public interface Keyable
{
     <T> Stream<T> keys(final DynamicOps<T> p0);
    
    default Keyable forStrings(final Supplier<Stream<String>> keys) {
        return new Keyable() {
            @Override
            public <T> Stream<T> keys(final DynamicOps<T> ops) {
                final Stream stream = keys.get();
                Objects.requireNonNull(ops);
                return stream.map(ops::createString);
            }
        };
    }
}
