// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.concurrent;

import java.util.Collections;
import java.util.NoSuchElementException;
import java.io.Serializable;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Iterator;
import java.util.Objects;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Hooks;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.BlockingQueue;
import java.util.Queue;
import java.util.function.Supplier;

public final class Queues
{
    public static final int CAPACITY_UNSURE = Integer.MIN_VALUE;
    public static final int XS_BUFFER_SIZE;
    public static final int SMALL_BUFFER_SIZE;
    static final Supplier ZERO_SUPPLIER;
    static final Supplier ONE_SUPPLIER;
    static final Supplier XS_SUPPLIER;
    static final Supplier SMALL_SUPPLIER;
    static final Supplier SMALL_UNBOUNDED;
    static final Supplier XS_UNBOUNDED;
    
    public static final int capacity(final Queue q) {
        if (q instanceof ZeroQueue) {
            return 0;
        }
        if (q instanceof OneQueue) {
            return 1;
        }
        if (q instanceof SpscLinkedArrayQueue) {
            return Integer.MAX_VALUE;
        }
        if (q instanceof SpscArrayQueue) {
            return ((SpscArrayQueue)q).length();
        }
        if (q instanceof MpscLinkedQueue) {
            return Integer.MAX_VALUE;
        }
        if (q instanceof BlockingQueue) {
            return ((BlockingQueue)q).remainingCapacity();
        }
        if (q instanceof ConcurrentLinkedQueue) {
            return Integer.MAX_VALUE;
        }
        return Integer.MIN_VALUE;
    }
    
    public static int ceilingNextPowerOfTwo(final int x) {
        return 1 << 32 - Integer.numberOfLeadingZeros(x - 1);
    }
    
    public static <T> Supplier<Queue<T>> get(final int batchSize) {
        if (batchSize == Integer.MAX_VALUE) {
            return Queues.SMALL_UNBOUNDED;
        }
        if (batchSize == Queues.XS_BUFFER_SIZE) {
            return Queues.XS_SUPPLIER;
        }
        if (batchSize == Queues.SMALL_BUFFER_SIZE) {
            return Queues.SMALL_SUPPLIER;
        }
        if (batchSize == 1) {
            return Queues.ONE_SUPPLIER;
        }
        if (batchSize == 0) {
            return Queues.ZERO_SUPPLIER;
        }
        final int adjustedBatchSize = Math.max(8, batchSize);
        if (adjustedBatchSize > 10000000) {
            return Queues.SMALL_UNBOUNDED;
        }
        return (Supplier<Queue<T>>)(() -> Hooks.wrapQueue(new SpscArrayQueue<Object>(adjustedBatchSize)));
    }
    
    public static boolean isPowerOfTwo(final int x) {
        return Integer.bitCount(x) == 1;
    }
    
    public static <T> Supplier<Queue<T>> empty() {
        return Queues.ZERO_SUPPLIER;
    }
    
    public static <T> Supplier<Queue<T>> one() {
        return Queues.ONE_SUPPLIER;
    }
    
    public static <T> Supplier<Queue<T>> small() {
        return Queues.SMALL_SUPPLIER;
    }
    
    public static <T> Supplier<Queue<T>> unbounded() {
        return Queues.SMALL_UNBOUNDED;
    }
    
    public static <T> Supplier<Queue<T>> unbounded(final int linkSize) {
        if (linkSize == Queues.XS_BUFFER_SIZE) {
            return Queues.XS_UNBOUNDED;
        }
        if (linkSize == Integer.MAX_VALUE || linkSize == Queues.SMALL_BUFFER_SIZE) {
            return unbounded();
        }
        return (Supplier<Queue<T>>)(() -> Hooks.wrapQueue(new SpscLinkedArrayQueue<Object>(linkSize)));
    }
    
    public static <T> Supplier<Queue<T>> xs() {
        return Queues.XS_SUPPLIER;
    }
    
    public static <T> Supplier<Queue<T>> unboundedMultiproducer() {
        return (Supplier<Queue<T>>)(() -> Hooks.wrapQueue(new MpscLinkedQueue<Object>()));
    }
    
    private Queues() {
    }
    
    static {
        XS_BUFFER_SIZE = Math.max(8, Integer.parseInt(System.getProperty("ru.elementcraft.commons.__libraries__.reactor.bufferSize.x", "32")));
        SMALL_BUFFER_SIZE = Math.max(16, Integer.parseInt(System.getProperty("ru.elementcraft.commons.__libraries__.reactor.bufferSize.small", "256")));
        ZERO_SUPPLIER = (() -> Hooks.wrapQueue(new ZeroQueue<Object>()));
        ONE_SUPPLIER = (() -> Hooks.wrapQueue(new OneQueue<Object>()));
        XS_SUPPLIER = (() -> Hooks.wrapQueue(new SpscArrayQueue<Object>(Queues.XS_BUFFER_SIZE)));
        SMALL_SUPPLIER = (() -> Hooks.wrapQueue(new SpscArrayQueue<Object>(Queues.SMALL_BUFFER_SIZE)));
        SMALL_UNBOUNDED = (() -> Hooks.wrapQueue(new SpscLinkedArrayQueue<Object>(Queues.SMALL_BUFFER_SIZE)));
        XS_UNBOUNDED = (() -> Hooks.wrapQueue(new SpscLinkedArrayQueue<Object>(Queues.XS_BUFFER_SIZE)));
    }
    
    static final class OneQueue<T> extends AtomicReference<T> implements Queue<T>
    {
        private static final long serialVersionUID = -6079491923525372331L;
        
        @Override
        public boolean add(final T t) {
            while (!this.offer(t)) {}
            return true;
        }
        
        @Override
        public boolean addAll(final Collection<? extends T> c) {
            return false;
        }
        
        @Override
        public void clear() {
            this.set(null);
        }
        
        @Override
        public boolean contains(final Object o) {
            return Objects.equals(this.get(), o);
        }
        
        @Override
        public boolean containsAll(final Collection<?> c) {
            return false;
        }
        
        @Override
        public T element() {
            return this.get();
        }
        
        @Override
        public boolean isEmpty() {
            return this.get() == null;
        }
        
        @Override
        public Iterator<T> iterator() {
            return new QueueIterator<T>(this);
        }
        
        @Override
        public boolean offer(final T t) {
            if (this.get() != null) {
                return false;
            }
            this.lazySet(t);
            return true;
        }
        
        @Nullable
        @Override
        public T peek() {
            return this.get();
        }
        
        @Nullable
        @Override
        public T poll() {
            final T v = this.get();
            if (v != null) {
                this.lazySet(null);
            }
            return v;
        }
        
        @Override
        public T remove() {
            return this.getAndSet(null);
        }
        
        @Override
        public boolean remove(final Object o) {
            return false;
        }
        
        @Override
        public boolean removeAll(final Collection<?> c) {
            return false;
        }
        
        @Override
        public boolean retainAll(final Collection<?> c) {
            return false;
        }
        
        @Override
        public int size() {
            return (this.get() != null) ? 1 : 0;
        }
        
        @Override
        public Object[] toArray() {
            final T t = this.get();
            if (t == null) {
                return new Object[0];
            }
            return new Object[] { t };
        }
        
        @Override
        public <T1> T1[] toArray(T1[] a) {
            final int size = this.size();
            if (a.length < size) {
                a = (T1[])Array.newInstance(a.getClass().getComponentType(), size);
            }
            if (size == 1) {
                a[0] = (T1)this.get();
            }
            if (a.length > size) {
                a[size] = null;
            }
            return a;
        }
    }
    
    static final class ZeroQueue<T> implements Queue<T>, Serializable
    {
        private static final long serialVersionUID = -8876883675795156827L;
        
        @Override
        public boolean add(final T t) {
            return false;
        }
        
        @Override
        public boolean addAll(final Collection<? extends T> c) {
            return false;
        }
        
        @Override
        public void clear() {
        }
        
        @Override
        public boolean contains(final Object o) {
            return false;
        }
        
        @Override
        public boolean containsAll(final Collection<?> c) {
            return false;
        }
        
        @Override
        public T element() {
            throw new NoSuchElementException("immutable empty queue");
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Override
        public Iterator<T> iterator() {
            return Collections.emptyIterator();
        }
        
        @Override
        public boolean offer(final T t) {
            return false;
        }
        
        @Nullable
        @Override
        public T peek() {
            return null;
        }
        
        @Nullable
        @Override
        public T poll() {
            return null;
        }
        
        @Override
        public T remove() {
            throw new NoSuchElementException("immutable empty queue");
        }
        
        @Override
        public boolean remove(final Object o) {
            return false;
        }
        
        @Override
        public boolean removeAll(final Collection<?> c) {
            return false;
        }
        
        @Override
        public boolean retainAll(final Collection<?> c) {
            return false;
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        @Override
        public Object[] toArray() {
            return new Object[0];
        }
        
        @Override
        public <T1> T1[] toArray(final T1[] a) {
            if (a.length > 0) {
                a[0] = null;
            }
            return a;
        }
    }
    
    static final class QueueIterator<T> implements Iterator<T>
    {
        final Queue<T> queue;
        
        public QueueIterator(final Queue<T> queue) {
            this.queue = queue;
        }
        
        @Override
        public boolean hasNext() {
            return !this.queue.isEmpty();
        }
        
        @Override
        public T next() {
            return this.queue.poll();
        }
        
        @Override
        public void remove() {
            this.queue.remove();
        }
    }
}
