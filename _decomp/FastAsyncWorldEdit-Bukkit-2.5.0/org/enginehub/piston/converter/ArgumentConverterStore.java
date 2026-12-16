// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.Iterator;
import java.util.function.Supplier;
import org.enginehub.piston.inject.Key;

public interface ArgumentConverterStore extends ArgumentConverterAccess
{
     <T> void registerConverter(final Key<T> p0, final ArgumentConverter<T> p1);
    
    default void registerConverters(final ArgumentConverterAccess converters) {
        for (final Key<Object> typeSafeKey : converters.keySet()) {
            final Key<?> key = typeSafeKey;
            final ArgumentConverter<Object> converter = converters.getConverter(key).orElseThrow((Supplier<? extends Throwable>)IllegalStateException::new);
            this.registerConverter(typeSafeKey, converter);
        }
    }
}
