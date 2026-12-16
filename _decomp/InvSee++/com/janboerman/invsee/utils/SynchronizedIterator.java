// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

import java.util.Objects;
import java.util.Iterator;

public class SynchronizedIterator<T>
{
    private final Iterator<T> iterator;
    
    public SynchronizedIterator(final Iterator<T> iterator) {
        this.iterator = Objects.requireNonNull(iterator);
    }
    
    public Maybe<T> moveNext() {
        synchronized (this.iterator) {
            if (this.iterator.hasNext()) {
                return Maybe.just(this.iterator.next());
            }
            return Maybe.nothing();
        }
    }
}
