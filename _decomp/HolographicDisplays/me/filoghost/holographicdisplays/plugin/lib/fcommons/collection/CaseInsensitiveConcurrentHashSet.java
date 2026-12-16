// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import org.jetbrains.annotations.NotNull;
import java.util.Collection;
import java.util.Map;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

public class CaseInsensitiveConcurrentHashSet extends ForwardingSet<CaseInsensitiveString> implements CaseInsensitiveSet
{
    public CaseInsensitiveConcurrentHashSet() {
        super(Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>()));
    }
    
    public CaseInsensitiveConcurrentHashSet(final int initialCapacity) {
        super(Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>(initialCapacity)));
    }
    
    public CaseInsensitiveConcurrentHashSet(final int initialCapacity, final float loadFactor) {
        super(Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>(initialCapacity, loadFactor)));
    }
    
    public CaseInsensitiveConcurrentHashSet(final int initialCapacity, final float loadFactor, final int concurrencyLevel) {
        super(Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>(initialCapacity, loadFactor, concurrencyLevel)));
    }
    
    public CaseInsensitiveConcurrentHashSet(@NotNull final Collection<? extends CaseInsensitiveString> collection) {
        super(Collections.newSetFromMap(new ConcurrentHashMap<Object, Boolean>()));
        this.addAll(collection);
    }
}
