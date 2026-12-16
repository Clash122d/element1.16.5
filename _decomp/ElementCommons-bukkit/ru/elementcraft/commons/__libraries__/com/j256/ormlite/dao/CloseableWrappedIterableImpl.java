// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;

public class CloseableWrappedIterableImpl<T> implements CloseableWrappedIterable<T>
{
    private final CloseableIterable<T> iterable;
    private CloseableIterator<T> iterator;
    
    public CloseableWrappedIterableImpl(final CloseableIterable<T> iterable) {
        this.iterable = iterable;
    }
    
    @Override
    public CloseableIterator<T> iterator() {
        return this.closeableIterator();
    }
    
    @Override
    public CloseableIterator<T> closeableIterator() {
        IOUtils.closeQuietly(this);
        return this.iterator = this.iterable.closeableIterator();
    }
    
    @Override
    public void close() throws Exception {
        if (this.iterator != null) {
            this.iterator.close();
            this.iterator = null;
        }
    }
}
