// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.option;

import lonelibs.org.jetbrains.annotations.Nullable;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface Option<V>
{
    default Option<Boolean> booleanOption(final String id, final boolean defaultValue) {
        return OptionImpl.option(id, Boolean.class, defaultValue);
    }
    
    default <E extends Enum<E>> Option<E> enumOption(final String id, final Class<E> enumClazz, final E defaultValue) {
        return OptionImpl.option(id, enumClazz, defaultValue);
    }
    
    @NotNull
    String id();
    
    @NotNull
    Class<V> type();
    
    @Nullable
    V defaultValue();
}
