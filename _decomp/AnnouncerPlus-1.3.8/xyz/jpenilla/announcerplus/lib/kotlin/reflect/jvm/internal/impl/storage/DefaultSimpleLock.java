// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.ReentrantLock;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.locks.Lock;

public class DefaultSimpleLock implements SimpleLock
{
    @NotNull
    private final Lock lock;
    
    public DefaultSimpleLock(@NotNull final Lock lock) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.lock = lock;
    }
    
    @NotNull
    protected final Lock getLock() {
        return this.lock;
    }
    
    @Override
    public void lock() {
        this.lock.lock();
    }
    
    @Override
    public void unlock() {
        this.lock.unlock();
    }
    
    public DefaultSimpleLock() {
        this(null, 1, null);
    }
}
