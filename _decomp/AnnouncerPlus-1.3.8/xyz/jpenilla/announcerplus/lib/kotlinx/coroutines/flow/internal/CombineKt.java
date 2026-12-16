// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScopeKt;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ReceiveChannel;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CompletableJob;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ThreadContextKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.SendChannel;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ProduceKt;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowCollector;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001an\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0004\"\u0004\b\u0002\u0010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00012(\u0010\u0007\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a\u0090\u0001\u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u00020\u000f2\u0014\u0010\u0010\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u00010\u00112\u0016\u0010\u0012\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u0001H\u000e\u0018\u00010\u00110\u001329\u0010\u0007\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b¢\u0006\u0002\b\u0014H\u0081@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0015*\u001c\b\u0002\u0010\u0016\"\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00172\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018" }, d2 = { "zipImpl", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "R", "T1", "T2", "flow", "flow2", "transform", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function3;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "combineInternal", "", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "flows", "", "arrayFactory", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/FlowCollector;[Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Update", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class CombineKt
{
    @PublishedApi
    @Nullable
    public static final <R, T> Object combineInternal(@NotNull final FlowCollector<? super R> $this$combineInternal, @NotNull final Flow<? extends T>[] flows, @NotNull final Function0<T[]> arrayFactory, @NotNull final Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ?> transform, @NotNull final Continuation<? super Unit> $completion) {
        final Object flowScope = FlowCoroutineKt.flowScope((Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)new CombineKt$combineInternal.CombineKt$combineInternal$2((FlowCollector)$this$combineInternal, (Flow[])flows, (Function0)arrayFactory, (Function3)transform, (Continuation)null), (Continuation<? super Object>)$completion);
        if (flowScope == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return flowScope;
        }
        return Unit.INSTANCE;
    }
    
    @NotNull
    public static final <T1, T2, R> Flow<R> zipImpl(@NotNull final Flow<? extends T1> flow, @NotNull final Flow<? extends T2> flow2, @NotNull final Function3<? super T1, ? super T2, ? super Continuation<? super R>, ?> transform) {
        final int $i$f$unsafeFlow = 0;
        return new Flow<R>(flow2, flow, transform) {
            @Nullable
            @Override
            public Object collect(@NotNull final FlowCollector collector, @NotNull final Continuation $completion) {
                final FlowCollector $receiver = collector;
                final int n = 0;
                final Object coroutineScope = CoroutineScopeKt.coroutineScope((Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)new Function2<CoroutineScope, Continuation<? super Unit>, Object>($receiver, null, this) {
                    private CoroutineScope p$;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    
                    @Nullable
                    public final Object invokeSuspend(@NotNull final Object $result) {
                        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure($result);
                                final CoroutineScope $this$coroutineScope = this.p$;
                                final ReceiveChannel second = ProduceKt.produce$default($this$coroutineScope, null, 0, (Function2)new CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1$1(this, (Continuation)null), 3, null);
                                final CompletableJob collectJob = JobKt.Job$default((Job)null, 1, (Object)null);
                                final ReceiveChannel receiveChannel = second;
                                if (receiveChannel == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.channels.SendChannel<*>");
                                }
                            }
                            case 1: {
                                Label_0214: {
                                    break Label_0214;
                                    CompletableJob collectJob = null;
                                    final ReceiveChannel receiveChannel;
                                    ((SendChannel)receiveChannel).invokeOnClose((Function1)new CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1$2(this, collectJob));
                                    try {
                                        final CoroutineScope $this$coroutineScope;
                                        CoroutineContext scopeContext = $this$coroutineScope.getCoroutineContext();
                                        Object cnt = ThreadContextKt.threadContextElements(scopeContext);
                                        final CoroutineContext plus = $this$coroutineScope.getCoroutineContext().plus(collectJob);
                                        final Unit instance = Unit.INSTANCE;
                                        final Object o = null;
                                        final ReceiveChannel second;
                                        final Function2 function2 = (Function2)new CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1$3(this, scopeContext, cnt, second, (Continuation)null);
                                        final int n = 4;
                                        final Object o2 = null;
                                        this.L$0 = $this$coroutineScope;
                                        this.L$1 = second;
                                        this.L$2 = collectJob;
                                        this.L$3 = scopeContext;
                                        this.L$4 = cnt;
                                        this.label = 1;
                                        if (ChannelFlowKt.withContextUndispatched$default(plus, instance, o, function2, this, n, o2) == coroutine_SUSPENDED) {
                                            return coroutine_SUSPENDED;
                                        }
                                        return Unit.INSTANCE;
                                        cnt = this.L$4;
                                        scopeContext = (CoroutineContext)this.L$3;
                                        collectJob = (CompletableJob)this.L$2;
                                        second = (ReceiveChannel)this.L$1;
                                        $this$coroutineScope = (CoroutineScope)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        return Unit.INSTANCE;
                                    }
                                    catch (final AbortFlowException e) {
                                        FlowExceptions_commonKt.checkOwnership(e, this.$this_unsafeFlow);
                                    }
                                    finally {
                                        final ReceiveChannel second;
                                        ReceiveChannel.DefaultImpls.cancel$default(second, null, 1, null);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                    }
                    
                    @NotNull
                    @Override
                    public final Continuation<Unit> create(@Nullable final Object value, @NotNull final Continuation<?> completion) {
                        final CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 = new CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1(this.$this_unsafeFlow, (Continuation)completion, this.this$0);
                        final CoroutineScope coroutineScope = (CoroutineScope)value;
                        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.p$ = (CoroutineScope)value;
                        return (Continuation<Unit>)combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
                    }
                    
                    @Override
                    public final Object invoke(final Object o, final Object o2) {
                        return ((CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1)this.create(o, (Continuation)o2)).invokeSuspend((Object)Unit.INSTANCE);
                    }
                }, (Continuation<? super Object>)$completion);
                if (coroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return coroutineScope;
                }
                return Unit.INSTANCE;
            }
        };
    }
}
