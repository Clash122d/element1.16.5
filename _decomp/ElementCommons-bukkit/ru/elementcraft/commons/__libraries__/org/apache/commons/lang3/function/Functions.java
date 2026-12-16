// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function;

import java.util.function.Function;

public final class Functions
{
    public static <T, R> R apply(final Function<T, R> function, final T object) {
        return (function != null) ? function.apply(object) : null;
    }
    
    public static <T, R> Function<T, R> function(final Function<T, R> function) {
        return function;
    }
    
    private Functions() {
    }
}
