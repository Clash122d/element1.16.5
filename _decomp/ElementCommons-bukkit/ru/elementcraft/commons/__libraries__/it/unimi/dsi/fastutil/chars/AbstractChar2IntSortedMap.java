// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntIterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.AbstractIntCollection;
import java.util.Comparator;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.Set;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.ints.IntCollection;

public abstract class AbstractChar2IntSortedMap extends AbstractChar2IntMap implements Char2IntSortedMap
{
    private static final long serialVersionUID = -1773560792952436569L;
    
    protected AbstractChar2IntSortedMap() {
    }
    
    @Override
    public CharSortedSet keySet() {
        return new KeySet();
    }
    
    @Override
    public IntCollection values() {
        return new ValuesCollection();
    }
    
    protected class KeySet extends AbstractCharSortedSet
    {
        @Override
        public boolean contains(final char k) {
            return AbstractChar2IntSortedMap.this.containsKey(k);
        }
        
        @Override
        public int size() {
            return AbstractChar2IntSortedMap.this.size();
        }
        
        @Override
        public void clear() {
            AbstractChar2IntSortedMap.this.clear();
        }
        
        @Override
        public CharComparator comparator() {
            return AbstractChar2IntSortedMap.this.comparator();
        }
        
        @Override
        public char firstChar() {
            return AbstractChar2IntSortedMap.this.firstCharKey();
        }
        
        @Override
        public char lastChar() {
            return AbstractChar2IntSortedMap.this.lastCharKey();
        }
        
        @Override
        public CharSortedSet headSet(final char to) {
            return AbstractChar2IntSortedMap.this.headMap(to).keySet();
        }
        
        @Override
        public CharSortedSet tailSet(final char from) {
            return AbstractChar2IntSortedMap.this.tailMap(from).keySet();
        }
        
        @Override
        public CharSortedSet subSet(final char from, final char to) {
            return AbstractChar2IntSortedMap.this.subMap(from, to).keySet();
        }
        
        @Override
        public CharBidirectionalIterator iterator(final char from) {
            return new KeySetIterator((ObjectBidirectionalIterator<Char2IntMap.Entry>)AbstractChar2IntSortedMap.this.char2IntEntrySet().iterator(new BasicEntry(from, 0)));
        }
        
        @Override
        public CharBidirectionalIterator iterator() {
            return new KeySetIterator(Char2IntSortedMaps.fastIterator(AbstractChar2IntSortedMap.this));
        }
    }
    
    protected static class KeySetIterator implements CharBidirectionalIterator
    {
        protected final ObjectBidirectionalIterator<Char2IntMap.Entry> i;
        
        public KeySetIterator(final ObjectBidirectionalIterator<Char2IntMap.Entry> i) {
            this.i = i;
        }
        
        @Override
        public char nextChar() {
            return this.i.next().getCharKey();
        }
        
        @Override
        public char previousChar() {
            return this.i.previous().getCharKey();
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
    
    protected class ValuesCollection extends AbstractIntCollection
    {
        @Override
        public IntIterator iterator() {
            return new ValuesIterator(Char2IntSortedMaps.fastIterator(AbstractChar2IntSortedMap.this));
        }
        
        @Override
        public boolean contains(final int k) {
            return AbstractChar2IntSortedMap.this.containsValue(k);
        }
        
        @Override
        public int size() {
            return AbstractChar2IntSortedMap.this.size();
        }
        
        @Override
        public void clear() {
            AbstractChar2IntSortedMap.this.clear();
        }
    }
    
    protected static class ValuesIterator implements IntIterator
    {
        protected final ObjectBidirectionalIterator<Char2IntMap.Entry> i;
        
        public ValuesIterator(final ObjectBidirectionalIterator<Char2IntMap.Entry> i) {
            this.i = i;
        }
        
        @Override
        public int nextInt() {
            return this.i.next().getIntValue();
        }
        
        @Override
        public boolean hasNext() {
            return this.i.hasNext();
        }
    }
}
