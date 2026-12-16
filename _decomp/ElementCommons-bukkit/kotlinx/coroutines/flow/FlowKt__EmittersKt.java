/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines.flow;

import kotlin.BuilderInference;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onEmpty$;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$transform$1$invokeSuspend$;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$unsafeTransform$;
import kotlinx.coroutines.flow.ThrowingCollector;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001as\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032D\u0010\u0004\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\u0015\u0012\u0013\u0018\u00010\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u00a2\u0006\u0002\b\f2\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\b\r\u0010\u000e\u001aj\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0010\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102D\u0010\u0004\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\u0015\u0012\u0013\u0018\u00010\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u00a2\u0006\u0002\b\f\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011\u001aS\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0010\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102-\u0010\u0004\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0013\u00a2\u0006\u0002\b\f\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014\u001aS\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0010\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102-\u0010\u0004\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0013\u00a2\u0006\u0002\b\f\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014\u001as\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0010\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0017*\b\u0012\u0004\u0012\u0002H\u00020\u00102D\b\u0005\u0010\u0016\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u0003\u0012\u0013\u0012\u0011H\u0002\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u00a2\u0006\u0002\b\fH\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011\u001as\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00170\u0010\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0017*\b\u0012\u0004\u0012\u0002H\u00020\u00102D\b\u0005\u0010\u0016\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u0003\u0012\u0013\u0012\u0011H\u0002\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u00a2\u0006\u0002\b\fH\u0081\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001a"}, d2={"invokeSafely", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "action", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "invokeSafely$FlowKt__EmittersKt", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCompletion", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "onEmpty", "Lkotlin/Function2;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "onStart", "transform", "R", "value", "unsafeTransform", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__EmittersKt {
    @NotNull
    public static final <T, R> Flow<R> transform(@NotNull Flow<? extends T> $this$transform, @BuilderInference @NotNull Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> transform2) {
        int $i$f$transform = 0;
        return FlowKt.flow(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>($this$transform, transform2, null){
            private FlowCollector p$;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ Flow $this_transform;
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
                        void $this$collect$iv;
                        ResultKt.throwOnFailure($result);
                        FlowCollector $this$flow = this.p$;
                        Flow flow = this.$this_transform;
                        transform.1 var4_7 = this;
                        boolean $i$f$collect = false;
                        this.L$0 = $this$flow;
                        this.L$1 = $this$collect$iv;
                        this.label = 1;
                        Object object2 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>(this, $this$flow){
                            final /* synthetic */ transform.1 this$0;
                            final /* synthetic */ FlowCollector $this_flow$inlined;
                            {
                                this.this$0 = var1_1;
                                this.$this_flow$inlined = flowCollector;
                            }

                            @Nullable
                            public Object emit(Object value, @NotNull Continuation $completion) {
                                Continuation continuation = $completion;
                                Object value2 = value;
                                boolean bl = false;
                                return this.this$0.$transform.invoke(this.$this_flow$inlined, value2, $completion);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            @Nullable
                            public Object emit$$forInline(Object object, @NotNull Continuation continuation) {
                                void value;
                                InlineMarker.mark(4);
                                new ContinuationImpl(this, continuation){
                                    /* synthetic */ Object result;
                                    int label;
                                    final /* synthetic */ transform$1$invokeSuspend$$inlined$collect$1 this$0;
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
                                InlineMarker.mark(5);
                                Continuation continuation2 = continuation;
                                void value2 = value;
                                boolean bl = false;
                                return this.this$0.$transform.invoke(this.$this_flow$inlined, value2, continuation);
                            }
                        }, var4_7);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        Flow $this$collect$iv = (Flow)this.L$1;
                        FlowCollector $this$flow = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public final Object invokeSuspend$$forInline(@NotNull Object $result) {
                void $this$collect$iv;
                FlowCollector $this$flow = this.p$;
                Flow flow = this.$this_transform;
                transform.1 var4_4 = this;
                boolean $i$f$collect = false;
                FlowCollector flowCollector = new /* invalid duplicate definition of identical inner class */;
                InlineMarker.mark(0);
                $this$collect$iv.collect(flowCollector, var4_4);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
            {
                this.$this_transform = flow;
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

    @PublishedApi
    @NotNull
    public static final <T, R> Flow<R> unsafeTransform(@NotNull Flow<? extends T> $this$unsafeTransform, @BuilderInference @NotNull Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> transform2) {
        int $i$f$unsafeTransform = 0;
        boolean $i$f$unsafeFlow = false;
        return new Flow<R>($this$unsafeTransform, transform2){
            final /* synthetic */ Flow $this_unsafeTransform$inlined;
            final /* synthetic */ Function3 $transform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.$transform$inlined = function3;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector2, @NotNull Continuation $completion) {
                void $this$collect$iv;
                Continuation continuation = $completion;
                FlowCollector $receiver = collector2;
                boolean bl = false;
                Flow flow = this.$this_unsafeTransform$inlined;
                Continuation continuation2 = $completion;
                boolean $i$f$collect = false;
                Object object = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>($receiver, this){
                    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                    final /* synthetic */ unsafeTransform$$inlined$unsafeFlow$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.this$0 = var2_2;
                    }

                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        Continuation continuation = $completion;
                        Object value2 = value;
                        boolean bl = false;
                        return this.this$0.$transform$inlined.invoke(this.$this_unsafeFlow$inlined, value2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    @Nullable
                    public Object emit$$forInline(Object object, @NotNull Continuation continuation) {
                        void value;
                        InlineMarker.mark(4);
                        new ContinuationImpl(this, continuation){
                            /* synthetic */ Object result;
                            int label;
                            final /* synthetic */ unsafeTransform$$inlined$unsafeFlow$1$lambda$1 this$0;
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
                        InlineMarker.mark(5);
                        Continuation continuation2 = continuation;
                        void value2 = value;
                        boolean bl = false;
                        return this.this$0.$transform$inlined.invoke(this.$this_unsafeFlow$inlined, value2, continuation);
                    }
                }, continuation2);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect$$forInline(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                void $this$collect$iv;
                void collector2;
                InlineMarker.mark(4);
                new ContinuationImpl(this, continuation){
                    /* synthetic */ Object result;
                    int label;
                    final /* synthetic */ unsafeTransform$$inlined$unsafeFlow$1 this$0;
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
                InlineMarker.mark(5);
                Continuation continuation2 = continuation;
                void $receiver = collector2;
                boolean bl = false;
                Flow flow = this.$this_unsafeTransform$inlined;
                Continuation continuation3 = continuation;
                boolean $i$f$collect = false;
                FlowCollector flowCollector2 = new /* invalid duplicate definition of identical inner class */;
                InlineMarker.mark(0);
                $this$collect$iv.collect(flowCollector2, continuation3);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
        };
    }

    @NotNull
    public static final <T> Flow<T> onStart(@NotNull Flow<? extends T> $this$onStart, @NotNull Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> action) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$onStart, action){
            final /* synthetic */ Flow $this_onStart$inlined;
            final /* synthetic */ Function2 $action$inlined;
            {
                this.$this_onStart$inlined = flow;
                this.$action$inlined = function2;
            }

            /*
             * WARNING - Removed try catching itself - possible behaviour change.
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof onStart$$inlined$unsafeFlow$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ onStart$$inlined$unsafeFlow$1 this$0;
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
                        $i$a$-unsafeFlow-FlowKt__EmittersKt$onStart$1 = false;
                        var9_11 = $continuation;
                        var10_13 = $receiver;
                        $i$f$currentCoroutineContext = false;
                        var13_16 = var12_15 = $continuation.getContext();
                        var14_17 = var10_13;
                        safeCollector = new SafeCollector<T>(var14_17, var13_16);
                        $continuation.L$0 = this;
                        $continuation.L$1 = collector;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = $receiver;
                        $continuation.L$4 = safeCollector;
                        $continuation.label = 1;
                        InlineMarker.mark(6);
                        v0 = this.$action$inlined.invoke(safeCollector, $continuation);
                        InlineMarker.mark(7);
                        v1 = v0;
                        if (v0 == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl52
                    }
                    case 1: {
                        safeCollector = (SafeCollector<T>)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            v1 = $result;
                        }
                        catch (Throwable var9_12) {
                            throw var9_12;
                        }
                        finally {
                            safeCollector.releaseIntercepted();
                        }
lbl52:
                        // 2 sources

                        $continuation.L$0 = this;
                        $continuation.L$1 = collector;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = $receiver;
                        $continuation.L$4 = safeCollector;
                        $continuation.label = 2;
                        v2 = this.$this_onStart$inlined.collect($receiver, $continuation);
                        if (v2 == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl71
                    }
                    case 2: {
                        safeCollector = (SafeCollector)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl71:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public static final <T> Flow<T> onCompletion(@NotNull Flow<? extends T> $this$onCompletion, @NotNull Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> action) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$onCompletion, action){
            final /* synthetic */ Flow $this_onCompletion$inlined;
            final /* synthetic */ Function3 $action$inlined;
            {
                this.$this_onCompletion$inlined = flow;
                this.$action$inlined = function3;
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
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof onCompletion$$inlined$unsafeFlow$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ onCompletion$$inlined$unsafeFlow$1 this$0;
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
                        $i$a$-unsafeFlow-FlowKt__EmittersKt$onCompletion$1 = false;
                        try {
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.label = 1;
                            v0 = this.$this_onCompletion$inlined.collect($receiver, $continuation);
                        }
                        catch (Throwable e) {
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = e;
                            $continuation.label = 2;
                            v1 = FlowKt__EmittersKt.invokeSafely$FlowKt__EmittersKt(new ThrowingCollector(e), this.$action$inlined, e, $continuation);
                            v2 = v1;
                            if (v1 != var5_5) throw e;
                            return var5_5;
                        }
                        v3 = v0;
                        if (v0 == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl57
                    }
                    case 1: {
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        {
                            ResultKt.throwOnFailure($result);
                            v3 = $result;
                            ** break;
                        }
                    }
                    case 2: {
                        e = (Throwable)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
                        throw e;
                    }
lbl57:
                    // 2 sources

                    var10_16 = $continuation;
                    var11_18 = $receiver;
                    $i$f$currentCoroutineContext = false;
                    var14_21 = var13_20 = $continuation.getContext();
                    var15_22 = var11_18;
                    sc = new SafeCollector<T>(var15_22, var14_21);
                    $continuation.L$0 = this;
                    $continuation.L$1 = collector;
                    $continuation.L$2 = continuation;
                    $continuation.L$3 = $receiver;
                    $continuation.L$4 = sc;
                    $continuation.label = 3;
                    InlineMarker.mark(6);
                    v4 = this.$action$inlined.invoke(sc, null, $continuation);
                    InlineMarker.mark(7);
                    v5 = v4;
                    if (v4 != var5_5) return Unit.INSTANCE;
                    return var5_5;
                    case 3: {
                        sc = (SafeCollector<T>)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ** try [egrp 3[TRYBLOCK] [3 : 472->481)] { 
lbl87:
                        // 1 sources

                        ResultKt.throwOnFailure($result);
                        v5 = $result;
                        return Unit.INSTANCE;
lbl91:
                        // 1 sources

                        finally {
                            sc.releaseIntercepted();
                        }
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public static final <T> Flow<T> onEmpty(@NotNull Flow<? extends T> $this$onEmpty, @NotNull Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> action) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$onEmpty, action){
            final /* synthetic */ Flow $this_onEmpty$inlined;
            final /* synthetic */ Function2 $action$inlined;
            {
                this.$this_onEmpty$inlined = flow;
                this.$action$inlined = function2;
            }

            /*
             * WARNING - Removed try catching itself - possible behaviour change.
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof onEmpty$$inlined$unsafeFlow$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ onEmpty$$inlined$unsafeFlow$1 this$0;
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
                        $i$a$-unsafeFlow-FlowKt__EmittersKt$onEmpty$1 = false;
                        var9_11 = new Ref.BooleanRef();
                        var9_11.element = true;
                        var10_13 = this.$this_onEmpty$inlined;
                        var11_14 = $continuation;
                        $i$f$collect = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = collector;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = $receiver;
                        $continuation.L$4 = isEmpty;
                        $continuation.L$5 = $this$collect$iv;
                        $continuation.label = 1;
                        v0 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>($receiver, isEmpty){
                            final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                            final /* synthetic */ Ref.BooleanRef $isEmpty$inlined;
                            {
                                this.$this_unsafeFlow$inlined = flowCollector;
                                this.$isEmpty$inlined = booleanRef;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            @Nullable
                            public Object emit(Object object, @NotNull Continuation $completion) {
                                void value;
                                Continuation continuation = $completion;
                                void it = value;
                                boolean bl = false;
                                this.$isEmpty$inlined.element = false;
                                Object object2 = this.$this_unsafeFlow$inlined.emit(it, $completion);
                                if (object2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    return object2;
                                }
                                return Unit.INSTANCE;
                            }
                        }, var11_14);
                        if (v0 == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl40
                    }
                    case 1: {
                        $this$collect$iv = (Flow)$continuation.L$5;
                        isEmpty = (Ref.BooleanRef)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl40:
                        // 2 sources

                        if (isEmpty.element) {
                            var11_14 = $continuation;
                            var13_17 = $receiver;
                            $i$f$currentCoroutineContext = false;
                            var15_19 = var14_18 = $continuation.getContext();
                            var16_20 = var13_17;
                            collector = new SafeCollector<T>(var16_20, var15_19);
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = isEmpty;
                            $continuation.L$5 = collector;
                            $continuation.label = 2;
                            InlineMarker.mark(6);
                            v1 = this.$action$inlined.invoke(collector, $continuation);
                            InlineMarker.mark(7);
                            v2 = v1;
                            if (v1 == var5_5) {
                                return var5_5;
                            }
                        }
                        ** GOTO lbl80
                    }
                    case 2: {
                        collector = (SafeCollector<T>)$continuation.L$5;
                        isEmpty = (Ref.BooleanRef)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            v2 = $result;
                        }
                        catch (Throwable var11_15) {
                            throw var11_15;
                        }
                        finally {
                            collector.releaseIntercepted();
                        }
lbl80:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    static final /* synthetic */ <T> Object invokeSafely$FlowKt__EmittersKt(@NotNull FlowCollector<? super T> $this$invokeSafely, @NotNull Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> action, @Nullable Throwable cause, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof invokeSafely.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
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
                    return FlowKt__EmittersKt.invokeSafely$FlowKt__EmittersKt(null, null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $continuation.L$0 = $this$invokeSafely;
                $continuation.L$1 = action;
                $continuation.L$2 = cause;
                $continuation.label = 1;
                v0 = action.invoke($this$invokeSafely, cause, $continuation);
                ** if (v0 != var9_6) goto lbl21
lbl20:
                // 1 sources

                return var9_6;
lbl21:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                cause = (Throwable)$continuation.L$2;
                action = (Function3)$continuation.L$1;
                $this$invokeSafely = (FlowCollector)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (Throwable e) {
                    if (cause != null && cause != e) {
                        $this$addSuppressedThrowable$iv = e;
                        $i$f$addSuppressedThrowable = false;
                        ExceptionsKt.addSuppressed($this$addSuppressedThrowable$iv, cause);
                    }
                    throw e;
                }
lbl37:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

