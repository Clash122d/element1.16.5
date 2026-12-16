// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.base;

import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible
final class NullnessCasts
{
    @ParametricNullness
    static <T> T uncheckedCastNullableTToT(@CheckForNull final T t) {
        return t;
    }
    
    private NullnessCasts() {
    }
}
