// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.base;

import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@FunctionalInterface
@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface Function<F, T> extends java.util.function.Function<F, T>
{
    @ParametricNullness
    T apply(@ParametricNullness final F input);
    
    boolean equals(@CheckForNull final Object object);
}
