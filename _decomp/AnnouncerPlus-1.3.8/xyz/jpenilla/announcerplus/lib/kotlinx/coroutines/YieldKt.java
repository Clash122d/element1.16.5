// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.DispatchedContinuationKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.DispatchedContinuation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0000\u001a\u00020\u0001H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0004H\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0005" }, d2 = { "yield", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkCompletion", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class YieldKt
{
    @Nullable
    public static final Object yield(@NotNull final Continuation<? super Unit> $completion) {
        final Continuation uCont = $completion;
        final int n = 0;
        final CoroutineContext context = uCont.getContext();
        checkCompletion(context);
        Continuation<Object> intercepted;
        if (!((intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(uCont)) instanceof DispatchedContinuation)) {
            intercepted = null;
        }
        final DispatchedContinuation dispatchedContinuation = (DispatchedContinuation)intercepted;
        Object o3 = null;
        Object o2 = null;
        Object o = null;
        Label_0131: {
            if (dispatchedContinuation != null) {
                final DispatchedContinuation cont = dispatchedContinuation;
                if (cont.dispatcher.isDispatchNeeded(context)) {
                    cont.dispatchYield$kotlinx_coroutines_core(context, Unit.INSTANCE);
                }
                else {
                    final YieldContext yieldContext = new YieldContext();
                    cont.dispatchYield$kotlinx_coroutines_core(context.plus(yieldContext), Unit.INSTANCE);
                    if (yieldContext.dispatcherWasUnconfined) {
                        o = (o2 = (o3 = (DispatchedContinuationKt.yieldUndispatched(cont) ? IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() : Unit.INSTANCE)));
                        break Label_0131;
                    }
                }
                o = (o2 = (o3 = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()));
            }
            else {
                o = (o2 = (o3 = Unit.INSTANCE));
            }
        }
        if (o2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        if (o == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return o3;
        }
        return Unit.INSTANCE;
    }
    
    public static final void checkCompletion(@NotNull final CoroutineContext $this$checkCompletion) {
        final Job job = $this$checkCompletion.get((CoroutineContext.Key<Job>)Job.Key);
        if (job != null && !job.isActive()) {
            throw job.getCancellationException();
        }
    }
}
