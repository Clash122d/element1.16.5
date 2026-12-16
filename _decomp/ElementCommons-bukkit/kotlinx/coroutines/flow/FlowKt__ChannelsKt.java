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
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.ValueOrClosed;
import kotlinx.coroutines.flow.ChannelAsFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ChannelsKt;
import kotlinx.coroutines.flow.internal.ChannelFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007\u001a0\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007\u001a\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\n\u001a/\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\nH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000f\u001a9\u0010\u0010\u001a\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0013\u0010\u0014\u001a&\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\n\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u001a\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\n\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0017"}, d2={"asFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "Lkotlinx/coroutines/channels/BroadcastChannel;", "broadcastIn", "scope", "Lkotlinx/coroutines/CoroutineScope;", "start", "Lkotlinx/coroutines/CoroutineStart;", "consumeAsFlow", "Lkotlinx/coroutines/channels/ReceiveChannel;", "emitAll", "", "Lkotlinx/coroutines/flow/FlowCollector;", "channel", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitAllImpl", "consume", "", "emitAllImpl$FlowKt__ChannelsKt", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/channels/ReceiveChannel;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "produceIn", "receiveAsFlow", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__ChannelsKt {
    @Nullable
    public static final <T> Object emitAll(@NotNull FlowCollector<? super T> $this$emitAll, @NotNull ReceiveChannel<? extends T> channel, @NotNull Continuation<? super Unit> $completion) {
        Object object = FlowKt__ChannelsKt.emitAllImpl$FlowKt__ChannelsKt($this$emitAll, channel, true, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    static final /* synthetic */ <T> Object emitAllImpl$FlowKt__ChannelsKt(@NotNull FlowCollector<? super T> $this$emitAllImpl, @NotNull ReceiveChannel<? extends T> channel, boolean consume, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof emitAllImpl.1)) ** GOTO lbl-1000
        var12_4 = $completion;
        if ((var12_4.label & -2147483648) != 0) {
            var12_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                /* synthetic */ Object result;
                int label;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                boolean Z$0;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt__ChannelsKt.emitAllImpl$FlowKt__ChannelsKt(null, null, false, this);
                }
            };
        }
        $result = $continuation.result;
        var13_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                cause = null;
                try {
                }
                catch (Throwable e) {
                    try {
                        cause = e;
                        throw e;
                    }
                    catch (Throwable var5_10) {
                        if (consume == false) throw var5_10;
                        ChannelsKt.cancelConsumed(channel, cause);
                        throw var5_10;
                    }
                }
lbl25:
                // 3 sources

                while (true) {
                    var6_11 = $this$emitAllImpl;
                    var7_12 = false;
                    var8_13 = false;
                    $this$run = var6_11;
                    $i$a$-run-FlowKt__ChannelsKt$emitAllImpl$result$1 = false;
                    $continuation.L$0 = $this$emitAllImpl;
                    $continuation.L$1 = channel;
                    $continuation.Z$0 = consume;
                    $continuation.L$2 = cause;
                    $continuation.L$3 = $this$run;
                    $continuation.label = 1;
                    v0 = channel.receiveOrClosed-ZYPwvRU($continuation);
                    if (v0 == var13_6) {
                        return var13_6;
                    }
                    ** GOTO lbl50
                    break;
                }
            }
            case 1: {
                $this$run = (FlowCollector)$continuation.L$3;
                cause = (Throwable)$continuation.L$2;
                consume = $continuation.Z$0;
                channel = (ReceiveChannel)$continuation.L$1;
                $this$emitAllImpl = (FlowCollector)$continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
lbl50:
                    // 2 sources

                    if (ValueOrClosed.isClosed-impl(result = v0)) {
                        v1 = ValueOrClosed.getCloseCause-impl(result);
                        if (v1 == null) break;
                        var6_11 = v1;
                        var7_12 = false;
                        var8_13 = false;
                        it = var6_11;
                        $i$a$-let-FlowKt__ChannelsKt$emitAllImpl$2 = false;
                        throw it;
                    }
                    $continuation.L$0 = $this$emitAllImpl;
                    $continuation.L$1 = channel;
                    $continuation.Z$0 = consume;
                    $continuation.L$2 = cause;
                    $continuation.L$3 = result;
                    $continuation.label = 2;
                    v2 = $this$emitAllImpl.emit(ValueOrClosed.getValue-impl(result), $continuation);
                    if (v2 != var13_6) ** GOTO lbl25
                }
                return var13_6;
            }
            case 2: {
                result = $continuation.L$3;
                cause = (Throwable)$continuation.L$2;
                consume = $continuation.Z$0;
                channel = (ReceiveChannel)$continuation.L$1;
                $this$emitAllImpl = (FlowCollector)$continuation.L$0;
                {
                    ResultKt.throwOnFailure($result);
                    v2 = $result;
                    ** continue;
                }
            }
        }
        if (consume == false) return Unit.INSTANCE;
        ChannelsKt.cancelConsumed(channel, cause);
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public static final <T> Flow<T> receiveAsFlow(@NotNull ReceiveChannel<? extends T> $this$receiveAsFlow) {
        return new ChannelAsFlow($this$receiveAsFlow, false, null, 0, null, 28, null);
    }

    @NotNull
    public static final <T> Flow<T> consumeAsFlow(@NotNull ReceiveChannel<? extends T> $this$consumeAsFlow) {
        return new ChannelAsFlow($this$consumeAsFlow, true, null, 0, null, 28, null);
    }

    @FlowPreview
    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull BroadcastChannel<T> $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$asFlow){
            final /* synthetic */ BroadcastChannel $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = broadcastChannel;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation $completion) {
                void collector2;
                Continuation continuation = $completion;
                void $receiver = collector2;
                boolean bl = false;
                Object object = FlowKt.emitAll($receiver, this.$this_asFlow$inlined.openSubscription(), (Continuation<? super Unit>)$completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @Deprecated(message="Use shareIn operator and the resulting SharedFlow as a replacement for BroadcastChannel", replaceWith=@ReplaceWith(imports={}, expression="this.shareIn(scope, SharingStarted.Lazily, 0)"), level=DeprecationLevel.WARNING)
    @NotNull
    public static final <T> BroadcastChannel<T> broadcastIn(@NotNull Flow<? extends T> $this$broadcastIn, @NotNull CoroutineScope scope, @NotNull CoroutineStart start) {
        return ChannelFlowKt.asChannelFlow($this$broadcastIn).broadcastImpl(scope, start);
    }

    public static /* synthetic */ BroadcastChannel broadcastIn$default(Flow flow, CoroutineScope coroutineScope, CoroutineStart coroutineStart, int n, Object object) {
        if ((n & 2) != 0) {
            coroutineStart = CoroutineStart.LAZY;
        }
        return FlowKt.broadcastIn(flow, coroutineScope, coroutineStart);
    }

    @FlowPreview
    @NotNull
    public static final <T> ReceiveChannel<T> produceIn(@NotNull Flow<? extends T> $this$produceIn, @NotNull CoroutineScope scope) {
        return ChannelFlowKt.asChannelFlow($this$produceIn).produceImpl(scope);
    }
}

