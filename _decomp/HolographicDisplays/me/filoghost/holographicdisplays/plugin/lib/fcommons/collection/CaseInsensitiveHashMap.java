// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import org.jetbrains.annotations.NotNull;
import java.util.Map;
import java.util.HashMap;

public class CaseInsensitiveHashMap<V> extends HashMap<CaseInsensitiveString, V> implements CaseInsensitiveMap<V>
{
    public CaseInsensitiveHashMap() {
    }
    
    public CaseInsensitiveHashMap(final int initialCapacity) {
        super(initialCapacity);
    }
    
    public CaseInsensitiveHashMap(final int initialCapacity, final float loadFactor) {
        super(initialCapacity, loadFactor);
    }
    
    public CaseInsensitiveHashMap(@NotNull final Map<? extends CaseInsensitiveString, ? extends V> map) {
        super(map);
    }
}
