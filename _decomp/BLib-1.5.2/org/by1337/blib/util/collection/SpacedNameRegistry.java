// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util.collection;

import org.jetbrains.annotations.NotNull;
import java.util.Objects;
import org.by1337.blib.text.MessageFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import java.util.HashSet;
import org.jetbrains.annotations.Nullable;
import java.util.function.Supplier;
import java.util.HashMap;
import org.by1337.blib.util.NameKey;
import java.util.Map;
import org.by1337.blib.util.SpacedNameKey;
import java.util.Set;

public class SpacedNameRegistry<T>
{
    private static final Set<SpacedNameKey> EMPTY_SET;
    private final Map<SpacedNameKey, T> lookupBySpacedName;
    private final Map<NameKey, Set<SpacedNameKey>> lookupSpacedNameByName;
    private final Map<NameKey, Set<SpacedNameKey>> lookupSpacedNameBySpace;
    
    public SpacedNameRegistry() {
        this((Supplier)HashMap::new);
    }
    
    public SpacedNameRegistry(final Supplier<Map<?, T>> mapCreator) {
        this.lookupBySpacedName = mapCreator.get();
        this.lookupSpacedNameByName = (Map)mapCreator.get();
        this.lookupSpacedNameBySpace = (Map)mapCreator.get();
    }
    
    @Nullable
    public T put(final SpacedNameKey key, @Nullable final T value) {
        if (value == null) {
            return this.remove(key);
        }
        final T old = this.lookupBySpacedName.put(key, value);
        this.lookupSpacedNameByName.computeIfAbsent(key.getName(), k -> new HashSet()).add(key);
        this.lookupSpacedNameBySpace.computeIfAbsent(key.getSpace(), k -> new HashSet()).add(key);
        return old;
    }
    
    public boolean has(final SpacedNameKey key) {
        return this.lookupBySpacedName.containsKey(key);
    }
    
    @Nullable
    public T remove(final SpacedNameKey key) {
        final T old = this.lookupBySpacedName.remove(key);
        this.lookupSpacedNameByName.getOrDefault(key.getName(), SpacedNameRegistry.EMPTY_SET).remove(key);
        this.lookupSpacedNameBySpace.getOrDefault(key.getSpace(), SpacedNameRegistry.EMPTY_SET).remove(key);
        return old;
    }
    
    public Collection<T> removeAllWithName(final NameKey key) {
        return new ArrayList<T>(this.removeAll((Collection<SpacedNameKey>)Set.copyOf((Collection<?>)this.lookupSpacedNameByName.getOrDefault(key, Collections.emptySet()))));
    }
    
    public Collection<T> removeAllWithSpace(final NameKey key) {
        return new ArrayList<T>(this.removeAll((Collection<SpacedNameKey>)Set.copyOf((Collection<?>)this.lookupSpacedNameBySpace.getOrDefault(key, Collections.emptySet()))));
    }
    
    public Collection<T> removeAll(final Collection<SpacedNameKey> keyList) {
        final List<T> result = new ArrayList<T>();
        for (final SpacedNameKey spacedNameKey : keyList) {
            final T t = this.remove(spacedNameKey);
            if (t != null) {
                result.add(t);
            }
        }
        return result;
    }
    
    @Nullable
    public T get(final SpacedNameKey key) {
        return this.lookupBySpacedName.get(key);
    }
    
    @Nullable
    public T find(final SpacedNameKey key) {
        final T t = this.get(key);
        return (t == null) ? this.lookupByName(key.getName()) : t;
    }
    
    @Nullable
    public T lookupByName(final NameKey key) {
        return this.find(this.lookupSpacedNameByName.get(key), key);
    }
    
    @Nullable
    public T lookupBySpace(final NameKey key) {
        return this.find(this.lookupSpacedNameBySpace.get(key), key);
    }
    
    private T find(@Nullable final Set<SpacedNameKey> set, final NameKey key) {
        if (set == null || set.isEmpty()) {
            return null;
        }
        if (set.size() == 1) {
            return this.get(set.iterator().next());
        }
        throw new IllegalArgumentException(MessageFormatter.apply("Not an unambiguous result for the name {}! All possible values of {}", key.getName(), set));
    }
    
    @NotNull
    public Set<SpacedNameKey> getAllKeysBySpace(final NameKey key) {
        return Set.copyOf((Collection<? extends SpacedNameKey>)Objects.requireNonNullElse(this.lookupSpacedNameBySpace.get(key), Collections.emptySet()));
    }
    
    @NotNull
    public Set<SpacedNameKey> getAllKeysByName(final NameKey key) {
        return Set.copyOf((Collection<? extends SpacedNameKey>)Objects.requireNonNullElse(this.lookupSpacedNameByName.get(key), Collections.emptySet()));
    }
    
    @NotNull
    public Collection<T> values() {
        return Collections.unmodifiableCollection((Collection<? extends T>)this.lookupBySpacedName.values());
    }
    
    @NotNull
    public Collection<SpacedNameKey> keySet() {
        return Collections.unmodifiableCollection((Collection<? extends SpacedNameKey>)this.lookupBySpacedName.keySet());
    }
    
    public int size() {
        return this.lookupBySpacedName.size();
    }
    
    static {
        EMPTY_SET = new HashSet<SpacedNameKey>();
    }
}
