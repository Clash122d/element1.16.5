// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.sync;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.SystemPropsKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.InlineMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u001a\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014H\u0002\u001a6\u0010\u0018\u001a\u0002H\u0019\"\u0004\b\u0000\u0010\u0019*\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00190\u001bH\u0086H\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\u001c\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003\"\u0016\u0010\t\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003\"\u0016\u0010\u000b\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003\"\u0016\u0010\r\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d" }, d2 = { "BROKEN", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "getBROKEN$annotations", "()V", "CANCELLED", "getCANCELLED$annotations", "MAX_SPIN_CYCLES", "", "getMAX_SPIN_CYCLES$annotations", "PERMIT", "getPERMIT$annotations", "SEGMENT_SIZE", "getSEGMENT_SIZE$annotations", "TAKEN", "getTAKEN$annotations", "Semaphore", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/Semaphore;", "permits", "acquiredPermits", "createSegment", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/sync/SemaphoreSegment;", "id", "", "prev", "withPermit", "T", "action", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "(Lkotlinx/coroutines/sync/Semaphore;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class SemaphoreKt
{
    private static final int MAX_SPIN_CYCLES;
    private static final Symbol PERMIT;
    private static final Symbol TAKEN;
    private static final Symbol BROKEN;
    private static final Symbol CANCELLED;
    private static final int SEGMENT_SIZE;
    
    @NotNull
    public static final Semaphore Semaphore(final int permits, final int acquiredPermits) {
        return new SemaphoreImpl(permits, acquiredPermits);
    }
    
    @Nullable
    public static final <T> Object withPermit(@NotNull Semaphore $this$withPermit, @NotNull Function0<? extends T> action, @NotNull final Continuation<? super T> $completion) {
        final Continuation $continuation;
        Label_0049: {
            if ($completion instanceof SemaphoreKt$withPermit.SemaphoreKt$withPermit$1) {
                final SemaphoreKt$withPermit.SemaphoreKt$withPermit$1 semaphoreKt$withPermit$1 = (SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$completion;
                if ((semaphoreKt$withPermit$1.label & Integer.MIN_VALUE) != 0x0) {
                    final SemaphoreKt$withPermit.SemaphoreKt$withPermit$1 semaphoreKt$withPermit$2 = semaphoreKt$withPermit$1;
                    semaphoreKt$withPermit$2.label -= Integer.MIN_VALUE;
                    break Label_0049;
                }
            }
            $continuation = (Continuation)new SemaphoreKt$withPermit.SemaphoreKt$withPermit$1((Continuation)$completion);
        }
        final Object $result = ((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                final int $i$f$withPermit = 0;
                final Semaphore semaphore = $this$withPermit;
                final Continuation continuation = $continuation;
                ((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).L$0 = $this$withPermit;
                ((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).L$1 = action;
                ((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).label = 1;
                if (semaphore.acquire(continuation) == coroutine_SUSPENDED) {
                    return coroutine_SUSPENDED;
                }
                break;
            }
            case 1: {
                action = (Function0)((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).L$1;
                $this$withPermit = (Semaphore)((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).L$0;
                ResultKt.throwOnFailure($result);
                break;
            }
            default: {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        try {
            return action.invoke();
        }
        finally {
            InlineMarker.finallyStart(1);
            $this$withPermit.release();
            InlineMarker.finallyEnd(1);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    @Nullable
    private static final Object withPermit$$forInline(@NotNull final Semaphore $this$withPermit, @NotNull final Function0 action, @NotNull final Continuation continuation) {
        final int $i$f$withPermit = 0;
        InlineMarker.mark(0);
        $this$withPermit.acquire(continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        try {
            return action.invoke();
        }
        finally {
            InlineMarker.finallyStart(1);
            $this$withPermit.release();
            InlineMarker.finallyEnd(1);
        }
    }
    
    private static final SemaphoreSegment createSegment(final long id, final SemaphoreSegment prev) {
        return new SemaphoreSegment(id, prev, 0);
    }
    
    static {
        MAX_SPIN_CYCLES = SystemPropsKt.systemProp$default("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
        PERMIT = new Symbol("PERMIT");
        TAKEN = new Symbol("TAKEN");
        BROKEN = new Symbol("BROKEN");
        CANCELLED = new Symbol("CANCELLED");
        SEGMENT_SIZE = SystemPropsKt.systemProp$default("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);
    }
}
