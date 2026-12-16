// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import java.util.Collections;
import com.sekwah.advancedportals.shadowed.guava.collect.Sets;
import com.sekwah.advancedportals.shadowed.guava.collect.Maps;
import java.util.Optional;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Key;
import java.util.Map;

final class InjectorJitBindingData
{
    private final Map<Key<?>, BindingImpl<?>> jitBindings;
    private final Set<Key<?>> failedJitBindings;
    private final WeakKeySet bannedKeys;
    private final Optional<InjectorJitBindingData> parent;
    private final Object lock;
    
    InjectorJitBindingData(final Optional<InjectorJitBindingData> parent) {
        this.jitBindings = (Map<Key<?>, BindingImpl<?>>)Maps.newHashMap();
        this.failedJitBindings = (Set<Key<?>>)Sets.newHashSet();
        this.parent = parent;
        this.lock = (parent.isPresent() ? parent.get().lock() : this);
        this.bannedKeys = new WeakKeySet(this.lock);
    }
    
    Map<Key<?>, BindingImpl<?>> getJitBindings() {
        return Collections.unmodifiableMap((Map<? extends Key<?>, ? extends BindingImpl<?>>)this.jitBindings);
    }
    
    BindingImpl<?> getJitBinding(final Key<?> key) {
        return this.jitBindings.get(key);
    }
    
    void putJitBinding(final Key<?> key, final BindingImpl<?> binding) {
        this.jitBindings.put(key, binding);
    }
    
    void removeJitBinding(final Key<?> key) {
        this.jitBindings.remove(key);
    }
    
    boolean isFailedJitBinding(final Key<?> key) {
        return this.failedJitBindings.contains(key);
    }
    
    void addFailedJitBinding(final Key<?> key) {
        this.failedJitBindings.add(key);
    }
    
    void banKey(final Key<?> key, final InjectorBindingData injectorBindingData, final Object source) {
        this.banKeyInParent(key, injectorBindingData, source);
        this.bannedKeys.add(key, injectorBindingData, source);
    }
    
    void banKeyInParent(final Key<?> key, final InjectorBindingData injectorBindingData, final Object source) {
        if (this.parent.isPresent()) {
            this.parent.get().banKey(key, injectorBindingData, source);
        }
    }
    
    boolean isBannedKey(final Key<?> key) {
        return this.bannedKeys.contains(key);
    }
    
    Set<Object> getSourcesForBannedKey(final Key<?> key) {
        return this.bannedKeys.getSources(key);
    }
    
    Object lock() {
        return this.lock;
    }
}
