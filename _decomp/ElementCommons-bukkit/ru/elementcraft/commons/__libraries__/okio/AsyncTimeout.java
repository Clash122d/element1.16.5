// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okio;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Unit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.io.InterruptedIOException;
import kotlin.PublishedApi;
import java.io.IOException;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u0004J\u0012\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\fH\u0014J%\u0010\u0016\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0019H\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001d" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/AsyncTimeout;", "Lru/elementcraft/commons/__libraries__/okio/Timeout;", "()V", "inQueue", "", "next", "timeoutAt", "", "access$newTimeoutException", "Ljava/io/IOException;", "cause", "enter", "", "exit", "newTimeoutException", "remainingNanos", "now", "sink", "Lru/elementcraft/commons/__libraries__/okio/Sink;", "source", "Lru/elementcraft/commons/__libraries__/okio/Source;", "timedOut", "withTimeout", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Companion", "Watchdog", "ru.elementcraft.commons.__libraries__.okio" })
public class AsyncTimeout extends Timeout
{
    @NotNull
    public static final Companion Companion;
    private boolean inQueue;
    @Nullable
    private AsyncTimeout next;
    private long timeoutAt;
    @NotNull
    private static final ReentrantLock lock;
    @NotNull
    private static final Condition condition;
    private static final int TIMEOUT_WRITE_SIZE = 65536;
    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    @Nullable
    private static AsyncTimeout head;
    
    public final void enter() {
        final long timeoutNanos = this.timeoutNanos();
        final boolean hasDeadline = this.hasDeadline();
        if (timeoutNanos == 0L && !hasDeadline) {
            return;
        }
        AsyncTimeout.Companion.scheduleTimeout(this, timeoutNanos, hasDeadline);
    }
    
    public final boolean exit() {
        return AsyncTimeout.Companion.cancelScheduledTimeout(this);
    }
    
    private final long remainingNanos(final long now) {
        return this.timeoutAt - now;
    }
    
    protected void timedOut() {
    }
    
    @NotNull
    public final Sink sink(@NotNull final Sink sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return (Sink)new AsyncTimeout$sink.AsyncTimeout$sink$1(this, sink);
    }
    
    @NotNull
    public final Source source(@NotNull final Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return (Source)new AsyncTimeout$source.AsyncTimeout$source$1(this, source);
    }
    
    public final <T> T withTimeout(@NotNull final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$withTimeout = 0;
        boolean throwOnTimeout = false;
        this.enter();
        try {
            final Object result = block.invoke();
            throwOnTimeout = true;
            final Object o = result;
            InlineMarker.finallyStart(1);
            final boolean timedOut = this.exit();
            if (timedOut) {
                throw this.access$newTimeoutException(null);
            }
            InlineMarker.finallyEnd(1);
            return (T)o;
        }
        catch (final IOException e) {
            throw this.exit() ? this.access$newTimeoutException(e) : ((Throwable)e);
        }
        finally {
            InlineMarker.finallyStart(1);
            final boolean timedOut2 = this.exit();
            if (timedOut2 && throwOnTimeout) {
                throw this.access$newTimeoutException(null);
            }
            InlineMarker.finallyEnd(1);
        }
    }
    
    @PublishedApi
    @NotNull
    public final IOException access$newTimeoutException(@Nullable final IOException cause) {
        return this.newTimeoutException(cause);
    }
    
    @NotNull
    protected IOException newTimeoutException(@Nullable final IOException cause) {
        final InterruptedIOException e = new InterruptedIOException("timeout");
        if (cause != null) {
            e.initCause(cause);
        }
        return e;
    }
    
    public static final /* synthetic */ AsyncTimeout access$getHead$cp() {
        return AsyncTimeout.head;
    }
    
    public static final /* synthetic */ void access$setHead$cp(final AsyncTimeout <set-?>) {
        AsyncTimeout.head = <set-?>;
    }
    
    public static final /* synthetic */ ReentrantLock access$getLock$cp() {
        return AsyncTimeout.lock;
    }
    
    public static final /* synthetic */ Condition access$getCondition$cp() {
        return AsyncTimeout.condition;
    }
    
    public static final /* synthetic */ AsyncTimeout access$getNext$p(final AsyncTimeout $this) {
        return $this.next;
    }
    
    public static final /* synthetic */ long access$getIDLE_TIMEOUT_MILLIS$cp() {
        return AsyncTimeout.IDLE_TIMEOUT_MILLIS;
    }
    
    public static final /* synthetic */ long access$getIDLE_TIMEOUT_NANOS$cp() {
        return AsyncTimeout.IDLE_TIMEOUT_NANOS;
    }
    
    public static final /* synthetic */ void access$setNext$p(final AsyncTimeout $this, final AsyncTimeout <set-?>) {
        $this.next = <set-?>;
    }
    
    public static final /* synthetic */ boolean access$getInQueue$p(final AsyncTimeout $this) {
        return $this.inQueue;
    }
    
    public static final /* synthetic */ void access$setInQueue$p(final AsyncTimeout $this, final boolean <set-?>) {
        $this.inQueue = <set-?>;
    }
    
    public static final /* synthetic */ void access$setTimeoutAt$p(final AsyncTimeout $this, final long <set-?>) {
        $this.timeoutAt = <set-?>;
    }
    
    static {
        Companion = new Companion(null);
        lock = new ReentrantLock();
        final Condition condition2 = AsyncTimeout.lock.newCondition();
        Intrinsics.checkNotNullExpressionValue(condition2, "newCondition(...)");
        condition = condition2;
        IDLE_TIMEOUT_MILLIS = TimeUnit.SECONDS.toMillis(60L);
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(AsyncTimeout.IDLE_TIMEOUT_MILLIS);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/AsyncTimeout$Watchdog;", "Ljava/lang/Thread;", "()V", "run", "", "ru.elementcraft.commons.__libraries__.okio" })
    private static final class Watchdog extends Thread
    {
        public Watchdog() {
            super("Okio Watchdog");
            this.setDaemon(true);
        }
        
        @Override
        public void run() {
            while (true) {
                try {
                    Object timedOut = null;
                    final Lock lock = AsyncTimeout.Companion.getLock();
                    lock.lock();
                    try {
                        final int n = 0;
                        timedOut = AsyncTimeout.Companion.awaitTimeout$okio();
                        if (timedOut == AsyncTimeout.access$getHead$cp()) {
                            final Companion companion = AsyncTimeout.Companion;
                            AsyncTimeout.access$setHead$cp(null);
                            return;
                        }
                        final Unit instance = Unit.INSTANCE;
                    }
                    finally {
                        lock.unlock();
                    }
                    final Object o = timedOut;
                    if (o == null) {
                        continue;
                    }
                    ((AsyncTimeout)o).timedOut();
                }
                catch (final InterruptedException ex) {}
            }
        }
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0002\b\u0013J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0002J \u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b" }, d2 = { "Lru/elementcraft/commons/__libraries__/okio/AsyncTimeout$Companion;", "", "()V", "IDLE_TIMEOUT_MILLIS", "", "IDLE_TIMEOUT_NANOS", "TIMEOUT_WRITE_SIZE", "", "condition", "Ljava/util/concurrent/locks/Condition;", "getCondition", "()Ljava/util/concurrent/locks/Condition;", "head", "Lru/elementcraft/commons/__libraries__/okio/AsyncTimeout;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "getLock", "()Ljava/util/concurrent/locks/ReentrantLock;", "awaitTimeout", "awaitTimeout$okio", "cancelScheduledTimeout", "", "node", "scheduleTimeout", "", "timeoutNanos", "hasDeadline", "ru.elementcraft.commons.__libraries__.okio" })
    @SourceDebugExtension({ "SMAP\nAsyncTimeout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTimeout.kt\nokio/AsyncTimeout$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,331:1\n1#2:332\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final ReentrantLock getLock() {
            return AsyncTimeout.access$getLock$cp();
        }
        
        @NotNull
        public final Condition getCondition() {
            return AsyncTimeout.access$getCondition$cp();
        }
        
        private final void scheduleTimeout(final AsyncTimeout node, final long timeoutNanos, final boolean hasDeadline) {
            final Lock lock = AsyncTimeout.Companion.getLock();
            lock.lock();
            try {
                final int n = 0;
                if (AsyncTimeout.access$getInQueue$p(node)) {
                    final int n2 = 0;
                    throw new IllegalStateException("Unbalanced enter/exit".toString());
                }
                AsyncTimeout.access$setInQueue$p(node, true);
                if (AsyncTimeout.access$getHead$cp() == null) {
                    final Companion companion = AsyncTimeout.Companion;
                    AsyncTimeout.access$setHead$cp(new AsyncTimeout());
                    new Watchdog().start();
                }
                final long now = System.nanoTime();
                if (timeoutNanos != 0L && hasDeadline) {
                    AsyncTimeout.access$setTimeoutAt$p(node, now + Math.min(timeoutNanos, node.deadlineNanoTime() - now));
                }
                else if (timeoutNanos != 0L) {
                    AsyncTimeout.access$setTimeoutAt$p(node, now + timeoutNanos);
                }
                else {
                    if (!hasDeadline) {
                        throw new AssertionError();
                    }
                    AsyncTimeout.access$setTimeoutAt$p(node, node.deadlineNanoTime());
                }
                final long remainingNanos = node.remainingNanos(now);
                final AsyncTimeout access$getHead$cp = AsyncTimeout.access$getHead$cp();
                Intrinsics.checkNotNull(access$getHead$cp);
                AsyncTimeout prev;
                AsyncTimeout access$getNext$p2;
                for (prev = access$getHead$cp; AsyncTimeout.access$getNext$p(prev) != null; prev = access$getNext$p2) {
                    final long n3 = remainingNanos;
                    final AsyncTimeout access$getNext$p = AsyncTimeout.access$getNext$p(prev);
                    Intrinsics.checkNotNull(access$getNext$p);
                    if (n3 < access$getNext$p.remainingNanos(now)) {
                        break;
                    }
                    access$getNext$p2 = AsyncTimeout.access$getNext$p(prev);
                    Intrinsics.checkNotNull(access$getNext$p2);
                }
                AsyncTimeout.access$setNext$p(node, AsyncTimeout.access$getNext$p(prev));
                AsyncTimeout.access$setNext$p(prev, node);
                if (prev == AsyncTimeout.access$getHead$cp()) {
                    AsyncTimeout.Companion.getCondition().signal();
                }
                final Unit instance = Unit.INSTANCE;
            }
            finally {
                lock.unlock();
            }
        }
        
        private final boolean cancelScheduledTimeout(final AsyncTimeout node) {
            final Lock lock = AsyncTimeout.Companion.getLock();
            lock.lock();
            try {
                final int n = 0;
                if (!AsyncTimeout.access$getInQueue$p(node)) {
                    return false;
                }
                AsyncTimeout.access$setInQueue$p(node, false);
                for (AsyncTimeout prev = AsyncTimeout.access$getHead$cp(); prev != null; prev = AsyncTimeout.access$getNext$p(prev)) {
                    if (AsyncTimeout.access$getNext$p(prev) == node) {
                        AsyncTimeout.access$setNext$p(prev, AsyncTimeout.access$getNext$p(node));
                        AsyncTimeout.access$setNext$p(node, null);
                        return false;
                    }
                }
                return true;
            }
            finally {
                lock.unlock();
            }
        }
        
        @Nullable
        public final AsyncTimeout awaitTimeout$okio() throws InterruptedException {
            final AsyncTimeout access$getHead$cp = AsyncTimeout.access$getHead$cp();
            Intrinsics.checkNotNull(access$getHead$cp);
            final AsyncTimeout node = AsyncTimeout.access$getNext$p(access$getHead$cp);
            if (node == null) {
                final long startNanos = System.nanoTime();
                this.getCondition().await(AsyncTimeout.access$getIDLE_TIMEOUT_MILLIS$cp(), TimeUnit.MILLISECONDS);
                final AsyncTimeout access$getHead$cp2 = AsyncTimeout.access$getHead$cp();
                Intrinsics.checkNotNull(access$getHead$cp2);
                return (AsyncTimeout.access$getNext$p(access$getHead$cp2) == null && System.nanoTime() - startNanos >= AsyncTimeout.access$getIDLE_TIMEOUT_NANOS$cp()) ? AsyncTimeout.access$getHead$cp() : null;
            }
            final long waitNanos = node.remainingNanos(System.nanoTime());
            if (waitNanos > 0L) {
                this.getCondition().await(waitNanos, TimeUnit.NANOSECONDS);
                return null;
            }
            final AsyncTimeout access$getHead$cp3 = AsyncTimeout.access$getHead$cp();
            Intrinsics.checkNotNull(access$getHead$cp3);
            AsyncTimeout.access$setNext$p(access$getHead$cp3, AsyncTimeout.access$getNext$p(node));
            AsyncTimeout.access$setNext$p(node, null);
            return node;
        }
    }
}
