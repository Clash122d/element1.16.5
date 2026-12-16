// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent.locks;

import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.Failable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.Suppliers;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableFunction;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.function.FailableConsumer;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import java.util.function.Supplier;
import java.util.concurrent.locks.StampedLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReadWriteLock;

public class LockingVisitors
{
    public static <O> ReadWriteLockVisitor<O> create(final O object, final ReadWriteLock readWriteLock) {
        return new ReadWriteLockVisitor<O>(object, readWriteLock);
    }
    
    public static <O> ReadWriteLockVisitor<O> reentrantReadWriteLockVisitor(final O object) {
        return create(object, new ReentrantReadWriteLock());
    }
    
    public static <O> StampedLockVisitor<O> stampedLockVisitor(final O object) {
        return new StampedLockVisitor<O>(object, new StampedLock());
    }
    
    @Deprecated
    public LockingVisitors() {
    }
    
    public static class LockVisitor<O, L>
    {
        private final L lock;
        private final O object;
        private final Supplier<Lock> readLockSupplier;
        private final Supplier<Lock> writeLockSupplier;
        
        protected LockVisitor(final O object, final L lock, final Supplier<Lock> readLockSupplier, final Supplier<Lock> writeLockSupplier) {
            this.object = Objects.requireNonNull(object, "object");
            this.lock = Objects.requireNonNull(lock, "lock");
            this.readLockSupplier = Objects.requireNonNull(readLockSupplier, "readLockSupplier");
            this.writeLockSupplier = Objects.requireNonNull(writeLockSupplier, "writeLockSupplier");
        }
        
        public void acceptReadLocked(final FailableConsumer<O, ?> consumer) {
            this.lockAcceptUnlock(this.readLockSupplier, consumer);
        }
        
        public void acceptWriteLocked(final FailableConsumer<O, ?> consumer) {
            this.lockAcceptUnlock(this.writeLockSupplier, consumer);
        }
        
        public <T> T applyReadLocked(final FailableFunction<O, T, ?> function) {
            return this.lockApplyUnlock(this.readLockSupplier, function);
        }
        
        public <T> T applyWriteLocked(final FailableFunction<O, T, ?> function) {
            return this.lockApplyUnlock(this.writeLockSupplier, function);
        }
        
        public L getLock() {
            return this.lock;
        }
        
        public O getObject() {
            return this.object;
        }
        
        protected void lockAcceptUnlock(final Supplier<Lock> lockSupplier, final FailableConsumer<O, ?> consumer) {
            final Lock lock = Objects.requireNonNull((Lock)Suppliers.get((Supplier<T>)lockSupplier), "lock");
            lock.lock();
            try {
                if (consumer != null) {
                    consumer.accept(this.object);
                }
            }
            catch (final Throwable t) {
                throw Failable.rethrow(t);
            }
            finally {
                lock.unlock();
            }
        }
        
        protected <T> T lockApplyUnlock(final Supplier<Lock> lockSupplier, final FailableFunction<O, T, ?> function) {
            final Lock lock = Objects.requireNonNull((Lock)Suppliers.get((Supplier<T>)lockSupplier), "lock");
            lock.lock();
            try {
                return function.apply(this.object);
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
        protected ReadWriteLockVisitor(final O object, final ReadWriteLock readWriteLock) {
            Objects.requireNonNull(readWriteLock);
            final Supplier<Lock> readLockSupplier = readWriteLock::readLock;
            Objects.requireNonNull(readWriteLock);
            super(object, readWriteLock, readLockSupplier, readWriteLock::writeLock);
        }
    }
    
    public static class StampedLockVisitor<O> extends LockVisitor<O, StampedLock>
    {
        protected StampedLockVisitor(final O object, final StampedLock stampedLock) {
            Objects.requireNonNull(stampedLock);
            final Supplier<Lock> readLockSupplier = stampedLock::asReadLock;
            Objects.requireNonNull(stampedLock);
            super(object, stampedLock, readLockSupplier, stampedLock::asWriteLock);
        }
    }
}
