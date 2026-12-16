// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinNothingValueException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0002\u0018\u00002#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00050\u001bj\u0002`\u001eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0007R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00018\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0015R\u001e\u0010\u0018\u001a\n \u0017*\u0004\u0018\u00010\u00160\u00168\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadState;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "job", "<init>", "(Lkotlinx/coroutines/Job;)V", "", "clearInterrupt", "()V", "", "state", "", "invalidState", "(I)Ljava/lang/Void;", "", "cause", "invoke", "(Ljava/lang/Throwable;)V", "setup", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "cancelHandle", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "Ljava/lang/Thread;", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "targetThread", "Ljava/lang/Thread;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandler;" })
final class ThreadState implements Function1<Throwable, Unit>
{
    private volatile int _state;
    private static final AtomicIntegerFieldUpdater _state$FU;
    private final Thread targetThread;
    private DisposableHandle cancelHandle;
    private final Job job;
    
    public final void setup() {
        this.cancelHandle = this.job.invokeOnCompletion(true, true, this);
        final ThreadState $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int state = $this$loop$iv._state;
            final int n = 0;
            switch (state) {
                case 0: {
                    if (ThreadState._state$FU.compareAndSet(this, state, 0)) {
                        return;
                    }
                    continue;
                }
                case 2:
                case 3: {
                    return;
                }
                default: {
                    this.invalidState(state);
                    throw new KotlinNothingValueException();
                }
            }
        }
    }
    
    public final void clearInterrupt() {
        final ThreadState $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int state = $this$loop$iv._state;
            final int n = 0;
            switch (state) {
                case 0: {
                    if (ThreadState._state$FU.compareAndSet(this, state, 1)) {
                        final DisposableHandle cancelHandle = this.cancelHandle;
                        if (cancelHandle != null) {
                            cancelHandle.dispose();
                        }
                        return;
                    }
                    continue;
                }
                case 2: {
                    continue;
                }
                case 3: {
                    Thread.interrupted();
                    return;
                }
                default: {
                    this.invalidState(state);
                    throw new KotlinNothingValueException();
                }
            }
        }
    }
    
    public void invoke(@Nullable final Throwable cause) {
        final ThreadState $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int state = $this$loop$iv._state;
            final int n = 0;
            switch (state) {
                case 0: {
                    if (ThreadState._state$FU.compareAndSet(this, state, 2)) {
                        this.targetThread.interrupt();
                        this._state = 3;
                        return;
                    }
                    continue;
                }
                case 1:
                case 2:
                case 3: {
                    return;
                }
                default: {
                    this.invalidState(state);
                    throw new KotlinNothingValueException();
                }
            }
        }
    }
    
    private final Void invalidState(final int state) {
        throw new IllegalStateException(("Illegal state " + state).toString());
    }
    
    public ThreadState(@NotNull final Job job) {
        this.job = job;
        this._state = 0;
        this.targetThread = Thread.currentThread();
    }
    
    static {
        _state$FU = AtomicIntegerFieldUpdater.newUpdater(ThreadState.class, "_state");
    }
}
