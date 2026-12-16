// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u001f\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u0010\nR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/CancellableFlowImpl;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/CancellableFlow;", "flow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;)V", "collect", "", "collector", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class CancellableFlowImpl<T> implements CancellableFlow<T>
{
    private final Flow<T> flow;
    
    @Nullable
    @Override
    public Object collect(@NotNull final FlowCollector<? super T> collector, @NotNull final Continuation<? super Unit> $completion) {
        final Flow $this$collect$iv = this.flow;
        final int $i$f$collect = 0;
        final Object collect = $this$collect$iv.collect(new FlowCollector<T>(collector) {
            @Nullable
            @Override
            public Object emit(final Object value, @NotNull final Continuation $completion) {
                final Object it = value;
                final int n = 0;
                final int $i$f$currentCoroutineContext = 0;
                JobKt.ensureActive($completion.getContext());
                final Object emit = this.$collector$inlined.emit(it, $completion);
                if (emit == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return emit;
                }
                return Unit.INSTANCE;
            }
        }, $completion);
        if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return collect;
        }
        return Unit.INSTANCE;
    }
    
    public CancellableFlowImpl(@NotNull final Flow<? extends T> flow) {
        this.flow = (Flow<T>)flow;
    }
}
