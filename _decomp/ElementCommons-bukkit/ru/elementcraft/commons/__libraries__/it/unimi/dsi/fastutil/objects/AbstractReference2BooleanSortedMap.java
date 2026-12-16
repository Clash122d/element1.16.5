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

public abstract class AbstractReference2BooleanSortedMap<K> extends AbstractReference2BooleanMap<K> implements Reference2BooleanSortedMap<K>
{
    private static final long serialVersionUID = -1773560792952436569L;
    
    protected AbstractReference2BooleanSortedMap() {
    }
    
    @Override
    public ReferenceSortedSet<K> keySet() {
        return new KeySet();
    }
    
    @Override
    public BooleanCollection values() {
        return new ValuesCollection();
    }
    
    protected class KeySet extends AbstractReferenceSortedSet<K>
    {
        @Override
        public boolean contains(final Object k) {
            return AbstractReference2BooleanSortedMap.this.containsKey(k);
        }
        
        @Override
        public int size() {
            return AbstractReference2BooleanSortedMap.this.size();
        }
        
        @Override
        public void clear() {
            AbstractReference2BooleanSortedMap.this.clear();
        }
        
        @Override
        public Comparator<? super K> comparator() {
            return AbstractReference2BooleanSortedMap.this.comparator();
        }
        
        @Override
        public K first() {
            return AbstractReference2BooleanSortedMap.this.firstKey();
        }
        
        @Override
        public K last() {
            return AbstractReference2BooleanSortedMap.this.lastKey();
        }
        
        @Override
        public ReferenceSortedSet<K> headSet(final K to) {
            return AbstractReference2BooleanSortedMap.this.headMap(to).keySet();
        }
        
        @Override
        public ReferenceSortedSet<K> tailSet(final K from) {
            return AbstractReference2BooleanSortedMap.this.tailMap(from).keySet();
        }
        
        @Override
        public ReferenceSortedSet<K> subSet(final K from, final K to) {
            return AbstractReference2BooleanSortedMap.this.subMap(from, to).keySet();
        }
        
        @Override
        public ObjectBidirectionalIterator<K> iterator(final K from) {
            return new KeySetIterator<K>((ObjectBidirectionalIterator<Reference2BooleanMap.Entry<K>>)AbstractReference2BooleanSortedMap.this.reference2BooleanEntrySet().iterator(new BasicEntry<Object>(from, false)));
        }
        
        @Override
        public ObjectBidirectionalIterator<K> iterator() {
            return new KeySetIterator<K>((ObjectBidirectionalIterator<Reference2BooleanMap.Entry<K>>)Reference2BooleanSortedMaps.fastIterator((Reference2BooleanSortedMap<K>)AbstractReference2BooleanSortedMap.this));
        }
    }
    
    protected static class KeySetIterator<K> implements ObjectBidirectionalIterator<K>
    {
        protected final ObjectBidirectionalIterator<Reference2BooleanMap.Entry<K>> i;
        
        public KeySetIterator(final ObjectBidirectionalIterator<Reference2BooleanMap.Entry<K>> i) {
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
            return new ValuesIterator<Object>((ObjectBidirectionalIterator<Reference2BooleanMap.Entry<?>>)Reference2BooleanSortedMaps.fastIterator((Reference2BooleanSortedMap<K>)AbstractReference2BooleanSortedMap.this));
        }
        
        @Override
        public boolean contains(final boolean k) {
            return AbstractReference2BooleanSortedMap.this.containsValue(k);
        }
        
        @Override
        public int size() {
            return AbstractReference2BooleanSortedMap.this.size();
        }
        
        @Override
        public void clear() {
            AbstractReference2BooleanSortedMap.this.clear();
        }
    }
    
    protected static class ValuesIterator<K> implements BooleanIterator
    {
        protected final ObjectBidirectionalIterator<Reference2BooleanMap.Entry<K>> i;
        
        public ValuesIterator(final ObjectBidirectionalIterator<Reference2BooleanMap.Entry<K>> i) {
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
