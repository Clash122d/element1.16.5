// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.base;

import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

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
