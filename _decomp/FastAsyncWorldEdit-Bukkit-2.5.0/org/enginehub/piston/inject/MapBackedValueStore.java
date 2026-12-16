// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.inject;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.enginehub.piston.util.ValueProvider;
import java.util.Map;

public final class MapBackedValueStore implements InjectedValueStore
{
    private final Map<Key<?>, ValueProvider<InjectedValueAccess, ?>> providers;
    
    public static MapBackedValueStore create() {
        return create(new ConcurrentHashMap<Key<?>, ValueProvider<InjectedValueAccess, ?>>());
    }
    
    public static MapBackedValueStore create(final Map<Key<?>, ValueProvider<InjectedValueAccess, ?>> providers) {
        return new MapBackedValueStore(providers);
    }
    
    private MapBackedValueStore(final Map<Key<?>, ValueProvider<InjectedValueAccess, ?>> providers) {
        this.providers = providers;
    }
    
    @Override
    public <T> void injectValue(final Key<T> key, final ValueProvider<InjectedValueAccess, T> provider) {
        this.providers.put(key, provider);
    }
    
    @Override
    public <T> Optional<T> injectedValue(final Key<T> key, final InjectedValueAccess context) {
        final ValueProvider<InjectedValueAccess, T> provider = (ValueProvider<InjectedValueAccess, T>)this.providers.get(key);
        return Optional.ofNullable(provider).flatMap(p -> p.value(context));
    }
}
