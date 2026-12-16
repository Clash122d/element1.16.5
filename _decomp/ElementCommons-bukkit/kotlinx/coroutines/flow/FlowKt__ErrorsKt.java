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
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000v\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ah\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012B\u0010\u0003\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004\u00a2\u0006\u0002\b\r\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000e\u001a1\u0010\u000f\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011\u001a\u0019\u0010\u0012\u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u00a2\u0006\u0002\b\u0016\u001a\u001b\u0010\u0017\u001a\u00020\u0013*\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0002\b\u0019\u001aB\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001dH\u0007\u001a>\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001dH\u0007\u001ac\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020!23\b\u0002\u0010\u001c\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\"\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010#\u001a}\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012W\u0010\u001c\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110!\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\n\u0012\u0006\u0012\u0004\u0018\u00010\f0%\u00a2\u0006\u0002\b\r\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010'*\\\b\u0007\u0010(\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001d2\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u001dB6\b)\u0012\n\b*\u0012\u0006\b\n0+8,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u001c\b/\u0012\u0018\b\u000bB\u0014\b0\u0012\u0006\b1\u0012\u0002\b\f\u0012\b\b2\u0012\u0004\b\b(3\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u00064"}, d2={"catch", "Lkotlinx/coroutines/flow/Flow;", "T", "action", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "catchImpl", "collector", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCancellationCause", "", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "isCancellationCause$FlowKt__ErrorsKt", "isSameExceptionAs", "other", "isSameExceptionAs$FlowKt__ErrorsKt", "onErrorCollect", "fallback", "predicate", "Lkotlin/Function1;", "retry", "retries", "", "", "Lkotlin/Function2;", "(Lkotlinx/coroutines/flow/Flow;JLkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "retryWhen", "Lkotlin/Function4;", "attempt", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "ExceptionPredicate", "Lkotlin/Deprecated;", "level", "Lkotlin/DeprecationLevel;", "ERROR", "message", "Use (Throwable) -> Boolean functional type", "replaceWith", "Lkotlin/ReplaceWith;", "imports", "expression", "(Throwable) -> Boolean", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__ErrorsKt {
    @NotNull
    public static final <T> Flow<T> catch(@NotNull Flow<? extends T> $this$catch, @NotNull Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> action) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$catch, action){
            final /* synthetic */ Flow $this_catch$inlined;
            final /* synthetic */ Function3 $action$inlined;
            {
                this.$this_catch$inlined = flow;
                this.$action$inlined = function3;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof catch$$inlined$unsafeFlow$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ catch$$inlined$unsafeFlow$1 this$0;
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
                        $i$a$-unsafeFlow-FlowKt__ErrorsKt$catch$1 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = collector;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = $receiver;
                        $continuation.label = 1;
                        v0 = FlowKt.catchImpl(this.$this_catch$inlined, $receiver, $continuation);
                        if (v0 == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl31
                    }
                    case 1: {
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl31:
                        // 2 sources

                        if ((exception = (Throwable)v0) != null) {
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.L$4 = exception;
                            $continuation.label = 2;
                            InlineMarker.mark(6);
                            v1 = this.$action$inlined.invoke($receiver, exception, $continuation);
                            InlineMarker.mark(7);
                            v2 = v1;
                            if (v1 == var5_5) {
                                return var5_5;
                            }
                        }
                        ** GOTO lbl54
                    }
                    case 2: {
                        exception = (Throwable)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v2 = $result;
lbl54:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Use (Throwable) -> Boolean functional type", replaceWith=@ReplaceWith(imports={}, expression="(Throwable) -> Boolean"))
    public static /* synthetic */ void ExceptionPredicate$annotations() {
    }

    @Deprecated(level=DeprecationLevel.ERROR, message="Use catch { e -> if (predicate(e)) emitAll(fallback) else throw e }", replaceWith=@ReplaceWith(imports={}, expression="catch { e -> if (predicate(e)) emitAll(fallback) else throw e }"))
    @NotNull
    public static final <T> Flow<T> onErrorCollect(@NotNull Flow<? extends T> $this$onErrorCollect, @NotNull Flow<? extends T> fallback, @NotNull Function1<? super Throwable, Boolean> predicate) {
        return FlowKt.catch($this$onErrorCollect, new Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object>(predicate, fallback, null){
            private FlowCollector p$;
            private Throwable p$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            final /* synthetic */ Function1 $predicate;
            final /* synthetic */ Flow $fallback;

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
                        void flow$iv;
                        void $this$emitAll$iv;
                        ResultKt.throwOnFailure($result);
                        FlowCollector $this$catch = this.p$;
                        Throwable e = this.p$0;
                        if (!((Boolean)this.$predicate.invoke(e)).booleanValue()) {
                            throw e;
                        }
                        FlowCollector flowCollector = $this$catch;
                        Flow flow = this.$fallback;
                        onErrorCollect.2 var6_11 = this;
                        boolean $i$f$emitAll = false;
                        this.L$0 = $this$catch;
                        this.L$1 = e;
                        this.L$2 = $this$emitAll$iv;
                        this.L$3 = flow$iv;
                        this.label = 1;
                        Object object2 = flow$iv.collect($this$emitAll$iv, var6_11);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        Flow flow$iv = (Flow)this.L$3;
                        FlowCollector $this$emitAll$iv = (FlowCollector)this.L$2;
                        Throwable e = (Throwable)this.L$1;
                        FlowCollector $this$catch = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$predicate = function1;
                this.$fallback = flow;
                super(3, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull FlowCollector<? super T> $this$create, @NotNull Throwable e, @NotNull Continuation<? super Unit> continuation) {
                Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector<? super T> flowCollector = function3.p$ = $this$create;
                Throwable throwable = function3.p$0 = e;
                return function3;
            }

            public final Object invoke(Object object, Object object2, Object object3) {
                return (this.create((FlowCollector)object, (Throwable)object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    public static /* synthetic */ Flow onErrorCollect$default(Flow flow, Flow flow2, Function1 function1, int n, Object object) {
        if ((n & 2) != 0) {
            function1 = onErrorCollect.1.INSTANCE;
        }
        return FlowKt.onErrorCollect(flow, flow2, function1);
    }

    @NotNull
    public static final <T> Flow<T> retry(@NotNull Flow<? extends T> $this$retry, long retries, @NotNull Function2<? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        boolean bl = retries > 0L;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "Expected positive amount of retries, but had " + retries;
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
        return FlowKt.retryWhen($this$retry, new Function4<FlowCollector<? super T>, Throwable, Long, Continuation<? super Boolean>, Object>(retries, predicate, null){
            private FlowCollector p$;
            private Throwable p$0;
            private long p$1;
            Object L$0;
            Object L$1;
            long J$0;
            int label;
            final /* synthetic */ long $retries;
            final /* synthetic */ Function2 $predicate;

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        $this$retryWhen = this.p$;
                        cause = this.p$0;
                        attempt = this.p$1;
                        if (attempt >= this.$retries) ** GOTO lbl-1000
                        this.L$0 = $this$retryWhen;
                        this.L$1 = cause;
                        this.J$0 = attempt;
                        this.label = 1;
                        v0 = this.$predicate.invoke(cause, this);
                        if (v0 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl23
                    }
                    case 1: {
                        attempt = this.J$0;
                        cause = (Throwable)this.L$1;
                        $this$retryWhen = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl23:
                        // 2 sources

                        if (((Boolean)v0).booleanValue()) {
                            v1 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v1 = false;
                        }
                        return Boxing.boxBoolean(v1);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$retries = l;
                this.$predicate = function2;
                super(4, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull FlowCollector<? super T> $this$create, @NotNull Throwable cause, long attempt, @NotNull Continuation<? super Boolean> continuation) {
                Function4<FlowCollector<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> function4 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector<? super T> flowCollector = function4.p$ = $this$create;
                Throwable throwable = function4.p$0 = cause;
                long l = function4.p$1 = attempt;
                return function4;
            }

            public final Object invoke(Object object, Object object2, Object object3, Object object4) {
                return (this.create((FlowCollector)object, (Throwable)object2, ((Number)object3).longValue(), (Continuation)object4)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    public static /* synthetic */ Flow retry$default(Flow flow, long l, Function2 function2, int n, Object object) {
        if ((n & 1) != 0) {
            l = Long.MAX_VALUE;
        }
        if ((n & 2) != 0) {
            function2 = new Function2<Throwable, Continuation<? super Boolean>, Object>(null){
                private Throwable p$0;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure($result);
                            Throwable it = this.p$0;
                            return Boxing.boxBoolean(true);
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                @NotNull
                public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                    Function2<Throwable, Continuation<? super Boolean>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                    Throwable throwable = function2.p$0 = (Throwable)value;
                    return function2;
                }

                public final Object invoke(Object object, Object object2) {
                    return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
                }
            };
        }
        return FlowKt.retry(flow, l, function2);
    }

    @Deprecated(level=DeprecationLevel.HIDDEN, message="binary compatibility with retries: Int preview version")
    @FlowPreview
    @NotNull
    public static final /* synthetic */ <T> Flow<T> retry(@NotNull Flow<? extends T> $this$retry, int retries, @NotNull Function1<? super Throwable, Boolean> predicate) {
        boolean bl = retries > 0;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "Expected positive amount of retries, but had " + retries;
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
        return FlowKt.retryWhen($this$retry, new Function4<FlowCollector<? super T>, Throwable, Long, Continuation<? super Boolean>, Object>(retries, predicate, null){
            private FlowCollector p$;
            private Throwable p$0;
            private long p$1;
            int label;
            final /* synthetic */ int $retries;
            final /* synthetic */ Function1 $predicate;

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        FlowCollector $this$retryWhen = this.p$;
                        Throwable cause = this.p$0;
                        long attempt = this.p$1;
                        return Boxing.boxBoolean((Boolean)this.$predicate.invoke(cause) != false && attempt < (long)this.$retries);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$retries = n;
                this.$predicate = function1;
                super(4, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull FlowCollector<? super T> $this$create, @NotNull Throwable cause, long attempt, @NotNull Continuation<? super Boolean> continuation) {
                Function4<FlowCollector<? super T>, Throwable, Long, Continuation<? super Boolean>, Object> function4 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector<? super T> flowCollector = function4.p$ = $this$create;
                Throwable throwable = function4.p$0 = cause;
                long l = function4.p$1 = attempt;
                return function4;
            }

            public final Object invoke(Object object, Object object2, Object object3, Object object4) {
                return (this.create((FlowCollector)object, (Throwable)object2, ((Number)object3).longValue(), (Continuation)object4)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    public static /* synthetic */ Flow retry$default(Flow flow, int n, Function1 function1, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = Integer.MAX_VALUE;
        }
        if ((n2 & 2) != 0) {
            function1 = retry.4.INSTANCE;
        }
        return FlowKt.retry(flow, n, function1);
    }

    @NotNull
    public static final <T> Flow<T> retryWhen(@NotNull Flow<? extends T> $this$retryWhen, @NotNull Function4<? super FlowCollector<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$retryWhen, predicate){
            final /* synthetic */ Flow $this_retryWhen$inlined;
            final /* synthetic */ Function4 $predicate$inlined;
            {
                this.$this_retryWhen$inlined = flow;
                this.$predicate$inlined = function4;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof retryWhen$$inlined$unsafeFlow$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ retryWhen$$inlined$unsafeFlow$1 this$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        long J$0;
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
                        $i$a$-unsafeFlow-FlowKt__ErrorsKt$retryWhen$1 = false;
                        attempt = 0L;
                        shallRetry = 0;
                        while (true) {
                            shallRetry = 0;
                            $continuation.L$0 = this;
                            $continuation.L$1 = collector;
                            $continuation.L$2 = continuation;
                            $continuation.L$3 = $receiver;
                            $continuation.J$0 = attempt;
                            $continuation.I$0 = shallRetry;
                            $continuation.label = 1;
                            v0 = FlowKt.catchImpl(this.$this_retryWhen$inlined, $receiver, $continuation);
                            if (v0 == var5_5) {
                                return var5_5;
                            }
                            ** GOTO lbl39
                            break;
                        }
                    }
                    case 1: {
                        shallRetry = $continuation.I$0;
                        attempt = $continuation.J$0;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl39:
                        // 2 sources

                        if ((cause = (Throwable)v0) == null) ** GOTO lbl70
                        v1 = Boxing.boxLong(attempt);
                        $continuation.L$0 = this;
                        $continuation.L$1 = collector;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = $receiver;
                        $continuation.J$0 = attempt;
                        $continuation.L$4 = cause;
                        $continuation.label = 2;
                        InlineMarker.mark(6);
                        v2 = this.$predicate$inlined.invoke($receiver, cause, v1, $continuation);
                        InlineMarker.mark(7);
                        v3 = v2;
                        if (v2 == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl64
                    }
                    case 2: {
                        cause = (Throwable)$continuation.L$4;
                        attempt = $continuation.J$0;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v3 = $result;
lbl64:
                        // 2 sources

                        if (((Boolean)v3).booleanValue()) {
                            shallRetry = 1;
                            var13_12 = attempt;
                            attempt = var13_12 + 1L;
                        } else {
                            throw cause;
                        }
lbl70:
                        // 2 sources

                        if (shallRetry != 0) ** continue;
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
    public static final <T> Object catchImpl(@NotNull Flow<? extends T> $this$catchImpl, @NotNull FlowCollector<? super T> collector, @NotNull Continuation<? super Throwable> $completion) {
        if (!($completion instanceof catchImpl.1)) ** GOTO lbl-1000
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
                Object L$3;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.catchImpl(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                var3_6 = new Ref.ObjectRef<T>();
                var3_6.element = null;
                $this$collect$iv = $this$catchImpl;
                $i$f$collect = false;
                $continuation.L$0 = $this$catchImpl;
                $continuation.L$1 = collector;
                $continuation.L$2 = fromDownstream;
                $continuation.L$3 = $this$collect$iv;
                $continuation.label = 1;
                v0 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>(collector, fromDownstream){
                    final /* synthetic */ FlowCollector $collector$inlined;
                    final /* synthetic */ Ref.ObjectRef $fromDownstream$inlined;
                    {
                        this.$collector$inlined = flowCollector;
                        this.$fromDownstream$inlined = objectRef;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof catchImpl$$inlined$collect$1$1)) ** GOTO lbl-1000
                        var3_3 = $completion;
                        if ((var3_3.label & -2147483648) != 0) {
                            var3_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                /* synthetic */ Object result;
                                int label;
                                final /* synthetic */ catchImpl$$inlined$collect$1 this$0;
                                Object L$0;
                                Object L$1;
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
                                it = value;
                                $i$a$-collect-FlowKt__ErrorsKt$catchImpl$2 = false;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = it;
                                $continuation.label = 1;
                                v0 = this.$collector$inlined.emit(it, $continuation);
                                ** if (v0 != var5_5) goto lbl25
lbl24:
                                // 1 sources

                                return var5_5;
lbl25:
                                // 1 sources

                                ** GOTO lbl39
                            }
                            case 1: {
                                it = $continuation.L$3;
                                continuation = (Continuation)$continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                try {
                                    ResultKt.throwOnFailure($result);
                                    v0 = $result;
                                }
                                catch (Throwable e) {
                                    this.$fromDownstream$inlined.element = e;
                                    throw e;
                                }
lbl39:
                                // 2 sources

                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }, $continuation);
                ** if (v0 != var8_5) goto lbl26
lbl25:
                // 1 sources

                return var8_5;
lbl26:
                // 1 sources

                ** GOTO lbl41
            }
            case 1: {
                $this$collect$iv = (Flow)$continuation.L$3;
                fromDownstream = (Ref.ObjectRef)$continuation.L$2;
                collector = (FlowCollector)$continuation.L$1;
                $this$catchImpl = (Flow)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (Throwable e) {
                    if (FlowKt__ErrorsKt.isSameExceptionAs$FlowKt__ErrorsKt(e, (Throwable)fromDownstream.element) || FlowKt__ErrorsKt.isCancellationCause$FlowKt__ErrorsKt(e, $continuation.getContext())) {
                        throw e;
                    }
                    return e;
                }
lbl41:
                // 2 sources

                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final boolean isCancellationCause$FlowKt__ErrorsKt(Throwable $this$isCancellationCause, CoroutineContext coroutineContext) {
        Job job = (Job)coroutineContext.get(Job.Key);
        if (job == null || !job.isCancelled()) {
            return false;
        }
        return FlowKt__ErrorsKt.isSameExceptionAs$FlowKt__ErrorsKt($this$isCancellationCause, job.getCancellationException());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final boolean isSameExceptionAs$FlowKt__ErrorsKt(Throwable $this$isSameExceptionAs, Throwable other) {
        if (other == null) return false;
        boolean $i$f$unwrap = false;
        $i$f$unwrap = false;
        if (!Intrinsics.areEqual(!DebugKt.getRECOVER_STACK_TRACES() ? other : StackTraceRecoveryKt.unwrapImpl(other), !DebugKt.getRECOVER_STACK_TRACES() ? $this$isSameExceptionAs : StackTraceRecoveryKt.unwrapImpl($this$isSameExceptionAs))) return false;
        return true;
    }
}

