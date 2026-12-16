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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__CollectKt;
import kotlinx.coroutines.flow.internal.NopCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0019\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0003\u001aV\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u000223\b\u0004\u0010\u0005\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u0004\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006H\u0086H\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\f\u001ak\u0010\r\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00022H\b\u0004\u0010\u0005\u001aB\b\u0001\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u0011H\u0004\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000eH\u0086H\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011\u001aT\u0010\u0012\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u000221\u0010\u0005\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u0004\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0006H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\f\u001a/\u0010\u0013\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0002H\u0087H\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016\u001a\u001e\u0010\u0017\u001a\u00020\u0018\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00022\u0006\u0010\u0019\u001a\u00020\u001a\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001b"}, d2={"collect", "", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "action", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectIndexed", "Lkotlin/Function3;", "", "index", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectLatest", "emitAll", "Lkotlinx/coroutines/flow/FlowCollector;", "flow", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchIn", "Lkotlinx/coroutines/Job;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__CollectKt {
    @Nullable
    public static final Object collect(@NotNull Flow<?> $this$collect, @NotNull Continuation<? super Unit> $completion) {
        Object object = $this$collect.collect(NopCollector.INSTANCE, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public static final <T> Job launchIn(@NotNull Flow<? extends T> $this$launchIn, @NotNull CoroutineScope scope) {
        return BuildersKt.launch$default(scope, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>($this$launchIn, null){
            private CoroutineScope p$;
            Object L$0;
            int label;
            final /* synthetic */ Flow $this_launchIn;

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
                        CoroutineScope $this$launch = this.p$;
                        this.L$0 = $this$launch;
                        this.label = 1;
                        Object object2 = FlowKt.collect(this.$this_launchIn, this);
                        if (object2 != object) return Unit.INSTANCE;
                        return object;
                    }
                    case 1: {
                        CoroutineScope $this$launch = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure($result);
                        Object object2 = $result;
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$this_launchIn = flow;
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> completion) {
                Function2<CoroutineScope, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                CoroutineScope coroutineScope = function2.p$ = (CoroutineScope)value;
                return function2;
            }

            public final Object invoke(Object object, Object object2) {
                return (this.create(object, (Continuation)object2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 3, null);
    }

    @Nullable
    public static final <T> Object collect(@NotNull Flow<? extends T> $this$collect, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> action, @NotNull Continuation<? super Unit> $completion) {
        int $i$f$collect = 0;
        Object object = $this$collect.collect(new FlowCollector<T>(action){
            final /* synthetic */ Function2 $action;

            @Nullable
            public Object emit(T value, @NotNull Continuation<? super Unit> $completion) {
                R r = this.$action.invoke(value, $completion);
                if (r == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return r;
                }
                return Unit.INSTANCE;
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
                    final /* synthetic */ collect.3 this$0;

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
                InlineMarker.mark(5);
                return this.$action.invoke(value, continuation);
            }
            {
                this.$action = $captured_local_variable$0;
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    private static final Object collect$$forInline(@NotNull Flow $this$collect, @NotNull Function2 action, @NotNull Continuation continuation) {
        int $i$f$collect = 0;
        FlowCollector flowCollector = new /* invalid duplicate definition of identical inner class */;
        InlineMarker.mark(0);
        Object object = $this$collect.collect(flowCollector, continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return object;
    }

    @Nullable
    public static final <T> Object collectIndexed(@NotNull Flow<? extends T> $this$collectIndexed, @NotNull Function3<? super Integer, ? super T, ? super Continuation<? super Unit>, ? extends Object> action, @NotNull Continuation<? super Unit> $completion) {
        int $i$f$collectIndexed = 0;
        Object object = $this$collectIndexed.collect(new FlowCollector<T>(action){
            private int index;
            final /* synthetic */ Function3 $action;

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object emit(T value, @NotNull Continuation<? super Unit> $completion) {
                void index$iv;
                int n = this.index;
                this.index = n + 1;
                boolean $i$f$checkIndexOverflow = false;
                if (index$iv < 0) {
                    throw (Throwable)new ArithmeticException("Index overflow has happened");
                }
                R r = this.$action.invoke(Boxing.boxInt(n), value, $completion);
                if (r == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return r;
                }
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object emit$$forInline(Object object, @NotNull Continuation continuation) {
                void value;
                void index$iv;
                InlineMarker.mark(4);
                new ContinuationImpl(this, continuation){
                    /* synthetic */ Object result;
                    int label;
                    final /* synthetic */ collectIndexed.2 this$0;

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
                InlineMarker.mark(5);
                int n = this.index;
                this.index = n + 1;
                boolean $i$f$checkIndexOverflow = false;
                if (index$iv < 0) {
                    throw (Throwable)new ArithmeticException("Index overflow has happened");
                }
                return this.$action.invoke(n, value, continuation);
            }
            {
                this.$action = $captured_local_variable$0;
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    private static final Object collectIndexed$$forInline(@NotNull Flow $this$collectIndexed, @NotNull Function3 action, @NotNull Continuation continuation) {
        int $i$f$collectIndexed = 0;
        FlowCollector flowCollector = new /* invalid duplicate definition of identical inner class */;
        InlineMarker.mark(0);
        Object object = $this$collectIndexed.collect(flowCollector, continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return object;
    }

    @Nullable
    public static final <T> Object collectLatest(@NotNull Flow<? extends T> $this$collectLatest, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> action, @NotNull Continuation<? super Unit> $completion) {
        Object object = FlowKt.collect(FlowKt.buffer$default(FlowKt.mapLatest($this$collectLatest, action), 0, null, 2, null), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @BuilderInference
    @Nullable
    public static final <T> Object emitAll(@NotNull FlowCollector<? super T> $this$emitAll, @NotNull Flow<? extends T> flow, @NotNull Continuation<? super Unit> $completion) {
        int $i$f$emitAll = 0;
        Object object = flow.collect($this$emitAll, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @BuilderInference
    @Nullable
    private static final Object emitAll$$forInline(@NotNull FlowCollector $this$emitAll, @NotNull Flow flow, @NotNull Continuation continuation) {
        int $i$f$emitAll = 0;
        InlineMarker.mark(0);
        Object object = flow.collect($this$emitAll, continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return object;
    }
}

