// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.converter;

import java.util.Optional;
import java.util.Collections;
import org.enginehub.piston.inject.Key;
import java.util.Set;

enum EmptyArgumentConverterAccess implements ArgumentConverterAccess
{
    INSTANCE;
    
    @Override
    public Set<Key<?>> keySet() {
        return Collections.emptySet();
    }
    
    @Override
    public <T> Optional<ArgumentConverter<T>> getConverter(final Key<T> key) {
        return Optional.empty();
    }
}
