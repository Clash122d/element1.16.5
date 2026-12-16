// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

import java.util.function.Supplier;
import java.util.stream.StreamSupport;
import java.util.stream.Stream;
import java.util.Spliterator;
import java.util.ListIterator;
import java.util.Comparator;
import java.util.function.UnaryOperator;
import java.util.function.Predicate;
import java.util.Collection;
import java.util.function.IntFunction;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.Iterator;
import java.util.Objects;
import java.util.List;

@Deprecated
public final class ConstantList<T> implements List<T>
{
    private final int size;
    private final T constant;
    
    public ConstantList(final int size, final T constant) {
        this.size = size;
        this.constant = constant;
    }
    
    @Override
    public int size() {
        return this.size;
    }
    
    @Override
    public boolean isEmpty() {
        return this.size == 0;
    }
    
    @Override
    public boolean contains(final Object o) {
        return Objects.equals(o, this.constant);
    }
    
    @Override
    public Iterator<T> iterator() {
        return this.listIterator();
    }
    
    @Override
    public void forEach(final Consumer<? super T> action) {
        for (int i = 0; i < this.size; ++i) {
            action.accept(this.constant);
        }
    }
    
    @Override
    public Object[] toArray() {
        final Object[] res = new Object[this.size];
        Arrays.fill(res, this.constant);
        return res;
    }
    
    @Override
    public <U> U[] toArray(U[] array) {
        if (array.length >= this.size) {
            Arrays.fill(array, 0, this.size, this.constant);
            if (array.length > this.size) {
                array[this.size] = null;
            }
        }
        else {
            array = (U[])Array.newInstance(array.getClass().getComponentType(), this.size);
            Arrays.fill(array, this.constant);
        }
        return array;
    }
    
    @Override
    public <U> U[] toArray(final IntFunction<U[]> generator) {
        final U[] arr = generator.apply(this.size);
        Arrays.fill(arr, this.constant);
        return arr;
    }
    
    @Override
    public boolean add(final T t) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public boolean remove(final Object o) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public boolean containsAll(final Collection<?> c) {
        return c.stream().allMatch(o -> Objects.equals(o, this.constant));
    }
    
    @Override
    public boolean addAll(final Collection<? extends T> c) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends T> c) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public boolean removeIf(final Predicate<? super T> filter) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public void replaceAll(final UnaryOperator<T> operator) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public void sort(final Comparator<? super T> c) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public T get(final int index) {
        Compat.checkIndex(index, this.size);
        return this.constant;
    }
    
    @Override
    public T set(final int index, final T element) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public void add(final int index, final T element) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public T remove(final int index) {
        throw new UnsupportedOperationException("Can't modify ConstantList");
    }
    
    @Override
    public int indexOf(final Object o) {
        if (Objects.equals(o, this.constant)) {
            return 0;
        }
        return -1;
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        if (Objects.equals(o, this.constant)) {
            return this.size - 1;
        }
        return -1;
    }
    
    @Override
    public ListIterator<T> listIterator() {
        return this.listIterator(0);
    }
    
    @Override
    public ListIterator<T> listIterator(final int index) {
        return new ListIterator<T>() {
            int cursor = index;
            
            @Override
            public boolean hasNext() {
                return this.cursor < ConstantList.this.size;
            }
            
            @Override
            public T next() {
                ++this.cursor;
                return ConstantList.this.constant;
            }
            
            @Override
            public boolean hasPrevious() {
                return this.cursor > 0 && !ConstantList.this.isEmpty();
            }
            
            @Override
            public T previous() {
                --this.cursor;
                return ConstantList.this.constant;
            }
            
            @Override
            public int nextIndex() {
                return this.cursor;
            }
            
            @Override
            public int previousIndex() {
                return this.cursor - 1;
            }
            
            @Override
            public void remove() {
                throw new UnsupportedOperationException("Can't modify ConstantList");
            }
            
            @Override
            public void set(final T t) {
                throw new UnsupportedOperationException("Can't modify ConstantList");
            }
            
            @Override
            public void add(final T t) {
                throw new UnsupportedOperationException("Can't modify ConstantList");
            }
        };
    }
    
    @Override
    public List<T> subList(final int fromIndex, final int toIndex) {
        Compat.checkFromToIndex(fromIndex, toIndex, this.size);
        if (fromIndex == 0 && toIndex == this.size) {
            return this;
        }
        final int newSize = toIndex - fromIndex;
        return new ConstantList(newSize, this.constant);
    }
    
    @Override
    public Spliterator<T> spliterator() {
        return new ConstantSpliterator(this.size);
    }
    
    @Override
    public Stream<T> stream() {
        return Stream.generate(() -> this.constant).limit(this.size);
    }
    
    @Override
    public Stream<T> parallelStream() {
        return StreamSupport.stream((Supplier<? extends Spliterator<T>>)this::spliterator, 17492, true);
    }
    
    private class ConstantSpliterator implements Spliterator<T>
    {
        private int remaining;
        
        private ConstantSpliterator(final int remaining) {
            this.remaining = remaining;
        }
        
        @Override
        public boolean tryAdvance(final Consumer<? super T> action) {
            if (this.remaining > 0) {
                action.accept(ConstantList.this.constant);
                --this.remaining;
                return true;
            }
            return false;
        }
        
        @Override
        public Spliterator<T> trySplit() {
            final int half = this.remaining / 2;
            this.remaining -= half;
            return new ConstantSpliterator(half);
        }
        
        @Override
        public long estimateSize() {
            return this.remaining;
        }
        
        @Override
        public int characteristics() {
            return 17492;
        }
        
        @Override
        public Comparator<? super T> getComparator() {
            return null;
        }
    }
}
