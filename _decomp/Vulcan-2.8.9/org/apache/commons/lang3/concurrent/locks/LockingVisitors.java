// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.concurrent.locks;

import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailableFunction;
import org.apache.commons.lang3.function.FailableConsumer;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.function.Supplier;
import java.util.concurrent.locks.StampedLock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class LockingVisitors
{
    public static <O> ReadWriteLockVisitor<O> reentrantReadWriteLockVisitor(final O o) {
        return new ReadWriteLockVisitor<O>(o, new ReentrantReadWriteLock());
    }
    
    public static <O> StampedLockVisitor<O> stampedLockVisitor(final O o) {
        return new StampedLockVisitor<O>(o, new StampedLock());
    }
    
    public static class LockVisitor<O, L>
    {
        private final L lock;
        private final O object;
        private final Supplier<Lock> readLockSupplier;
        private final Supplier<Lock> writeLockSupplier;
        
        protected LockVisitor(final O obj, final L obj2, final Supplier<Lock> obj3, final Supplier<Lock> obj4) {
            this.object = Objects.requireNonNull(obj, "object");
            this.lock = Objects.requireNonNull(obj2, "lock");
            this.readLockSupplier = Objects.requireNonNull(obj3, "readLockSupplier");
            this.writeLockSupplier = Objects.requireNonNull(obj4, "writeLockSupplier");
        }
        
        public void acceptReadLocked(final FailableConsumer<O, ?> failableConsumer) {
            this.lockAcceptUnlock(this.readLockSupplier, failableConsumer);
        }
        
        public void acceptWriteLocked(final FailableConsumer<O, ?> failableConsumer) {
            this.lockAcceptUnlock(this.writeLockSupplier, failableConsumer);
        }
        
        public <T> T applyReadLocked(final FailableFunction<O, T, ?> failableFunction) {
            return this.lockApplyUnlock(this.readLockSupplier, failableFunction);
        }
        
        public <T> T applyWriteLocked(final FailableFunction<O, T, ?> failableFunction) {
            return this.lockApplyUnlock(this.writeLockSupplier, failableFunction);
        }
        
        public L getLock() {
            return this.lock;
        }
        
        public O getObject() {
            return this.object;
        }
        
        protected void lockAcceptUnlock(final Supplier<Lock> supplier, final FailableConsumer<O, ?> failableConsumer) {
            final Lock lock = supplier.get();
            lock.lock();
            try {
                failableConsumer.accept(this.object);
            }
            catch (final Throwable t) {
                throw Failable.rethrow(t);
            }
            finally {
                lock.unlock();
            }
        }
        
        protected <T> T lockApplyUnlock(final Supplier<Lock> supplier, final FailableFunction<O, T, ?> failableFunction) {
            final Lock lock = supplier.get();
            lock.lock();
            try {
                return failableFunction.apply(this.object);
            }
            catch (final Throwable t) {
                throw Failable.rethrow(t);
            }
            finally {
                lock.unlock();
            }
        }
    }
    
    public static class ReadWriteLockVisitor<O> extends LockVisitor<O, ReadWriteLock>
    {
        protected ReadWriteLockVisitor(final O o, final ReadWriteLock readWriteLock) {
            super(o, readWriteLock, readWriteLock::readLock, readWriteLock::writeLock);
        }
    }
    
    public static class StampedLockVisitor<O> extends LockVisitor<O, StampedLock>
    {
        protected StampedLockVisitor(final O o, final StampedLock stampedLock) {
            super(o, stampedLock, stampedLock::asReadLock, stampedLock::asWriteLock);
        }
    }
}
