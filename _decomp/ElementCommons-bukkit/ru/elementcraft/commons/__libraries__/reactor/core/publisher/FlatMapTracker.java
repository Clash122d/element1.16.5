// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

abstract class FlatMapTracker<T>
{
    volatile T[] array;
    int[] free;
    long producerIndex;
    long consumerIndex;
    volatile int size;
    static final AtomicIntegerFieldUpdater<FlatMapTracker> SIZE;
    static final int[] FREE_EMPTY;
    
    FlatMapTracker() {
        this.array = this.empty();
        this.free = FlatMapTracker.FREE_EMPTY;
    }
    
    abstract T[] empty();
    
    abstract T[] terminated();
    
    abstract T[] newArray(final int p0);
    
    abstract void unsubscribeEntry(final T p0);
    
    abstract void setIndex(final T p0, final int p1);
    
    final void unsubscribe() {
        final T[] t = this.terminated();
        final T[] a;
        synchronized (this) {
            a = this.array;
            if (a == t) {
                return;
            }
            FlatMapTracker.SIZE.lazySet(this, 0);
            this.free = null;
            this.array = t;
        }
        for (final T e : a) {
            if (e != null) {
                this.unsubscribeEntry(e);
            }
        }
    }
    
    final T[] get() {
        return this.array;
    }
    
    final boolean add(final T entry) {
        T[] a = this.array;
        if (a == this.terminated()) {
            return false;
        }
        synchronized (this) {
            a = this.array;
            if (a == this.terminated()) {
                return false;
            }
            int idx = this.pollFree();
            if (idx < 0) {
                final int n = a.length;
                final T[] b = (n != 0) ? this.newArray(n << 1) : this.newArray(4);
                System.arraycopy(a, 0, b, 0, n);
                this.array = b;
                a = b;
                final int m = b.length;
                final int[] u = new int[m];
                for (int i = n + 1; i < m; ++i) {
                    u[i] = i;
                }
                this.free = u;
                this.consumerIndex = n + 1;
                this.producerIndex = m;
                idx = n;
            }
            this.setIndex(entry, idx);
            FlatMapTracker.SIZE.lazySet(this, this.size);
            a[idx] = entry;
            FlatMapTracker.SIZE.lazySet(this, this.size + 1);
        }
        return true;
    }
    
    final void remove(final int index) {
        synchronized (this) {
            final T[] a = this.array;
            if (a != this.terminated()) {
                a[index] = null;
                this.offerFree(index);
                FlatMapTracker.SIZE.lazySet(this, this.size - 1);
            }
        }
    }
    
    int pollFree() {
        final int[] a = this.free;
        final int m = a.length - 1;
        final long ci = this.consumerIndex;
        if (this.producerIndex == ci) {
            return -1;
        }
        final int offset = (int)ci & m;
        this.consumerIndex = ci + 1L;
        return a[offset];
    }
    
    void offerFree(final int index) {
        final int[] a = this.free;
        final int m = a.length - 1;
        final long pi = this.producerIndex;
        final int offset = (int)pi & m;
        a[offset] = index;
        this.producerIndex = pi + 1L;
    }
    
    final boolean isEmpty() {
        return this.size == 0;
    }
    
    static {
        SIZE = AtomicIntegerFieldUpdater.newUpdater(FlatMapTracker.class, "size");
        FREE_EMPTY = new int[0];
    }
}
