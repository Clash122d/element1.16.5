// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import org.jetbrains.annotations.NotNull;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CaseInsensitiveConcurrentHashMap<V> extends ConcurrentHashMap<CaseInsensitiveString, V> implements CaseInsensitiveMap<V>
{
    public CaseInsensitiveConcurrentHashMap() {
    }
    
    public CaseInsensitiveConcurrentHashMap(final int initialCapacity) {
        super(initialCapacity);
    }
    
    public CaseInsensitiveConcurrentHashMap(final int initialCapacity, final float loadFactor) {
        super(initialCapacity, loadFactor);
    }
    
    public CaseInsensitiveConcurrentHashMap(final int initialCapacity, final float loadFactor, final int concurrencyLevel) {
        super(initialCapacity, loadFactor, concurrencyLevel);
    }
    
    public CaseInsensitiveConcurrentHashMap(@NotNull final Map<? extends CaseInsensitiveString, ? extends V> map) {
        super(map);
    }
}
