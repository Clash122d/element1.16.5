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
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__TransformKt$filter$;
import kotlinx.coroutines.flow.FlowKt__TransformKt$filterIsInstance$;
import kotlinx.coroutines.flow.FlowKt__TransformKt$filterNot$;
import kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$;
import kotlinx.coroutines.flow.FlowKt__TransformKt$map$;
import kotlinx.coroutines.flow.FlowKt__TransformKt$mapNotNull$;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$;
import kotlinx.coroutines.flow.FlowKt__TransformKt$runningReduce$;
import kotlinx.coroutines.flow.FlowKt__TransformKt$scan$;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001aM\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012$\b\u0004\u0010\u0003\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\b\u001a\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0006\b\u0000\u0010\n\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0086\b\u001aM\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012$\b\u0004\u0010\u0003\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\b\u001a\"\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0007*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\u001ab\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u000123\b\u0004\u0010\u000e\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u0002\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\b\u001ah\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\n*\u00020\u0007*\b\u0012\u0004\u0012\u0002H\u00020\u000125\b\u0004\u0010\u000e\u001a/\b\u0001\u0012\u0013\u0012\u0011H\u0002\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\b\u001aH\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\b\u001an\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012F\u0010\u0017\u001aB\b\u0001\u0012\u0013\u0012\u0011H\u0002\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u0011H\u0002\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0018H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001a\u001a~\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u001c\u001a\u0002H\n2H\b\u0001\u0010\u0017\u001aB\b\u0001\u0012\u0013\u0012\u0011H\n\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u0011H\u0002\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0018H\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001d\u001a\"\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u001f0\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006 "}, d2={"filter", "Lkotlinx/coroutines/flow/Flow;", "T", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "filterIsInstance", "R", "filterNot", "filterNotNull", "map", "transform", "Lkotlin/ParameterName;", "name", "value", "mapNotNull", "onEach", "action", "", "runningReduce", "operation", "Lkotlin/Function3;", "accumulator", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "scan", "initial", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "withIndex", "Lkotlin/collections/IndexedValue;", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__TransformKt {
    @NotNull
    public static final <T> Flow<T> filter(@NotNull Flow<? extends T> $this$filter, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        int $i$f$filter = 0;
        Flow<? extends T> $this$unsafeTransform$iv = $this$filter;
        boolean $i$f$unsafeTransform = false;
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$unsafeTransform$iv, predicate){
            final /* synthetic */ Flow $this_unsafeTransform$inlined;
            final /* synthetic */ Function2 $predicate$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.$predicate$inlined = function2;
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
                    final /* synthetic */ filter$$inlined$unsafeTransform$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.this$0 = var2_2;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        block9: {
                            if (!($completion instanceof filter$$inlined$unsafeTransform$1$2$1)) ** GOTO lbl-1000
                            var3_3 = $completion;
                            if ((var3_3.label & -2147483648) != 0) {
                                var3_3.label -= -2147483648;
                            } else lbl-1000:
                            // 2 sources

                            {
                                $continuation = new ContinuationImpl(this, $completion){
                                    /* synthetic */ Object result;
                                    int label;
                                    final /* synthetic */ filter$$inlined$unsafeTransform$1$2 this$0;
                                    Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    Object L$3;
                                    Object L$4;
                                    Object L$5;
                                    Object L$6;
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
                                    $i$a$-unsafeTransform-FlowKt__TransformKt$filter$1 = false;
                                    $continuation.L$0 = this;
                                    $continuation.L$1 = value;
                                    $continuation.L$2 = continuation;
                                    $continuation.L$3 = value;
                                    $continuation.L$4 = continuation;
                                    $continuation.L$5 = value;
                                    $continuation.L$6 = $receiver;
                                    $continuation.label = 1;
                                    v0 = this.this$0.$predicate$inlined.invoke(value, $continuation);
                                    if (v0 == var5_5) {
                                        return var5_5;
                                    }
                                    ** GOTO lbl41
                                }
                                case 1: {
                                    $receiver = (FlowCollector)$continuation.L$6;
                                    value = $continuation.L$5;
                                    continuation = (Continuation)$continuation.L$4;
                                    value = $continuation.L$3;
                                    continuation = $continuation.L$2;
                                    value = $continuation.L$1;
                                    this = $continuation.L$0;
                                    ResultKt.throwOnFailure($result);
                                    v0 = $result;
lbl41:
                                    // 2 sources

                                    if (!((Boolean)v0).booleanValue()) break;
                                    $continuation.L$0 = this;
                                    $continuation.L$1 = value;
                                    $continuation.L$2 = continuation;
                                    $continuation.L$3 = value;
                                    $continuation.L$4 = continuation;
                                    $continuation.L$5 = value;
                                    $continuation.L$6 = $receiver;
                                    $continuation.label = 2;
                                    v1 = $receiver.emit(value, $continuation);
                                    if (v1 == var5_5) {
                                        return var5_5;
                                    }
                                    ** GOTO lbl64
                                }
                                case 2: {
                                    $receiver = (FlowCollector)$continuation.L$6;
                                    value = $continuation.L$5;
                                    continuation = (Continuation)$continuation.L$4;
                                    value = $continuation.L$3;
                                    continuation = $continuation.L$2;
                                    value = $continuation.L$1;
                                    this = $continuation.L$0;
                                    ResultKt.throwOnFailure($result);
                                    v1 = $result;
lbl64:
                                    // 2 sources

                                    v2 = Unit.INSTANCE;
                                    break block9;
                                }
                            }
                            v2 = Unit.INSTANCE;
                        }
                        return v2;
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    @Nullable
                    public Object emit$$forInline(Object object, @NotNull Continuation continuation) {
                        Object object2;
                        void value;
                        void value2;
                        InlineMarker.mark(4);
                        new /* invalid duplicate definition of identical inner class */;
                        InlineMarker.mark(5);
                        Continuation continuation2 = continuation;
                        void value3 = value2;
                        boolean bl = false;
                        Continuation continuation3 = continuation;
                        void var7_7 = value3;
                        FlowCollector $receiver = this.$this_unsafeFlow$inlined;
                        boolean bl2 = false;
                        if (((Boolean)this.this$0.$predicate$inlined.invoke(value, continuation)).booleanValue()) {
                            InlineMarker.mark(0);
                            object2 = $receiver.emit(value, continuation);
                            InlineMarker.mark(2);
                            InlineMarker.mark(1);
                        } else {
                            object2 = Unit.INSTANCE;
                        }
                        return object2;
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
                    final /* synthetic */ filter$$inlined$unsafeTransform$1 this$0;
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
    public static final <T> Flow<T> filterNot(@NotNull Flow<? extends T> $this$filterNot, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate) {
        int $i$f$filterNot = 0;
        Flow<? extends T> $this$unsafeTransform$iv = $this$filterNot;
        boolean $i$f$unsafeTransform = false;
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$unsafeTransform$iv, predicate){
            final /* synthetic */ Flow $this_unsafeTransform$inlined;
            final /* synthetic */ Function2 $predicate$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.$predicate$inlined = function2;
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
                    final /* synthetic */ filterNot$$inlined$unsafeTransform$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.this$0 = var2_2;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        block9: {
                            if (!($completion instanceof filterNot$$inlined$unsafeTransform$1$2$1)) ** GOTO lbl-1000
                            var3_3 = $completion;
                            if ((var3_3.label & -2147483648) != 0) {
                                var3_3.label -= -2147483648;
                            } else lbl-1000:
                            // 2 sources

                            {
                                $continuation = new ContinuationImpl(this, $completion){
                                    /* synthetic */ Object result;
                                    int label;
                                    final /* synthetic */ filterNot$$inlined$unsafeTransform$1$2 this$0;
                                    Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    Object L$3;
                                    Object L$4;
                                    Object L$5;
                                    Object L$6;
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
                                    $i$a$-unsafeTransform-FlowKt__TransformKt$filterNot$1 = false;
                                    $continuation.L$0 = this;
                                    $continuation.L$1 = value;
                                    $continuation.L$2 = continuation;
                                    $continuation.L$3 = value;
                                    $continuation.L$4 = continuation;
                                    $continuation.L$5 = value;
                                    $continuation.L$6 = $receiver;
                                    $continuation.label = 1;
                                    v0 = this.this$0.$predicate$inlined.invoke(value, $continuation);
                                    if (v0 == var5_5) {
                                        return var5_5;
                                    }
                                    ** GOTO lbl41
                                }
                                case 1: {
                                    $receiver = (FlowCollector)$continuation.L$6;
                                    value = $continuation.L$5;
                                    continuation = (Continuation)$continuation.L$4;
                                    value = $continuation.L$3;
                                    continuation = $continuation.L$2;
                                    value = $continuation.L$1;
                                    this = $continuation.L$0;
                                    ResultKt.throwOnFailure($result);
                                    v0 = $result;
lbl41:
                                    // 2 sources

                                    if (((Boolean)v0).booleanValue()) break;
                                    $continuation.L$0 = this;
                                    $continuation.L$1 = value;
                                    $continuation.L$2 = continuation;
                                    $continuation.L$3 = value;
                                    $continuation.L$4 = continuation;
                                    $continuation.L$5 = value;
                                    $continuation.L$6 = $receiver;
                                    $continuation.label = 2;
                                    v1 = $receiver.emit(value, $continuation);
                                    if (v1 == var5_5) {
                                        return var5_5;
                                    }
                                    ** GOTO lbl64
                                }
                                case 2: {
                                    $receiver = (FlowCollector)$continuation.L$6;
                                    value = $continuation.L$5;
                                    continuation = (Continuation)$continuation.L$4;
                                    value = $continuation.L$3;
                                    continuation = $continuation.L$2;
                                    value = $continuation.L$1;
                                    this = $continuation.L$0;
                                    ResultKt.throwOnFailure($result);
                                    v1 = $result;
lbl64:
                                    // 2 sources

                                    v2 = Unit.INSTANCE;
                                    break block9;
                                }
                            }
                            v2 = Unit.INSTANCE;
                        }
                        return v2;
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    @Nullable
                    public Object emit$$forInline(Object object, @NotNull Continuation continuation) {
                        Object object2;
                        void value;
                        void value2;
                        InlineMarker.mark(4);
                        new /* invalid duplicate definition of identical inner class */;
                        InlineMarker.mark(5);
                        Continuation continuation2 = continuation;
                        void value3 = value2;
                        boolean bl = false;
                        Continuation continuation3 = continuation;
                        void var7_7 = value3;
                        FlowCollector $receiver = this.$this_unsafeFlow$inlined;
                        boolean bl2 = false;
                        if (!((Boolean)this.this$0.$predicate$inlined.invoke(value, continuation)).booleanValue()) {
                            InlineMarker.mark(0);
                            object2 = $receiver.emit(value, continuation);
                            InlineMarker.mark(2);
                            InlineMarker.mark(1);
                        } else {
                            object2 = Unit.INSTANCE;
                        }
                        return object2;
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
                    final /* synthetic */ filterNot$$inlined$unsafeTransform$1 this$0;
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
    public static final /* synthetic */ <R> Flow<R> filterIsInstance(@NotNull Flow<?> $this$filterIsInstance) {
        int $i$f$filterIsInstance = 0;
        Flow<?> $this$filter$iv = $this$filterIsInstance;
        boolean $i$f$filter = false;
        Flow<?> $this$unsafeTransform$iv$iv = $this$filter$iv;
        boolean $i$f$unsafeTransform = false;
        boolean $i$f$unsafeFlow = false;
        Intrinsics.needClassReification();
        return new Flow<Object>($this$unsafeTransform$iv$iv){
            final /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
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
                Intrinsics.needClassReification();
                Object object = $this$collect$iv.collect((FlowCollector)new FlowCollector<Object>($receiver, this){
                    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                    final /* synthetic */ filterIsInstance$$inlined$filter$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.this$0 = var2_2;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        block7: {
                            if (!($completion instanceof filterIsInstance$$inlined$filter$1$2$1)) ** GOTO lbl-1000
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
                                    final /* synthetic */ filterIsInstance$$inlined$filter$1$2 this$0;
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
                                    $i$a$-unsafeTransform-FlowKt__TransformKt$filter$1 = false;
                                    var13_18 = $continuation;
                                    it = value;
                                    $i$a$-filter-FlowKt__TransformKt$filterIsInstance$1 = false;
                                    Intrinsics.reifiedOperationMarker(3, "R");
                                    if (!Boxing.boxBoolean(it instanceof Object).booleanValue()) break;
                                    $continuation.L$0 = this;
                                    $continuation.L$1 = value;
                                    $continuation.L$2 = continuation;
                                    $continuation.L$3 = value;
                                    $continuation.L$4 = continuation;
                                    $continuation.L$5 = value;
                                    $continuation.L$6 = $receiver;
                                    $continuation.label = 1;
                                    v0 = $receiver.emit(value, $continuation);
                                    if (v0 == var5_5) {
                                        return var5_5;
                                    }
                                    ** GOTO lbl46
                                }
                                case 1: {
                                    $receiver = (FlowCollector)$continuation.L$6;
                                    value = $continuation.L$5;
                                    continuation = $continuation.L$4;
                                    value = $continuation.L$3;
                                    continuation = $continuation.L$2;
                                    value = $continuation.L$1;
                                    this = $continuation.L$0;
                                    ResultKt.throwOnFailure($result);
                                    v0 = $result;
lbl46:
                                    // 2 sources

                                    v1 = Unit.INSTANCE;
                                    break block7;
                                }
                            }
                            v1 = Unit.INSTANCE;
                        }
                        return v1;
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    @Nullable
                    public Object emit$$forInline(Object object, @NotNull Continuation continuation) {
                        Object object2;
                        void value;
                        void value2;
                        InlineMarker.mark(4);
                        new /* invalid duplicate definition of identical inner class */;
                        InlineMarker.mark(5);
                        Continuation continuation2 = continuation;
                        void value3 = value2;
                        boolean bl = false;
                        Continuation continuation3 = continuation;
                        void var7_7 = value3;
                        FlowCollector $receiver = this.$this_unsafeFlow$inlined;
                        boolean bl2 = false;
                        Continuation continuation4 = continuation;
                        void it = value;
                        boolean bl3 = false;
                        Intrinsics.reifiedOperationMarker(3, "R");
                        if (it instanceof Object) {
                            InlineMarker.mark(0);
                            object2 = $receiver.emit(value, continuation);
                            InlineMarker.mark(2);
                            InlineMarker.mark(1);
                        } else {
                            object2 = Unit.INSTANCE;
                        }
                        return object2;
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
                    final /* synthetic */ filterIsInstance$$inlined$filter$1 this$0;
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
                Intrinsics.needClassReification();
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
    public static final <T> Flow<T> filterNotNull(@NotNull Flow<? extends T> $this$filterNotNull) {
        Flow<? extends T> $this$unsafeTransform$iv = $this$filterNotNull;
        boolean $i$f$unsafeTransform = false;
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$unsafeTransform$iv){
            final /* synthetic */ Flow $this_unsafeTransform$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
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
                    final /* synthetic */ filterNotNull$$inlined$unsafeTransform$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.this$0 = var2_2;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    @Nullable
                    public Object emit(Object object, @NotNull Continuation $completion) {
                        Unit unit;
                        void value;
                        void value2;
                        Continuation continuation = $completion;
                        void value3 = value2;
                        boolean bl = false;
                        Continuation continuation2 = $completion;
                        void var7_7 = value3;
                        FlowCollector $receiver = this.$this_unsafeFlow$inlined;
                        boolean bl2 = false;
                        if (value != null) {
                            Object object2 = $receiver.emit(value, $completion);
                            if (object2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                return object2;
                            }
                            unit = Unit.INSTANCE;
                        } else {
                            unit = Unit.INSTANCE;
                        }
                        return unit;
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
    public static final <T, R> Flow<R> map(@NotNull Flow<? extends T> $this$map, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> transform2) {
        int $i$f$map = 0;
        Flow<? extends T> $this$unsafeTransform$iv = $this$map;
        boolean $i$f$unsafeTransform = false;
        boolean $i$f$unsafeFlow = false;
        return new Flow<R>($this$unsafeTransform$iv, transform2){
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
                    final /* synthetic */ map$$inlined$unsafeTransform$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.this$0 = var2_2;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof map$$inlined$unsafeTransform$1$2$1)) ** GOTO lbl-1000
                        var3_3 = $completion;
                        if ((var3_3.label & -2147483648) != 0) {
                            var3_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                /* synthetic */ Object result;
                                int label;
                                final /* synthetic */ map$$inlined$unsafeTransform$1$2 this$0;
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
                                continuation = (Continuation)$continuation.L$4;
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
                                continuation = (Continuation)$continuation.L$4;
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

                    /*
                     * WARNING - void declaration
                     */
                    @Nullable
                    public Object emit$$forInline(Object object, @NotNull Continuation continuation) {
                        void value;
                        void value2;
                        InlineMarker.mark(4);
                        new /* invalid duplicate definition of identical inner class */;
                        InlineMarker.mark(5);
                        Continuation continuation2 = continuation;
                        void value3 = value2;
                        boolean bl = false;
                        Continuation continuation3 = continuation;
                        void var7_7 = value3;
                        FlowCollector $receiver = this.$this_unsafeFlow$inlined;
                        boolean bl2 = false;
                        FlowCollector flowCollector = $receiver;
                        R r = this.this$0.$transform$inlined$1.invoke(value, continuation);
                        InlineMarker.mark(0);
                        Object object2 = flowCollector.emit(r, continuation);
                        InlineMarker.mark(2);
                        InlineMarker.mark(1);
                        return object2;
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
                    final /* synthetic */ map$$inlined$unsafeTransform$1 this$0;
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
    public static final <T, R> Flow<R> mapNotNull(@NotNull Flow<? extends T> $this$mapNotNull, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> transform2) {
        int $i$f$mapNotNull = 0;
        Flow<? extends T> $this$unsafeTransform$iv = $this$mapNotNull;
        boolean $i$f$unsafeTransform = false;
        boolean $i$f$unsafeFlow = false;
        return new Flow<R>($this$unsafeTransform$iv, transform2){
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
                    final /* synthetic */ mapNotNull$$inlined$unsafeTransform$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.this$0 = var2_2;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof mapNotNull$$inlined$unsafeTransform$1$2$1)) ** GOTO lbl-1000
                        var3_3 = $completion;
                        if ((var3_3.label & -2147483648) != 0) {
                            var3_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                /* synthetic */ Object result;
                                int label;
                                final /* synthetic */ mapNotNull$$inlined$unsafeTransform$1$2 this$0;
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
                                $i$a$-unsafeTransform-FlowKt__TransformKt$mapNotNull$1 = false;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.L$4 = continuation;
                                $continuation.L$5 = value;
                                $continuation.L$6 = $receiver;
                                $continuation.label = 1;
                                v0 = this.this$0.$transform$inlined$1.invoke(value, $continuation);
                                if (v0 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl41
                            }
                            case 1: {
                                $receiver = (FlowCollector)$continuation.L$6;
                                value = $continuation.L$5;
                                continuation = (Continuation)$continuation.L$4;
                                value = $continuation.L$3;
                                continuation = $continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v0 = $result;
lbl41:
                                // 2 sources

                                if (v0 != null) ** GOTO lbl44
                                v1 = Unit.INSTANCE;
                                ** GOTO lbl70
lbl44:
                                // 1 sources

                                transformed = v0;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.L$4 = continuation;
                                $continuation.L$5 = value;
                                $continuation.L$6 = $receiver;
                                $continuation.L$7 = transformed;
                                $continuation.label = 2;
                                v2 = $receiver.emit(transformed, $continuation);
                                if (v2 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl69
                            }
                            case 2: {
                                transformed = $continuation.L$7;
                                $receiver = (FlowCollector)$continuation.L$6;
                                value = $continuation.L$5;
                                continuation = (Continuation)$continuation.L$4;
                                value = $continuation.L$3;
                                continuation = $continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v2 = $result;
lbl69:
                                // 2 sources

                                v1 = Unit.INSTANCE;
lbl70:
                                // 2 sources

                                return v1;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    @Nullable
                    public Object emit$$forInline(Object object, @NotNull Continuation continuation) {
                        Object object2;
                        void value;
                        void value2;
                        InlineMarker.mark(4);
                        new /* invalid duplicate definition of identical inner class */;
                        InlineMarker.mark(5);
                        Continuation continuation2 = continuation;
                        void value3 = value2;
                        boolean bl = false;
                        Continuation continuation3 = continuation;
                        void var7_7 = value3;
                        FlowCollector $receiver = this.$this_unsafeFlow$inlined;
                        boolean bl2 = false;
                        R r = this.this$0.$transform$inlined$1.invoke(value, continuation);
                        if (r == null) {
                            object2 = Unit.INSTANCE;
                        } else {
                            R transformed = r;
                            InlineMarker.mark(0);
                            object2 = $receiver.emit(transformed, continuation);
                            InlineMarker.mark(2);
                            InlineMarker.mark(1);
                        }
                        return object2;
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
                    final /* synthetic */ mapNotNull$$inlined$unsafeTransform$1 this$0;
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
    public static final <T> Flow<IndexedValue<T>> withIndex(@NotNull Flow<? extends T> $this$withIndex) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<IndexedValue<? extends T>>($this$withIndex){
            final /* synthetic */ Flow $this_withIndex$inlined;
            {
                this.$this_withIndex$inlined = flow;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation $completion) {
                void index;
                void $this$collect$iv;
                void collector2;
                Continuation continuation = $completion;
                void $receiver = collector2;
                boolean bl = false;
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = 0;
                Flow flow = this.$this_withIndex$inlined;
                Continuation continuation2 = $completion;
                boolean $i$f$collect = false;
                Object object = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>((FlowCollector)$receiver, (Ref.IntRef)index){
                    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                    final /* synthetic */ Ref.IntRef $index$inlined;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.$index$inlined = intRef;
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
                        int n = this.$index$inlined.element;
                        this.$index$inlined.element = n + 1;
                        int index$iv = n;
                        boolean $i$f$checkIndexOverflow = false;
                        if (index$iv < 0) {
                            throw (Throwable)new ArithmeticException("Index overflow has happened");
                        }
                        Object object2 = this.$this_unsafeFlow$inlined.emit(new IndexedValue<void>(index$iv, value2), $completion);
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

    @NotNull
    public static final <T> Flow<T> onEach(@NotNull Flow<? extends T> $this$onEach, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> action) {
        Flow<? extends T> $this$unsafeTransform$iv = $this$onEach;
        boolean $i$f$unsafeTransform = false;
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$unsafeTransform$iv, action){
            final /* synthetic */ Flow $this_unsafeTransform$inlined;
            final /* synthetic */ Function2 $action$inlined;
            {
                this.$this_unsafeTransform$inlined = flow;
                this.$action$inlined = function2;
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
                    final /* synthetic */ onEach$$inlined$unsafeTransform$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.this$0 = var2_2;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof onEach$$inlined$unsafeTransform$1$2$1)) ** GOTO lbl-1000
                        var3_3 = $completion;
                        if ((var3_3.label & -2147483648) != 0) {
                            var3_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                /* synthetic */ Object result;
                                int label;
                                final /* synthetic */ onEach$$inlined$unsafeTransform$1$2 this$0;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                Object L$4;
                                Object L$5;
                                Object L$6;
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
                                $i$a$-unsafeTransform-FlowKt__TransformKt$onEach$1 = false;
                                v0 = this.this$0.$action$inlined;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.L$4 = continuation;
                                $continuation.L$5 = value;
                                $continuation.L$6 = $receiver;
                                $continuation.label = 1;
                                InlineMarker.mark(6);
                                v1 = v0.invoke(value, $continuation);
                                InlineMarker.mark(7);
                                v2 = v1;
                                if (v1 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl45
                            }
                            case 1: {
                                $receiver = (FlowCollector)$continuation.L$6;
                                value = $continuation.L$5;
                                continuation = (Continuation)$continuation.L$4;
                                value = $continuation.L$3;
                                continuation = $continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v2 = $result;
lbl45:
                                // 2 sources

                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.L$4 = continuation;
                                $continuation.L$5 = value;
                                $continuation.L$6 = $receiver;
                                $continuation.label = 2;
                                v3 = $receiver.emit(value, $continuation);
                                if (v3 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl67
                            }
                            case 2: {
                                $receiver = (FlowCollector)$continuation.L$6;
                                value = $continuation.L$5;
                                continuation = (Continuation)$continuation.L$4;
                                value = $continuation.L$3;
                                continuation = $continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v3 = $result;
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
        };
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T, R> Flow<R> scan(@NotNull Flow<? extends T> $this$scan, R initial, @BuilderInference @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> operation) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<R>($this$scan, initial, operation){
            final /* synthetic */ Flow $this_scan$inlined;
            final /* synthetic */ Object $initial$inlined;
            final /* synthetic */ Function3 $operation$inlined;
            {
                this.$this_scan$inlined = flow;
                this.$initial$inlined = object;
                this.$operation$inlined = function3;
            }

            /*
             * Unable to fully structure code
             */
            @Nullable
            public Object collect(@NotNull FlowCollector collector, @NotNull Continuation $completion) {
                if (!($completion instanceof scan$$inlined$unsafeFlow$1$1)) ** GOTO lbl-1000
                var3_3 = $completion;
                if ((var3_3.label & -2147483648) != 0) {
                    var3_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        /* synthetic */ Object result;
                        int label;
                        final /* synthetic */ scan$$inlined$unsafeFlow$1 this$0;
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
                        $i$a$-unsafeFlow-FlowKt__TransformKt$scan$1 = false;
                        var9_11 = new Ref.ObjectRef<T>();
                        var9_11.element = this.$initial$inlined;
                        $continuation.L$0 = this;
                        $continuation.L$1 = collector;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = $receiver;
                        $continuation.L$4 = accumulator;
                        $continuation.label = 1;
                        v0 = $receiver.emit(accumulator.element, $continuation);
                        if (v0 == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl35
                    }
                    case 1: {
                        accumulator = (Ref.ObjectRef)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v0 = $result;
lbl35:
                        // 2 sources

                        var10_13 = this.$this_scan$inlined;
                        var11_15 = $continuation;
                        $i$f$collect = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = collector;
                        $continuation.L$2 = continuation;
                        $continuation.L$3 = $receiver;
                        $continuation.L$4 = accumulator;
                        $continuation.L$5 = $this$collect$iv;
                        $continuation.label = 2;
                        v1 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>($receiver, accumulator, this){
                            final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                            final /* synthetic */ Ref.ObjectRef $accumulator$inlined;
                            final /* synthetic */ scan$$inlined$unsafeFlow$1 this$0;
                            {
                                this.$this_unsafeFlow$inlined = flowCollector;
                                this.$accumulator$inlined = objectRef;
                                this.this$0 = var3_3;
                            }

                            /*
                             * Unable to fully structure code
                             */
                            @Nullable
                            public Object emit(Object value, @NotNull Continuation $completion) {
                                if (!($completion instanceof scan$$inlined$unsafeFlow$1$lambda$1$1)) ** GOTO lbl-1000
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
                                        final /* synthetic */ scan$$inlined$unsafeFlow$1$lambda$1 this$0;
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
                                        $i$a$-collect-FlowKt__TransformKt$scan$1$1 = false;
                                        var9_11 = this.$accumulator$inlined;
                                        v0 = this.this$0.$operation$inlined;
                                        v1 = this.$accumulator$inlined.element;
                                        $continuation.L$0 = this;
                                        $continuation.L$1 = value;
                                        $continuation.L$2 = continuation;
                                        $continuation.L$3 = value;
                                        $continuation.L$4 = var9_11;
                                        $continuation.label = 1;
                                        InlineMarker.mark(6);
                                        v2 = v0.invoke(v1, value, $continuation);
                                        InlineMarker.mark(7);
                                        v3 = v2;
                                        if (v2 == var5_5) {
                                            var10_12 = var5_5;
                                            return var10_12;
                                        }
                                        ** GOTO lbl40
                                    }
                                    case 1: {
                                        var9_11 = (Ref.ObjectRef)$continuation.L$4;
                                        value = $continuation.L$3;
                                        continuation = (Continuation)$continuation.L$2;
                                        value = $continuation.L$1;
                                        this = $continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v3 = $result;
lbl40:
                                        // 2 sources

                                        var11_14 = v3;
                                        var9_11.element = var11_14;
                                        $continuation.L$0 = this;
                                        $continuation.L$1 = value;
                                        $continuation.L$2 = continuation;
                                        $continuation.L$3 = value;
                                        $continuation.label = 2;
                                        v4 = this.$this_unsafeFlow$inlined.emit(this.$accumulator$inlined.element, $continuation);
                                        if (v4 == var5_5) {
                                            var10_13 = var5_5;
                                            return var10_13;
                                        }
                                        ** GOTO lbl59
                                    }
                                    case 2: {
                                        value = $continuation.L$3;
                                        continuation = (Continuation)$continuation.L$2;
                                        value = $continuation.L$1;
                                        this = $continuation.L$0;
                                        ResultKt.throwOnFailure($result);
                                        v4 = $result;
lbl59:
                                        // 2 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }, var11_15);
                        if (v1 == var5_5) {
                            return var5_5;
                        }
                        ** GOTO lbl59
                    }
                    case 2: {
                        $this$collect$iv = (Flow)$continuation.L$5;
                        accumulator = (Ref.ObjectRef)$continuation.L$4;
                        $receiver = (FlowCollector)$continuation.L$3;
                        continuation = (Continuation)$continuation.L$2;
                        collector = (FlowCollector)$continuation.L$1;
                        this = $continuation.L$0;
                        ResultKt.throwOnFailure($result);
                        v1 = $result;
lbl59:
                        // 2 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <T> Flow<T> runningReduce(@NotNull Flow<? extends T> $this$runningReduce, @NotNull Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> operation) {
        boolean $i$f$unsafeFlow = false;
        return new Flow<T>($this$runningReduce, operation){
            final /* synthetic */ Flow $this_runningReduce$inlined;
            final /* synthetic */ Function3 $operation$inlined;
            {
                this.$this_runningReduce$inlined = flow;
                this.$operation$inlined = function3;
            }

            /*
             * WARNING - void declaration
             */
            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation $completion) {
                void accumulator;
                void $this$collect$iv;
                void collector2;
                Continuation continuation = $completion;
                void $receiver = collector2;
                boolean bl = false;
                Ref.ObjectRef<T> objectRef = new Ref.ObjectRef<T>();
                objectRef.element = NullSurrogateKt.NULL;
                Flow flow = this.$this_runningReduce$inlined;
                Continuation continuation2 = $completion;
                boolean $i$f$collect = false;
                Object object = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>((FlowCollector)$receiver, (Ref.ObjectRef)accumulator, this){
                    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
                    final /* synthetic */ Ref.ObjectRef $accumulator$inlined;
                    final /* synthetic */ runningReduce$$inlined$unsafeFlow$1 this$0;
                    {
                        this.$this_unsafeFlow$inlined = flowCollector;
                        this.$accumulator$inlined = objectRef;
                        this.this$0 = var3_3;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof runningReduce$$inlined$unsafeFlow$1$lambda$1$1)) ** GOTO lbl-1000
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
                                final /* synthetic */ runningReduce$$inlined$unsafeFlow$1$lambda$1 this$0;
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
                                $i$a$-collect-FlowKt__TransformKt$runningReduce$1$1 = false;
                                v0 = this.$accumulator$inlined;
                                if (this.$accumulator$inlined.element != NullSurrogateKt.NULL) ** GOTO lbl19
                                v1 = value;
                                ** GOTO lbl47
lbl19:
                                // 1 sources

                                var9_11 = v0;
                                v2 = this.this$0.$operation$inlined;
                                v3 = this.$accumulator$inlined.element;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.L$4 = var9_11;
                                $continuation.label = 1;
                                InlineMarker.mark(6);
                                v4 = v2.invoke(v3, value, $continuation);
                                InlineMarker.mark(7);
                                v5 = v4;
                                if (v4 == var5_5) {
                                    var10_12 = var5_5;
                                    return var10_12;
                                }
                                ** GOTO lbl44
                            }
                            case 1: {
                                var9_11 = (Ref.ObjectRef)$continuation.L$4;
                                value = $continuation.L$3;
                                continuation = (Continuation)$continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v5 = $result;
lbl44:
                                // 2 sources

                                var11_14 = v5;
                                v0 = var9_11;
                                v1 = var11_14;
lbl47:
                                // 2 sources

                                v0.element = v1;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.label = 2;
                                v6 = this.$this_unsafeFlow$inlined.emit(this.$accumulator$inlined.element, $continuation);
                                if (v6 == var5_5) {
                                    var10_13 = var5_5;
                                    return var10_13;
                                }
                                ** GOTO lbl65
                            }
                            case 2: {
                                value = $continuation.L$3;
                                continuation = (Continuation)$continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v6 = $result;
lbl65:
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
        };
    }
}

