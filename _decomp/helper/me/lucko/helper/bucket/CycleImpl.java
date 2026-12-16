// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.bucket;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nonnull;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.List;

final class CycleImpl<E> implements Cycle<E>
{
    private final List<E> objects;
    private final int size;
    private AtomicInteger cursor;
    
    CycleImpl(@Nonnull final List<E> objects) {
        this.cursor = new AtomicInteger(0);
        if (objects == null || objects.isEmpty()) {
            throw new IllegalArgumentException("List of objects cannot be null/empty.");
        }
        this.objects = (List<E>)ImmutableList.copyOf((Collection)objects);
        this.size = this.objects.size();
    }
    
    private CycleImpl(final CycleImpl<E> other) {
        this.cursor = new AtomicInteger(0);
        this.objects = other.objects;
        this.size = other.size;
    }
    
    @Override
    public int cursor() {
        return this.cursor.get();
    }
    
    @Override
    public void setCursor(final int index) {
        if (index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + this.size);
        }
        this.cursor.set(index);
    }
    
    @Nonnull
    @Override
    public E current() {
        return this.objects.get(this.cursor());
    }
    
    @Nonnull
    @Override
    public E next() {
        return this.objects.get(this.cursor.updateAndGet(i -> {
            final int n = i + 1;
            if (n >= this.size) {
                return 0;
            }
            else {
                return n;
            }
        }));
    }
    
    @Nonnull
    @Override
    public E previous() {
        return this.objects.get(this.cursor.updateAndGet(i -> {
            if (i == 0) {
                return this.size - 1;
            }
            else {
                return i - 1;
            }
        }));
    }
    
    @Override
    public int nextPosition() {
        final int n = this.cursor.get() + 1;
        if (n >= this.size) {
            return 0;
        }
        return n;
    }
    
    @Override
    public int previousPosition() {
        final int i = this.cursor.get();
        if (i == 0) {
            return this.size - 1;
        }
        return i - 1;
    }
    
    @Nonnull
    @Override
    public E peekNext() {
        return this.objects.get(this.nextPosition());
    }
    
    @Nonnull
    @Override
    public E peekPrevious() {
        return this.objects.get(this.previousPosition());
    }
    
    @Nonnull
    @Override
    public List<E> getBacking() {
        return this.objects;
    }
    
    @Override
    public Cycle<E> copy() {
        return new CycleImpl((CycleImpl<Object>)this);
    }
}
