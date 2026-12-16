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
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$;
import kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$;
import kotlinx.coroutines.flow.internal.ChannelFlowMerge;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;
import kotlinx.coroutines.internal.SystemPropsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000T\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a9\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b2\u001e\u0010\f\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\r\"\b\u0012\u0004\u0012\u0002H\u000b0\nH\u0007\u00a2\u0006\u0002\u0010\u000e\u001ae\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00100\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u000b0\n27\u0010\u0011\u001a3\b\u0001\u0012\u0013\u0012\u0011H\u000b\u00a2\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\n0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0018\u001ah\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00100\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u000b0\n29\b\u0005\u0010\u0011\u001a3\b\u0001\u0012\u0013\u0012\u0011H\u000b\u00a2\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\n0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012H\u0087\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0018\u001ao\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00100\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u000b0\n2\b\b\u0002\u0010\u001b\u001a\u00020\u000127\u0010\u0011\u001a3\b\u0001\u0012\u0013\u0012\u0011H\u000b\u00a2\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\n0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001c\u001a$\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\nH\u0007\u001a.\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\n2\b\b\u0002\u0010\u001b\u001a\u00020\u0001H\u0007\u001aa\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u00100\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u000b0\n23\b\u0001\u0010\u0011\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u000b\u00a2\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0018\u001a$\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0 H\u0007\u001ar\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u00100\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u000b0\n2D\b\u0001\u0010\u0011\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100#\u0012\u0013\u0012\u0011H\u000b\u00a2\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\"\u00a2\u0006\u0002\b%H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010&\"\u001c\u0010\u0000\u001a\u00020\u00018\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087T\u00a2\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006'"}, d2={"DEFAULT_CONCURRENCY", "", "getDEFAULT_CONCURRENCY$annotations", "()V", "getDEFAULT_CONCURRENCY", "()I", "DEFAULT_CONCURRENCY_PROPERTY_NAME", "", "getDEFAULT_CONCURRENCY_PROPERTY_NAME$annotations", "merge", "Lkotlinx/coroutines/flow/Flow;", "T", "flows", "", "([Lkotlinx/coroutines/flow/Flow;)Lkotlinx/coroutines/flow/Flow;", "flatMapConcat", "R", "transform", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "flatMapLatest", "flatMapMerge", "concurrency", "(Lkotlinx/coroutines/flow/Flow;ILkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "flattenConcat", "flattenMerge", "mapLatest", "", "transformLatest", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__MergeKt {
    private static final int DEFAULT_CONCURRENCY = SystemPropsKt.systemProp("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    @FlowPreview
    public static /* synthetic */ void getDEFAULT_CONCURRENCY$annotations() {
    }

    public static final int getDEFAULT_CONCURRENCY() {
        return DEFAULT_CONCURRENCY;
    }

    @FlowPreview
    @NotNull
    public static final <T, R> Flow<R> flatMapConcat(@NotNull Flow<? extends T> $this$flatMapConcat, @NotNull Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> transform2) {
        Flow<? extends T> $this$map$iv = $this$flatMapConcat;
        boolean $i$f$map = false;
        Flow<? extends T> $this$unsafeTransform$iv$iv = $this$map$iv;
        boolean $i$f$unsafeTransform = false;
        boolean $i$f$unsafeFlow = false;
        return FlowKt.flattenConcat(new Flow<Flow<? extends R>>($this$unsafeTransform$iv$iv, transform2){
            final /* synthetic */ Flow $this_unsafeTransform$inlined;
            final /* synthetic */ Function2 $transform$inlined$1;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.$transform$inlined$1 = function2;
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
                Flow flow = this.$this_unsafeTransform$inlined;
                Continuation continuation2 = $completion;
                boolean $i$f$collect = false;
                Object object = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>((FlowCollector)$receiver, this){
                    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                    final /* synthetic */ flatMapConcat$$inlined$map$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.this$0 = var2_2;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof flatMapConcat$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                Object L$4;
                                Object L$5;
                                Object L$6;
                                Object L$7;
                                final /* synthetic */ flatMapConcat$$inlined$map$1$2 this$0;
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
                                $i$a$-collect-FlowKt__EmittersKt$unsafeTransform$1$1 = false;
                                var9_11 = $continuation;
                                var10_13 = value;
                                $receiver = this.$this_unsafeFlow$inlined;
                                $i$a$-unsafeTransform-FlowKt__TransformKt$map$1 = false;
                                var13_18 = $receiver;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.L$4 = continuation;
                                $continuation.L$5 = value;
                                $continuation.L$6 = $receiver;
                                $continuation.L$7 = var13_18;
                                $continuation.label = 1;
                                v0 = this.this$0.$transform$inlined$1.invoke(value, $continuation);
                                if (v0 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl44
                            }
                            case 1: {
                                var13_18 = (FlowCollector)$continuation.L$7;
                                $receiver = (FlowCollector)$continuation.L$6;
                                value = $continuation.L$5;
                                continuation = $continuation.L$4;
                                value = $continuation.L$3;
                                continuation = $continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v0 = $result;
lbl44:
                                // 2 sources

                                var14_19 = v0;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.L$4 = continuation;
                                $continuation.L$5 = value;
                                $continuation.L$6 = $receiver;
                                $continuation.label = 2;
                                v1 = var13_18.emit(var14_19, $continuation);
                                if (v1 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl67
                            }
                            case 2: {
                                $receiver = (FlowCollector)$continuation.L$6;
                                value = $continuation.L$5;
                                continuation = $continuation.L$4;
                                value = $continuation.L$3;
                                continuation = $continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v1 = $result;
lbl67:
                                // 2 sources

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
        });
    }

    @FlowPreview
    @NotNull
    public static final <T, R> Flow<R> flatMapMerge(@NotNull Flow<? extends T> $this$flatMapMerge, int concurrency, @NotNull Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> transform2) {
        Flow<? extends T> $this$map$iv = $this$flatMapMerge;
        boolean $i$f$map = false;
        Flow<? extends T> $this$unsafeTransform$iv$iv = $this$map$iv;
        boolean $i$f$unsafeTransform = false;
        boolean $i$f$unsafeFlow = false;
        return FlowKt.flattenMerge(new Flow<Flow<? extends R>>($this$unsafeTransform$iv$iv, transform2){
            final /* synthetic */ Flow $this_unsafeTransform$inlined;
            final /* synthetic */ Function2 $transform$inlined$1;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.$transform$inlined$1 = function2;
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
                Flow flow = this.$this_unsafeTransform$inlined;
                Continuation continuation2 = $completion;
                boolean $i$f$collect = false;
                Object object = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>((FlowCollector)$receiver, this){
                    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                    final /* synthetic */ flatMapMerge$$inlined$map$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.this$0 = var2_2;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof flatMapMerge$$inlined$map$1$2$1)) ** GOTO lbl-1000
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
                                Object L$4;
                                Object L$5;
                                Object L$6;
                                Object L$7;
                                final /* synthetic */ flatMapMerge$$inlined$map$1$2 this$0;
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
                                $i$a$-collect-FlowKt__EmittersKt$unsafeTransform$1$1 = false;
                                var9_11 = $continuation;
                                var10_13 = value;
                                $receiver = this.$this_unsafeFlow$inlined;
                                $i$a$-unsafeTransform-FlowKt__TransformKt$map$1 = false;
                                var13_18 = $receiver;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.L$4 = continuation;
                                $continuation.L$5 = value;
                                $continuation.L$6 = $receiver;
                                $continuation.L$7 = var13_18;
                                $continuation.label = 1;
                                v0 = this.this$0.$transform$inlined$1.invoke(value, $continuation);
                                if (v0 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl44
                            }
                            case 1: {
                                var13_18 = (FlowCollector)$continuation.L$7;
                                $receiver = (FlowCollector)$continuation.L$6;
                                value = $continuation.L$5;
                                continuation = $continuation.L$4;
                                value = $continuation.L$3;
                                continuation = $continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v0 = $result;
lbl44:
                                // 2 sources

                                var14_19 = v0;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.L$4 = continuation;
                                $continuation.L$5 = value;
                                $continuation.L$6 = $receiver;
                                $continuation.label = 2;
                                v1 = var13_18.emit(var14_19, $continuation);
                                if (v1 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl67
                            }
                            case 2: {
                                $receiver = (FlowCollector)$continuation.L$6;
                                value = $continuation.L$5;
                                continuation = $continuation.L$4;
                                value = $continuation.L$3;
                                continuation = $continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v1 = $result;
lbl67:
                                // 2 sources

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
        }, concurrency);
    }

    public static /* synthetic */ Flow flatMapMerge$default(Flow flow, int n, Function2 function2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = DEFAULT_CONCURRENCY;
        }
        return FlowKt.flatMapMerge(flow, n, function2);
    }

    @FlowPreview
    @NotNull
    public static final <T> Flow<T> flattenConcat(@NotNull Flow<? extends Flow<? extends T>> $this$flattenConcat) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$flattenConcat){
            final /* synthetic */ Flow $this_flattenConcat$inlined;
            {
                this.$this_flattenConcat$inlined = flow;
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
                Flow flow = this.$this_flattenConcat$inlined;
                Continuation continuation2 = $completion;
                boolean $i$f$collect = false;
                Object object = $this$collect$iv.collect((FlowCollector)new FlowCollector<Flow<? extends T>>((FlowCollector)$receiver){
                    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    @Nullable
                    public Object emit(Object object, @NotNull Continuation $completion) {
                        void $this$emitAll$iv;
                        void value;
                        Continuation continuation = $completion;
                        Flow value2 = (Flow)value;
                        boolean bl = false;
                        FlowCollector flowCollector = this.$this_unsafeFlow$inlined;
                        Continuation continuation2 = $completion;
                        boolean $i$f$emitAll = false;
                        Object object2 = value2.collect($this$emitAll$iv, continuation2);
                        if (object2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return object2;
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

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> merge(@NotNull Iterable<? extends Flow<? extends T>> $this$merge) {
        return new ChannelLimitedFlowMerge($this$merge, null, 0, null, 14, null);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> merge(Flow<? extends T> ... flows) {
        return FlowKt.merge(ArraysKt.asIterable(flows));
    }

    @FlowPreview
    @NotNull
    public static final <T> Flow<T> flattenMerge(@NotNull Flow<? extends Flow<? extends T>> $this$flattenMerge, int concurrency) {
        boolean bl = concurrency > 0;
        boolean bl2 = false;
        boolean bl3 = false;
        if (!bl) {
            boolean bl4 = false;
            String string = "Expected positive concurrency level, but had " + concurrency;
            throw (Throwable)new IllegalArgumentException(string.toString());
        }
        return concurrency == 1 ? FlowKt.flattenConcat($this$flattenMerge) : (Flow)new ChannelFlowMerge($this$flattenMerge, concurrency, null, 0, null, 28, null);
    }

    public static /* synthetic */ Flow flattenMerge$default(Flow flow, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = DEFAULT_CONCURRENCY;
        }
        return FlowKt.flattenMerge(flow, n);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> Flow<R> transformLatest(@NotNull Flow<? extends T> $this$transformLatest, @BuilderInference @NotNull Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> transform2) {
        return new ChannelFlowTransformLatest(transform2, $this$transformLatest, null, 0, null, 28, null);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> Flow<R> flatMapLatest(@NotNull Flow<? extends T> $this$flatMapLatest, @BuilderInference @NotNull Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> transform2) {
        int $i$f$flatMapLatest = 0;
        return FlowKt.transformLatest($this$flatMapLatest, new Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object>(transform2, null){
            private FlowCollector p$;
            private Object p$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            final /* synthetic */ Function2 $transform;

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        $this$transformLatest = this.p$;
                        it = this.p$0;
                        var4_7 = $this$transformLatest;
                        this.L$0 = $this$transformLatest;
                        this.L$1 = it;
                        this.L$2 = var4_7;
                        this.label = 1;
                        v0 = this.$transform.invoke(it, this);
                        if (v0 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl22
                    }
                    case 1: {
                        var4_7 = (FlowCollector)this.L$2;
                        it = this.L$1;
                        $this$transformLatest = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl22:
                        // 2 sources

                        var5_9 = (Flow)v0;
                        var6_11 = this;
                        $i$f$emitAll = false;
                        this.L$0 = $this$transformLatest;
                        this.L$1 = it;
                        this.L$2 = $this$emitAll$iv;
                        this.L$3 = flow$iv;
                        this.label = 2;
                        v1 = flow$iv.collect($this$emitAll$iv, var6_11);
                        if (v1 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl41
                    }
                    case 2: {
                        flow$iv = (Flow)this.L$3;
                        $this$emitAll$iv = (FlowCollector)this.L$2;
                        it = this.L$1;
                        $this$transformLatest = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl41:
                        // 2 sources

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
                void $this$emitAll$iv;
                void flow$iv;
                FlowCollector $this$transformLatest = this.p$;
                Object it = this.p$0;
                FlowCollector flowCollector = $this$transformLatest;
                Flow flow = (Flow)this.$transform.invoke(it, this);
                flatMapLatest.1 var6_6 = this;
                boolean $i$f$emitAll = false;
                InlineMarker.mark(0);
                flow$iv.collect($this$emitAll$iv, var6_6);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }
            {
                this.$transform = function2;
                super(3, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, T it, @NotNull Continuation<? super Unit> continuation) {
                Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector<R> flowCollector = function3.p$ = $this$create;
                function3.p$0 = it;
                Object object = function3.p$0;
                return function3;
            }

            public final Object invoke(Object object, Object object2, Object object3) {
                return (this.create((FlowCollector)object, object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> Flow<R> mapLatest(@NotNull Flow<? extends T> $this$mapLatest, @BuilderInference @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> transform2) {
        return FlowKt.transformLatest($this$mapLatest, new Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object>(transform2, null){
            private FlowCollector p$;
            private Object p$0;
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ Function2 $transform;

            /*
             * Unable to fully structure code
             */
            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
                var6_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        $this$transformLatest = this.p$;
                        it = this.p$0;
                        var4_7 = $this$transformLatest;
                        this.L$0 = $this$transformLatest;
                        this.L$1 = it;
                        this.L$2 = var4_7;
                        this.label = 1;
                        v0 = this.$transform.invoke(it, this);
                        if (v0 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl22
                    }
                    case 1: {
                        var4_7 = (FlowCollector)this.L$2;
                        it = this.L$1;
                        $this$transformLatest = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl22:
                        // 2 sources

                        var5_8 = v0;
                        this.L$0 = $this$transformLatest;
                        this.L$1 = it;
                        this.label = 2;
                        v1 = var4_7.emit(var5_8, this);
                        if (v1 == var6_2) {
                            return var6_2;
                        }
                        ** GOTO lbl35
                    }
                    case 2: {
                        it = this.L$1;
                        $this$transformLatest = (FlowCollector)this.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl35:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            {
                this.$transform = function2;
                super(3, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> $this$create, T it, @NotNull Continuation<? super Unit> continuation) {
                Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                FlowCollector<R> flowCollector = function3.p$ = $this$create;
                function3.p$0 = it;
                Object object = function3.p$0;
                return function3;
            }

            public final Object invoke(Object object, Object object2, Object object3) {
                return (this.create((FlowCollector)object, object2, (Continuation)object3)).invokeSuspend(Unit.INSTANCE);
            }
        });
    }
}

