// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ScrollableResultsImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.CloseableIterator;

@Incubating
public class ScrollableResultsIterator<T> implements CloseableIterator<T>
{
    private final ScrollableResultsImplementor<T> scrollableResults;
    
    public ScrollableResultsIterator(final ScrollableResultsImplementor<T> scrollableResults) {
        this.scrollableResults = scrollableResults;
    }
    
    @Override
    public void close() {
        this.scrollableResults.close();
    }
    
    @Override
    public boolean hasNext() {
        return !this.scrollableResults.isClosed() && this.scrollableResults.next();
    }
    
    @Override
    public T next() {
        return this.scrollableResults.get();
    }
}
