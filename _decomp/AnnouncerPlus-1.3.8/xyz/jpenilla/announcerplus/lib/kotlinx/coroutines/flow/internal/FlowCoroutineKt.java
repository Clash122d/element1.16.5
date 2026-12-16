// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineStart;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.Channel;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineContextKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ChannelKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ReceiveChannel;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ProducerScope;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.InlineMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.SuspendLambda;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.Flow;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowCollector;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.UndispatchedKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ScopeCoroutine;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.BuilderInference;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000J\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aB\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012)\b\u0001\u0010\u0002\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H\u0080@\u00f8\u0001\u0000¢\u0006\u0002\u0010\b\u001aS\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00010\n\"\u0004\b\u0000\u0010\u000125\b\u0001\u0010\u0002\u001a/\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b¢\u0006\u0002\b\u0007H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000e\u001ac\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\u0004\b\u0000\u0010\u0011*\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152/\b\u0001\u0010\u0002\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00110\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018" }, d2 = { "flowScope", "R", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scopedFlow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function3;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "", "(Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "flowProduce", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveChannel;", "T", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ProducerScope;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ILkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/ReceiveChannel;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class FlowCoroutineKt
{
    @Nullable
    public static final <R> Object flowScope(@BuilderInference @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super R>, ?> block, @NotNull final Continuation<? super R> $completion) {
        final Continuation uCont = $completion;
        final int n = 0;
        final FlowCoroutine coroutine = new FlowCoroutine(uCont.getContext(), uCont);
        final Object startUndispatchedOrReturn = UndispatchedKt.startUndispatchedOrReturn((ScopeCoroutine<? super Object>)coroutine, coroutine, (Function2<? super FlowCoroutine, ? super Continuation<? super Object>, ?>)block);
        if (startUndispatchedOrReturn == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return startUndispatchedOrReturn;
    }
    
    @NotNull
    public static final <R> Flow<R> scopedFlow(@BuilderInference @NotNull final Function3<? super CoroutineScope, ? super FlowCollector<? super R>, ? super Continuation<? super Unit>, ?> block) {
        final int $i$f$unsafeFlow = 0;
        return new Flow<R>(block) {
            final /* synthetic */ Function3 $block$inlined;
            
            @Nullable
            @Override
            public Object collect(@NotNull final FlowCollector collector, @NotNull final Continuation $completion) {
                final FlowCollector $receiver = collector;
                final int n = 0;
                final Object flowScope = FlowCoroutineKt.flowScope((Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($receiver, null, this) {
                    private CoroutineScope p$;
                    Object L$0;
                    int label;
                    
                    @Nullable
                    public final Object invokeSuspend(@NotNull final Object $result) {
                        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure($result);
                                final CoroutineScope $this$flowScope = this.p$;
                                final Function3 $block$inlined = this.this$0.$block$inlined;
                                final CoroutineScope coroutineScope = $this$flowScope;
                                final FlowCollector $this_unsafeFlow = this.$this_unsafeFlow;
                                this.L$0 = $this$flowScope;
                                this.label = 1;
                                InlineMarker.mark(6);
                                final Object invoke = $block$inlined.invoke(coroutineScope, $this_unsafeFlow, this);
                                InlineMarker.mark(7);
                                if (invoke == coroutine_SUSPENDED) {
                                    return coroutine_SUSPENDED;
                                }
                                break;
                            }
                            case 1: {
                                final CoroutineScope $this$flowScope = (CoroutineScope)this.L$0;
                                ResultKt.throwOnFailure($result);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    
                    @NotNull
                    @Override
                    public final Continuation<Unit> create(@Nullable final Object value, @NotNull final Continuation<?> completion) {
                        final FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1$lambda$1 flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1$lambda$1 = new FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1$lambda$1(this.$this_unsafeFlow, (Continuation)completion, this.this$0);
                        final CoroutineScope coroutineScope = (CoroutineScope)value;
                        flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1$lambda$1.p$ = (CoroutineScope)value;
                        return (Continuation<Unit>)flowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1$lambda$1;
                    }
                    
                    @Override
                    public final Object invoke(final Object o, final Object o2) {
                        return ((FlowCoroutineKt$scopedFlow$$inlined$unsafeFlow$1$lambda$1)this.create(o, (Continuation)o2)).invokeSuspend((Object)Unit.INSTANCE);
                    }
                }, (Continuation<? super Object>)$completion);
                if (flowScope == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return flowScope;
                }
                return Unit.INSTANCE;
            }
        };
    }
    
    @NotNull
    public static final <T> ReceiveChannel<T> flowProduce(@NotNull final CoroutineScope $this$flowProduce, @NotNull final CoroutineContext context, final int capacity, @BuilderInference @NotNull final Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ?> block) {
        final Channel channel = ChannelKt.Channel$default(capacity, null, null, 6, null);
        final CoroutineContext newContext = CoroutineContextKt.newCoroutineContext($this$flowProduce, context);
        final FlowProduceCoroutine coroutine = new FlowProduceCoroutine(newContext, channel);
        coroutine.start(CoroutineStart.ATOMIC, coroutine, block);
        return coroutine;
    }
}
