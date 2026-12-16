// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections.indexList;

import java.util.function.Function;

public abstract class Index<K, E>
{
    protected final IndexList<E> list;
    protected final Function<E, K> keyExtractor;
    
    protected Index(final IndexList<E> list, final Function<E, K> keyExtractor) {
        this.list = list;
        this.keyExtractor = keyExtractor;
        list.registerIndex(this);
        for (int i = 0; i < list.elements.size(); ++i) {
            this.onElementAdded(list.elements.get(i));
        }
    }
    
    protected abstract void onElementAdded(final E p0);
    
    protected abstract void onElementRemoved(final E p0);
    
    public K keyOf(final E e) {
        return this.keyExtractor.apply(e);
    }
}
