// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.tree.analysis;

import java.util.NoSuchElementException;
import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;
import java.util.AbstractSet;

final class SmallSet<T> extends AbstractSet<T>
{
    private final T element1;
    private final T element2;
    
    SmallSet() {
        this.element1 = null;
        this.element2 = null;
    }
    
    SmallSet(final T element) {
        this.element1 = element;
        this.element2 = null;
    }
    
    private SmallSet(final T element1, final T element2) {
        this.element1 = element1;
        this.element2 = element2;
    }
    
    @Override
    public Iterator<T> iterator() {
        return new IteratorImpl<T>(this.element1, this.element2);
    }
    
    @Override
    public int size() {
        if (this.element1 == null) {
            return 0;
        }
        if (this.element2 == null) {
            return 1;
        }
        return 2;
    }
    
    Set<T> union(final SmallSet<T> otherSet) {
        if ((otherSet.element1 == this.element1 && otherSet.element2 == this.element2) || (otherSet.element1 == this.element2 && otherSet.element2 == this.element1)) {
            return this;
        }
        if (otherSet.element1 == null) {
            return this;
        }
        if (this.element1 == null) {
            return otherSet;
        }
        if (otherSet.element2 == null) {
            if (this.element2 == null) {
                return new SmallSet(this.element1, otherSet.element1);
            }
            if (otherSet.element1 == this.element1 || otherSet.element1 == this.element2) {
                return this;
            }
        }
        if (this.element2 == null && (this.element1 == otherSet.element1 || this.element1 == otherSet.element2)) {
            return otherSet;
        }
        final HashSet<T> result = new HashSet<T>(4);
        result.add(this.element1);
        if (this.element2 != null) {
            result.add(this.element2);
        }
        result.add(otherSet.element1);
        if (otherSet.element2 != null) {
            result.add(otherSet.element2);
        }
        return result;
    }
    
    static class IteratorImpl<T> implements Iterator<T>
    {
        private T firstElement;
        private T secondElement;
        
        IteratorImpl(final T firstElement, final T secondElement) {
            this.firstElement = firstElement;
            this.secondElement = secondElement;
        }
        
        public boolean hasNext() {
            return this.firstElement != null;
        }
        
        public T next() {
            if (this.firstElement == null) {
                throw new NoSuchElementException();
            }
            final T element = this.firstElement;
            this.firstElement = this.secondElement;
            this.secondElement = null;
            return element;
        }
        
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }
}
