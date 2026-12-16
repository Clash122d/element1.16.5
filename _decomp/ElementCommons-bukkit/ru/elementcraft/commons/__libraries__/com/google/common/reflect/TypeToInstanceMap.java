// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.reflect;

import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.CanIgnoreReturnValue;
import ru.elementcraft.commons.__libraries__.javax.annotation.CheckForNull;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotMock;
import java.util.Map;

@DoNotMock("Use ImmutableTypeToInstanceMap or MutableTypeToInstanceMap")
@ElementTypesAreNonnullByDefault
public interface TypeToInstanceMap<B> extends Map<TypeToken<? extends B>, B>
{
    @CheckForNull
     <T extends B> T getInstance(final Class<T> type);
    
    @CheckForNull
     <T extends B> T getInstance(final TypeToken<T> type);
    
    @CheckForNull
    @CanIgnoreReturnValue
     <T extends B> T putInstance(final Class<T> type, @ParametricNullness final T value);
    
    @CheckForNull
    @CanIgnoreReturnValue
     <T extends B> T putInstance(final TypeToken<T> type, @ParametricNullness final T value);
}
