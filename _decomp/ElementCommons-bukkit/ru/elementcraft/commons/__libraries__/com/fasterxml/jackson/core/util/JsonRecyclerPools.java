// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util;

public final class JsonRecyclerPools
{
    public static RecyclerPool<BufferRecycler> defaultPool() {
        return threadLocalPool();
    }
    
    public static RecyclerPool<BufferRecycler> threadLocalPool() {
        return ThreadLocalPool.GLOBAL;
    }
    
    public static RecyclerPool<BufferRecycler> nonRecyclingPool() {
        return NonRecyclingPool.GLOBAL;
    }
    
    public static RecyclerPool<BufferRecycler> sharedConcurrentDequePool() {
        return ConcurrentDequePool.GLOBAL;
    }
    
    public static RecyclerPool<BufferRecycler> newConcurrentDequePool() {
        return ConcurrentDequePool.construct();
    }
    
    @Deprecated
    public static RecyclerPool<BufferRecycler> sharedLockFreePool() {
        return LockFreePool.GLOBAL;
    }
    
    @Deprecated
    public static RecyclerPool<BufferRecycler> newLockFreePool() {
        return LockFreePool.construct();
    }
    
    public static RecyclerPool<BufferRecycler> sharedBoundedPool() {
        return BoundedPool.GLOBAL;
    }
    
    public static RecyclerPool<BufferRecycler> newBoundedPool(final int size) {
        return BoundedPool.construct(size);
    }
    
    public static class ThreadLocalPool extends RecyclerPool.ThreadLocalPoolBase<BufferRecycler>
    {
        private static final long serialVersionUID = 1L;
        protected static final ThreadLocalPool GLOBAL;
        
        private ThreadLocalPool() {
        }
        
        @Override
        public BufferRecycler acquirePooled() {
            return BufferRecyclers.getBufferRecycler();
        }
        
        protected Object readResolve() {
            return ThreadLocalPool.GLOBAL;
        }
        
        static {
            GLOBAL = new ThreadLocalPool();
        }
    }
    
    public static class NonRecyclingPool extends RecyclerPool.NonRecyclingPoolBase<BufferRecycler>
    {
        private static final long serialVersionUID = 1L;
        protected static final NonRecyclingPool GLOBAL;
        
        protected NonRecyclingPool() {
        }
        
        @Override
        public BufferRecycler acquirePooled() {
            return new BufferRecycler();
        }
        
        protected Object readResolve() {
            return NonRecyclingPool.GLOBAL;
        }
        
        static {
            GLOBAL = new NonRecyclingPool();
        }
    }
    
    public static class ConcurrentDequePool extends RecyclerPool.ConcurrentDequePoolBase<BufferRecycler>
    {
        private static final long serialVersionUID = 1L;
        protected static final ConcurrentDequePool GLOBAL;
        
        protected ConcurrentDequePool(final int serialization) {
            super(serialization);
        }
        
        public static ConcurrentDequePool construct() {
            return new ConcurrentDequePool(1);
        }
        
        @Override
        public BufferRecycler createPooled() {
            return new BufferRecycler();
        }
        
        protected Object readResolve() {
            return this._resolveToShared(ConcurrentDequePool.GLOBAL).orElseGet(() -> construct());
        }
        
        static {
            GLOBAL = new ConcurrentDequePool(-1);
        }
    }
    
    @Deprecated
    public static class LockFreePool extends RecyclerPool.LockFreePoolBase<BufferRecycler>
    {
        private static final long serialVersionUID = 1L;
        protected static final LockFreePool GLOBAL;
        
        protected LockFreePool(final int serialization) {
            super(serialization);
        }
        
        public static LockFreePool construct() {
            return new LockFreePool(1);
        }
        
        @Override
        public BufferRecycler createPooled() {
            return new BufferRecycler();
        }
        
        protected Object readResolve() {
            return this._resolveToShared(LockFreePool.GLOBAL).orElseGet(() -> construct());
        }
        
        static {
            GLOBAL = new LockFreePool(-1);
        }
    }
    
    public static class BoundedPool extends RecyclerPool.BoundedPoolBase<BufferRecycler>
    {
        private static final long serialVersionUID = 1L;
        protected static final BoundedPool GLOBAL;
        
        protected BoundedPool(final int capacityAsId) {
            super(capacityAsId);
        }
        
        public static BoundedPool construct(final int capacity) {
            if (capacity <= 0) {
                throw new IllegalArgumentException("capacity must be > 0, was: " + capacity);
            }
            return new BoundedPool(capacity);
        }
        
        @Override
        public BufferRecycler createPooled() {
            return new BufferRecycler();
        }
        
        protected Object readResolve() {
            return this._resolveToShared(BoundedPool.GLOBAL).orElseGet(() -> construct(this._serialization));
        }
        
        static {
            GLOBAL = new BoundedPool(-1);
        }
    }
}
