// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.ContinuationInterceptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.SendChannel;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.ProducerScope;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.Flow;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001f\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0094@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0015J'\u0010\u0016\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u0007H\u0082@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010H¤@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0011J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0004X\u0085\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowOperator;", "S", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlow;", "flow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)V", "collect", "", "collector", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectTo", "scope", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ProducerScope;", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectWithContextUndispatched", "newContext", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flowCollect", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public abstract class ChannelFlowOperator<S, T> extends ChannelFlow<T>
{
    @JvmField
    @NotNull
    protected final Flow<S> flow;
    
    @Nullable
    protected abstract Object flowCollect(@NotNull final FlowCollector<? super T> p0, @NotNull final Continuation<? super Unit> p1);
    
    @Nullable
    final /* synthetic */ Object collectWithContextUndispatched(@NotNull final FlowCollector<? super T> collector, @NotNull final CoroutineContext newContext, @NotNull final Continuation<? super Unit> $completion) {
        final FlowCollector originalContextCollector = ChannelFlowKt.access$withUndispatchedContextCollector(collector, $completion.getContext());
        final Object withContextUndispatched$default = ChannelFlowKt.withContextUndispatched$default(newContext, originalContextCollector, null, (Function2)new ChannelFlowOperator$collectWithContextUndispatched.ChannelFlowOperator$collectWithContextUndispatched$2(this, (Continuation)null), $completion, 4, null);
        if (withContextUndispatched$default == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return withContextUndispatched$default;
        }
        return Unit.INSTANCE;
    }
    
    @Nullable
    @Override
    protected Object collectTo(@NotNull final ProducerScope<? super T> scope, @NotNull final Continuation<? super Unit> $completion) {
        return collectTo$suspendImpl(this, scope, $completion);
    }
    
    static /* synthetic */ Object collectTo$suspendImpl(final ChannelFlowOperator this, final ProducerScope scope, final Continuation $completion) {
        final Object flowCollect = this.flowCollect(new SendingCollector(scope), $completion);
        if (flowCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return flowCollect;
        }
        return Unit.INSTANCE;
    }
    
    @Nullable
    @Override
    public Object collect(@NotNull final FlowCollector<? super T> collector, @NotNull final Continuation<? super Unit> $completion) {
        return collect$suspendImpl(this, collector, $completion);
    }
    
    static /* synthetic */ Object collect$suspendImpl(final ChannelFlowOperator this, final FlowCollector collector, final Continuation $completion) {
        if (this.capacity == -3) {
            final CoroutineContext collectContext = $completion.getContext();
            final CoroutineContext newContext = collectContext.plus(this.context);
            if (Intrinsics.areEqual(newContext, collectContext)) {
                final Object flowCollect = this.flowCollect(collector, $completion);
                if (flowCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return flowCollect;
                }
                return Unit.INSTANCE;
            }
            else if (Intrinsics.areEqual(newContext.get((CoroutineContext.Key<ContinuationInterceptor>)ContinuationInterceptor.Key), collectContext.get((CoroutineContext.Key<ContinuationInterceptor>)ContinuationInterceptor.Key))) {
                final Object collectWithContextUndispatched = this.collectWithContextUndispatched(collector, newContext, $completion);
                if (collectWithContextUndispatched == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return collectWithContextUndispatched;
                }
                return Unit.INSTANCE;
            }
        }
        final Object collect = this.collect(collector, $completion);
        if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return collect;
        }
        return Unit.INSTANCE;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.flow + " -> " + super.toString();
    }
    
    public ChannelFlowOperator(@NotNull final Flow<? extends S> flow, @NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        super(context, capacity, onBufferOverflow);
        this.flow = (Flow<S>)flow;
    }
}
