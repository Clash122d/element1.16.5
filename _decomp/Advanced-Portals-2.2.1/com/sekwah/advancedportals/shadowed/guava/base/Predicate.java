// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.base;

import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@FunctionalInterface
@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface Predicate<T> extends java.util.function.Predicate<T>
{
    boolean apply(@ParametricNullness final T input);
    
    boolean equals(@CheckForNull final Object object);
    
    default boolean test(@ParametricNullness final T input) {
        return this.apply(input);
    }
}
