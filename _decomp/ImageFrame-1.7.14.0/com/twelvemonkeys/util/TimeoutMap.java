// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import java.util.Map;
import java.io.Serializable;

public class TimeoutMap<K, V> extends AbstractDecoratedMap<K, V> implements ExpiringMap<K, V>, Serializable, Cloneable
{
    protected long expiryTime;
    private volatile long nextExpiryTime;
    
    public TimeoutMap() {
        this.expiryTime = 60000L;
        this.nextExpiryTime = Long.MAX_VALUE;
    }
    
    public TimeoutMap(final Map<? extends K, ? extends V> map) {
        super(map);
        this.expiryTime = 60000L;
        this.nextExpiryTime = Long.MAX_VALUE;
    }
    
    public TimeoutMap(final long expiryTime) {
        this();
        this.expiryTime = expiryTime;
    }
    
    public TimeoutMap(final Map<K, Map.Entry<K, V>> map, final Map<? extends K, ? extends V> map2, final long expiryTime) {
        super(map, map2);
        this.expiryTime = 60000L;
        this.nextExpiryTime = Long.MAX_VALUE;
        this.expiryTime = expiryTime;
    }
    
    public long getExpiryTime() {
        return this.expiryTime;
    }
    
    public void setExpiryTime(final long expiryTime) {
        final long expiryTime2 = this.expiryTime;
        this.expiryTime = expiryTime;
        if (this.expiryTime < expiryTime2) {
            this.nextExpiryTime = 0L;
            this.removeExpiredEntries();
        }
    }
    
    @Override
    public int size() {
        this.removeExpiredEntries();
        return this.entries.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.size() <= 0;
    }
    
    @Override
    public boolean containsKey(final Object o) {
        this.removeExpiredEntries();
        return this.entries.containsKey(o);
    }
    
    @Override
    public V get(final Object o) {
        final TimedEntry timedEntry = this.entries.get(o);
        if (timedEntry == null) {
            return null;
        }
        if (timedEntry.isExpired()) {
            this.entries.remove(o);
            this.processRemoved(timedEntry);
            return null;
        }
        return ((BasicEntry<K, V>)timedEntry).getValue();
    }
    
    @Override
    public V put(final K k, final V value) {
        final TimedEntry timedEntry = this.entries.get(k);
        Object mValue;
        if (timedEntry == null) {
            mValue = null;
            this.entries.put(k, this.createEntry(k, value));
        }
        else {
            mValue = timedEntry.mValue;
            timedEntry.setValue(value);
            timedEntry.recordAccess(this);
        }
        this.removeExpiredEntries();
        ++this.modCount;
        return (V)mValue;
    }
    
    @Override
    public V remove(final Object o) {
        final TimedEntry timedEntry = this.entries.remove(o);
        return (timedEntry != null) ? ((BasicEntry<K, V>)timedEntry).getValue() : null;
    }
    
    @Override
    public void clear() {
        this.entries.clear();
        this.init();
    }
    
    @Override
    TimedEntry createEntry(final K k, final V v) {
        return new TimedEntry(k, v);
    }
    
    protected void removeExpiredEntries() {
        final long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis > this.nextExpiryTime) {
            this.removeExpiredEntriesSynced(currentTimeMillis);
        }
    }
    
    private synchronized void removeExpiredEntriesSynced(final long n) {
        if (n > this.nextExpiryTime) {
            long n2 = Long.MAX_VALUE;
            this.nextExpiryTime = n2;
            final EntryIterator entryIterator = new EntryIterator();
            while (entryIterator.hasNext()) {
                final long expires = ((Iterator<TimedEntry>)entryIterator).next().expires();
                if (expires < n2) {
                    n2 = expires;
                }
            }
            this.nextExpiryTime = n2;
        }
    }
    
    @Override
    public Collection<V> values() {
        this.removeExpiredEntries();
        return super.values();
    }
    
    @Override
    public Set<Map.Entry<K, V>> entrySet() {
        this.removeExpiredEntries();
        return super.entrySet();
    }
    
    @Override
    public Set<K> keySet() {
        this.removeExpiredEntries();
        return super.keySet();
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
    public void processRemoved(final Map.Entry entry) {
    }
    
    private abstract class TimeoutMapIterator<E> implements Iterator<E>
    {
        Iterator<Map.Entry<K, Map.Entry<K, V>>> mIterator;
        BasicEntry<K, V> mNext;
        long mNow;
        
        private TimeoutMapIterator() {
            this.mIterator = (Iterator<Map.Entry<K, Map.Entry<K, V>>>)TimeoutMap.this.entries.entrySet().iterator();
            this.mNow = System.currentTimeMillis();
        }
        
        @Override
        public void remove() {
            this.mNext = null;
            this.mIterator.remove();
        }
        
        @Override
        public boolean hasNext() {
            if (this.mNext != null) {
                return true;
            }
            while (this.mNext == null && this.mIterator.hasNext()) {
                final TimedEntry mNext = (TimedEntry)this.mIterator.next().getValue();
                if (!mNext.isExpiredBy(this.mNow)) {
                    this.mNext = mNext;
                    return true;
                }
                this.mIterator.remove();
                TimeoutMap.this.processRemoved(mNext);
            }
            return false;
        }
        
        BasicEntry<K, V> nextEntry() {
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            }
            final BasicEntry<K, V> mNext = this.mNext;
            this.mNext = null;
            return mNext;
        }
    }
    
    private class KeyIterator extends TimeoutMapIterator<K>
    {
        @Override
        public K next() {
            return this.nextEntry().mKey;
        }
    }
    
    private class ValueIterator extends TimeoutMapIterator<V>
    {
        @Override
        public V next() {
            return this.nextEntry().mValue;
        }
    }
    
    private class EntryIterator extends TimeoutMapIterator<Map.Entry<K, V>>
    {
        @Override
        public Map.Entry<K, V> next() {
            return this.nextEntry();
        }
    }
    
    private class TimedEntry extends BasicEntry<K, V>
    {
        private long mTimestamp;
        
        TimedEntry(final K k, final V v) {
            super(k, v);
            this.updateTimestamp();
        }
        
        @Override
        public V setValue(final V value) {
            this.updateTimestamp();
            return super.setValue(value);
        }
        
        private void updateTimestamp() {
            this.mTimestamp = System.currentTimeMillis();
            final long expires = this.expires();
            if (expires < TimeoutMap.this.nextExpiryTime) {
                TimeoutMap.this.nextExpiryTime = expires;
            }
        }
        
        final boolean isExpired() {
            return this.isExpiredBy(System.currentTimeMillis());
        }
        
        final boolean isExpiredBy(final long n) {
            return n > this.expires();
        }
        
        final long expires() {
            return this.mTimestamp + TimeoutMap.this.expiryTime;
        }
    }
}
