// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.SafeCollector;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002BE\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012-\u0010\u0004\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\t\u00f8\u0001\u0000¢\u0006\u0002\u0010\nJ\u0019\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0096A\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u000f\u001a\u00020\u0007H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0010R:\u0010\u0004\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tX\u0082\u0004\u00f8\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SubscribedFlowCollector;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "collector", "action", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/jvm/functions/Function2;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;", "emit", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSubscription", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class SubscribedFlowCollector<T> implements FlowCollector<T>
{
    private final FlowCollector<T> collector;
    private final Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> action;
    
    @Nullable
    public final Object onSubscription(@NotNull final Continuation<? super Unit> $completion) {
        final Continuation $continuation;
        Label_0050: {
            if ($completion instanceof SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1) {
                final SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1 subscribedFlowCollector$onSubscription$1 = (SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$completion;
                if ((subscribedFlowCollector$onSubscription$1.label & Integer.MIN_VALUE) != 0x0) {
                    final SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1 subscribedFlowCollector$onSubscription$2 = subscribedFlowCollector$onSubscription$1;
                    subscribedFlowCollector$onSubscription$2.label -= Integer.MIN_VALUE;
                    break Label_0050;
                }
            }
            $continuation = (Continuation)new SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1(this, (Continuation)$completion);
        }
        final Object $result = ((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        while (true) {
            switch (((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).label) {
                case 0: {
                    ResultKt.throwOnFailure($result);
                    final FlowCollector<T> collector = this.collector;
                    final int $i$f$currentCoroutineContext = 0;
                    SafeCollector safeCollector = new SafeCollector((FlowCollector<? super Object>)collector, $continuation.getContext());
                    Label_0215: {
                        try {
                            final Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> action = this.action;
                            final SafeCollector safeCollector2 = safeCollector;
                            final Continuation continuation = $continuation;
                            ((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).L$0 = this;
                            ((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).L$1 = safeCollector;
                            ((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).label = 1;
                            if (action.invoke(safeCollector2, continuation) == coroutine_SUSPENDED) {
                                return coroutine_SUSPENDED;
                            }
                            break Label_0215;
                            safeCollector = (SafeCollector)((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).L$1;
                            this = (SubscribedFlowCollector)((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).L$0;
                            ResultKt.throwOnFailure($result);
                        }
                        finally {
                            safeCollector.releaseIntercepted();
                        }
                    }
                    if (!(this.collector instanceof SubscribedFlowCollector)) {
                        break;
                    }
                    final SubscribedFlowCollector subscribedFlowCollector = (SubscribedFlowCollector)this.collector;
                    final Continuation $completion2 = $continuation;
                    ((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).L$0 = this;
                    ((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).L$1 = safeCollector;
                    ((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).label = 2;
                    if (subscribedFlowCollector.onSubscription($completion2) == coroutine_SUSPENDED) {
                        return coroutine_SUSPENDED;
                    }
                    break;
                }
                case 1: {
                    continue;
                }
                case 2: {
                    final SafeCollector safeCollector = (SafeCollector)((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).L$1;
                    this = (SubscribedFlowCollector)((SubscribedFlowCollector$onSubscription.SubscribedFlowCollector$onSubscription$1)$continuation).L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                }
                default: {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            break;
        }
        return Unit.INSTANCE;
    }
    
    public SubscribedFlowCollector(@NotNull final FlowCollector<? super T> collector, @NotNull final Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ?> action) {
        this.collector = (FlowCollector<T>)collector;
        this.action = (Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object>)action;
    }
    
    @Nullable
    @Override
    public Object emit(final T value, @NotNull final Continuation<? super Unit> continuation) {
        return this.collector.emit(value, continuation);
    }
}
