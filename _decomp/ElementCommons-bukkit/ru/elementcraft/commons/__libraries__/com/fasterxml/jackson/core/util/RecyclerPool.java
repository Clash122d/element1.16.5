// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.Deque;
import java.util.Optional;
import java.io.Serializable;

public interface RecyclerPool<P extends WithPool<P>> extends Serializable
{
    default P acquireAndLinkPooled() {
        return (P)this.acquirePooled().withPool((RecyclerPool<WithPool<WithPool<WithPool<P>>>>)this);
    }
    
    P acquirePooled();
    
    void releasePooled(final P p0);
    
    default boolean clear() {
        return false;
    }
    
    default int pooledCount() {
        return -1;
    }
    
    public abstract static class ThreadLocalPoolBase<P extends WithPool<P>> implements RecyclerPool<P>
    {
        private static final long serialVersionUID = 1L;
        
        protected ThreadLocalPoolBase() {
        }
        
        @Override
        public P acquireAndLinkPooled() {
            return this.acquirePooled();
        }
        
        @Override
        public abstract P acquirePooled();
        
        @Override
        public void releasePooled(final P pooled) {
        }
        
        @Override
        public int pooledCount() {
            return -1;
        }
        
        @Override
        public boolean clear() {
            return false;
        }
    }
    
    public abstract static class NonRecyclingPoolBase<P extends WithPool<P>> implements RecyclerPool<P>
    {
        private static final long serialVersionUID = 1L;
        
        @Override
        public P acquireAndLinkPooled() {
            return this.acquirePooled();
        }
        
        @Override
        public abstract P acquirePooled();
        
        @Override
        public void releasePooled(final P pooled) {
        }
        
        @Override
        public int pooledCount() {
            return 0;
        }
        
        @Override
        public boolean clear() {
            return true;
        }
    }
    
    public abstract static class StatefulImplBase<P extends WithPool<P>> implements RecyclerPool<P>
    {
        private static final long serialVersionUID = 1L;
        public static final int SERIALIZATION_SHARED = -1;
        public static final int SERIALIZATION_NON_SHARED = 1;
        protected final int _serialization;
        
        protected StatefulImplBase(final int serialization) {
            this._serialization = serialization;
        }
        
        protected Optional<StatefulImplBase<P>> _resolveToShared(final StatefulImplBase<P> shared) {
            if (this._serialization == -1) {
                return Optional.of(shared);
            }
            return Optional.empty();
        }
        
        public abstract P createPooled();
    }
    
    public abstract static class ConcurrentDequePoolBase<P extends WithPool<P>> extends StatefulImplBase<P>
    {
        private static final long serialVersionUID = 1L;
        protected final transient Deque<P> pool;
        
        protected ConcurrentDequePoolBase(final int serialization) {
            super(serialization);
            this.pool = new ConcurrentLinkedDeque<P>();
        }
        
        @Override
        public P acquirePooled() {
            P pooled = this.pool.pollFirst();
            if (pooled == null) {
                pooled = this.createPooled();
            }
            return pooled;
        }
        
        @Override
        public void releasePooled(final P pooled) {
            this.pool.offerLast(pooled);
        }
        
        @Override
        public int pooledCount() {
            return this.pool.size();
        }
        
        @Override
        public boolean clear() {
            this.pool.clear();
            return true;
        }
    }
    
    @Deprecated
    public abstract static class LockFreePoolBase<P extends WithPool<P>> extends StatefulImplBase<P>
    {
        private static final long serialVersionUID = 1L;
        private final transient AtomicReference<Node<P>> head;
        
        protected LockFreePoolBase(final int serialization) {
            super(serialization);
            this.head = new AtomicReference<Node<P>>();
        }
        
        @Override
        public P acquirePooled() {
            for (int i = 0; i < 3; ++i) {
                final Node<P> currentHead = this.head.get();
                if (currentHead == null) {
                    return this.createPooled();
                }
                if (this.head.compareAndSet(currentHead, currentHead.next)) {
                    currentHead.next = null;
                    return currentHead.value;
                }
            }
            return this.createPooled();
        }
        
        @Override
        public void releasePooled(final P pooled) {
            final Node<P> newHead = new Node<P>(pooled);
            for (int i = 0; i < 3; ++i) {
                newHead.next = this.head.get();
                if (this.head.compareAndSet(newHead.next, newHead)) {
                    return;
                }
            }
        }
        
        @Override
        public int pooledCount() {
            int count = 0;
            for (Node<P> curr = this.head.get(); curr != null; curr = curr.next) {
                ++count;
            }
            return count;
        }
        
        @Override
        public boolean clear() {
            this.head.set(null);
            return true;
        }
        
        protected static class Node<P>
        {
            final P value;
            Node<P> next;
            
            Node(final P value) {
                this.value = value;
            }
        }
    }
    
    public abstract static class BoundedPoolBase<P extends WithPool<P>> extends StatefulImplBase<P>
    {
        private static final long serialVersionUID = 1L;
        public static final int DEFAULT_CAPACITY = 100;
        private final transient ArrayBlockingQueue<P> pool;
        private final transient int capacity;
        
        protected BoundedPoolBase(final int capacityAsId) {
            super(capacityAsId);
            this.capacity = ((capacityAsId <= 0) ? 100 : capacityAsId);
            this.pool = new ArrayBlockingQueue<P>(this.capacity);
        }
        
        @Override
        public P acquirePooled() {
            P pooled = this.pool.poll();
            if (pooled == null) {
                pooled = this.createPooled();
            }
            return pooled;
        }
        
        @Override
        public void releasePooled(final P pooled) {
            this.pool.offer(pooled);
        }
        
        @Override
        public int pooledCount() {
            return this.pool.size();
        }
        
        @Override
        public boolean clear() {
            this.pool.clear();
            return true;
        }
        
        public int capacity() {
            return this.capacity;
        }
    }
    
    public interface WithPool<P extends WithPool<P>>
    {
        P withPool(final RecyclerPool<P> p0);
        
        void releaseToPool();
    }
}
