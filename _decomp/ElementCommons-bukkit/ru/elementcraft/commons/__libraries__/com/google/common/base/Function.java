// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.base;

import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

@FunctionalInterface
@ElementTypesAreNonnullByDefault
@GwtCompatible
public interface Function<F, T> extends java.util.function.Function<F, T>
{
    @ParametricNullness
    T apply(@ParametricNullness final F input);
    
    boolean equals(@CheckForNull final Object object);
}
