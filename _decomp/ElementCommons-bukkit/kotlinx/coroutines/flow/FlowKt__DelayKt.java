/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.OverloadResolutionByLambdaReturnType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.ExperimentalTime;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__DelayKt;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import kotlinx.coroutines.flow.internal.FlowCoroutineKt;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.selects.SelectBuilderImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a2\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0007\u001a:\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00070\u0004H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\b\b\u001a&\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0005H\u0007\u001a0\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0002\b\r\u001a$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0005H\u0000\u001a&\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0005H\u0007\u001a0\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0007H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0017\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0018"}, d2={"debounce", "Lkotlinx/coroutines/flow/Flow;", "T", "timeoutMillis", "Lkotlin/Function1;", "", "timeout", "Lkotlin/time/Duration;", "debounceDuration", "debounce-8GFy2Ro", "(Lkotlinx/coroutines/flow/Flow;D)Lkotlinx/coroutines/flow/Flow;", "debounceInternal", "timeoutMillisSelector", "debounceInternal$FlowKt__DelayKt", "fixedPeriodTicker", "Lkotlinx/coroutines/channels/ReceiveChannel;", "", "Lkotlinx/coroutines/CoroutineScope;", "delayMillis", "initialDelayMillis", "sample", "periodMillis", "period", "sample-8GFy2Ro", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__DelayKt {
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> debounce(@NotNull Flow<? extends T> $this$debounce, long timeoutMillis) {
        boolean bl = timeoutMillis >= 0L;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "Debounce timeout should not be negative";
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
        if (timeoutMillis == 0L) {
            return $this$debounce;
        }
        return FlowKt__DelayKt.debounceInternal$FlowKt__DelayKt($this$debounce, new Function1<T, Long>(timeoutMillis){
            final /* synthetic */ long $timeoutMillis;

            public final long invoke(T it) {
                return this.$timeoutMillis;
            }
            {
                this.$timeoutMillis = l;
                super(1);
            }
        });
    }

    @FlowPreview
    @OverloadResolutionByLambdaReturnType
    @NotNull
    public static final <T> Flow<T> debounce(@NotNull Flow<? extends T> $this$debounce, @NotNull Function1<? super T, Long> timeoutMillis) {
        return FlowKt__DelayKt.debounceInternal$FlowKt__DelayKt($this$debounce, timeoutMillis);
    }

    @ExperimentalTime
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> debounce-8GFy2Ro(@NotNull Flow<? extends T> $this$debounce, double timeout2) {
        return FlowKt.debounce($this$debounce, DelayKt.toDelayMillis-LRDsOJo(timeout2));
    }

    @ExperimentalTime
    @FlowPreview
    @JvmName(name="debounceDuration")
    @OverloadResolutionByLambdaReturnType
    @NotNull
    public static final <T> Flow<T> debounceDuration(@NotNull Flow<? extends T> $this$debounce, @NotNull Function1<? super T, Duration> timeout2) {
        return FlowKt__DelayKt.debounceInternal$FlowKt__DelayKt($this$debounce, new Function1<T, Long>(timeout2){
            final /* synthetic */ Function1 $timeout;

            public final long invoke(T emittedItem) {
                return DelayKt.toDelayMillis-LRDsOJo(((Duration)this.$timeout.invoke(emittedItem)).unbox-impl());
            }
            {
                this.$timeout = function1;
                super(1);
            }
        });
    }

    private static final <T> Flow<T> debounceInternal$FlowKt__DelayKt(Flow<? extends T> $this$debounceInternal, Function1<? super T, Long> timeoutMillisSelector) {
        return FlowCoroutineKt.scopedFlow(new Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object>($this$debounceInternal, timeoutMillisSelector, null){
            private CoroutineScope p$;
            private FlowCollector p$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            final /* synthetic */ Flow $this_debounceInternal;
            final /* synthetic */ Function1 $timeoutMillisSelector;

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        $this$scopedFlow = this.p$;
                        downstream = this.p$0;
                        var4_5 = new Ref.ObjectRef<T>();
                        var4_5.element = ProduceKt.produce$default($this$scopedFlow, null, 0, new Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object>(this, null){
                            private ProducerScope p$;
                            Object L$0;
                            Object L$1;
                            int label;
                            final /* synthetic */ debounceInternal.1 this$0;

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object $result) {
                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        void $this$collect$iv;
                                        ResultKt.throwOnFailure($result);
                                        ProducerScope $this$produce = this.p$;
                                        Flow flow = this.this$0.$this_debounceInternal;
                                        debounceInternal.values.1 var4_7 = this;
                                        boolean $i$f$collect = false;
                                        this.L$0 = $this$produce;
                                        this.L$1 = $this$collect$iv;
                                        this.label = 1;
                                        Object object2 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>($this$produce){
                                            final /* synthetic */ ProducerScope $this_produce$inlined;
                                            {
                                                this.$this_produce$inlined = producerScope;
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
                                                Symbol symbol = value2;
                                                if (symbol == null) {
                                                    symbol = NullSurrogateKt.NULL;
                                                }
                                                Object object2 = this.$this_produce$inlined.send(symbol, $completion);
                                                if (object2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                                    return object2;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, var4_7);
                                        if (object2 != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        Flow $this$collect$iv = (Flow)this.L$1;
                                        ProducerScope $this$produce = (ProducerScope)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        Object object2 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            {
                                this.this$0 = var1_1;
                                super(2, continuation);
                            }

                            @NotNull
                            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                                Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                                ProducerScope producerScope = function2.p$ = (ProducerScope)value;
                                return function2;
                            }

                            public final Object invoke(Object object, Object object2) {
                                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, 3, null);
                        var5_6 = new Ref.ObjectRef<T>();
                        var5_6.element = null;
lbl11:
                        // 3 sources

                        while (lastValue.element != NullSurrogateKt.DONE) {
                            var6_7 = new Ref.LongRef();
                            var6_7.element = 0L;
                            if (lastValue.element == null) ** GOTO lbl50
                            var7_8 = NullSurrogateKt.NULL;
                            value$iv = lastValue.element;
                            $i$f$unbox = false;
                            timeoutMillis.element = ((Number)this.$timeoutMillisSelector.invoke(value$iv == this_$iv ? null : (P1)value$iv)).longValue();
                            this_$iv = timeoutMillis.element >= 0L;
                            value$iv = false;
                            $i$f$unbox = false;
                            if (!this_$iv) {
                                $i$a$-require-FlowKt__DelayKt$debounceInternal$1$1 = false;
                                $i$f$unbox = "Debounce timeout should not be negative";
                                throw (Throwable)new IllegalArgumentException($i$f$unbox.toString());
                            }
                            if (timeoutMillis.element != 0L) ** GOTO lbl50
                            this_$iv = NullSurrogateKt.NULL;
                            value$iv = lastValue.element;
                            $i$f$unbox = false;
                            this.L$0 = $this$scopedFlow;
                            this.L$1 = downstream;
                            this.L$2 = values;
                            this.L$3 = lastValue;
                            this.L$4 = timeoutMillis;
                            this.label = 1;
                            v0 = downstream.emit(value$iv == this_$iv ? null : (T)value$iv, this);
                            if (v0 == var15_2) {
                                return var15_2;
                            }
                            ** GOTO lbl49
                        }
                        break;
                    }
                    case 1: {
                        timeoutMillis = (Ref.LongRef)this.L$4;
                        lastValue = (Ref.ObjectRef)this.L$3;
                        values = (Ref.ObjectRef)this.L$2;
                        downstream = (FlowCollector)this.L$1;
                        $this$scopedFlow = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl49:
                        // 2 sources

                        lastValue.element = null;
lbl50:
                        // 3 sources

                        var7_12 = false;
                        if (DebugKt.getASSERTIONS_ENABLED()) {
                            $i$a$-assert-FlowKt__DelayKt$debounceInternal$1$2 = false;
                            if (!Boxing.boxBoolean(lastValue.element == null || timeoutMillis.element > 0L).booleanValue()) {
                                throw (Throwable)new AssertionError();
                            }
                        }
                        var7_8 = this;
                        $i$f$select = false;
                        $i$f$unbox = false;
                        this.L$0 = $this$scopedFlow;
                        this.L$1 = downstream;
                        this.L$2 = values;
                        this.L$3 = lastValue;
                        this.L$4 = timeoutMillis;
                        this.L$5 = var7_8;
                        this.label = 2;
                        uCont$iv = (Continuation)var7_8;
                        $i$a$-suspendCoroutineUninterceptedOrReturn-SelectKt$select$3$iv = false;
                        scope$iv = new SelectBuilderImpl<R>(uCont$iv);
                        try {
                            $this$select = scope$iv;
                            $i$a$-select-FlowKt__DelayKt$debounceInternal$1$3 = false;
                            if (lastValue.element != null) {
                                $this$select.onTimeout(timeoutMillis.element, (Function1)new Function1<Continuation<? super Unit>, Object>(null, lastValue, timeoutMillis, downstream, values){
                                    int label;
                                    final /* synthetic */ Ref.ObjectRef $lastValue$inlined;
                                    final /* synthetic */ Ref.LongRef $timeoutMillis$inlined;
                                    final /* synthetic */ FlowCollector $downstream$inlined;
                                    final /* synthetic */ Ref.ObjectRef $values$inlined;
                                    {
                                        this.$lastValue$inlined = objectRef;
                                        this.$timeoutMillis$inlined = longRef;
                                        this.$downstream$inlined = flowCollector;
                                        this.$values$inlined = objectRef2;
                                        super(1, continuation);
                                    }

                                    /*
                                     * Unable to fully structure code
                                     */
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object $result) {
                                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure($result);
                                                var3_3 = NullSurrogateKt.NULL;
                                                value$iv = this.$lastValue$inlined.element;
                                                $i$f$unbox = false;
                                                this.label = 1;
                                                v0 = this.$downstream$inlined.emit(value$iv == this_$iv ? null : (T)value$iv, this);
                                                if (v0 == var2_2) {
                                                    var6_6 = var2_2;
                                                    return var6_6;
                                                }
                                                ** GOTO lbl17
                                            }
                                            case 1: {
                                                ResultKt.throwOnFailure($result);
                                                v0 = $result;
lbl17:
                                                // 2 sources

                                                this.$lastValue$inlined.element = null;
                                                return Unit.INSTANCE;
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    @NotNull
                                    public final Continuation<Unit> create(@NotNull Continuation<?> completion) {
                                        Function1<Continuation<? super Unit>, Object> function1 = new /* invalid duplicate definition of identical inner class */;
                                        return function1;
                                    }

                                    public final Object invoke(Object object) {
                                        return (this.create((Continuation)object)).invokeSuspend(Unit.INSTANCE);
                                    }
                                });
                            }
                            $this$select.invoke(((ReceiveChannel)values.element).getOnReceiveOrNull(), (Function2)new Function2<Object, Continuation<? super Unit>, Object>(null, lastValue, timeoutMillis, downstream, values){
                                private Object p$0;
                                Object L$0;
                                int label;
                                final /* synthetic */ Ref.ObjectRef $lastValue$inlined;
                                final /* synthetic */ Ref.LongRef $timeoutMillis$inlined;
                                final /* synthetic */ FlowCollector $downstream$inlined;
                                final /* synthetic */ Ref.ObjectRef $values$inlined;
                                {
                                    this.$lastValue$inlined = objectRef;
                                    this.$timeoutMillis$inlined = longRef;
                                    this.$downstream$inlined = flowCollector;
                                    this.$values$inlined = objectRef2;
                                    super(2, continuation);
                                }

                                /*
                                 * Unable to fully structure code
                                 */
                                @Nullable
                                public final Object invokeSuspend(@NotNull Object $result) {
                                    block6: {
                                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure($result);
                                                value = this.p$0;
                                                if (value != null) break;
                                                if (this.$lastValue$inlined.element != null) {
                                                    var4_5 = NullSurrogateKt.NULL;
                                                    value$iv = this.$lastValue$inlined.element;
                                                    $i$f$unbox = false;
                                                    this.L$0 = value;
                                                    this.label = 1;
                                                    v0 = this.$downstream$inlined.emit(value$iv == this_$iv ? null : (T)value$iv, this);
                                                    if (v0 == var2_2) {
                                                        var7_8 = var2_2;
                                                        return var7_8;
                                                    }
                                                }
                                                ** GOTO lbl22
                                            }
                                            case 1: {
                                                value = this.L$0;
                                                ResultKt.throwOnFailure($result);
                                                v0 = $result;
lbl22:
                                                // 2 sources

                                                this.$lastValue$inlined.element = NullSurrogateKt.DONE;
                                                break block6;
                                            }
                                        }
                                        this.$lastValue$inlined.element = value;
                                    }
                                    return Unit.INSTANCE;
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                @NotNull
                                public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                                    Function2<Object, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                                    function2.p$0 = value;
                                    Function2<Object, Continuation<? super Unit>, Object> function22 = function2;
                                    return function22;
                                }

                                public final Object invoke(Object object, Object object2) {
                                    return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
                                }
                            });
                        }
                        catch (Throwable e$iv) {
                            scope$iv.handleBuilderException(e$iv);
                        }
                        v1 = scope$iv.getResult();
                        if (v1 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended((Continuation)var7_8);
                        }
                        v2 = v1;
                        if (v1 != var15_2) ** GOTO lbl11
                        return var15_2;
                    }
                    case 2: {
                        var7_8 = this.L$5;
                        timeoutMillis = (Ref.LongRef)this.L$4;
                        lastValue = (Ref.ObjectRef)this.L$3;
                        values = (Ref.ObjectRef)this.L$2;
                        downstream = (FlowCollector)this.L$1;
                        $this$scopedFlow = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
                        ** GOTO lbl11
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$this_debounceInternal = flow;
                this.$timeoutMillisSelector = function1;
                super(3, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull CoroutineScope $this$create, @NotNull FlowCollector<? super T> downstream, @NotNull Continuation<? super Unit> continuation) {
                Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                CoroutineScope coroutineScope = function3.p$ = $this$create;
                FlowCollector<? super T> flowCollector = function3.p$0 = downstream;
                return function3;
            }

            public final Object invoke(Object object, Object object2, Object object3) {
                return (this.create((CoroutineScope)object, (FlowCollector)object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @FlowPreview
    @NotNull
    public static final <T> Flow<T> sample(@NotNull Flow<? extends T> $this$sample, long periodMillis) {
        boolean bl = periodMillis > 0L;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "Sample period should be positive";
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
        return FlowCoroutineKt.scopedFlow(new Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object>($this$sample, periodMillis, null){
            private CoroutineScope p$;
            private FlowCollector p$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            final /* synthetic */ Flow $this_sample;
            final /* synthetic */ long $periodMillis;

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        $this$scopedFlow = this.p$;
                        downstream = this.p$0;
                        var4_5 = new Ref.ObjectRef<T>();
                        var4_5.element = ProduceKt.produce$default($this$scopedFlow, null, -1, new Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object>(this, null){
                            private ProducerScope p$;
                            Object L$0;
                            Object L$1;
                            int label;
                            final /* synthetic */ sample.2 this$0;

                            /*
                             * WARNING - void declaration
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            @Nullable
                            public final Object invokeSuspend(@NotNull Object $result) {
                                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        void $this$collect$iv;
                                        ResultKt.throwOnFailure($result);
                                        ProducerScope $this$produce = this.p$;
                                        Flow flow = this.this$0.$this_sample;
                                        sample.values.1 var4_7 = this;
                                        boolean $i$f$collect = false;
                                        this.L$0 = $this$produce;
                                        this.L$1 = $this$collect$iv;
                                        this.label = 1;
                                        Object object2 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>($this$produce){
                                            final /* synthetic */ ProducerScope $this_produce$inlined;
                                            {
                                                this.$this_produce$inlined = producerScope;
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
                                                Symbol symbol = value2;
                                                if (symbol == null) {
                                                    symbol = NullSurrogateKt.NULL;
                                                }
                                                Object object2 = this.$this_produce$inlined.send(symbol, $completion);
                                                if (object2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                                    return object2;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }, var4_7);
                                        if (object2 != object) return Unit.INSTANCE;
                                        return object;
                                    }
                                    case 1: {
                                        Flow $this$collect$iv = (Flow)this.L$1;
                                        ProducerScope $this$produce = (ProducerScope)this.L$0;
                                        ResultKt.throwOnFailure($result);
                                        Object object2 = $result;
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            {
                                this.this$0 = var1_1;
                                super(2, continuation);
                            }

                            @NotNull
                            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                                Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                                ProducerScope producerScope = function2.p$ = (ProducerScope)value;
                                return function2;
                            }

                            public final Object invoke(Object object, Object object2) {
                                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }, 1, null);
                        var5_6 = new Ref.ObjectRef<T>();
                        var5_6.element = null;
                        ticker = FlowKt.fixedPeriodTicker$default($this$scopedFlow, this.$periodMillis, 0L, 2, null);
lbl12:
                        // 3 sources

                        while (lastValue.element != NullSurrogateKt.DONE) {
                            var7_8 = this;
                            $i$f$select = false;
                            var9_11 = false;
                            this.L$0 = $this$scopedFlow;
                            this.L$1 = downstream;
                            this.L$2 = values;
                            this.L$3 = lastValue;
                            this.L$4 = ticker;
                            this.L$5 = var7_8;
                            this.label = 1;
                            uCont$iv = var7_8;
                            $i$a$-suspendCoroutineUninterceptedOrReturn-SelectKt$select$3$iv = false;
                            scope$iv = new SelectBuilderImpl<R>(uCont$iv);
                            try {
                                $this$select = scope$iv;
                                $i$a$-select-FlowKt__DelayKt$sample$2$1 = false;
                                $this$select.invoke(((ReceiveChannel)values.element).getOnReceiveOrNull(), (Function2)new Function2<Object, Continuation<? super Unit>, Object>(null, values, ticker, lastValue, downstream){
                                    private Object p$0;
                                    int label;
                                    final /* synthetic */ Ref.ObjectRef $values$inlined;
                                    final /* synthetic */ ReceiveChannel $ticker$inlined;
                                    final /* synthetic */ Ref.ObjectRef $lastValue$inlined;
                                    final /* synthetic */ FlowCollector $downstream$inlined;
                                    {
                                        this.$values$inlined = objectRef;
                                        this.$ticker$inlined = receiveChannel;
                                        this.$lastValue$inlined = objectRef2;
                                        this.$downstream$inlined = flowCollector;
                                        super(2, continuation);
                                    }

                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object $result) {
                                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure($result);
                                                Object it = this.p$0;
                                                if (it == null) {
                                                    this.$ticker$inlined.cancel(new ChildCancelledException());
                                                    this.$lastValue$inlined.element = NullSurrogateKt.DONE;
                                                } else {
                                                    this.$lastValue$inlined.element = it;
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    @NotNull
                                    public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                                        Function2<Object, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                                        function2.p$0 = value;
                                        Function2<Object, Continuation<? super Unit>, Object> function22 = function2;
                                        return function22;
                                    }

                                    public final Object invoke(Object object, Object object2) {
                                        return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                });
                                $this$select.invoke(ticker.getOnReceive(), (Function2)new Function2<Unit, Continuation<? super Unit>, Object>(null, values, ticker, lastValue, downstream){
                                    private Unit p$0;
                                    Object L$0;
                                    Object L$1;
                                    int label;
                                    final /* synthetic */ Ref.ObjectRef $values$inlined;
                                    final /* synthetic */ ReceiveChannel $ticker$inlined;
                                    final /* synthetic */ Ref.ObjectRef $lastValue$inlined;
                                    final /* synthetic */ FlowCollector $downstream$inlined;
                                    {
                                        this.$values$inlined = objectRef;
                                        this.$ticker$inlined = receiveChannel;
                                        this.$lastValue$inlined = objectRef2;
                                        this.$downstream$inlined = flowCollector;
                                        super(2, continuation);
                                    }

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
                                                Unit it = this.p$0;
                                                T t = this.$lastValue$inlined.element;
                                                if (t == null) return Unit.INSTANCE;
                                                T value = t;
                                                this.$lastValue$inlined.element = null;
                                                Symbol this_$iv = NullSurrogateKt.NULL;
                                                boolean $i$f$unbox = false;
                                                this.L$0 = it;
                                                this.L$1 = value;
                                                this.label = 1;
                                                Object object2 = this.$downstream$inlined.emit(value == this_$iv ? null : (T)value, this);
                                                Object object3 = object2;
                                                if (object2 != object) return Unit.INSTANCE;
                                                return object;
                                            }
                                            case 1: {
                                                Object value = this.L$1;
                                                Unit it = (Unit)this.L$0;
                                                ResultKt.throwOnFailure($result);
                                                Object object3 = $result;
                                                return Unit.INSTANCE;
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    @NotNull
                                    public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                                        Function2<Unit, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                                        Unit cfr_ignored_0 = (Unit)value;
                                        function2.p$0 = (Unit)value;
                                        Function2<Unit, Continuation<? super Unit>, Object> function22 = function2;
                                        return function22;
                                    }

                                    public final Object invoke(Object object, Object object2) {
                                        return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                });
                            }
                            catch (Throwable e$iv) {
                                scope$iv.handleBuilderException(e$iv);
                            }
                            v0 = scope$iv.getResult();
                            if (v0 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                DebugProbesKt.probeCoroutineSuspended(var7_8);
                            }
                            v1 = v0;
                            if (v0 != var15_2) continue;
                            return var15_2;
                        }
                        break;
                    }
                    case 1: {
                        var7_8 = this.L$5;
                        ticker = (ReceiveChannel)this.L$4;
                        lastValue = (Ref.ObjectRef)this.L$3;
                        values = (Ref.ObjectRef)this.L$2;
                        downstream = (FlowCollector)this.L$1;
                        $this$scopedFlow = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
                        ** GOTO lbl12
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$this_sample = flow;
                this.$periodMillis = l;
                super(3, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull CoroutineScope $this$create, @NotNull FlowCollector<? super T> downstream, @NotNull Continuation<? super Unit> continuation) {
                Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                CoroutineScope coroutineScope = function3.p$ = $this$create;
                FlowCollector<? super T> flowCollector = function3.p$0 = downstream;
                return function3;
            }

            public final Object invoke(Object object, Object object2, Object object3) {
                return (this.create((CoroutineScope)object, (FlowCollector)object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @NotNull
    public static final ReceiveChannel<Unit> fixedPeriodTicker(@NotNull CoroutineScope $this$fixedPeriodTicker, long delayMillis, long initialDelayMillis) {
        boolean bl = delayMillis >= 0L;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "Expected non-negative delay, but has " + delayMillis + " ms";
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
        bl = initialDelayMillis >= 0L;
        bl2 = false;
        bl3 = false;
        if (!bl) {
            boolean bl5 = false;
            String string = "Expected non-negative initial delay, but has " + initialDelayMillis + " ms";
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
        return ProduceKt.produce$default($this$fixedPeriodTicker, null, 0, new Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object>(initialDelayMillis, delayMillis, null){
            private ProducerScope p$;
            Object L$0;
            int label;
            final /* synthetic */ long $initialDelayMillis;
            final /* synthetic */ long $delayMillis;

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        $this$produce = this.p$;
                        this.L$0 = $this$produce;
                        this.label = 1;
                        v0 = DelayKt.delay(this.$initialDelayMillis, this);
                        if (v0 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl16:
                        // 3 sources

                        while (true) {
                            this.L$0 = $this$produce;
                            this.label = 2;
                            v1 = $this$produce.getChannel().send(Unit.INSTANCE, this);
                            if (v1 == var3_2) {
                                return var3_2;
                            }
                            ** GOTO lbl27
                            break;
                        }
                    }
                    case 2: {
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl27:
                        // 2 sources

                        this.L$0 = $this$produce;
                        this.label = 3;
                        v2 = DelayKt.delay(this.$delayMillis, this);
                        if (v2 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl37
                    }
                    case 3: {
                        $this$produce = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl37:
                        // 2 sources

                        ** continue;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$initialDelayMillis = l;
                this.$delayMillis = l2;
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                ProducerScope producerScope = function2.p$ = (ProducerScope)value;
                return function2;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 1, null);
    }

    public static /* synthetic */ ReceiveChannel fixedPeriodTicker$default(CoroutineScope coroutineScope, long l, long l2, int n, Object object) {
        if ((n & 2) != 0) {
            l2 = l;
        }
        return FlowKt.fixedPeriodTicker(coroutineScope, l, l2);
    }

    @ExperimentalTime
    @FlowPreview
    @NotNull
    public static final <T> Flow<T> sample-8GFy2Ro(@NotNull Flow<? extends T> $this$sample, double period) {
        return FlowKt.sample($this$sample, DelayKt.toDelayMillis-LRDsOJo(period));
    }
}

