// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.NoSuchElementException;
import java.util.ConcurrentModificationException;
import java.util.Collection;
import java.util.Set;
import java.util.Iterator;
import java.util.Map;
import java.io.Serializable;

public class LinkedMap<K, V> extends AbstractDecoratedMap<K, V> implements Serializable
{
    transient LinkedEntry<K, V> head;
    protected final boolean accessOrder;
    
    public LinkedMap() {
        this(null, false);
    }
    
    public LinkedMap(final boolean b) {
        this(null, b);
    }
    
    public LinkedMap(final Map<? extends K, ? extends V> map) {
        this(map, false);
    }
    
    public LinkedMap(final Map<? extends K, ? extends V> map, final boolean accessOrder) {
        super(map);
        this.accessOrder = accessOrder;
    }
    
    public LinkedMap(final Map<K, Map.Entry<K, V>> map, final Map<? extends K, ? extends V> map2) {
        this(map, map2, false);
    }
    
    public LinkedMap(final Map<K, Map.Entry<K, V>> map, final Map<? extends K, ? extends V> map2, final boolean accessOrder) {
        super(map, map2);
        this.accessOrder = accessOrder;
    }
    
    @Override
    protected void init() {
        this.head = new LinkedEntry<K, V>(null, null, null) {
            @Override
            void addBefore(final LinkedEntry linkedEntry) {
                throw new Error();
            }
            
            @Override
            void remove() {
                throw new Error();
            }
            
            public void recordAccess(final Map map) {
                throw new Error();
            }
            
            public void recordRemoval(final Map map) {
                throw new Error();
            }
            
            public void recordRemoval() {
                throw new Error();
            }
            
            @Override
            public V getValue() {
                throw new Error();
            }
            
            @Override
            public V setValue(final V v) {
                throw new Error();
            }
            
            @Override
            public K getKey() {
                throw new Error();
            }
            
            @Override
            public String toString() {
                return "head";
            }
        };
        final LinkedEntry<K, V> head = this.head;
        final LinkedEntry<K, V> head2 = this.head;
        final LinkedEntry<K, V> head3 = this.head;
        head2.next = head3;
        head.previous = head3;
    }
    
    @Override
    public boolean containsValue(final Object o) {
        if (o == null) {
            for (LinkedEntry<K, V> linkedEntry = this.head.next; linkedEntry != this.head; linkedEntry = linkedEntry.next) {
                if (linkedEntry.mValue == null) {
                    return true;
                }
            }
        }
        else {
            for (LinkedEntry<K, V> linkedEntry2 = this.head.next; linkedEntry2 != this.head; linkedEntry2 = linkedEntry2.next) {
                if (o.equals(linkedEntry2.mValue)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    protected Iterator<K> newKeyIterator() {
        return new KeyIterator();
    }
    
    @Override
    protected Iterator<V> newValueIterator() {
        return new ValueIterator();
    }
    
    @Override
    protected Iterator<Map.Entry<K, V>> newEntryIterator() {
        return new EntryIterator();
    }
    
    @Override
    public V get(final Object o) {
        final LinkedEntry linkedEntry = this.entries.get(o);
        if (linkedEntry != null) {
            linkedEntry.recordAccess(this);
            return (V)linkedEntry.mValue;
        }
        return null;
    }
    
    @Override
    public V remove(final Object o) {
        final LinkedEntry linkedEntry = this.entries.remove(o);
        if (linkedEntry != null) {
            linkedEntry.remove();
            ++this.modCount;
            return (V)linkedEntry.mValue;
        }
        return null;
    }
    
    @Override
    public V put(final K k, final V mValue) {
        final LinkedEntry linkedEntry = this.entries.get(k);
        Object mValue2;
        if (linkedEntry == null) {
            mValue2 = null;
            final LinkedEntry<K, V> next = this.head.next;
            if (this.removeEldestEntry(next)) {
                this.removeEntry(next);
            }
            final LinkedEntry<K, V> entry = this.createEntry(k, mValue);
            entry.addBefore(this.head);
            this.entries.put(k, entry);
        }
        else {
            mValue2 = linkedEntry.mValue;
            linkedEntry.mValue = (V)mValue;
            linkedEntry.recordAccess(this);
        }
        ++this.modCount;
        return (V)mValue2;
    }
    
    @Override
    LinkedEntry<K, V> createEntry(final K k, final V v) {
        return new LinkedEntry<K, V>(k, v, null);
    }
    
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    
    protected boolean removeEldestEntry(final Map.Entry<K, V> entry) {
        return false;
    }
    
    private abstract class LinkedMapIterator<E> implements Iterator<E>
    {
        LinkedEntry<K, V> mNextEntry;
        LinkedEntry<K, V> mLastReturned;
        int mExpectedModCount;
        
        private LinkedMapIterator() {
            this.mNextEntry = LinkedMap.this.head.next;
            this.mLastReturned = null;
            this.mExpectedModCount = LinkedMap.this.modCount;
        }
        
        @Override
        public boolean hasNext() {
            return this.mNextEntry != LinkedMap.this.head;
        }
        
        @Override
        public void remove() {
            if (this.mLastReturned == null) {
                throw new IllegalStateException();
            }
            if (LinkedMap.this.modCount != this.mExpectedModCount) {
                throw new ConcurrentModificationException();
            }
            LinkedMap.this.remove(this.mLastReturned.mKey);
            this.mLastReturned = null;
            this.mExpectedModCount = LinkedMap.this.modCount;
        }
        
        LinkedEntry<K, V> nextEntry() {
            if (LinkedMap.this.modCount != this.mExpectedModCount) {
                throw new ConcurrentModificationException();
            }
            if (this.mNextEntry == LinkedMap.this.head) {
                throw new NoSuchElementException();
            }
            final LinkedEntry<K, V> mNextEntry = this.mNextEntry;
            this.mLastReturned = mNextEntry;
            final LinkedEntry<K, V> linkedEntry = mNextEntry;
            this.mNextEntry = linkedEntry.next;
            return linkedEntry;
        }
    }
    
    private class KeyIterator extends LinkedMapIterator<K>
    {
        @Override
        public K next() {
            return this.nextEntry().mKey;
        }
    }
    
    private class ValueIterator extends LinkedMapIterator<V>
    {
        @Override
        public V next() {
            return this.nextEntry().mValue;
        }
    }
    
    private class EntryIterator extends LinkedMapIterator<Map.Entry<K, V>>
    {
        @Override
        public Map.Entry<K, V> next() {
            return this.nextEntry();
        }
    }
    
    protected static class LinkedEntry<K, V> extends BasicEntry<K, V> implements Serializable
    {
        LinkedEntry<K, V> previous;
        LinkedEntry<K, V> next;
        
        LinkedEntry(final K k, final V v, final LinkedEntry<K, V> next) {
            super(k, v);
            this.next = next;
        }
        
        void addBefore(final LinkedEntry<K, V> next) {
            this.next = next;
            this.previous = next.previous;
            this.previous.next = this;
            this.next.previous = this;
        }
        
        void remove() {
            this.previous.next = this.next;
            this.next.previous = this.previous;
        }
        
        @Override
        protected void recordAccess(final Map<K, V> map) {
            final LinkedMap linkedMap = (LinkedMap)map;
            if (linkedMap.accessOrder) {
                final LinkedMap linkedMap2 = linkedMap;
                ++linkedMap2.modCount;
                this.remove();
                this.addBefore(linkedMap.head);
            }
        }
        
        @Override
        protected void recordRemoval(final Map<K, V> map) {
            this.remove();
        }
    }
}
