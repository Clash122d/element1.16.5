/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines.flow;

import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt;
import kotlinx.coroutines.flow.FlowKt__LimitKt$drop$;
import kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$;
import kotlinx.coroutines.flow.FlowKt__LimitKt$take$;
import kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$;
import kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.FlowExceptions_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aV\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000323\b\u0004\u0010\u0004\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u0002\u00a2\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005H\u0080H\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\f\u001a$\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f\u001aH\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00132\u0006\u0010\b\u001a\u0002H\u0002H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0014\u0010\u0015\u001a$\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f\u001aH\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011\u001ar\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00020\u00032D\b\u0001\u0010\u001a\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00190\u0013\u0012\u0013\u0012\u0011H\u0002\u00a2\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001b\u00a2\u0006\u0002\b\u001cH\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001e"}, d2={"collectWhile", "", "T", "Lkotlinx/coroutines/flow/Flow;", "predicate", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drop", "count", "", "dropWhile", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "emitAbort", "Lkotlinx/coroutines/flow/FlowCollector;", "emitAbort$FlowKt__LimitKt", "(Lkotlinx/coroutines/flow/FlowCollector;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "take", "takeWhile", "transformWhile", "R", "transform", "Lkotlin/Function3;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__LimitKt {
    @NotNull
    public static final <T> Flow<T> drop(@NotNull Flow<? extends T> $this$drop, int count2) {
        boolean bl = count2 >= 0;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "Drop count should be non-negative, but had " + count2;
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$drop, count2){
            final /* synthetic */ Flow $this_drop$inlined;
            final /* synthetic */ int $count$inlined;
            {
                this.$this_drop$inlined = flow;
                this.$count$inlined = n;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation $completion) {
                void skipped;
                void $this$collect$iv;
                void collector2;
                Continuation continuation = $completion;
                void $receiver = collector2;
                boolean bl = false;
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = 0;
                Flow flow = this.$this_drop$inlined;
                Continuation continuation2 = $completion;
                boolean $i$f$collect = false;
                Object object = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>((FlowCollector)$receiver, (Ref.IntRef)skipped, this){
                    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                    final /* synthetic */ Ref.IntRef $skipped$inlined;
                    final /* synthetic */ drop$$inlined$unsafeFlow$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.$skipped$inlined = intRef;
                        this.this$0 = var3_3;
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
                        if (this.$skipped$inlined.element >= this.this$0.$count$inlined) {
                            Object object2 = this.$this_unsafeFlow$inlined.emit(value2, $completion);
                            if (object2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return object2;
                            }
                        } else {
                            Ref.IntRef intRef = this.$skipped$inlined;
                            ++intRef.element;
                            int cfr_ignored_0 = intRef.element;
                        }
                        return Unit.INSTANCE;
                    }
                }, continuation2);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @NotNull
    public static final <T> Flow<T> dropWhile(@NotNull Flow<? extends T> $this$dropWhile, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$dropWhile, predicate){
            final /* synthetic */ Flow $this_dropWhile$inlined;
            final /* synthetic */ Function2 $predicate$inlined;
            {
                this.$this_dropWhile$inlined = flow;
                this.$predicate$inlined = function2;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation $completion) {
                void matched;
                void $this$collect$iv;
                void collector2;
                Continuation continuation = $completion;
                void $receiver = collector2;
                boolean bl = false;
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = false;
                Flow flow = this.$this_dropWhile$inlined;
                Continuation continuation2 = $completion;
                boolean $i$f$collect = false;
                Object object = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>((FlowCollector)$receiver, (Ref.BooleanRef)matched, this){
                    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                    final /* synthetic */ Ref.BooleanRef $matched$inlined;
                    final /* synthetic */ dropWhile$$inlined$unsafeFlow$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.$matched$inlined = booleanRef;
                        this.this$0 = var3_3;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof dropWhile$$inlined$unsafeFlow$1$lambda$1$1)) ** GOTO lbl-1000
                        var3_3 = $completion;
                        if ((var3_3.label & -2147483648) != 0) {
                            var3_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                /* synthetic */ Object result;
                                int label;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                final /* synthetic */ dropWhile$$inlined$unsafeFlow$1$lambda$1 this$0;
                                {
                                    this.this$0 = var1_1;
                                    super(continuation);
                                }

                                @Nullable
                                public final Object invokeSuspend(@NotNull Object $result) {
                                    this.result = $result;
                                    this.label |= Integer.MIN_VALUE;
                                    return this.this$0.emit((Object)null, (Continuation)this);
                                }
                            };
                        }
                        $result = $continuation.result;
                        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                            case 0: {
                                ResultKt.throwOnFailure($result);
                                var6_6 = $continuation;
                                value = value;
                                $i$a$-collect-FlowKt__LimitKt$dropWhile$1$1 = false;
                                if (!this.$matched$inlined.element) break;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.label = 1;
                                v0 = this.$this_unsafeFlow$inlined.emit(value, $continuation);
                                if (v0 == var5_5) {
                                    var9_13 = var5_5;
                                    return var9_13;
                                }
                                ** GOTO lbl74
                            }
                            case 1: {
                                value = $continuation.L$3;
                                continuation = (Continuation)$continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v0 = $result;
                                ** GOTO lbl74
                            }
                        }
                        v1 = this.this$0.$predicate$inlined;
                        $continuation.L$0 = this;
                        $continuation.L$1 = value;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = value;
                        $continuation.label = 2;
                        InlineMarker.mark(6);
                        v2 = v1.invoke(value, $continuation);
                        InlineMarker.mark(7);
                        v3 = v2;
                        if (v2 == var5_5) {
                            var9_14 = var5_5;
                            return var9_14;
                        }
                        ** GOTO lbl55
                        {
                            case 2: {
                                value = $continuation.L$3;
                                continuation = (Continuation)$continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v3 = $result;
lbl55:
                                // 2 sources

                                if (!((Boolean)v3).booleanValue()) {
                                    this.$matched$inlined.element = true;
                                    $continuation.L$0 = this;
                                    $continuation.L$1 = value;
                                    $continuation.L$2 = continuation;
                                    $continuation.L$3 = value;
                                    $continuation.label = 3;
                                    v4 = this.$this_unsafeFlow$inlined.emit(value, $continuation);
                                    if (v4 == var5_5) {
                                        var9_15 = var5_5;
                                        return var9_15;
                                    }
                                }
                                ** GOTO lbl74
                            }
                            case 3: {
                                value = $continuation.L$3;
                                continuation = (Continuation)$continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v4 = $result;
lbl74:
                                // 4 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }, continuation2);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
        };
    }

    @NotNull
    public static final <T> Flow<T> take(@NotNull Flow<? extends T> $this$take, int count2) {
        boolean bl = count2 > 0;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "Requested element count " + count2 + " should be positive";
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$take, count2){
            final /* synthetic */ Flow $this_take$inlined;
            final /* synthetic */ int $count$inlined;
            {
                this.$this_take$inlined = flow;
                this.$count$inlined = n;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof take$$inlined$unsafeFlow$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ take$$inlined$unsafeFlow$1 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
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
                        $i$a$-unsafeFlow-FlowKt__LimitKt$take$2 = false;
                        var9_10 = new Ref.IntRef();
                        var9_10.element = 0;
                        var10_12 = this.$this_take$inlined;
                        var11_15 = $continuation;
                        $i$f$collect = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = collector;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = $receiver;
                        $continuation.L$4 = consumed;
                        $continuation.L$5 = $this$collect$iv;
                        $continuation.label = 1;
                        v0 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>($receiver, (Ref.IntRef)consumed, this){
                            final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                            final /* synthetic */ Ref.IntRef $consumed$inlined;
                            final /* synthetic */ take$$inlined$unsafeFlow$1 this$0;
                            {
                                this.$this_unsafeFlow$inlined = flowCollector;
                                this.$consumed$inlined = intRef;
                                this.this$0 = var3_3;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            @Nullable
                            public Object emit(Object object, @NotNull Continuation $completion) {
                                Unit unit;
                                void value;
                                Continuation continuation = $completion;
                                void value2 = value;
                                boolean bl = false;
                                Ref.IntRef intRef = this.$consumed$inlined;
                                ++intRef.element;
                                if (intRef.element < this.this$0.$count$inlined) {
                                    Object object2 = this.$this_unsafeFlow$inlined.emit(value2, $completion);
                                    if (object2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        return object2;
                                    }
                                    unit = Unit.INSTANCE;
                                } else {
                                    Object object3 = FlowKt__LimitKt.emitAbort$FlowKt__LimitKt(this.$this_unsafeFlow$inlined, value2, $completion);
                                    if (object3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                        return object3;
                                    }
                                    unit = Unit.INSTANCE;
                                }
                                return unit;
                            }
                        }, var11_15);
                        ** if (v0 != var5_5) goto lbl32
lbl31:
                        // 1 sources

                        return var5_5;
lbl32:
                        // 1 sources

                        ** GOTO lbl48
                    }
                    case 1: {
                        $this$collect$iv = (Flow)$continuation.L$5;
                        consumed = (Ref.IntRef)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            v0 = $result;
                        }
                        catch (AbortFlowException e) {
                            FlowExceptions_commonKt.checkOwnership(e, $receiver);
                        }
lbl48:
                        // 3 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    static final /* synthetic */ <T> Object emitAbort$FlowKt__LimitKt(@NotNull FlowCollector<? super T> $this$emitAbort, T value, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof emitAbort.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                /* synthetic */ Object result;
                int label;
                Object L$0;
                Object L$1;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt__LimitKt.emitAbort$FlowKt__LimitKt(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $continuation.L$0 = $this$emitAbort;
                $continuation.L$1 = value /* !! */ ;
                $continuation.label = 1;
                v0 = $this$emitAbort.emit(value /* !! */ , $continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                value /* !! */  = $continuation.L$1;
                $this$emitAbort = (FlowCollector)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl24:
                // 2 sources

                throw (Throwable)new AbortFlowException($this$emitAbort);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public static final <T> Flow<T> takeWhile(@NotNull Flow<? extends T> $this$takeWhile, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$takeWhile, predicate){
            final /* synthetic */ Flow $this_takeWhile$inlined;
            final /* synthetic */ Function2 $predicate$inlined;
            {
                this.$this_takeWhile$inlined = flow;
                this.$predicate$inlined = function2;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof takeWhile$$inlined$unsafeFlow$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ takeWhile$$inlined$unsafeFlow$1 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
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
                        $i$a$-unsafeFlow-FlowKt__LimitKt$takeWhile$1 = false;
                        var9_11 = this.$this_takeWhile$inlined;
                        var10_13 = $continuation;
                        $i$f$collectWhile = false;
                        collector$iv = new FlowCollector<T>($receiver, this){
                            final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                            final /* synthetic */ takeWhile$$inlined$unsafeFlow$1 this$0;
                            {
                                this.$this_unsafeFlow$inlined = flowCollector;
                                this.this$0 = var2_2;
                            }

                            /*
                             * Unable to fully structure code
                             */
                            @Nullable
                            public Object emit(Object value, @NotNull Continuation $completion) {
                                block10: {
                                    if (!($completion instanceof takeWhile$$inlined$unsafeFlow$1$lambda$1$1)) ** GOTO lbl-1000
                                    var3_3 = $completion;
                                    if ((var3_3.label & -2147483648) != 0) {
                                        var3_3.label -= -2147483648;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        $continuation = new ContinuationImpl(this, $completion){
                                            /* synthetic */ Object result;
                                            int label;
                                            Object L$0;
                                            Object L$1;
                                            Object L$2;
                                            Object L$3;
                                            final /* synthetic */ takeWhile$$inlined$unsafeFlow$1$lambda$1 this$0;
                                            {
                                                this.this$0 = var1_1;
                                                super(continuation);
                                            }

                                            @Nullable
                                            public final Object invokeSuspend(@NotNull Object $result) {
                                                this.result = $result;
                                                this.label |= Integer.MIN_VALUE;
                                                return this.this$0.emit((Object)null, (Continuation)this);
                                            }
                                        };
                                    }
                                    $result = $continuation.result;
                                    var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch ($continuation.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure($result);
                                            var6_6 = $continuation;
                                            value = value;
                                            $i$a$-collectWhile-FlowKt__LimitKt$takeWhile$1$1 = false;
                                            v0 = this.this$0.$predicate$inlined;
                                            $continuation.L$0 = this;
                                            $continuation.L$1 = value;
                                            $continuation.L$2 = continuation;
                                            $continuation.L$3 = value;
                                            $continuation.label = 1;
                                            InlineMarker.mark(6);
                                            v1 = v0.invoke(value, $continuation);
                                            InlineMarker.mark(7);
                                            v2 = v1;
                                            if (v1 == var5_5) {
                                                var9_11 = var5_5;
                                                return var9_11;
                                            }
                                            ** GOTO lbl36
                                        }
                                        case 1: {
                                            value = $continuation.L$3;
                                            continuation = (Continuation)$continuation.L$2;
                                            value = $continuation.L$1;
                                            this = $continuation.L$0;
                                            ResultKt.throwOnFailure($result);
                                            v2 = $result;
lbl36:
                                            // 2 sources

                                            if (!((Boolean)v2).booleanValue()) break;
                                            $continuation.L$0 = this;
                                            $continuation.L$1 = value;
                                            $continuation.L$2 = continuation;
                                            $continuation.L$3 = value;
                                            $continuation.label = 2;
                                            v3 = this.$this_unsafeFlow$inlined.emit(value, $continuation);
                                            if (v3 == var5_5) {
                                                var9_12 = var5_5;
                                                return var9_12;
                                            }
                                            ** GOTO lbl54
                                        }
                                        case 2: {
                                            value = $continuation.L$3;
                                            continuation = (Continuation)$continuation.L$2;
                                            value = $continuation.L$1;
                                            this = $continuation.L$0;
                                            ResultKt.throwOnFailure($result);
                                            v3 = $result;
lbl54:
                                            // 2 sources

                                            v4 = true;
                                            break block10;
                                        }
                                    }
                                    v4 = false;
                                }
                                if (!Boxing.boxBoolean(v4).booleanValue()) {
                                    throw (Throwable)new AbortFlowException(this);
                                }
                                return Unit.INSTANCE;
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        };
                        $continuation.L$0 = this;
                        $continuation.L$1 = collector;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = $receiver;
                        $continuation.L$4 = $this$collectWhile$iv;
                        $continuation.L$5 = collector$iv;
                        $continuation.label = 1;
                        v0 = $this$collectWhile$iv.collect(collector$iv, var10_13);
                        ** if (v0 != var5_5) goto lbl31
lbl30:
                        // 1 sources

                        return var5_5;
lbl31:
                        // 1 sources

                        ** GOTO lbl48
                    }
                    case 1: {
                        collector$iv = $continuation.L$5;
                        $this$collectWhile$iv = (Flow)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            v0 = $result;
                        }
                        catch (AbortFlowException e$iv) {
                            FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                        }
lbl48:
                        // 3 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> Flow<R> transformWhile(@NotNull Flow<? extends T> $this$transformWhile, @BuilderInference @NotNull Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Boolean>, ? extends Object> transform2) {
        return FlowKt.flow(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>($this$transformWhile, transform2, null){
            private FlowCollector p$;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ Flow $this_transformWhile;
            final /* synthetic */ Function3 $transform;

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
                        void $this$collectWhile$iv;
                        ResultKt.throwOnFailure($result);
                        FlowCollector $this$flow = this.p$;
                        Flow flow = this.$this_transformWhile;
                        transformWhile.1 var4_7 = this;
                        boolean $i$f$collectWhile = false;
                        transformWhile$1$invokeSuspend$$inlined$collectWhile$1 collector$iv = new FlowCollector<T>(this, $this$flow){
                            final /* synthetic */ transformWhile.1 this$0;
                            final /* synthetic */ FlowCollector $this_flow$inlined;
                            {
                                this.this$0 = var1_1;
                                this.$this_flow$inlined = flowCollector;
                            }

                            /*
                             * Unable to fully structure code
                             */
                            @Nullable
                            public Object emit(Object value, @NotNull Continuation $completion) {
                                if (!($completion instanceof transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1)) ** GOTO lbl-1000
                                var3_3 = $completion;
                                if ((var3_3.label & -2147483648) != 0) {
                                    var3_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        int label;
                                        Object L$0;
                                        Object L$1;
                                        final /* synthetic */ transformWhile$1$invokeSuspend$$inlined$collectWhile$1 this$0;
                                        Object L$2;
                                        Object L$3;
                                        {
                                            this.this$0 = var1_1;
                                            super(continuation);
                                        }

                                        @Nullable
                                        public final Object invokeSuspend(@NotNull Object $result) {
                                            this.result = $result;
                                            this.label |= Integer.MIN_VALUE;
                                            return this.this$0.emit((Object)null, (Continuation)this);
                                        }
                                    };
                                }
                                $result = $continuation.result;
                                var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure($result);
                                        var6_6 = $continuation;
                                        value = value;
                                        $i$a$-collectWhile-FlowKt__LimitKt$transformWhile$1$1 = false;
                                        v0 = this.this$0.$transform;
                                        $continuation.L$0 = this;
                                        $continuation.L$1 = value;
                                        $continuation.L$2 = continuation;
                                        $continuation.L$3 = value;
                                        $continuation.label = 1;
                                        InlineMarker.mark(6);
                                        v1 = v0.invoke(this.$this_flow$inlined, value, $continuation);
                                        InlineMarker.mark(7);
                                        v2 = v1;
                                        if (v1 == var5_5) {
                                            return var5_5;
                                        }
                                        ** GOTO lbl35
                                    }
                                    case 1: {
                                        value = $continuation.L$3;
                                        continuation = (Continuation)$continuation.L$2;
                                        value = $continuation.L$1;
                                        this = $continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v2 = $result;
lbl35:
                                        // 2 sources

                                        if (!((Boolean)v2).booleanValue()) {
                                            throw (Throwable)new AbortFlowException(this);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        };
                        this.L$0 = $this$flow;
                        this.L$1 = $this$collectWhile$iv;
                        this.L$2 = collector$iv;
                        this.label = 1;
                        Object object2 = $this$collectWhile$iv.collect(collector$iv, var4_7);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        Object object2;
                        transformWhile$1$invokeSuspend$$inlined$collectWhile$1 collector$iv = this.L$2;
                        Flow $this$collectWhile$iv = (Flow)this.L$1;
                        FlowCollector $this$flow = (FlowCollector)this.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            object2 = $result;
                            return Unit.INSTANCE;
                        }
                        catch (AbortFlowException e$iv) {
                            FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$this_transformWhile = flow;
                this.$transform = function3;
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector flowCollector = function2.p$ = (FlowCollector)value;
                return function2;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object collectWhile(@NotNull Flow<? extends T> $this$collectWhile, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof collectWhile.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                /* synthetic */ Object result;
                int label;
                Object L$0;
                Object L$1;
                Object L$2;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.collectWhile(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $i$f$collectWhile = 0;
                collector = new FlowCollector<T>(predicate){
                    final /* synthetic */ Function2 $predicate;

                    /*
                     * Unable to fully structure code
                     * Could not resolve type clashes
                     */
                    @Nullable
                    public Object emit(T value, @NotNull Continuation<? super Unit> $completion) {
                        if (!($completion instanceof collectWhile.collector.emit.1)) ** GOTO lbl-1000
                        var4_3 = $completion;
                        if ((var4_3.label & -2147483648) != 0) {
                            var4_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                /* synthetic */ Object result;
                                int label;
                                final /* synthetic */ collectWhile.collector.1 this$0;
                                Object L$0;
                                Object L$1;

                                @Nullable
                                public final Object invokeSuspend(@NotNull Object $result) {
                                    this.result = $result;
                                    this.label |= Integer.MIN_VALUE;
                                    return this.this$0.emit(null, this);
                                }
                                {
                                    this.this$0 = var1_1;
                                    super(continuation);
                                }
                            };
                        }
                        $result = $continuation.result;
                        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                            case 0: {
                                ResultKt.throwOnFailure($result);
                                $continuation.L$0 = this;
                                $continuation.L$1 = value /* !! */ ;
                                $continuation.label = 1;
                                v0 = this.$predicate.invoke(value /* !! */ , $continuation);
                                if (v0 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl24
                            }
                            case 1: {
                                value /* !! */  = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v0 = $result;
lbl24:
                                // 2 sources

                                if (!((Boolean)v0).booleanValue()) {
                                    throw (Throwable)new AbortFlowException(this);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    @Nullable
                    public Object emit$$forInline(Object object, @NotNull Continuation continuation) {
                        void value;
                        InlineMarker.mark(4);
                        new /* invalid duplicate definition of identical inner class */;
                        InlineMarker.mark(5);
                        if (!((Boolean)this.$predicate.invoke(value, continuation)).booleanValue()) {
                            throw (Throwable)new AbortFlowException(this);
                        }
                        return Unit.INSTANCE;
                    }
                    {
                        this.$predicate = $captured_local_variable$0;
                    }
                };
                $continuation.L$0 = $this$collectWhile;
                $continuation.L$1 = predicate;
                $continuation.L$2 = collector;
                $continuation.label = 1;
                v0 = $this$collectWhile.collect(collector, $continuation);
                ** if (v0 != var8_5) goto lbl23
lbl22:
                // 1 sources

                return var8_5;
lbl23:
                // 1 sources

                ** GOTO lbl35
            }
            case 1: {
                collector = $continuation.L$2;
                predicate = (Function2)$continuation.L$1;
                $this$collectWhile = (Flow)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (AbortFlowException e) {
                    FlowExceptions_commonKt.checkOwnership(e, collector);
                }
lbl35:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    private static final Object collectWhile$$forInline(@NotNull Flow $this$collectWhile, @NotNull Function2 predicate, @NotNull Continuation continuation) {
        int $i$f$collectWhile = 0;
        FlowCollector collector2 = new /* invalid duplicate definition of identical inner class */;
        try {
            FlowCollector flowCollector = collector2;
            InlineMarker.mark(0);
            $this$collectWhile.collect(flowCollector, continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
        }
        catch (AbortFlowException e) {
            FlowExceptions_commonKt.checkOwnership(e, collector2);
        }
        return Unit.INSTANCE;
    }
}

