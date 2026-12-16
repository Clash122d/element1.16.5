// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.AbstractBooleanCollection;
import java.util.SortedSet;
import java.util.Iterator;
import java.util.Comparator;
import java.util.Set;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.booleans.BooleanCollection;

public abstract class AbstractObject2BooleanSortedMap<K> extends AbstractObject2BooleanMap<K> implements Object2BooleanSortedMap<K>
{
    private static final long serialVersionUID = -1773560792952436569L;
    
    protected AbstractObject2BooleanSortedMap() {
    }
    
    @Override
    public ObjectSortedSet<K> keySet() {
        return new KeySet();
    }
    
    @Override
    public BooleanCollection values() {
        return new ValuesCollection();
    }
    
    protected class KeySet extends AbstractObjectSortedSet<K>
    {
        @Override
        public boolean contains(final Object k) {
            return AbstractObject2BooleanSortedMap.this.containsKey(k);
        }
        
        @Override
        public int size() {
            return AbstractObject2BooleanSortedMap.this.size();
        }
        
        @Override
        public void clear() {
            AbstractObject2BooleanSortedMap.this.clear();
        }
        
        @Override
        public Comparator<? super K> comparator() {
            return AbstractObject2BooleanSortedMap.this.comparator();
        }
        
        @Override
        public K first() {
            return AbstractObject2BooleanSortedMap.this.firstKey();
        }
        
        @Override
        public K last() {
            return AbstractObject2BooleanSortedMap.this.lastKey();
        }
        
        @Override
        public ObjectSortedSet<K> headSet(final K to) {
            return AbstractObject2BooleanSortedMap.this.headMap(to).keySet();
        }
        
        @Override
        public ObjectSortedSet<K> tailSet(final K from) {
            return AbstractObject2BooleanSortedMap.this.tailMap(from).keySet();
        }
        
        @Override
        public ObjectSortedSet<K> subSet(final K from, final K to) {
            return AbstractObject2BooleanSortedMap.this.subMap(from, to).keySet();
        }
        
        @Override
        public ObjectBidirectionalIterator<K> iterator(final K from) {
            return new KeySetIterator<K>((ObjectBidirectionalIterator<Object2BooleanMap.Entry<K>>)AbstractObject2BooleanSortedMap.this.object2BooleanEntrySet().iterator(new BasicEntry<Object>(from, false)));
        }
        
        @Override
        public ObjectBidirectionalIterator<K> iterator() {
            return new KeySetIterator<K>((ObjectBidirectionalIterator<Object2BooleanMap.Entry<K>>)Object2BooleanSortedMaps.fastIterator((Object2BooleanSortedMap<K>)AbstractObject2BooleanSortedMap.this));
        }
    }
    
    protected static class KeySetIterator<K> implements ObjectBidirectionalIterator<K>
    {
        protected final ObjectBidirectionalIterator<Object2BooleanMap.Entry<K>> i;
        
        public KeySetIterator(final ObjectBidirectionalIterator<Object2BooleanMap.Entry<K>> i) {
            this.i = i;
        }
        
        @Override
        public K next() {
            return (K)this.i.next().getKey();
        }
        
        @Override
        public K previous() {
            return (K)this.i.previous().getKey();
        }
        
        @Override
        public boolean hasNext() {
            return this.i.hasNext();
        }
        
        @Override
        public boolean hasPrevious() {
            return this.i.hasPrevious();
        }
    }
    
    protected class ValuesCollection extends AbstractBooleanCollection
    {
        @Override
        public BooleanIterator iterator() {
            return new ValuesIterator<Object>((ObjectBidirectionalIterator<Object2BooleanMap.Entry<?>>)Object2BooleanSortedMaps.fastIterator((Object2BooleanSortedMap<K>)AbstractObject2BooleanSortedMap.this));
        }
        
        @Override
        public boolean contains(final boolean k) {
            return AbstractObject2BooleanSortedMap.this.containsValue(k);
        }
        
        @Override
        public int size() {
            return AbstractObject2BooleanSortedMap.this.size();
        }
        
        @Override
        public void clear() {
            AbstractObject2BooleanSortedMap.this.clear();
        }
    }
    
    protected static class ValuesIterator<K> implements BooleanIterator
    {
        protected final ObjectBidirectionalIterator<Object2BooleanMap.Entry<K>> i;
        
        public ValuesIterator(final ObjectBidirectionalIterator<Object2BooleanMap.Entry<K>> i) {
            this.i = i;
        }
        
        @Override
        public boolean nextBoolean() {
            return this.i.next().getBooleanValue();
        }
        
        @Override
        public boolean hasNext() {
            return this.i.hasNext();
        }
    }
}
