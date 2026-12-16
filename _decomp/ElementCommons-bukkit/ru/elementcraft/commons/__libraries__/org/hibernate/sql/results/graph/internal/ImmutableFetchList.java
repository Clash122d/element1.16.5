// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import java.util.Collections;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchList;

public final class ImmutableFetchList implements FetchList
{
    public static ImmutableFetchList EMPTY;
    private final Fetch[] fetches;
    
    private ImmutableFetchList() {
        this.fetches = null;
    }
    
    private ImmutableFetchList(final Fetch[] fetches) {
        assert fetches != null;
        this.fetches = fetches;
    }
    
    @Override
    public int size() {
        if (this.fetches == null) {
            return 0;
        }
        int size = 0;
        for (final Fetch fetch : this.fetches) {
            if (fetch != null) {
                ++size;
            }
        }
        return size;
    }
    
    @Override
    public boolean isEmpty() {
        return this.fetches == null;
    }
    
    @Override
    public Fetch get(final Fetchable fetchable) {
        return (this.fetches == null) ? null : this.fetches[fetchable.getFetchableKey()];
    }
    
    @Override
    public void forEach(final Consumer<? super Fetch> consumer) {
        if (this.fetches != null) {
            for (final Fetch fetch : this.fetches) {
                if (fetch != null) {
                    consumer.accept(fetch);
                }
            }
        }
    }
    
    @Override
    public void indexedForEach(final IndexedConsumer<? super Fetch> consumer) {
        if (this.fetches != null) {
            int index = 0;
            for (final Fetch fetch : this.fetches) {
                if (fetch != null) {
                    consumer.accept(index++, fetch);
                }
            }
        }
    }
    
    @Override
    public Iterator<Fetch> iterator() {
        if (this.fetches == null) {
            return Collections.emptyIterator();
        }
        return new FetchIterator();
    }
    
    static {
        ImmutableFetchList.EMPTY = new ImmutableFetchList();
    }
    
    private final class FetchIterator implements Iterator<Fetch>
    {
        private int idx;
        
        public FetchIterator() {
            assert ImmutableFetchList.this.fetches != null;
            this.idx = 0;
            while (ImmutableFetchList.this.fetches[this.idx] == null) {
                ++this.idx;
            }
        }
        
        @Override
        public boolean hasNext() {
            return this.idx < ImmutableFetchList.this.fetches.length;
        }
        
        @Override
        public Fetch next() {
            final Fetch fetch = ImmutableFetchList.this.fetches[this.idx++];
            while (this.idx < ImmutableFetchList.this.fetches.length && ImmutableFetchList.this.fetches[this.idx] == null) {
                ++this.idx;
            }
            return fetch;
        }
    }
    
    public static class Builder
    {
        private final Fetch[] fetches;
        
        public Builder(final FetchableContainer container) {
            this.fetches = new Fetch[container.getNumberOfFetchableKeys()];
        }
        
        public void add(final Fetch fetch) {
            this.fetches[fetch.getFetchedMapping().getFetchableKey()] = fetch;
        }
        
        public ImmutableFetchList build() {
            for (final Fetch fetch : this.fetches) {
                if (fetch != null) {
                    return new ImmutableFetchList(this.fetches);
                }
            }
            return ImmutableFetchList.EMPTY;
        }
    }
}
