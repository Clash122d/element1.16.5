// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.com.google.inject.Stage;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.UnmodifiableIterator;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProvisionListener;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheLoader;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheBuilder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.LoadingCache;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProvisionListenerBinding;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import ru.elementcraft.commons.__libraries__.com.google.inject.Key;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;

final class ProvisionListenerCallbackStore
{
    private static final ImmutableSet<Key<?>> INTERNAL_BINDINGS;
    private final ImmutableList<ProvisionListenerBinding> listenerBindings;
    private final LoadingCache<KeyBinding, ProvisionListenerStackCallback<?>> cache;
    
    ProvisionListenerCallbackStore(final List<ProvisionListenerBinding> listenerBindings) {
        this.cache = CacheBuilder.newBuilder().build((CacheLoader<? super KeyBinding, ProvisionListenerStackCallback<?>>)new CacheLoader<KeyBinding, ProvisionListenerStackCallback<?>>() {
            @Override
            public ProvisionListenerStackCallback<?> load(final KeyBinding key) {
                return ProvisionListenerCallbackStore.this.create(key.binding);
            }
        });
        this.listenerBindings = ImmutableList.copyOf((Collection<? extends ProvisionListenerBinding>)listenerBindings);
    }
    
    public <T> ProvisionListenerStackCallback<T> get(final Binding<T> binding) {
        if (!ProvisionListenerCallbackStore.INTERNAL_BINDINGS.contains(binding.getKey())) {
            final ProvisionListenerStackCallback<T> callback = (ProvisionListenerStackCallback<T>)this.cache.getUnchecked(new KeyBinding(binding.getKey(), binding));
            return callback.hasListeners() ? callback : null;
        }
        return null;
    }
    
    boolean remove(final Binding<?> type) {
        return this.cache.asMap().remove(type) != null;
    }
    
    private <T> ProvisionListenerStackCallback<T> create(final Binding<T> binding) {
        List<ProvisionListener> listeners = null;
        for (final ProvisionListenerBinding provisionBinding : this.listenerBindings) {
            if (provisionBinding.getBindingMatcher().matches(binding)) {
                if (listeners == null) {
                    listeners = (List<ProvisionListener>)Lists.newArrayList();
                }
                listeners.addAll(provisionBinding.getListeners());
            }
        }
        if (listeners == null || listeners.isEmpty()) {
            return ProvisionListenerStackCallback.emptyListener();
        }
        return new ProvisionListenerStackCallback<T>(binding, listeners);
    }
    
    static {
        INTERNAL_BINDINGS = ImmutableSet.of(Key.get(Injector.class), (Key<Injector>)Key.get(Stage.class), (Key<Injector>)Key.get(Logger.class));
    }
    
    private static class KeyBinding
    {
        final Key<?> key;
        final Binding<?> binding;
        
        KeyBinding(final Key<?> key, final Binding<?> binding) {
            this.key = key;
            this.binding = binding;
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof KeyBinding && this.key.equals(((KeyBinding)obj).key);
        }
        
        @Override
        public int hashCode() {
            return this.key.hashCode();
        }
    }
}
