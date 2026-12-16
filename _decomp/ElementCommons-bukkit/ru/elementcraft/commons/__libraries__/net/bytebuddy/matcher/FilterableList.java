// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.AbstractList;
import java.util.List;

public interface FilterableList<T, S extends FilterableList<T, S>> extends List<T>
{
    S filter(final ElementMatcher<? super T> p0);
    
    T getOnly();
    
    S subList(final int p0, final int p1);
    
    public static class Empty<T, S extends FilterableList<T, S>> extends AbstractList<T> implements FilterableList<T, S>
    {
        @Override
        public T get(final int index) {
            throw new IndexOutOfBoundsException("index = " + index);
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        public T getOnly() {
            throw new IllegalStateException("size = 0");
        }
        
        public S filter(final ElementMatcher<? super T> elementMatcher) {
            return (S)this;
        }
        
        @Override
        public S subList(final int fromIndex, final int toIndex) {
            if (fromIndex == toIndex && toIndex == 0) {
                return (S)this;
            }
            if (fromIndex > toIndex) {
                throw new IllegalArgumentException("fromIndex(" + fromIndex + ") > toIndex(" + toIndex + ")");
            }
            throw new IndexOutOfBoundsException("fromIndex = " + fromIndex);
        }
    }
    
    public abstract static class AbstractBase<T, S extends FilterableList<T, S>> extends AbstractList<T> implements FilterableList<T, S>
    {
        private static final int ONLY = 0;
        
        public S filter(final ElementMatcher<? super T> elementMatcher) {
            final List<T> filteredElements = new ArrayList<T>(this.size());
            for (final T value : this) {
                if (elementMatcher.matches(value)) {
                    filteredElements.add(value);
                }
            }
            return (S)((filteredElements.size() == this.size()) ? this : this.wrap(filteredElements));
        }
        
        public T getOnly() {
            if (this.size() != 1) {
                throw new IllegalStateException("size = " + this.size());
            }
            return this.get(0);
        }
        
        @Override
        public S subList(final int fromIndex, final int toIndex) {
            return this.wrap(super.subList(fromIndex, toIndex));
        }
        
        protected abstract S wrap(final List<T> p0);
    }
}
