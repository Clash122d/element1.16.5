// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.util;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

public final class StreamHelper
{
    public static <T> Stream<T> cast(final Stream<?> stream, final Class<T> type) {
        return stream.filter(type::isInstance).map((Function<?, ? extends T>)type::cast);
    }
    
    private StreamHelper() {
    }
}
