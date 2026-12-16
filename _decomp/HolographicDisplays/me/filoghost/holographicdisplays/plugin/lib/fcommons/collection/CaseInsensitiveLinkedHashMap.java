// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.collection;

import org.jetbrains.annotations.NotNull;
import java.util.Map;
import java.util.LinkedHashMap;

public class CaseInsensitiveLinkedHashMap<V> extends LinkedHashMap<CaseInsensitiveString, V> implements CaseInsensitiveMap<V>
{
    public CaseInsensitiveLinkedHashMap() {
    }
    
    public CaseInsensitiveLinkedHashMap(final int initialCapacity) {
        super(initialCapacity);
    }
    
    public CaseInsensitiveLinkedHashMap(final int initialCapacity, final float loadFactor) {
        super(initialCapacity, loadFactor);
    }
    
    public CaseInsensitiveLinkedHashMap(@NotNull final Map<? extends CaseInsensitiveString, ? extends V> map) {
        super(map);
    }
}
