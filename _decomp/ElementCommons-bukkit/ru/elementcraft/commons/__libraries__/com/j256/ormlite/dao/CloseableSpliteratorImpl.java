// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import java.util.Iterator;
import java.util.Spliterators;
import java.util.Spliterator;

public class CloseableSpliteratorImpl<T> implements CloseableSpliterator<T>
{
    private final Spliterator<T> delegate;
    private final CloseableIterator<? extends T> iterator;
    
    public CloseableSpliteratorImpl(final CloseableIterator<? extends T> iterator) {
        this.delegate = Spliterators.spliteratorUnknownSize((Iterator<? extends T>)iterator, 0);
        this.iterator = iterator;
    }
    
    @Override
    public void close() throws Exception {
        this.iterator.close();
    }
    
    @Override
    public void closeQuietly() {
        IOUtils.closeQuietly(this);
    }
    
    @Override
    public boolean tryAdvance(final Consumer<? super T> action) {
        return this.delegate.tryAdvance(action);
    }
    
    @Override
    public Spliterator<T> trySplit() {
        return this.delegate.trySplit();
    }
    
    @Override
    public long estimateSize() {
        return this.delegate.estimateSize();
    }
    
    @Override
    public int characteristics() {
        return this.delegate.characteristics();
    }
}
