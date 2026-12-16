/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines.flow;

import java.util.Iterator;
import kotlin.BuilderInference;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.ChannelFlowBuilder;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$;
import kotlinx.coroutines.flow.SafeFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000v\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\u0010\t\n\u0002\u0010\u0016\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aM\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004\u00a2\u0006\u0002\b\tH\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u001aM\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004\u00a2\u0006\u0002\b\tH\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u001a\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\u001aK\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004\u00a2\u0006\u0002\b\t\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u001a\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0010\u001a\u0002H\u0002\u00a2\u0006\u0002\u0010\u0011\u001a+\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0013\"\u0002H\u0002\u00a2\u0006\u0002\u0010\u0014\u001aT\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u001724\b\u0001\u0010\u0003\u001a.\u0012\u0004\u0012\u00020\u0018\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002H\u00020\u0019\u00a2\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00070\u0004\u00a2\u0006\u0002\b\tH\u0007\u001a\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u001eH\u0007\u001a!\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0013\u00a2\u0006\u0002\u0010\u0014\u001a\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u0001*\u00020\u001f\u001a\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020 0\u0001*\u00020!\u001a\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\"\u001a\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020#\u001a\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u0001*\u00020$\u001a\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020 0\u0001*\u00020%\u001a\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020&\u001a6\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0'H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010(\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006)"}, d2={"callbackFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "channelFlow", "emptyFlow", "flow", "Lkotlinx/coroutines/flow/FlowCollector;", "flowOf", "value", "(Ljava/lang/Object;)Lkotlinx/coroutines/flow/Flow;", "elements", "", "([Ljava/lang/Object;)Lkotlinx/coroutines/flow/Flow;", "flowViaChannel", "bufferSize", "", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/channels/SendChannel;", "Lkotlin/ParameterName;", "name", "channel", "asFlow", "Lkotlin/Function0;", "", "", "", "", "", "Lkotlin/ranges/IntRange;", "Lkotlin/ranges/LongRange;", "Lkotlin/sequences/Sequence;", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__BuildersKt {
    @NotNull
    public static final <T> Flow<T> flow(@BuilderInference @NotNull Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        return new SafeFlow(block);
    }

    @FlowPreview
    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull Function0<? extends T> $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$asFlow){
            final /* synthetic */ Function0 $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = function0;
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
                Object object = $receiver.emit(this.$this_asFlow$inlined.invoke(), $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @FlowPreview
    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull Function1<? super Continuation<? super T>, ? extends Object> $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$asFlow){
            final /* synthetic */ Function1 $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = function1;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof asFlow$$inlined$unsafeFlow$2$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ asFlow$$inlined$unsafeFlow$2 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        {
                            this.this$0 = var1_1;
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect((FlowCollector)null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        var6_6 = $continuation;
                        $receiver = collector;
                        $i$a$-unsafeFlow-FlowKt__BuildersKt$asFlow$2 = false;
                        var9_11 = $receiver;
                        $continuation.L$0 = this;
                        $continuation.L$1 = collector;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = $receiver;
                        $continuation.L$4 = var9_11;
                        $continuation.label = 1;
                        v0 = this.$this_asFlow$inlined.invoke($continuation);
                        if (v0 == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl34
                    }
                    case 1: {
                        var9_11 = (FlowCollector)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl34:
                        // 2 sources

                        var10_12 = v0;
                        $continuation.L$0 = this;
                        $continuation.L$1 = collector;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = $receiver;
                        $continuation.label = 2;
                        v1 = var9_11.emit(var10_12, $continuation);
                        if (v1 == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl51
                    }
                    case 2: {
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl51:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull Iterable<? extends T> $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$asFlow){
            final /* synthetic */ Iterable $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = iterable;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof asFlow$$inlined$unsafeFlow$3$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ asFlow$$inlined$unsafeFlow$3 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        Object L$6;
                        Object L$7;
                        {
                            this.this$0 = var1_1;
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect((FlowCollector)null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        var6_6 = $continuation;
                        $receiver = collector;
                        $i$a$-unsafeFlow-FlowKt__BuildersKt$asFlow$3 = false;
                        $this$forEach$iv = this.$this_asFlow$inlined;
                        $i$f$forEach = false;
                        var11_11 = $this$forEach$iv.iterator();
lbl18:
                        // 3 sources

                        while (var11_11.hasNext()) {
                            value = element$iv = var11_11.next();
                            $i$a$-forEach-FlowKt__BuildersKt$asFlow$3$1 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = $this$forEach$iv;
                            $continuation.L$5 = var11_11;
                            $continuation.L$6 = element$iv;
                            $continuation.L$7 = value;
                            $continuation.label = 1;
                            v0 = $receiver.emit(value, $continuation);
                            if (v0 != var5_5) continue;
                            return var5_5;
                        }
                        break;
                    }
                    case 1: {
                        value = $continuation.L$7;
                        element$iv = $continuation.L$6;
                        var11_11 = (Iterator<T>)$continuation.L$5;
                        $this$forEach$iv = (Iterable)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
                        ** GOTO lbl18
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull Iterator<? extends T> $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$asFlow){
            final /* synthetic */ Iterator $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = iterator2;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof asFlow$$inlined$unsafeFlow$4$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ asFlow$$inlined$unsafeFlow$4 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        Object L$6;
                        Object L$7;
                        {
                            this.this$0 = var1_1;
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect((FlowCollector)null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        var6_6 = $continuation;
                        $receiver = collector;
                        $i$a$-unsafeFlow-FlowKt__BuildersKt$asFlow$4 = false;
                        $this$forEach$iv = this.$this_asFlow$inlined;
                        $i$f$forEach = false;
                        var11_11 = $this$forEach$iv;
                        var12_12 = false;
                        var13_13 = var11_11;
lbl20:
                        // 3 sources

                        while (var13_13.hasNext()) {
                            value = element$iv = var13_13.next();
                            $i$a$-forEach-FlowKt__BuildersKt$asFlow$4$1 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = $this$forEach$iv;
                            $continuation.L$5 = var13_13;
                            $continuation.L$6 = element$iv;
                            $continuation.L$7 = value;
                            $continuation.label = 1;
                            v0 = $receiver.emit(value, $continuation);
                            if (v0 != var5_5) continue;
                            return var5_5;
                        }
                        break;
                    }
                    case 1: {
                        value = $continuation.L$7;
                        element$iv = $continuation.L$6;
                        var13_13 = (Iterator)$continuation.L$5;
                        $this$forEach$iv = (Iterator)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
                        ** GOTO lbl20
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull Sequence<? extends T> $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$asFlow){
            final /* synthetic */ Sequence $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = sequence2;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof asFlow$$inlined$unsafeFlow$5$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ asFlow$$inlined$unsafeFlow$5 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        Object L$6;
                        Object L$7;
                        {
                            this.this$0 = var1_1;
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect((FlowCollector)null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        var6_6 = $continuation;
                        $receiver = collector;
                        $i$a$-unsafeFlow-FlowKt__BuildersKt$asFlow$5 = false;
                        $this$forEach$iv = this.$this_asFlow$inlined;
                        $i$f$forEach = false;
                        var11_11 = $this$forEach$iv.iterator();
lbl18:
                        // 3 sources

                        while (var11_11.hasNext()) {
                            value = element$iv = var11_11.next();
                            $i$a$-forEach-FlowKt__BuildersKt$asFlow$5$1 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = $this$forEach$iv;
                            $continuation.L$5 = var11_11;
                            $continuation.L$6 = element$iv;
                            $continuation.L$7 = value;
                            $continuation.label = 1;
                            v0 = $receiver.emit(value, $continuation);
                            if (v0 != var5_5) continue;
                            return var5_5;
                        }
                        break;
                    }
                    case 1: {
                        value = $continuation.L$7;
                        element$iv = $continuation.L$6;
                        var11_11 = (Iterator<T>)$continuation.L$5;
                        $this$forEach$iv = (Sequence)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
                        ** GOTO lbl18
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public static final <T> Flow<T> flowOf(T ... elements) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>(elements){
            final /* synthetic */ Object[] $elements$inlined;
            {
                this.$elements$inlined = objectArray;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof flowOf$$inlined$unsafeFlow$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ flowOf$$inlined$unsafeFlow$1 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        int I$0;
                        int I$1;
                        {
                            this.this$0 = var1_1;
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect((FlowCollector)null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        var6_6 = $continuation;
                        $receiver = collector;
                        $i$a$-unsafeFlow-FlowKt__BuildersKt$flowOf$1 = false;
                        var9_9 = this.$elements$inlined;
                        var10_10 = var9_9.length;
                        var11_11 = 0;
lbl18:
                        // 2 sources

                        while (var11_11 < var10_10) {
                            element = var9_9[var11_11];
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = var9_9;
                            $continuation.I$0 = var10_10;
                            $continuation.I$1 = var11_11;
                            $continuation.L$5 = element;
                            $continuation.label = 1;
                            v0 = $receiver.emit(element, $continuation);
                            if (v0 == var5_5) {
                                return var5_5;
                            }
                            ** GOTO lbl45
                        }
                        break;
                    }
                    case 1: {
                        element = $continuation.L$5;
                        var11_11 = $continuation.I$1;
                        var10_10 = $continuation.I$0;
                        var9_9 = (Object[])$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl45:
                        // 2 sources

                        ++var11_11;
                        ** GOTO lbl18
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public static final <T> Flow<T> flowOf(T value) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>(value){
            final /* synthetic */ Object $value$inlined;
            {
                this.$value$inlined = object;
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
                Object object = $receiver.emit(this.$value$inlined, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @NotNull
    public static final <T> Flow<T> emptyFlow() {
        return EmptyFlow.INSTANCE;
    }

    @NotNull
    public static final <T> Flow<T> asFlow(@NotNull T[] $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$asFlow){
            final /* synthetic */ Object[] $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = objectArray;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof asFlow$$inlined$unsafeFlow$6$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ asFlow$$inlined$unsafeFlow$6 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        Object L$6;
                        Object L$7;
                        int I$0;
                        int I$1;
                        {
                            this.this$0 = var1_1;
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect((FlowCollector)null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        var6_6 = $continuation;
                        $receiver = collector;
                        $i$a$-unsafeFlow-FlowKt__BuildersKt$asFlow$6 = false;
                        $this$forEach$iv = this.$this_asFlow$inlined;
                        $i$f$forEach = false;
                        var11_11 = $this$forEach$iv;
                        var12_12 = var11_11.length;
                        var13_13 = 0;
lbl20:
                        // 2 sources

                        while (var13_13 < var12_12) {
                            value = element$iv = var11_11[var13_13];
                            $i$a$-forEach-FlowKt__BuildersKt$asFlow$6$1 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = $this$forEach$iv;
                            $continuation.L$5 = var11_11;
                            $continuation.I$0 = var12_12;
                            $continuation.I$1 = var13_13;
                            $continuation.L$6 = element$iv;
                            $continuation.L$7 = value;
                            $continuation.label = 1;
                            v0 = $receiver.emit(value, $continuation);
                            if (v0 == var5_5) {
                                return var5_5;
                            }
                            ** GOTO lbl52
                        }
                        break;
                    }
                    case 1: {
                        value = $continuation.L$7;
                        element$iv = $continuation.L$6;
                        var13_13 = $continuation.I$1;
                        var12_12 = $continuation.I$0;
                        var11_11 = (Object[])$continuation.L$5;
                        $this$forEach$iv = (Object[])$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl52:
                        // 2 sources

                        ++var13_13;
                        ** GOTO lbl20
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public static final Flow<Integer> asFlow(@NotNull int[] $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<Integer>($this$asFlow){
            final /* synthetic */ int[] $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = nArray;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof asFlow$$inlined$unsafeFlow$7$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ asFlow$$inlined$unsafeFlow$7 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        int I$0;
                        int I$1;
                        int I$2;
                        int I$3;
                        {
                            this.this$0 = var1_1;
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect((FlowCollector)null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        var6_6 = $continuation;
                        $receiver = collector;
                        $i$a$-unsafeFlow-FlowKt__BuildersKt$asFlow$7 = false;
                        $this$forEach$iv = this.$this_asFlow$inlined;
                        $i$f$forEach = false;
                        var11_11 = $this$forEach$iv;
                        var12_12 = var11_11.length;
                        var13_13 = 0;
lbl20:
                        // 2 sources

                        while (var13_13 < var12_12) {
                            element$iv = var11_11[var13_13];
                            value = ((Number)Boxing.boxInt(element$iv)).intValue();
                            $i$a$-forEach-FlowKt__BuildersKt$asFlow$7$1 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = $this$forEach$iv;
                            $continuation.L$5 = var11_11;
                            $continuation.I$0 = var12_12;
                            $continuation.I$1 = var13_13;
                            $continuation.I$2 = element$iv;
                            $continuation.I$3 = value;
                            $continuation.label = 1;
                            v0 = $receiver.emit(Boxing.boxInt(value), $continuation);
                            if (v0 == var5_5) {
                                return var5_5;
                            }
                            ** GOTO lbl53
                        }
                        break;
                    }
                    case 1: {
                        value = $continuation.I$3;
                        element$iv = $continuation.I$2;
                        var13_13 = $continuation.I$1;
                        var12_12 = $continuation.I$0;
                        var11_11 = (int[])$continuation.L$5;
                        $this$forEach$iv = (int[])$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl53:
                        // 2 sources

                        ++var13_13;
                        ** GOTO lbl20
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public static final Flow<Long> asFlow(@NotNull long[] $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<Long>($this$asFlow){
            final /* synthetic */ long[] $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = lArray;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof asFlow$$inlined$unsafeFlow$8$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ asFlow$$inlined$unsafeFlow$8 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        int I$0;
                        int I$1;
                        long J$0;
                        long J$1;
                        {
                            this.this$0 = var1_1;
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect((FlowCollector)null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        var6_6 = $continuation;
                        $receiver = collector;
                        $i$a$-unsafeFlow-FlowKt__BuildersKt$asFlow$8 = false;
                        $this$forEach$iv = this.$this_asFlow$inlined;
                        $i$f$forEach = false;
                        var11_11 = $this$forEach$iv;
                        var12_12 = var11_11.length;
                        var13_13 = 0;
lbl20:
                        // 2 sources

                        while (var13_13 < var12_12) {
                            element$iv = var11_11[var13_13];
                            value = ((Number)Boxing.boxLong(element$iv)).longValue();
                            $i$a$-forEach-FlowKt__BuildersKt$asFlow$8$1 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = $this$forEach$iv;
                            $continuation.L$5 = var11_11;
                            $continuation.I$0 = var12_12;
                            $continuation.I$1 = var13_13;
                            $continuation.J$0 = element$iv;
                            $continuation.J$1 = value;
                            $continuation.label = 1;
                            v0 = $receiver.emit(Boxing.boxLong(value), $continuation);
                            if (v0 == var5_5) {
                                return var5_5;
                            }
                            ** GOTO lbl53
                        }
                        break;
                    }
                    case 1: {
                        value = $continuation.J$1;
                        element$iv = $continuation.J$0;
                        var13_13 = $continuation.I$1;
                        var12_12 = $continuation.I$0;
                        var11_11 = (long[])$continuation.L$5;
                        $this$forEach$iv = (long[])$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl53:
                        // 2 sources

                        ++var13_13;
                        ** GOTO lbl20
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public static final Flow<Integer> asFlow(@NotNull IntRange $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<Integer>($this$asFlow){
            final /* synthetic */ IntRange $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = intRange;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof asFlow$$inlined$unsafeFlow$9$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ asFlow$$inlined$unsafeFlow$9 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        Object L$6;
                        int I$0;
                        {
                            this.this$0 = var1_1;
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect((FlowCollector)null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        var6_6 = $continuation;
                        $receiver = collector;
                        $i$a$-unsafeFlow-FlowKt__BuildersKt$asFlow$9 = false;
                        $this$forEach$iv = this.$this_asFlow$inlined;
                        $i$f$forEach = false;
                        var11_11 = $this$forEach$iv.iterator();
lbl18:
                        // 3 sources

                        while (var11_11.hasNext()) {
                            element$iv = var11_11.next();
                            value = ((Number)element$iv).intValue();
                            $i$a$-forEach-FlowKt__BuildersKt$asFlow$9$1 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = $this$forEach$iv;
                            $continuation.L$5 = var11_11;
                            $continuation.L$6 = element$iv;
                            $continuation.I$0 = value;
                            $continuation.label = 1;
                            v0 = $receiver.emit(Boxing.boxInt(value), $continuation);
                            if (v0 != var5_5) continue;
                            return var5_5;
                        }
                        break;
                    }
                    case 1: {
                        value = $continuation.I$0;
                        element$iv = $continuation.L$6;
                        var11_11 = (Iterator<T>)$continuation.L$5;
                        $this$forEach$iv = (Iterable)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
                        ** GOTO lbl18
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public static final Flow<Long> asFlow(@NotNull LongRange $this$asFlow) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<Long>($this$asFlow){
            final /* synthetic */ LongRange $this_asFlow$inlined;
            {
                this.$this_asFlow$inlined = longRange;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof asFlow$$inlined$unsafeFlow$10$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ asFlow$$inlined$unsafeFlow$10 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        Object L$6;
                        long J$0;
                        {
                            this.this$0 = var1_1;
                            super(continuation);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.collect((FlowCollector)null, (Continuation)this);
                        }
                    };
                }
                $result = $continuation.result;
                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        var6_6 = $continuation;
                        $receiver = collector;
                        $i$a$-unsafeFlow-FlowKt__BuildersKt$asFlow$10 = false;
                        $this$forEach$iv = this.$this_asFlow$inlined;
                        $i$f$forEach = false;
                        var11_11 = $this$forEach$iv.iterator();
lbl18:
                        // 3 sources

                        while (var11_11.hasNext()) {
                            element$iv = var11_11.next();
                            value = ((Number)element$iv).longValue();
                            $i$a$-forEach-FlowKt__BuildersKt$asFlow$10$1 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = $this$forEach$iv;
                            $continuation.L$5 = var11_11;
                            $continuation.L$6 = element$iv;
                            $continuation.J$0 = value;
                            $continuation.label = 1;
                            v0 = $receiver.emit(Boxing.boxLong(value), $continuation);
                            if (v0 != var5_5) continue;
                            return var5_5;
                        }
                        break;
                    }
                    case 1: {
                        value = $continuation.J$0;
                        element$iv = $continuation.L$6;
                        var11_11 = (Iterator<T>)$continuation.L$5;
                        $this$forEach$iv = (Iterable)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
                        ** GOTO lbl18
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @Deprecated(message="Use channelFlow with awaitClose { } instead of flowViaChannel and invokeOnClose { }.", level=DeprecationLevel.ERROR)
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> flowViaChannel(int bufferSize, @BuilderInference @NotNull Function2<? super CoroutineScope, ? super SendChannel<? super T>, Unit> block) {
        return FlowKt.buffer$default(FlowKt.channelFlow(new Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object>(block, null){
            private ProducerScope p$;
            Object L$0;
            int label;
            final /* synthetic */ Function2 $block;

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        ProducerScope $this$channelFlow = this.p$;
                        this.$block.invoke($this$channelFlow, $this$channelFlow.getChannel());
                        this.L$0 = $this$channelFlow;
                        this.label = 1;
                        Object object2 = ProduceKt.awaitClose$default($this$channelFlow, null, this, 1, null);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        ProducerScope $this$channelFlow = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$block = function2;
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                ProducerScope producerScope = function2.p$ = (ProducerScope)value;
                return function2;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        }), bufferSize, null, 2, null);
    }

    public static /* synthetic */ Flow flowViaChannel$default(int n, Function2 function2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = -2;
        }
        return FlowKt.flowViaChannel(n, function2);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> channelFlow(@BuilderInference @NotNull Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        return new ChannelFlowBuilder(block, null, 0, null, 14, null);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> callbackFlow(@BuilderInference @NotNull Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        return new CallbackFlowBuilder(block, null, 0, null, 14, null);
    }
}

