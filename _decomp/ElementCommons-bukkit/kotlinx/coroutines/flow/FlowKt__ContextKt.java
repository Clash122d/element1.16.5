/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines.flow;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.CancellableFlow;
import kotlinx.coroutines.flow.CancellableFlowImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowOperatorImpl;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u00a2\u0006\u0002\b\u0004\u001a(\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tH\u0007\u001a0\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b\u001a\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u0006\u001a\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u0006\u001a$\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u00062\u0006\u0010\u0002\u001a\u00020\u0003\u001a[\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0006\"\u0004\b\u0000\u0010\u0007\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u00070\u00062\u0006\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\t2#\u0010\u0013\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\u00060\u0014\u00a2\u0006\u0002\b\u0015H\u0007\u00a8\u0006\u0016"}, d2={"checkFlowContext", "", "context", "Lkotlin/coroutines/CoroutineContext;", "checkFlowContext$FlowKt__ContextKt", "buffer", "Lkotlinx/coroutines/flow/Flow;", "T", "capacity", "", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "cancellable", "conflate", "flowOn", "flowWith", "R", "flowContext", "bufferSize", "builder", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__ContextKt {
    @NotNull
    public static final <T> Flow<T> buffer(@NotNull Flow<? extends T> $this$buffer, int capacity, @NotNull BufferOverflow onBufferOverflow) {
        Flow<? extends T> flow;
        boolean bl = capacity >= 0 || capacity == -2 || capacity == -1;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + capacity;
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
        bl = capacity != -1 || onBufferOverflow == BufferOverflow.SUSPEND;
        bl2 = false;
        bl3 = false;
        if (!bl) {
            boolean bl5 = false;
            String string = "CONFLATED capacity cannot be used with non-default onBufferOverflow";
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
        int capacity2 = capacity;
        BufferOverflow onBufferOverflow2 = onBufferOverflow;
        if (capacity2 == -1) {
            capacity2 = 0;
            onBufferOverflow2 = BufferOverflow.DROP_OLDEST;
        }
        return (flow = $this$buffer) instanceof FusibleFlow ? FusibleFlow.DefaultImpls.fuse$default((FusibleFlow)$this$buffer, null, capacity2, onBufferOverflow2, 1, null) : (Flow)new ChannelFlowOperatorImpl($this$buffer, null, capacity2, onBufferOverflow2, 2, null);
    }

    public static /* synthetic */ Flow buffer$default(Flow flow, int n, BufferOverflow bufferOverflow, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = -2;
        }
        if ((n2 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return FlowKt.buffer(flow, n, bufferOverflow);
    }

    @Deprecated(level=DeprecationLevel.HIDDEN, message="Since 1.4.0, binary compatibility with earlier versions")
    @NotNull
    public static final /* synthetic */ <T> Flow<T> buffer(@NotNull Flow<? extends T> $this$buffer, int capacity) {
        return FlowKt.buffer$default($this$buffer, capacity, null, 2, null);
    }

    public static /* synthetic */ Flow buffer$default(Flow flow, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = -2;
        }
        return FlowKt.buffer(flow, n);
    }

    @NotNull
    public static final <T> Flow<T> conflate(@NotNull Flow<? extends T> $this$conflate) {
        return FlowKt.buffer$default($this$conflate, -1, null, 2, null);
    }

    @NotNull
    public static final <T> Flow<T> flowOn(@NotNull Flow<? extends T> $this$flowOn, @NotNull CoroutineContext context) {
        FlowKt__ContextKt.checkFlowContext$FlowKt__ContextKt(context);
        return Intrinsics.areEqual(context, EmptyCoroutineContext.INSTANCE) ? $this$flowOn : ($this$flowOn instanceof FusibleFlow ? FusibleFlow.DefaultImpls.fuse$default((FusibleFlow)$this$flowOn, context, 0, null, 6, null) : (Flow)new ChannelFlowOperatorImpl($this$flowOn, context, 0, null, 12, null));
    }

    @NotNull
    public static final <T> Flow<T> cancellable(@NotNull Flow<? extends T> $this$cancellable) {
        Flow flow = $this$cancellable;
        return flow instanceof CancellableFlow ? $this$cancellable : (Flow)new CancellableFlowImpl<T>($this$cancellable);
    }

    @Deprecated(message="flowWith is deprecated without replacement, please refer to its KDoc for an explanation", level=DeprecationLevel.ERROR)
    @FlowPreview
    @NotNull
    public static final <T, R> Flow<R> flowWith(@NotNull Flow<? extends T> $this$flowWith, @NotNull CoroutineContext flowContext, int bufferSize, @NotNull Function1<? super Flow<? extends T>, ? extends Flow<? extends R>> builder) {
        FlowKt__ContextKt.checkFlowContext$FlowKt__ContextKt(flowContext);
        Flow<? extends T> source2 = $this$flowWith;
        boolean $i$f$unsafeFlow = false;
        return new Flow<R>(source2, bufferSize, builder, flowContext){
            final /* synthetic */ Flow $source$inlined;
            final /* synthetic */ int $bufferSize$inlined;
            final /* synthetic */ Function1 $builder$inlined;
            final /* synthetic */ CoroutineContext $flowContext$inlined;
            {
                this.$source$inlined = flow;
                this.$bufferSize$inlined = n;
                this.$builder$inlined = function1;
                this.$flowContext$inlined = coroutineContext;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation $completion) {
                void $this$collect$iv;
                void collector2;
                Continuation continuation = $completion;
                void $receiver = collector2;
                boolean bl = false;
                Continuation continuation2 = $completion;
                boolean $i$f$currentCoroutineContext22 = false;
                CoroutineContext originalContext = $completion.getContext().minusKey(Job.Key);
                Flow prepared = FlowKt.buffer$default(FlowKt.flowOn(this.$source$inlined, originalContext), this.$bufferSize$inlined, null, 2, null);
                Flow $i$f$currentCoroutineContext22 = FlowKt.buffer$default(FlowKt.flowOn((Flow)this.$builder$inlined.invoke(prepared), this.$flowContext$inlined), this.$bufferSize$inlined, null, 2, null);
                Continuation continuation3 = $completion;
                boolean $i$f$collect = false;
                Object object = $this$collect$iv.collect((FlowCollector)new FlowCollector<R>((FlowCollector)$receiver){
                    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    @Nullable
                    public Object emit(Object object, @NotNull Continuation $completion) {
                        void value;
                        Continuation continuation = $completion;
                        void value2 = value;
                        boolean bl = false;
                        Object object2 = this.$this_unsafeFlow$inlined.emit(value2, $completion);
                        if (object2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return object2;
                        }
                        return Unit.INSTANCE;
                    }
                }, continuation3);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        };
    }

    public static /* synthetic */ Flow flowWith$default(Flow flow, CoroutineContext coroutineContext, int n, Function1 function1, int n2, Object object) {
        if ((n2 & 2) != 0) {
            n = -2;
        }
        return FlowKt.flowWith(flow, coroutineContext, n, function1);
    }

    private static final void checkFlowContext$FlowKt__ContextKt(CoroutineContext context) {
        boolean bl = context.get(Job.Key) == null;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "Flow context cannot contain job in it. Had " + context;
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
    }
}

