// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.shorts;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.AbstractFloatCollection;
import java.util.Comparator;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.Set;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.floats.FloatCollection;

public abstract class AbstractShort2FloatSortedMap extends AbstractShort2FloatMap implements Short2FloatSortedMap
{
    private static final long serialVersionUID = -1773560792952436569L;
    
    protected AbstractShort2FloatSortedMap() {
    }
    
    @Override
    public ShortSortedSet keySet() {
        return new KeySet();
    }
    
    @Override
    public FloatCollection values() {
        return new ValuesCollection();
    }
    
    protected class KeySet extends AbstractShortSortedSet
    {
        @Override
        public boolean contains(final short k) {
            return AbstractShort2FloatSortedMap.this.containsKey(k);
        }
        
        @Override
        public int size() {
            return AbstractShort2FloatSortedMap.this.size();
        }
        
        @Override
        public void clear() {
            AbstractShort2FloatSortedMap.this.clear();
        }
        
        @Override
        public ShortComparator comparator() {
            return AbstractShort2FloatSortedMap.this.comparator();
        }
        
        @Override
        public short firstShort() {
            return AbstractShort2FloatSortedMap.this.firstShortKey();
        }
        
        @Override
        public short lastShort() {
            return AbstractShort2FloatSortedMap.this.lastShortKey();
        }
        
        @Override
        public ShortSortedSet headSet(final short to) {
            return AbstractShort2FloatSortedMap.this.headMap(to).keySet();
        }
        
        @Override
        public ShortSortedSet tailSet(final short from) {
            return AbstractShort2FloatSortedMap.this.tailMap(from).keySet();
        }
        
        @Override
        public ShortSortedSet subSet(final short from, final short to) {
            return AbstractShort2FloatSortedMap.this.subMap(from, to).keySet();
        }
        
        @Override
        public ShortBidirectionalIterator iterator(final short from) {
            return new KeySetIterator((ObjectBidirectionalIterator<Short2FloatMap.Entry>)AbstractShort2FloatSortedMap.this.short2FloatEntrySet().iterator(new BasicEntry(from, 0.0f)));
        }
        
        @Override
        public ShortBidirectionalIterator iterator() {
            return new KeySetIterator(Short2FloatSortedMaps.fastIterator(AbstractShort2FloatSortedMap.this));
        }
    }
    
    protected static class KeySetIterator implements ShortBidirectionalIterator
    {
        protected final ObjectBidirectionalIterator<Short2FloatMap.Entry> i;
        
        public KeySetIterator(final ObjectBidirectionalIterator<Short2FloatMap.Entry> i) {
            this.i = i;
        }
        
        @Override
        public short nextShort() {
            return this.i.next().getShortKey();
        }
        
        @Override
        public short previousShort() {
            return this.i.previous().getShortKey();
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
    
    protected class ValuesCollection extends AbstractFloatCollection
    {
        @Override
        public FloatIterator iterator() {
            return new ValuesIterator(Short2FloatSortedMaps.fastIterator(AbstractShort2FloatSortedMap.this));
        }
        
        @Override
        public boolean contains(final float k) {
            return AbstractShort2FloatSortedMap.this.containsValue(k);
        }
        
        @Override
        public int size() {
            return AbstractShort2FloatSortedMap.this.size();
        }
        
        @Override
        public void clear() {
            AbstractShort2FloatSortedMap.this.clear();
        }
    }
    
    protected static class ValuesIterator implements FloatIterator
    {
        protected final ObjectBidirectionalIterator<Short2FloatMap.Entry> i;
        
        public ValuesIterator(final ObjectBidirectionalIterator<Short2FloatMap.Entry> i) {
            this.i = i;
        }
        
        @Override
        public float nextFloat() {
            return this.i.next().getFloatValue();
        }
        
        @Override
        public boolean hasNext() {
            return this.i.hasNext();
        }
    }
}
