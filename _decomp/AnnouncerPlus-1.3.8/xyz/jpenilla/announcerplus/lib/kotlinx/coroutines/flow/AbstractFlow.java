// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.SafeCollector;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.FlowPreview;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0087@\u00f8\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH¦@\u00f8\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/AbstractFlow;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/CancellableFlow;", "()V", "collect", "", "collector", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectSafely", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
@FlowPreview
public abstract class AbstractFlow<T> implements Flow<T>, CancellableFlow<T>
{
    @InternalCoroutinesApi
    @Nullable
    @Override
    public final Object collect(@NotNull FlowCollector<? super T> collector, @NotNull final Continuation<? super Unit> $completion) {
        final Continuation $continuation;
        Label_0050: {
            if ($completion instanceof AbstractFlow$collect.AbstractFlow$collect$1) {
                final AbstractFlow$collect.AbstractFlow$collect$1 abstractFlow$collect$1 = (AbstractFlow$collect.AbstractFlow$collect$1)$completion;
                if ((abstractFlow$collect$1.label & Integer.MIN_VALUE) != 0x0) {
                    final AbstractFlow$collect.AbstractFlow$collect$1 abstractFlow$collect$2 = abstractFlow$collect$1;
                    abstractFlow$collect$2.label -= Integer.MIN_VALUE;
                    break Label_0050;
                }
            }
            $continuation = (Continuation)new AbstractFlow$collect.AbstractFlow$collect$1(this, (Continuation)$completion);
        }
        final Object $result = ((AbstractFlow$collect.AbstractFlow$collect$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        while (true) {
            switch (((AbstractFlow$collect.AbstractFlow$collect$1)$continuation).label) {
                case 0: {
                    ResultKt.throwOnFailure($result);
                    SafeCollector safeCollector = new SafeCollector(collector, $continuation.getContext());
                    try {
                        final AbstractFlow abstractFlow = this;
                        final FlowCollector flowCollector = safeCollector;
                        final Continuation continuation = $continuation;
                        ((AbstractFlow$collect.AbstractFlow$collect$1)$continuation).L$0 = this;
                        ((AbstractFlow$collect.AbstractFlow$collect$1)$continuation).L$1 = collector;
                        ((AbstractFlow$collect.AbstractFlow$collect$1)$continuation).L$2 = safeCollector;
                        ((AbstractFlow$collect.AbstractFlow$collect$1)$continuation).label = 1;
                        if (abstractFlow.collectSafely(flowCollector, continuation) == coroutine_SUSPENDED) {
                            return coroutine_SUSPENDED;
                        }
                        return Unit.INSTANCE;
                        safeCollector = (SafeCollector)((AbstractFlow$collect.AbstractFlow$collect$1)$continuation).L$2;
                        collector = (FlowCollector)((AbstractFlow$collect.AbstractFlow$collect$1)$continuation).L$1;
                        this = (AbstractFlow)((AbstractFlow$collect.AbstractFlow$collect$1)$continuation).L$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    }
                    finally {
                        safeCollector.releaseIntercepted();
                    }
                    return Unit.INSTANCE;
                }
                case 1: {
                    continue;
                }
                default: {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            break;
        }
    }
    
    @Nullable
    public abstract Object collectSafely(@NotNull final FlowCollector<? super T> p0, @NotNull final Continuation<? super Unit> p1);
}
