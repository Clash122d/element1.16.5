/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package kotlinx.coroutines.flow;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__CollectionKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 4, 0}, bv={1, 0, 3}, k=5, d1={"\u0000(\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010#\n\u0002\b\u0002\u001a;\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0010\b\u0001\u0010\u0001*\n\u0012\u0006\b\u0000\u0012\u0002H\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0001H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0006\u001a7\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\b\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u001a7\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\f\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\rH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000f"}, d2={"toCollection", "C", "T", "", "Lkotlinx/coroutines/flow/Flow;", "destination", "(Lkotlinx/coroutines/flow/Flow;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toList", "", "", "(Lkotlinx/coroutines/flow/Flow;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toSet", "", "", "(Lkotlinx/coroutines/flow/Flow;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, xs="kotlinx/coroutines/flow/FlowKt")
final class FlowKt__CollectionKt {
    @Nullable
    public static final <T> Object toList(@NotNull Flow<? extends T> $this$toList, @NotNull List<T> destination, @NotNull Continuation<? super List<? extends T>> $completion) {
        return FlowKt.toCollection($this$toList, (Collection)destination, $completion);
    }

    public static /* synthetic */ Object toList$default(Flow flow, List list, Continuation continuation, int n, Object object) {
        if ((n & 1) != 0) {
            list = new ArrayList();
        }
        return FlowKt.toList(flow, list, continuation);
    }

    @Nullable
    public static final <T> Object toSet(@NotNull Flow<? extends T> $this$toSet, @NotNull Set<T> destination, @NotNull Continuation<? super Set<? extends T>> $completion) {
        return FlowKt.toCollection($this$toSet, (Collection)destination, $completion);
    }

    public static /* synthetic */ Object toSet$default(Flow flow, Set set, Continuation continuation, int n, Object object) {
        if ((n & 1) != 0) {
            set = new LinkedHashSet();
        }
        return FlowKt.toSet(flow, set, continuation);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public static final <T, C extends Collection<? super T>> Object toCollection(@NotNull Flow<? extends T> $this$toCollection, @NotNull C destination, @NotNull Continuation<? super C> $completion) {
        if (!($completion instanceof toCollection.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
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
                    return FlowKt.toCollection(null, null, this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$collect$iv = $this$toCollection;
                $i$f$collect = false;
                $continuation.L$0 = $this$toCollection;
                $continuation.L$1 = destination /* !! */ ;
                $continuation.L$2 = $this$collect$iv;
                $continuation.label = 1;
                v0 = $this$collect$iv.collect((FlowCollector)new FlowCollector<T>(destination /* !! */ ){
                    final /* synthetic */ Collection $destination$inlined;
                    {
                        this.$destination$inlined = collection;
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
                        this.$destination$inlined.add(value2);
                        return Unit.INSTANCE;
                    }
                }, $continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl28
            }
            case 1: {
                $this$collect$iv = (Flow)$continuation.L$2;
                destination /* !! */  = (Collection)$continuation.L$1;
                $this$toCollection = (Flow)$continuation.L$0;
                ResultKt.throwOnFailure($result);
                v0 = $result;
lbl28:
                // 2 sources

                return destination /* !! */ ;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

