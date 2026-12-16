// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.collect;

import com.sekwah.advancedportals.shadowed.guava.annotations.GwtIncompatible;
import com.sekwah.advancedportals.shadowed.guava.annotations.J2ktIncompatible;
import com.sekwah.advancedportals.shadowed.guava.base.Preconditions;
import java.util.function.BiConsumer;
import com.sekwah.advancedportals.shadowed.javax.annotation.CheckForNull;
import java.util.HashMap;
import java.util.Objects;
import java.util.Map;
import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;

@ElementTypesAreNonnullByDefault
@GwtCompatible(emulated = true)
final class JdkBackedImmutableMap<K, V> extends ImmutableMap<K, V>
{
    private final transient Map<K, V> delegateMap;
    private final transient ImmutableList<Map.Entry<K, V>> entries;
    
    static <K, V> ImmutableMap<K, V> create(final int n, Map.Entry<K, V>[] entryArray, final boolean throwIfDuplicateKeys) {
        final Map<K, V> delegateMap = (Map<K, V>)Maps.newHashMapWithExpectedSize(n);
        Map<K, V> duplicates = null;
        int dupCount = 0;
        for (int i = 0; i < n; ++i) {
            entryArray[i] = (Map.Entry<K, V>)RegularImmutableMap.makeImmutable((Map.Entry<Object, Object>)Objects.requireNonNull((Map.Entry<K, V>)entryArray[i]));
            final K key = entryArray[i].getKey();
            final V value = entryArray[i].getValue();
            final V oldValue = delegateMap.put(key, value);
            if (oldValue != null) {
                if (throwIfDuplicateKeys) {
                    throw ImmutableMap.conflictException("key", entryArray[i], entryArray[i].getKey() + "=" + oldValue);
                }
                if (duplicates == null) {
                    duplicates = new HashMap<K, V>();
                }
                duplicates.put(key, value);
                ++dupCount;
            }
        }
        if (duplicates != null) {
            final Map.Entry<K, V>[] newEntryArray = new Map.Entry[n - dupCount];
            int inI = 0;
            int outI = 0;
            while (inI < n) {
                Map.Entry<K, V> entry = Objects.requireNonNull(entryArray[inI]);
                final K key2 = entry.getKey();
                Label_0269: {
                    if (duplicates.containsKey(key2)) {
                        final V value2 = duplicates.get(key2);
                        if (value2 == null) {
                            break Label_0269;
                        }
                        entry = new ImmutableMapEntry<K, V>(key2, value2);
                        duplicates.put(key2, null);
                    }
                    newEntryArray[outI++] = entry;
                }
                ++inI;
            }
            entryArray = newEntryArray;
        }
        return new JdkBackedImmutableMap<K, V>(delegateMap, ImmutableList.asImmutableList(entryArray, n));
    }
    
    JdkBackedImmutableMap(final Map<K, V> delegateMap, final ImmutableList<Map.Entry<K, V>> entries) {
        this.delegateMap = delegateMap;
        this.entries = entries;
    }
    
    @Override
    public int size() {
        return this.entries.size();
    }
    
    @CheckForNull
    @Override
    public V get(@CheckForNull final Object key) {
        return this.delegateMap.get(key);
    }
    
    @Override
    ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return (ImmutableSet<Map.Entry<K, V>>)new ImmutableMapEntrySet.RegularEntrySet((ImmutableMap<Object, Object>)this, (ImmutableList<Map.Entry<Object, Object>>)this.entries);
    }
    
    @Override
    public void forEach(final BiConsumer<? super K, ? super V> action) {
        Preconditions.checkNotNull(action);
        this.entries.forEach(e -> action.accept(e.getKey(), e.getValue()));
    }
    
    @Override
    ImmutableSet<K> createKeySet() {
        return (ImmutableSet<K>)new ImmutableMapKeySet((ImmutableMap<Object, Object>)this);
    }
    
    @Override
    ImmutableCollection<V> createValues() {
        return (ImmutableCollection<V>)new ImmutableMapValues((ImmutableMap<Object, Object>)this);
    }
    
    @Override
    boolean isPartialView() {
        return false;
    }
    
    @J2ktIncompatible
    @GwtIncompatible
    @Override
    Object writeReplace() {
        return super.writeReplace();
    }
}
