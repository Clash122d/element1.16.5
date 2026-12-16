// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.query;

import java.util.Objects;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface OptionKey<T>
{
    default <T> OptionKey<T> of(final String name, final Class<T> type) {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(type, "type");
        return new SimpleOptionKey<T>(name, type);
    }
    
    String name();
    
    Class<T> type();
}
