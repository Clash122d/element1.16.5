// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.time.Duration;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.ContinuationInterceptor;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.time.ExperimentalTime;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0005\u001a\u00020\u0006H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a\u0019\u0010\u0000\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a\u001e\u0010\u0000\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0087@\u00f8\u0001\u0000\u00f8\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0016\u0010\u0010\u001a\u00020\n*\u00020\rH\u0001\u00f8\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013" }, d2 = { "delay", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Delay;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "getDelay", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/Delay;", "awaitCancellation", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "timeMillis", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "duration", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/Duration;", "delay-p9JZ4hM", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toDelayMillis", "toDelayMillis-LRDsOJo", "(D)J", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class DelayKt
{
    @Nullable
    public static final Object awaitCancellation(@NotNull final Continuation<?> $completion) {
        final int $i$f$suspendCancellableCoroutine = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuation it = cancellable$iv;
        final int n2 = 0;
        final Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    @Nullable
    public static final Object delay(final long timeMillis, @NotNull final Continuation<? super Unit> $completion) {
        if (timeMillis <= 0L) {
            return Unit.INSTANCE;
        }
        final int $i$f$suspendCancellableCoroutine = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuation cont = cancellable$iv;
        final int n2 = 0;
        if (timeMillis < Long.MAX_VALUE) {
            getDelay(cont.getContext()).scheduleResumeAfterDelay(timeMillis, cont);
        }
        final Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    @ExperimentalTime
    @Nullable
    public static final Object delay-p9JZ4hM(final double duration, @NotNull final Continuation<? super Unit> $completion) {
        final Object delay = delay(toDelayMillis-LRDsOJo(duration), $completion);
        if (delay == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return delay;
        }
        return Unit.INSTANCE;
    }
    
    @NotNull
    public static final Delay getDelay(@NotNull final CoroutineContext $this$delay) {
        Object value;
        if (!((value = $this$delay.get((CoroutineContext.Key<CoroutineContext.Element>)ContinuationInterceptor.Key)) instanceof Delay)) {
            value = null;
        }
        Delay defaultDelay;
        if ((defaultDelay = (Delay)value) == null) {
            defaultDelay = DefaultExecutorKt.getDefaultDelay();
        }
        return defaultDelay;
    }
    
    @ExperimentalTime
    public static final long toDelayMillis-LRDsOJo(final double $this$toDelayMillis) {
        return (Duration.compareTo-LRDsOJo($this$toDelayMillis, Duration.Companion.getZERO-UwyO8pc()) > 0) ? RangesKt___RangesKt.coerceAtLeast(Duration.toLongMilliseconds-impl($this$toDelayMillis), 1L) : 0L;
    }
}
