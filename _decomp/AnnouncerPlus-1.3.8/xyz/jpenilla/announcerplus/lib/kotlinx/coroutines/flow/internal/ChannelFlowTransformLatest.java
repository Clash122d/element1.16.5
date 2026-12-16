// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.EmptyCoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScope;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.Boxing;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.Flow;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowCollector;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003Bx\u0012B\u0010\u0004\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0002\b\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0016J&\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00192\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u001f\u0010\u001a\u001a\u00020\u000b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0094@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001cRO\u0010\u0004\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0002\b\rX\u0082\u0004\u00f8\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowTransformLatest;", "T", "R", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlowOperator;", "transform", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function3;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "value", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "flow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "(Lkotlin/jvm/functions/Function3;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function3;", "create", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlow;", "flowCollect", "collector", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ChannelFlowTransformLatest<T, R> extends ChannelFlowOperator<T, R>
{
    private final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> transform;
    
    @NotNull
    @Override
    protected ChannelFlow<R> create(@NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        return (ChannelFlow)new ChannelFlowTransformLatest((Function3<? super FlowCollector<? super Object>, ? super Object, ? super Continuation<? super Unit>, ?>)this.transform, this.flow, context, capacity, onBufferOverflow);
    }
    
    @Nullable
    @Override
    protected Object flowCollect(@NotNull final FlowCollector<? super R> collector, @NotNull final Continuation<? super Unit> $completion) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (!Boxing.boxBoolean(collector instanceof SendingCollector)) {
                throw new AssertionError();
            }
        }
        final Object flowScope = FlowCoroutineKt.flowScope((Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)new ChannelFlowTransformLatest$flowCollect.ChannelFlowTransformLatest$flowCollect$3(this, (FlowCollector)collector, (Continuation)null), (Continuation<? super Object>)$completion);
        if (flowScope == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return flowScope;
        }
        return Unit.INSTANCE;
    }
    
    public ChannelFlowTransformLatest(@NotNull final Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ?> transform, @NotNull final Flow<? extends T> flow, @NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        super(flow, context, capacity, onBufferOverflow);
        this.transform = (Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object>)transform;
    }
}
