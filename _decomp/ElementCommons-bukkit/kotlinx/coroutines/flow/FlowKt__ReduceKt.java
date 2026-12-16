/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ReduceKt;
import kotlinx.coroutines.flow.FlowKt__ReduceKt$first$;
import kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$;
import kotlinx.coroutines.flow.FlowKt__ReduceKt$fold$;
import kotlinx.coroutines.flow.FlowKt__ReduceKt$reduce$;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.FlowExceptions_commonKt;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000,\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a!\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0003\u001aE\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0003\u001aG\u0010\n\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\t\u001ay\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\f*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u0006\u0010\r\u001a\u0002H\f2H\b\u0004\u0010\u000e\u001aB\b\u0001\u0012\u0013\u0012\u0011H\f\u00a2\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u0011H\u0001\u00a2\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\f0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000fH\u0086H\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014\u001as\u0010\u0015\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u0016\"\b\b\u0001\u0010\u0001*\u0002H\u0016*\b\u0012\u0004\u0012\u0002H\u00010\u00022F\u0010\u000e\u001aB\b\u0001\u0012\u0013\u0012\u0011H\u0016\u00a2\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u0011H\u0001\u00a2\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000fH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0018\u001a!\u0010\u0019\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0003\u001a#\u0010\u001a\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001b"}, d2={"first", "T", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "firstOrNull", "fold", "R", "initial", "operation", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "acc", "value", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reduce", "S", "accumulator", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "single", "singleOrNull", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__ReduceKt {
    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <S, T extends S> Object reduce(@NotNull Flow<? extends T> $this$reduce, @NotNull Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> operation, @NotNull Continuation<? super S> $completion) {
        if (!($completion instanceof reduce.1)) ** GOTO lbl-1000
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
                    return FlowKt.reduce(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                var3_6 = new Ref.ObjectRef<T>();
                var3_6.element = NullSurrogateKt.NULL;
                $this$collect$iv = $this$reduce;
                $i$f$collect = false;
                $continuation.L$0 = $this$reduce;
                $continuation.L$1 = operation;
                $continuation.L$2 = accumulator;
                $continuation.L$3 = $this$collect$iv;
                $continuation.label = 1;
                v0 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>(accumulator, operation){
                    final /* synthetic */ Ref.ObjectRef $accumulator$inlined;
                    final /* synthetic */ Function3 $operation$inlined;
                    {
                        this.$accumulator$inlined = objectRef;
                        this.$operation$inlined = function3;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        block7: {
                            if (!($completion instanceof reduce$$inlined$collect$1$1)) ** GOTO lbl-1000
                            var3_3 = $completion;
                            if ((var3_3.label & -2147483648) != 0) {
                                var3_3.label -= -2147483648;
                            } else lbl-1000:
                            // 2 sources

                            {
                                $continuation = new ContinuationImpl(this, $completion){
                                    /* synthetic */ Object result;
                                    int label;
                                    final /* synthetic */ reduce$$inlined$collect$1 this$0;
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
                                    $i$a$-collect-FlowKt__ReduceKt$reduce$2 = false;
                                    v0 = this.$accumulator$inlined;
                                    if (this.$accumulator$inlined.element == NullSurrogateKt.NULL) break;
                                    var9_9 = v0;
                                    v1 = this.$accumulator$inlined.element;
                                    $continuation.L$0 = this;
                                    $continuation.L$1 = value;
                                    $continuation.L$2 = continuation;
                                    $continuation.L$3 = value;
                                    $continuation.L$4 = var9_9;
                                    $continuation.label = 1;
                                    InlineMarker.mark(6);
                                    v2 = this.$operation$inlined.invoke(v1, value, $continuation);
                                    InlineMarker.mark(7);
                                    v3 = v2;
                                    if (v2 == var5_5) {
                                        return var5_5;
                                    }
                                    ** GOTO lbl40
                                }
                                case 1: {
                                    var9_9 = (Ref.ObjectRef)$continuation.L$4;
                                    value = $continuation.L$3;
                                    continuation = (Continuation)$continuation.L$2;
                                    value = $continuation.L$1;
                                    this = $continuation.L$0;
                                    ResultKt.throwOnFailure($result);
                                    v3 = $result;
lbl40:
                                    // 2 sources

                                    var10_10 = v3;
                                    v0 = var9_9;
                                    v4 = var10_10;
                                    break block7;
                                }
                            }
                            v4 = value;
                        }
                        v0.element = v4;
                        return Unit.INSTANCE;
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }, $continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl32
            }
            case 1: {
                $this$collect$iv = (Flow)$continuation.L$3;
                accumulator = (Ref.ObjectRef)$continuation.L$2;
                operation = (Function3)$continuation.L$1;
                $this$reduce = (Flow)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl32:
                // 2 sources

                if (accumulator.element == NullSurrogateKt.NULL) {
                    throw (Throwable)new NoSuchElementException("Empty flow can't be reduced");
                }
                return accumulator.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public static final <T, R> Object fold(@NotNull Flow<? extends T> $this$fold, R initial, @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> operation, @NotNull Continuation<? super R> $completion) {
        if (!($completion instanceof fold.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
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
                Object L$4;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.fold(null, null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $i$f$fold = 0;
                var5_8 = new Ref.ObjectRef<T>();
                var5_8.element = initial /* !! */ ;
                $this$collect$iv = $this$fold;
                $i$f$collect = false;
                $continuation.L$0 = $this$fold;
                $continuation.L$1 = initial /* !! */ ;
                $continuation.L$2 = operation;
                $continuation.L$3 = accumulator;
                $continuation.L$4 = $this$collect$iv;
                $continuation.label = 1;
                v0 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>(accumulator, operation){
                    final /* synthetic */ Ref.ObjectRef $accumulator$inlined;
                    final /* synthetic */ Function3 $operation$inlined;
                    {
                        this.$accumulator$inlined = objectRef;
                        this.$operation$inlined = function3;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof fold$$inlined$collect$1$1)) ** GOTO lbl-1000
                        var3_3 = $completion;
                        if ((var3_3.label & -2147483648) != 0) {
                            var3_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                /* synthetic */ Object result;
                                int label;
                                final /* synthetic */ fold$$inlined$collect$1 this$0;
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
                                $i$a$-collect-FlowKt__ReduceKt$fold$2 = false;
                                var9_9 = this.$accumulator$inlined;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.L$4 = var9_9;
                                $continuation.label = 1;
                                v0 = this.$operation$inlined.invoke(this.$accumulator$inlined.element, value, $continuation);
                                if (v0 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl34
                            }
                            case 1: {
                                var9_9 = (Ref.ObjectRef)$continuation.L$4;
                                value = $continuation.L$3;
                                continuation = (Continuation)$continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v0 = $result;
lbl34:
                                // 2 sources

                                var10_10 = v0;
                                var9_9.element = var10_10;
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
                        Continuation continuation2 = continuation;
                        void value2 = value;
                        boolean bl = false;
                        Ref.ObjectRef objectRef = this.$accumulator$inlined;
                        R r = this.$operation$inlined.invoke(this.$accumulator$inlined.element, value2, continuation);
                        objectRef.element = r;
                        return Unit.INSTANCE;
                    }
                }, $continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl35
            }
            case 1: {
                $this$collect$iv = (Flow)$continuation.L$4;
                accumulator = (Ref.ObjectRef)$continuation.L$3;
                operation = (Function3)$continuation.L$2;
                initial /* !! */  = $continuation.L$1;
                $this$fold = (Flow)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl35:
                // 2 sources

                return accumulator.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    private static final Object fold$$forInline(@NotNull Flow $this$fold, Object initial, @NotNull Function3 operation, @NotNull Continuation continuation) {
        void accumulator;
        int $i$f$fold = 0;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = initial;
        Flow $this$collect$iv = $this$fold;
        boolean $i$f$collect = false;
        FlowCollector flowCollector = new /* invalid duplicate definition of identical inner class */;
        InlineMarker.mark(0);
        $this$collect$iv.collect(flowCollector, continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return accumulator.element;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object single(@NotNull Flow<? extends T> $this$single, @NotNull Continuation<? super T> $completion) {
        if (!($completion instanceof single.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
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
                    return FlowKt.single(null, this);
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                var2_5 = new Ref.ObjectRef<T>();
                var2_5.element = NullSurrogateKt.NULL;
                $this$collect$iv = $this$single;
                $i$f$collect = false;
                $continuation.L$0 = $this$single;
                $continuation.L$1 = result;
                $continuation.L$2 = $this$collect$iv;
                $continuation.label = 1;
                v0 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>(result){
                    final /* synthetic */ Ref.ObjectRef $result$inlined;
                    {
                        this.$result$inlined = objectRef;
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
                        boolean bl2 = this.$result$inlined.element == NullSurrogateKt.NULL;
                        boolean bl3 = false;
                        boolean bl4 = false;
                        if (!bl2) {
                            boolean bl5 = false;
                            String string = "Flow has more than one element";
                            throw (Throwable)new IllegalArgumentException(string.toString());
                        }
                        this.$result$inlined.element = value2;
                        return Unit.INSTANCE;
                    }
                }, $continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl30
            }
            case 1: {
                $this$collect$iv = (Flow)$continuation.L$2;
                result = (Ref.ObjectRef)$continuation.L$1;
                $this$single = (Flow)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl30:
                // 2 sources

                if (result.element == NullSurrogateKt.NULL) {
                    throw (Throwable)new NoSuchElementException("Flow is empty");
                }
                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object singleOrNull(@NotNull Flow<? extends T> $this$singleOrNull, @NotNull Continuation<? super T> $completion) {
        if (!($completion instanceof singleOrNull.1)) ** GOTO lbl-1000
        var8_2 = $completion;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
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
                    return FlowKt.singleOrNull(null, this);
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                var2_5 = new Ref.ObjectRef<T>();
                var2_5.element = NullSurrogateKt.NULL;
                $this$collectWhile$iv = $this$singleOrNull;
                $i$f$collectWhile = false;
                collector$iv = new FlowCollector<T>(result){
                    final /* synthetic */ Ref.ObjectRef $result$inlined;
                    {
                        this.$result$inlined = objectRef;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    @Nullable
                    public Object emit(Object object, @NotNull Continuation $completion) {
                        boolean bl;
                        void value;
                        Continuation continuation = $completion;
                        void it = value;
                        boolean bl2 = false;
                        if (this.$result$inlined.element == NullSurrogateKt.NULL) {
                            this.$result$inlined.element = it;
                            bl = true;
                        } else {
                            this.$result$inlined.element = NullSurrogateKt.NULL;
                            bl = false;
                        }
                        if (!Boxing.boxBoolean(bl).booleanValue()) {
                            throw (Throwable)new AbortFlowException(this);
                        }
                        return Unit.INSTANCE;
                    }
                };
                $continuation.L$0 = $this$singleOrNull;
                $continuation.L$1 = result;
                $continuation.L$2 = $this$collectWhile$iv;
                $continuation.L$3 = collector$iv;
                $continuation.label = 1;
                v0 = $this$collectWhile$iv.collect(collector$iv, $continuation);
                ** if (v0 != var9_4) goto lbl27
lbl26:
                // 1 sources

                return var9_4;
lbl27:
                // 1 sources

                ** GOTO lbl41
            }
            case 1: {
                collector$iv = $continuation.L$3;
                $this$collectWhile$iv = (Flow)$continuation.L$2;
                result = (Ref.ObjectRef)$continuation.L$1;
                $this$singleOrNull = (Flow)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (AbortFlowException e$iv) {
                    FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                }
lbl41:
                // 3 sources

                return result.element == NullSurrogateKt.NULL ? null : result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object first(@NotNull Flow<? extends T> $this$first, @NotNull Continuation<? super T> $completion) {
        if (!($completion instanceof first.1)) ** GOTO lbl-1000
        var8_2 = $completion;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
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
                    return FlowKt.first(null, this);
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                var2_5 = new Ref.ObjectRef<T>();
                var2_5.element = NullSurrogateKt.NULL;
                $this$collectWhile$iv = $this$first;
                $i$f$collectWhile = false;
                collector$iv = new FlowCollector<T>(result){
                    final /* synthetic */ Ref.ObjectRef $result$inlined;
                    {
                        this.$result$inlined = objectRef;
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
                        this.$result$inlined.element = it;
                        if (!Boxing.boxBoolean(false).booleanValue()) {
                            throw (Throwable)new AbortFlowException(this);
                        }
                        return Unit.INSTANCE;
                    }
                };
                $continuation.L$0 = $this$first;
                $continuation.L$1 = result;
                $continuation.L$2 = $this$collectWhile$iv;
                $continuation.L$3 = collector$iv;
                $continuation.label = 1;
                v0 = $this$collectWhile$iv.collect(collector$iv, $continuation);
                ** if (v0 != var9_4) goto lbl27
lbl26:
                // 1 sources

                return var9_4;
lbl27:
                // 1 sources

                ** GOTO lbl41
            }
            case 1: {
                collector$iv = $continuation.L$3;
                $this$collectWhile$iv = (Flow)$continuation.L$2;
                result = (Ref.ObjectRef)$continuation.L$1;
                $this$first = (Flow)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (AbortFlowException e$iv) {
                    FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                }
lbl41:
                // 3 sources

                if (result.element == NullSurrogateKt.NULL) {
                    throw (Throwable)new NoSuchElementException("Expected at least one element");
                }
                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object first(@NotNull Flow<? extends T> $this$first, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate, @NotNull Continuation<? super T> $completion) {
        if (!($completion instanceof first.3)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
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
                Object L$4;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.first(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                var3_6 = new Ref.ObjectRef<T>();
                var3_6.element = NullSurrogateKt.NULL;
                $this$collectWhile$iv = $this$first;
                $i$f$collectWhile = false;
                collector$iv = new FlowCollector<T>(predicate, result){
                    final /* synthetic */ Function2 $predicate$inlined;
                    final /* synthetic */ Ref.ObjectRef $result$inlined;
                    {
                        this.$predicate$inlined = function2;
                        this.$result$inlined = objectRef;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof first$$inlined$collectWhile$2$1)) ** GOTO lbl-1000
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
                                final /* synthetic */ first$$inlined$collectWhile$2 this$0;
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
                                $i$a$-collectWhile-FlowKt__ReduceKt$first$4 = false;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = it;
                                $continuation.label = 1;
                                InlineMarker.mark(6);
                                v0 = this.$predicate$inlined.invoke(it, $continuation);
                                InlineMarker.mark(7);
                                v1 = v0;
                                if (v0 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl34
                            }
                            case 1: {
                                it = $continuation.L$3;
                                continuation = (Continuation)$continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v1 = $result;
lbl34:
                                // 2 sources

                                if (((Boolean)v1).booleanValue()) {
                                    this.$result$inlined.element = it;
                                    v2 = false;
                                } else {
                                    v2 = true;
                                }
                                if (!Boxing.boxBoolean(v2).booleanValue()) {
                                    throw (Throwable)new AbortFlowException(this);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                };
                $continuation.L$0 = $this$first;
                $continuation.L$1 = predicate;
                $continuation.L$2 = result;
                $continuation.L$3 = $this$collectWhile$iv;
                $continuation.L$4 = collector$iv;
                $continuation.label = 1;
                v0 = $this$collectWhile$iv.collect(collector$iv, $continuation);
                ** if (v0 != var10_5) goto lbl28
lbl27:
                // 1 sources

                return var10_5;
lbl28:
                // 1 sources

                ** GOTO lbl43
            }
            case 1: {
                collector$iv = $continuation.L$4;
                $this$collectWhile$iv = (Flow)$continuation.L$3;
                result = (Ref.ObjectRef)$continuation.L$2;
                predicate = (Function2)$continuation.L$1;
                $this$first = (Flow)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (AbortFlowException e$iv) {
                    FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                }
lbl43:
                // 3 sources

                if (result.element == NullSurrogateKt.NULL) {
                    throw (Throwable)new NoSuchElementException("Expected at least one element matching the predicate " + predicate);
                }
                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object firstOrNull(@NotNull Flow<? extends T> $this$firstOrNull, @NotNull Continuation<? super T> $completion) {
        if (!($completion instanceof firstOrNull.1)) ** GOTO lbl-1000
        var8_2 = $completion;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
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
                    return FlowKt.firstOrNull(null, this);
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                var2_5 = new Ref.ObjectRef<T>();
                var2_5.element = null;
                $this$collectWhile$iv = $this$firstOrNull;
                $i$f$collectWhile = false;
                collector$iv = new FlowCollector<T>(result){
                    final /* synthetic */ Ref.ObjectRef $result$inlined;
                    {
                        this.$result$inlined = objectRef;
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
                        this.$result$inlined.element = it;
                        if (!Boxing.boxBoolean(false).booleanValue()) {
                            throw (Throwable)new AbortFlowException(this);
                        }
                        return Unit.INSTANCE;
                    }
                };
                $continuation.L$0 = $this$firstOrNull;
                $continuation.L$1 = result;
                $continuation.L$2 = $this$collectWhile$iv;
                $continuation.L$3 = collector$iv;
                $continuation.label = 1;
                v0 = $this$collectWhile$iv.collect(collector$iv, $continuation);
                ** if (v0 != var9_4) goto lbl27
lbl26:
                // 1 sources

                return var9_4;
lbl27:
                // 1 sources

                ** GOTO lbl41
            }
            case 1: {
                collector$iv = $continuation.L$3;
                $this$collectWhile$iv = (Flow)$continuation.L$2;
                result = (Ref.ObjectRef)$continuation.L$1;
                $this$firstOrNull = (Flow)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (AbortFlowException e$iv) {
                    FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                }
lbl41:
                // 3 sources

                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object firstOrNull(@NotNull Flow<? extends T> $this$firstOrNull, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate, @NotNull Continuation<? super T> $completion) {
        if (!($completion instanceof firstOrNull.3)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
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
                Object L$4;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FlowKt.firstOrNull(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                var3_6 = new Ref.ObjectRef<T>();
                var3_6.element = null;
                $this$collectWhile$iv = $this$firstOrNull;
                $i$f$collectWhile = false;
                collector$iv = new FlowCollector<T>(predicate, result){
                    final /* synthetic */ Function2 $predicate$inlined;
                    final /* synthetic */ Ref.ObjectRef $result$inlined;
                    {
                        this.$predicate$inlined = function2;
                        this.$result$inlined = objectRef;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof firstOrNull$$inlined$collectWhile$2$1)) ** GOTO lbl-1000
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
                                final /* synthetic */ firstOrNull$$inlined$collectWhile$2 this$0;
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
                                $i$a$-collectWhile-FlowKt__ReduceKt$firstOrNull$4 = false;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = it;
                                $continuation.label = 1;
                                InlineMarker.mark(6);
                                v0 = this.$predicate$inlined.invoke(it, $continuation);
                                InlineMarker.mark(7);
                                v1 = v0;
                                if (v0 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl34
                            }
                            case 1: {
                                it = $continuation.L$3;
                                continuation = (Continuation)$continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v1 = $result;
lbl34:
                                // 2 sources

                                if (((Boolean)v1).booleanValue()) {
                                    this.$result$inlined.element = it;
                                    v2 = false;
                                } else {
                                    v2 = true;
                                }
                                if (!Boxing.boxBoolean(v2).booleanValue()) {
                                    throw (Throwable)new AbortFlowException(this);
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                };
                $continuation.L$0 = $this$firstOrNull;
                $continuation.L$1 = predicate;
                $continuation.L$2 = result;
                $continuation.L$3 = $this$collectWhile$iv;
                $continuation.L$4 = collector$iv;
                $continuation.label = 1;
                v0 = $this$collectWhile$iv.collect(collector$iv, $continuation);
                ** if (v0 != var10_5) goto lbl28
lbl27:
                // 1 sources

                return var10_5;
lbl28:
                // 1 sources

                ** GOTO lbl43
            }
            case 1: {
                collector$iv = $continuation.L$4;
                $this$collectWhile$iv = (Flow)$continuation.L$3;
                result = (Ref.ObjectRef)$continuation.L$2;
                predicate = (Function2)$continuation.L$1;
                $this$firstOrNull = (Flow)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    v0 = $result;
                }
                catch (AbortFlowException e$iv) {
                    FlowExceptions_commonKt.checkOwnership(e$iv, collector$iv);
                }
lbl43:
                // 3 sources

                return result.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

