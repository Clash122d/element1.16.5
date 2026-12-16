// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.arrays;

import java.util.NoSuchElementException;

final class EmptyArrayLikeIterator extends ArrayLikeIterator<Object>
{
    EmptyArrayLikeIterator() {
        super(false);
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
    public long getLength() {
        return 0L;
    }
}
