// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections.indexList;

import java.util.List;
import java.util.function.Function;
import com.google.common.collect.ArrayListMultimap;

public class MultiIndex<K, E> extends Index<K, E>
{
    protected ArrayListMultimap<K, E> map;
    
    public MultiIndex(final IndexList<E> list, final Function<E, K> keyExtractor) {
        super(list, keyExtractor);
        this.map = (ArrayListMultimap<K, E>)ArrayListMultimap.create();
    }
    
    public List<E> get(final K k) {
        return this.map.get((Object)k);
    }
    
    @Override
    protected void onElementAdded(final E e) {
        this.map.put(this.keyOf(e), (Object)e);
    }
    
    @Override
    protected void onElementRemoved(final E e) {
        this.map.remove(this.keyOf(e), (Object)e);
    }
}
