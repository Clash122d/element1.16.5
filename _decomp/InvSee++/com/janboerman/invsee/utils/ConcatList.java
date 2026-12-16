// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

import java.util.function.Predicate;
import java.util.Collection;
import java.util.stream.Stream;
import java.util.function.Consumer;
import java.util.Spliterator;
import java.util.function.UnaryOperator;
import java.lang.reflect.Array;
import java.util.ListIterator;
import java.util.Iterator;
import java.util.Objects;
import java.util.List;
import java.util.AbstractList;

public class ConcatList<T> extends AbstractList<T>
{
    private final List<T> first;
    private final List<T> second;
    
    public ConcatList(final List<T> first, final List<T> second) {
        this.first = Objects.requireNonNull(first);
        this.second = Objects.requireNonNull(second);
    }
    
    @Override
    public T get(final int index) {
        final int firstSize = this.first.size();
        if (index < firstSize) {
            return this.first.get(index);
        }
        return this.second.get(index - firstSize);
    }
    
    @Override
    public int size() {
        return this.first.size() + this.second.size();
    }
    
    @Override
    public T set(final int index, final T element) {
        final int firstSize = this.first.size();
        if (index < firstSize) {
            return this.first.set(index, element);
        }
        return this.second.set(index - firstSize, element);
    }
    
    @Override
    public int indexOf(final Object o) {
        int index = this.first.indexOf(o);
        if (index != -1) {
            return index;
        }
        index = this.second.indexOf(o);
        if (index != -1) {
            index += this.first.size();
        }
        return index;
    }
    
    @Override
    public int lastIndexOf(final Object o) {
        final int index = this.second.lastIndexOf(o);
        if (index != -1) {
            return index + this.first.size();
        }
        return this.first.lastIndexOf(o);
    }
    
    @Override
    public Iterator<T> iterator() {
        return this.listIterator();
    }
    
    @Override
    public ListIterator<T> listIterator() {
        return this.listIterator(0);
    }
    
    @Override
    public ListIterator<T> listIterator(final int index) {
        return new ListIterator<T>() {
            boolean isFirst = index < ConcatList.this.first.size();
            ListIterator<T> running = this.isFirst ? ConcatList.this.first.listIterator(index) : ConcatList.this.second.listIterator(index - ConcatList.this.first.size());
            
            @Override
            public boolean hasNext() {
                if (this.isFirst) {
                    return this.running.hasNext() || !ConcatList.this.second.isEmpty();
                }
                return this.running.hasNext();
            }
            
            @Override
            public T next() {
                T next;
                if (this.isFirst && this.running.hasNext()) {
                    next = this.running.next();
                }
                else {
                    this.isFirst = false;
                    this.running = ConcatList.this.second.listIterator(0);
                    next = this.running.next();
                }
                return next;
            }
            
            @Override
            public boolean hasPrevious() {
                if (this.isFirst) {
                    return this.running.hasPrevious();
                }
                return this.running.hasPrevious() || !ConcatList.this.first.isEmpty();
            }
            
            @Override
            public T previous() {
                T previous;
                if (!this.isFirst && this.running.hasPrevious()) {
                    previous = this.running.previous();
                }
                else {
                    this.isFirst = true;
                    this.running = ConcatList.this.first.listIterator(ConcatList.this.first.size());
                    previous = this.running.previous();
                }
                return previous;
            }
            
            @Override
            public int nextIndex() {
                if (this.isFirst) {
                    return this.running.nextIndex();
                }
                return this.running.nextIndex() + ConcatList.this.first.size();
            }
            
            @Override
            public int previousIndex() {
                if (this.isFirst) {
                    return this.running.previousIndex();
                }
                return this.running.previousIndex() + ConcatList.this.first.size();
            }
            
            @Override
            public void remove() {
                this.running.remove();
            }
            
            @Override
            public void set(final T t) {
                this.running.set(t);
            }
            
            @Override
            public void add(final T t) {
                this.running.add(t);
            }
        };
    }
    
    @Override
    public List<T> subList(final int fromIndex, final int toIndex) {
        if (fromIndex >= toIndex) {
            throw new IllegalArgumentException("fromIndex (" + fromIndex + ") must be strictly smaller than toIndex (" + toIndex + ")");
        }
        if (fromIndex == 0 && toIndex == this.first.size()) {
            return this.first;
        }
        if (fromIndex == this.first.size() && toIndex == this.size()) {
            return this.second;
        }
        if (toIndex < this.first.size()) {
            return this.first.subList(fromIndex, toIndex);
        }
        if (fromIndex >= this.first.size()) {
            return this.second.subList(fromIndex - this.first.size(), toIndex - this.first.size());
        }
        return super.subList(fromIndex, toIndex);
    }
    
    @Override
    public boolean isEmpty() {
        return this.first.isEmpty() && this.second.isEmpty();
    }
    
    @Override
    public boolean contains(final Object o) {
        return this.first.contains(o) || this.second.contains(o);
    }
    
    @Override
    public Object[] toArray() {
        final Object[] firstArray = this.first.toArray();
        final Object[] secondArray = this.second.toArray();
        final Object[] dest = new Object[firstArray.length + secondArray.length];
        System.arraycopy(firstArray, 0, dest, 0, firstArray.length);
        System.arraycopy(secondArray, 0, dest, firstArray.length, secondArray.length);
        return dest;
    }
    
    @Override
    public <E> E[] toArray(final E[] array) {
        final int size = this.size();
        final Class<?> componentType = array.getClass().getComponentType();
        final E[] r = (E[])((array.length >= size) ? array : ((Object[])Array.newInstance(componentType, size)));
        final E[] resultArray = this.first.toArray(r);
        final E[] secondPart = this.second.toArray((E[])Array.newInstance(componentType, 0));
        System.arraycopy(secondPart, 0, resultArray, this.first.size(), this.second.size());
        return resultArray;
    }
    
    @Override
    public void replaceAll(final UnaryOperator<T> operator) {
        this.first.replaceAll(operator);
        this.second.replaceAll(operator);
    }
    
    @Override
    public Spliterator<T> spliterator() {
        return new Spliterator<T>() {
            private boolean isFirst = true;
            private Spliterator<T> running = ConcatList.this.first.spliterator();
            
            @Override
            public boolean tryAdvance(final Consumer<? super T> consumer) {
                boolean advanced = this.running.tryAdvance(consumer);
                if (!advanced && this.isFirst) {
                    this.isFirst = false;
                    this.running = ConcatList.this.second.spliterator();
                    advanced = this.running.tryAdvance(consumer);
                }
                return advanced;
            }
            
            @Override
            public Spliterator<T> trySplit() {
                return this.running.trySplit();
            }
            
            @Override
            public long estimateSize() {
                return ConcatList.this.first.size() + (long)ConcatList.this.second.size();
            }
            
            @Override
            public int characteristics() {
                return 16464;
            }
        };
    }
    
    @Override
    public Stream<T> stream() {
        return Stream.concat(this.first.stream(), this.second.stream());
    }
    
    @Override
    public Stream<T> parallelStream() {
        return Stream.concat(this.first.parallelStream(), this.second.parallelStream());
    }
    
    @Override
    public void forEach(final Consumer<? super T> action) {
        this.first.forEach(action);
        this.second.forEach(action);
    }
    
    @Override
    public boolean add(final T t) {
        return this.second.add(t);
    }
    
    @Override
    public void add(final int index, final T element) {
        final int firstSize = this.first.size();
        if (index <= firstSize) {
            this.first.add(index, element);
        }
        else {
            this.second.add(index - firstSize, element);
        }
    }
    
    @Override
    public T remove(final int index) {
        final int firstSize = this.first.size();
        if (index <= firstSize) {
            return this.first.remove(index);
        }
        return this.second.remove(index - firstSize);
    }
    
    @Override
    public void clear() {
        this.first.clear();
        this.second.clear();
    }
    
    @Override
    public boolean addAll(final int index, final Collection<? extends T> c) {
        final int firstSize = this.first.size();
        if (index <= firstSize) {
            return this.first.addAll(index, c);
        }
        return this.second.addAll(index - firstSize, c);
    }
    
    @Override
    public boolean remove(final Object o) {
        return this.first.remove(o) || this.second.remove(o);
    }
    
    @Override
    public boolean addAll(final Collection<? extends T> c) {
        return this.second.addAll(c);
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        return this.first.removeAll(c) | this.second.removeAll(c);
    }
    
    @Override
    public boolean retainAll(final Collection<?> c) {
        return this.first.retainAll(c) | this.second.retainAll(c);
    }
    
    @Override
    public boolean removeIf(final Predicate<? super T> filter) {
        return this.first.removeIf(filter) | this.second.removeIf(filter);
    }
}
