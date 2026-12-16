// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.util.Collection;
import java.util.Iterator;
import java.lang.ref.SoftReference;
import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.Queue;

public abstract class Pool<T>
{
    private final Queue<T> freeObjects;
    private int peak;
    
    public Pool(final boolean threadSafe, final boolean softReferences) {
        this(threadSafe, softReferences, Integer.MAX_VALUE);
    }
    
    public Pool(final boolean threadSafe, final boolean softReferences, final int maximumCapacity) {
        Queue<T> queue;
        if (threadSafe) {
            queue = new LinkedBlockingQueue<T>(maximumCapacity) {
                @Override
                public boolean add(final T o) {
                    return super.offer(o);
                }
            };
        }
        else if (softReferences) {
            queue = new LinkedList<T>() {
                @Override
                public boolean add(final T object) {
                    if (this.size() >= maximumCapacity) {
                        return false;
                    }
                    super.add(object);
                    return true;
                }
            };
        }
        else {
            queue = new ArrayDeque<T>() {
                @Override
                public boolean offer(final T object) {
                    if (this.size() >= maximumCapacity) {
                        return false;
                    }
                    super.offer(object);
                    return true;
                }
            };
        }
        this.freeObjects = (softReferences ? new SoftReferenceQueue<T>((Queue<SoftReference<T>>)queue) : queue);
    }
    
    protected abstract T create();
    
    public T obtain() {
        final T object = this.freeObjects.poll();
        return (object != null) ? object : this.create();
    }
    
    public void free(final T object) {
        if (object == null) {
            throw new IllegalArgumentException("object cannot be null.");
        }
        this.reset(object);
        if (!this.freeObjects.offer(object) && this.freeObjects instanceof SoftReferenceQueue) {
            ((SoftReferenceQueue)this.freeObjects).cleanOne();
            this.freeObjects.offer(object);
        }
        this.peak = Math.max(this.peak, this.freeObjects.size());
    }
    
    protected void reset(final T object) {
        if (object instanceof Poolable) {
            ((Poolable)object).reset();
        }
    }
    
    public void clear() {
        this.freeObjects.clear();
    }
    
    public void clean() {
        if (this.freeObjects instanceof SoftReferenceQueue) {
            ((SoftReferenceQueue)this.freeObjects).clean();
        }
    }
    
    public int getFree() {
        return this.freeObjects.size();
    }
    
    public int getPeak() {
        return this.peak;
    }
    
    public void resetPeak() {
        this.peak = 0;
    }
    
    static class SoftReferenceQueue<T> implements Queue<T>
    {
        private final Queue<SoftReference<T>> delegate;
        
        public SoftReferenceQueue(final Queue<SoftReference<T>> delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public T poll() {
            while (true) {
                final SoftReference<T> reference = this.delegate.poll();
                if (reference == null) {
                    return null;
                }
                final T object = reference.get();
                if (object != null) {
                    return object;
                }
            }
        }
        
        @Override
        public boolean offer(final T e) {
            return this.delegate.add(new SoftReference<T>(e));
        }
        
        @Override
        public int size() {
            return this.delegate.size();
        }
        
        @Override
        public void clear() {
            this.delegate.clear();
        }
        
        void cleanOne() {
            final Iterator<SoftReference<T>> iter = this.delegate.iterator();
            while (iter.hasNext()) {
                if (iter.next().get() == null) {
                    iter.remove();
                    break;
                }
            }
        }
        
        void clean() {
            this.delegate.removeIf(o -> o.get() == null);
        }
        
        @Override
        public boolean add(final T e) {
            return false;
        }
        
        @Override
        public boolean isEmpty() {
            return false;
        }
        
        @Override
        public boolean contains(final Object o) {
            return false;
        }
        
        @Override
        public Iterator<T> iterator() {
            return null;
        }
        
        @Override
        public T remove() {
            return null;
        }
        
        @Override
        public Object[] toArray() {
            return null;
        }
        
        @Override
        public T element() {
            return null;
        }
        
        @Override
        public T peek() {
            return null;
        }
        
        @Override
        public <E> E[] toArray(final E[] a) {
            return null;
        }
        
        @Override
        public boolean remove(final Object o) {
            return false;
        }
        
        @Override
        public boolean containsAll(final Collection c) {
            return false;
        }
        
        @Override
        public boolean addAll(final Collection<? extends T> c) {
            return false;
        }
        
        @Override
        public boolean removeAll(final Collection c) {
            return false;
        }
        
        @Override
        public boolean retainAll(final Collection c) {
            return false;
        }
    }
    
    public interface Poolable
    {
        void reset();
    }
}
