// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.JvmOverloads;
import kotlin.Unit;
import java.util.concurrent.locks.Lock;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.locks.Condition;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001d\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0014J$\u0010\u0006\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0004H\u0007J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u001bJ\f\u0010\u001c\u001a\u00020\u0004*\u00020\u0004H\u0002J\f\u0010\u001d\u001a\u00020\u0004*\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/Throttler;", "", "()V", "allocatedUntil", "", "(J)V", "bytesPerSecond", "condition", "Ljava/util/concurrent/locks/Condition;", "getCondition", "()Ljava/util/concurrent/locks/Condition;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "getLock", "()Ljava/util/concurrent/locks/ReentrantLock;", "maxByteCount", "waitByteCount", "byteCountOrWaitNanos", "now", "byteCount", "byteCountOrWaitNanos$okio", "", "sink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "source", "Lru/elementcraft/commons/__libraries__/okio/Source;", "take", "take$okio", "bytesToNanos", "nanosToBytes", "ru.elementcraft.commons.__libraries__.okio" })
public final class Throttler
{
    private long allocatedUntil;
    private long bytesPerSecond;
    private long waitByteCount;
    private long maxByteCount;
    @NotNull
    private final ReentrantLock lock;
    @NotNull
    private final Condition condition;
    
    public Throttler(final long allocatedUntil) {
        this.allocatedUntil = allocatedUntil;
        this.waitByteCount = 8192L;
        this.maxByteCount = 262144L;
        this.lock = new ReentrantLock();
        final Condition condition = this.lock.newCondition();
        Intrinsics.checkNotNullExpressionValue(condition, "newCondition(...)");
        this.condition = condition;
    }
    
    @NotNull
    public final ReentrantLock getLock() {
        return this.lock;
    }
    
    @NotNull
    public final Condition getCondition() {
        return this.condition;
    }
    
    public Throttler() {
        this(System.nanoTime());
    }
    
    @JvmOverloads
    public final void bytesPerSecond(final long bytesPerSecond, final long waitByteCount, final long maxByteCount) {
        final Lock lock = this.lock;
        lock.lock();
        try {
            final int n = 0;
            if (bytesPerSecond < 0L) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (waitByteCount <= 0L) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (maxByteCount < waitByteCount) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this.bytesPerSecond = bytesPerSecond;
            this.waitByteCount = waitByteCount;
            this.maxByteCount = maxByteCount;
            this.condition.signalAll();
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
    }
    
    public static /* synthetic */ void bytesPerSecond$default(final Throttler throttler, final long bytesPerSecond, long waitByteCount, long maxByteCount, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            waitByteCount = throttler.waitByteCount;
        }
        if ((n & 0x4) != 0x0) {
            maxByteCount = throttler.maxByteCount;
        }
        throttler.bytesPerSecond(bytesPerSecond, waitByteCount, maxByteCount);
    }
    
    public final long take$okio(final long byteCount) {
        if (byteCount <= 0L) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        final Lock lock = this.lock;
        lock.lock();
        try {
            final int n = 0;
            long byteCountOrWaitNanos;
            while (true) {
                final long now = System.nanoTime();
                byteCountOrWaitNanos = this.byteCountOrWaitNanos$okio(now, byteCount);
                if (byteCountOrWaitNanos >= 0L) {
                    break;
                }
                this.condition.awaitNanos(-byteCountOrWaitNanos);
            }
            return byteCountOrWaitNanos;
        }
        finally {
            lock.unlock();
        }
    }
    
    public final long byteCountOrWaitNanos$okio(final long now, final long byteCount) {
        if (this.bytesPerSecond == 0L) {
            return byteCount;
        }
        final long idleInNanos = Math.max(this.allocatedUntil - now, 0L);
        final long immediateBytes = this.maxByteCount - this.nanosToBytes(idleInNanos);
        if (immediateBytes >= byteCount) {
            this.allocatedUntil = now + idleInNanos + this.bytesToNanos(byteCount);
            return byteCount;
        }
        if (immediateBytes >= this.waitByteCount) {
            this.allocatedUntil = now + this.bytesToNanos(this.maxByteCount);
            return immediateBytes;
        }
        final long minByteCount = Math.min(this.waitByteCount, byteCount);
        final long minWaitNanos = idleInNanos + this.bytesToNanos(minByteCount - this.maxByteCount);
        if (minWaitNanos == 0L) {
            this.allocatedUntil = now + this.bytesToNanos(this.maxByteCount);
            return minByteCount;
        }
        return -minWaitNanos;
    }
    
    private final long nanosToBytes(final long $this$nanosToBytes) {
        return $this$nanosToBytes * this.bytesPerSecond / 1000000000L;
    }
    
    private final long bytesToNanos(final long $this$bytesToNanos) {
        return $this$bytesToNanos * 1000000000L / this.bytesPerSecond;
    }
    
    @NotNull
    public final Source source(@NotNull final Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return (Source)new Throttler$source.Throttler$source$1(source, this);
    }
    
    @NotNull
    public final Sink sink(@NotNull final Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return (Sink)new Throttler$sink.Throttler$sink$1(sink, this);
    }
    
    @JvmOverloads
    public final void bytesPerSecond(final long bytesPerSecond, final long waitByteCount) {
        bytesPerSecond$default(this, bytesPerSecond, waitByteCount, 0L, 4, null);
    }
    
    @JvmOverloads
    public final void bytesPerSecond(final long bytesPerSecond) {
        bytesPerSecond$default(this, bytesPerSecond, 0L, 0L, 6, null);
    }
}
