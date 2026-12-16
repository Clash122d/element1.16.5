// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.io.Closeable;

public interface ScrollableResults<R> extends AutoCloseable, Closeable
{
    R get();
    
    void close();
    
    boolean next();
    
    boolean previous();
    
    boolean scroll(final int p0);
    
    boolean position(final int p0);
    
    boolean last();
    
    boolean first();
    
    void beforeFirst();
    
    void afterLast();
    
    boolean isFirst();
    
    boolean isLast();
    
    int getRowNumber();
    
    boolean setRowNumber(final int p0);
    
    void setFetchSize(final int p0);
}
