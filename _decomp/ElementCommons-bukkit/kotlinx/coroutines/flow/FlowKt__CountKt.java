/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__CountKt;
import kotlinx.coroutines.flow.FlowKt__CountKt$count$;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004\u001aE\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000b"}, d2={"count", "", "T", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__CountKt {
    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object count(@NotNull Flow<? extends T> $this$count, @NotNull Continuation<? super Integer> $completion) {
        if (!($completion instanceof count.1)) ** GOTO lbl-1000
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
                    return FlowKt.count(null, this);
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                var2_5 = new Ref.IntRef();
                var2_5.element = 0;
                $this$collect$iv = $this$count;
                $i$f$collect = false;
                $continuation.L$0 = $this$count;
                $continuation.L$1 = i;
                $continuation.L$2 = $this$collect$iv;
                $continuation.label = 1;
                v0 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>(i){
                    final /* synthetic */ Ref.IntRef $i$inlined;
                    {
                        this.$i$inlined = intRef;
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
                        Ref.IntRef intRef = this.$i$inlined;
                        ++intRef.element;
                        int cfr_ignored_0 = intRef.element;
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
                i = (Ref.IntRef)$continuation.L$1;
                $this$count = (Flow)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl30:
                // 2 sources

                return Boxing.boxInt(i.element);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final <T> Object count(@NotNull Flow<? extends T> $this$count, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> predicate, @NotNull Continuation<? super Integer> $completion) {
        if (!($completion instanceof count.3)) ** GOTO lbl-1000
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
                    return FlowKt.count(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                var3_6 = new Ref.IntRef();
                var3_6.element = 0;
                $this$collect$iv = $this$count;
                $i$f$collect = false;
                $continuation.L$0 = $this$count;
                $continuation.L$1 = predicate;
                $continuation.L$2 = i;
                $continuation.L$3 = $this$collect$iv;
                $continuation.label = 1;
                v0 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>(predicate, i){
                    final /* synthetic */ Function2 $predicate$inlined;
                    final /* synthetic */ Ref.IntRef $i$inlined;
                    {
                        this.$predicate$inlined = function2;
                        this.$i$inlined = intRef;
                    }

                    /*
                     * Unable to fully structure code
                     */
                    @Nullable
                    public Object emit(Object value, @NotNull Continuation $completion) {
                        if (!($completion instanceof count$$inlined$collect$2$1)) ** GOTO lbl-1000
                        var3_3 = $completion;
                        if ((var3_3.label & -2147483648) != 0) {
                            var3_3.label -= -2147483648;
                        } else lbl-1000:
                        // 2 sources

                        {
                            $continuation = new ContinuationImpl(this, $completion){
                                /* synthetic */ Object result;
                                int label;
                                final /* synthetic */ count$$inlined$collect$2 this$0;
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
                                value = value;
                                $i$a$-collect-FlowKt__CountKt$count$4 = false;
                                $continuation.L$0 = this;
                                $continuation.L$1 = value;
                                $continuation.L$2 = continuation;
                                $continuation.L$3 = value;
                                $continuation.label = 1;
                                InlineMarker.mark(6);
                                v0 = this.$predicate$inlined.invoke(value, $continuation);
                                InlineMarker.mark(7);
                                v1 = v0;
                                if (v0 == var5_5) {
                                    return var5_5;
                                }
                                ** GOTO lbl34
                            }
                            case 1: {
                                value = $continuation.L$3;
                                continuation = (Continuation)$continuation.L$2;
                                value = $continuation.L$1;
                                this = $continuation.L$0;
                                ResultKt.throwOnFailure($result);
                                v1 = $result;
lbl34:
                                // 2 sources

                                if (((Boolean)v1).booleanValue()) {
                                    v2 = this.$i$inlined;
                                    ++v2.element;
                                    v2.element;
                                }
                                return Unit.INSTANCE;
                            }
                        }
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
                i = (Ref.IntRef)$continuation.L$2;
                predicate = (Function2)$continuation.L$1;
                $this$count = (Flow)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl32:
                // 2 sources

                return Boxing.boxInt(i.element);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

