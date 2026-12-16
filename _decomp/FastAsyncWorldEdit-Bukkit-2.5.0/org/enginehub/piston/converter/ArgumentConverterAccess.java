// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.Optional;
import org.enginehub.piston.inject.Key;
import java.util.Set;

public interface ArgumentConverterAccess
{
    public static final ArgumentConverterAccess EMPTY = EmptyArgumentConverterAccess.INSTANCE;
    
    Set<Key<?>> keySet();
    
     <T> Optional<ArgumentConverter<T>> getConverter(final Key<T> p0);
}
