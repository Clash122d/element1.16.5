// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri;

import java.util.NoSuchElementException;
import java.util.Iterator;

public final class EmptyIterator implements Iterator<Object>
{
    static final Iterator<?> sInstance;
    
    private EmptyIterator() {
    }
    
    public static <T> Iterator<T> getInstance() {
        return (Iterator<T>)EmptyIterator.sInstance;
    }
    
    @Override
    public boolean hasNext() {
        return false;
    }
    
    @Override
    public Object next() {
        throw new NoSuchElementException();
    }
    
    @Override
    public void remove() {
        throw new IllegalStateException();
    }
    
    static {
        sInstance = new EmptyIterator();
    }
}
