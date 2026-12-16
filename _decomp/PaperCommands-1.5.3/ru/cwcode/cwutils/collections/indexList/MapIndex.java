// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections.indexList;

import java.util.HashMap;
import java.util.function.Function;
import java.util.Map;

public class MapIndex<K, E> extends Index<K, E>
{
    protected Map<K, E> map;
    
    public MapIndex(final Map<K, E> map, final IndexList<E> list, final Function<E, K> keyExtractor) {
        super(list, keyExtractor);
        map.putAll((Map<? extends K, ? extends E>)(this.map = new HashMap<K, E>()));
        this.map = map;
    }
    
    public E get(final K k) {
        return this.map.get(k);
    }
    
    @Override
    protected void onElementAdded(final E e) {
        this.map.put(this.keyOf(e), e);
    }
    
    @Override
    protected void onElementRemoved(final E e) {
        this.map.remove(this.keyOf(e));
    }
}
