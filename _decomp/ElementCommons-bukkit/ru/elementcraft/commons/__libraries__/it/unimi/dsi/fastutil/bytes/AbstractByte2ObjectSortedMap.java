// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.AbstractObjectCollection;
import java.util.Comparator;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.Set;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectCollection;

public abstract class AbstractByte2ObjectSortedMap<V> extends AbstractByte2ObjectMap<V> implements Byte2ObjectSortedMap<V>
{
    private static final long serialVersionUID = -1773560792952436569L;
    
    protected AbstractByte2ObjectSortedMap() {
    }
    
    @Override
    public ByteSortedSet keySet() {
        return new KeySet();
    }
    
    @Override
    public ObjectCollection<V> values() {
        return new ValuesCollection();
    }
    
    protected class KeySet extends AbstractByteSortedSet
    {
        @Override
        public boolean contains(final byte k) {
            return AbstractByte2ObjectSortedMap.this.containsKey(k);
        }
        
        @Override
        public int size() {
            return AbstractByte2ObjectSortedMap.this.size();
        }
        
        @Override
        public void clear() {
            AbstractByte2ObjectSortedMap.this.clear();
        }
        
        @Override
        public ByteComparator comparator() {
            return AbstractByte2ObjectSortedMap.this.comparator();
        }
        
        @Override
        public byte firstByte() {
            return AbstractByte2ObjectSortedMap.this.firstByteKey();
        }
        
        @Override
        public byte lastByte() {
            return AbstractByte2ObjectSortedMap.this.lastByteKey();
        }
        
        @Override
        public ByteSortedSet headSet(final byte to) {
            return AbstractByte2ObjectSortedMap.this.headMap(to).keySet();
        }
        
        @Override
        public ByteSortedSet tailSet(final byte from) {
            return AbstractByte2ObjectSortedMap.this.tailMap(from).keySet();
        }
        
        @Override
        public ByteSortedSet subSet(final byte from, final byte to) {
            return AbstractByte2ObjectSortedMap.this.subMap(from, to).keySet();
        }
        
        @Override
        public ByteBidirectionalIterator iterator(final byte from) {
            return new KeySetIterator<Object>((ObjectBidirectionalIterator<Byte2ObjectMap.Entry<?>>)AbstractByte2ObjectSortedMap.this.byte2ObjectEntrySet().iterator(new BasicEntry<Object>(from, null)));
        }
        
        @Override
        public ByteBidirectionalIterator iterator() {
            return new KeySetIterator<Object>((ObjectBidirectionalIterator<Byte2ObjectMap.Entry<?>>)Byte2ObjectSortedMaps.fastIterator((Byte2ObjectSortedMap<V>)AbstractByte2ObjectSortedMap.this));
        }
    }
    
    protected static class KeySetIterator<V> implements ByteBidirectionalIterator
    {
        protected final ObjectBidirectionalIterator<Byte2ObjectMap.Entry<V>> i;
        
        public KeySetIterator(final ObjectBidirectionalIterator<Byte2ObjectMap.Entry<V>> i) {
            this.i = i;
        }
        
        @Override
        public byte nextByte() {
            return this.i.next().getByteKey();
        }
        
        @Override
        public byte previousByte() {
            return this.i.previous().getByteKey();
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
    
    protected class ValuesCollection extends AbstractObjectCollection<V>
    {
        @Override
        public ObjectIterator<V> iterator() {
            return new ValuesIterator<V>((ObjectBidirectionalIterator<Byte2ObjectMap.Entry<V>>)Byte2ObjectSortedMaps.fastIterator((Byte2ObjectSortedMap<V>)AbstractByte2ObjectSortedMap.this));
        }
        
        @Override
        public boolean contains(final Object k) {
            return AbstractByte2ObjectSortedMap.this.containsValue(k);
        }
        
        @Override
        public int size() {
            return AbstractByte2ObjectSortedMap.this.size();
        }
        
        @Override
        public void clear() {
            AbstractByte2ObjectSortedMap.this.clear();
        }
    }
    
    protected static class ValuesIterator<V> implements ObjectIterator<V>
    {
        protected final ObjectBidirectionalIterator<Byte2ObjectMap.Entry<V>> i;
        
        public ValuesIterator(final ObjectBidirectionalIterator<Byte2ObjectMap.Entry<V>> i) {
            this.i = i;
        }
        
        @Override
        public V next() {
            return (V)this.i.next().getValue();
        }
        
        @Override
        public boolean hasNext() {
            return this.i.hasNext();
        }
    }
}
