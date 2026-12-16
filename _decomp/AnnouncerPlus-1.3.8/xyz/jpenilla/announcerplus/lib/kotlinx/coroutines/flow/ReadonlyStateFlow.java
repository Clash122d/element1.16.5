// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.FusibleFlow;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0006J\u001f\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0097A\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0012J&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00028\u0000X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/ReadonlyStateFlow;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/CancellableFlow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/FusibleFlow;", "flow", "(Lkotlinx/coroutines/flow/StateFlow;)V", "replayCache", "", "getReplayCache", "()Ljava/util/List;", "value", "getValue", "()Ljava/lang/Object;", "collect", "", "collector", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fuse", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class ReadonlyStateFlow<T> implements StateFlow<T>, CancellableFlow<T>, FusibleFlow<T>
{
    private final /* synthetic */ StateFlow<? extends T> $$delegate_0;
    
    @NotNull
    @Override
    public Flow<T> fuse(@NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        return StateFlowKt.fuseStateFlow((StateFlow<? extends T>)this, context, capacity, onBufferOverflow);
    }
    
    public ReadonlyStateFlow(@NotNull final StateFlow<? extends T> flow) {
        this.$$delegate_0 = flow;
    }
    
    @NotNull
    @Override
    public List<T> getReplayCache() {
        return (List<T>)this.$$delegate_0.getReplayCache();
    }
    
    @Override
    public T getValue() {
        return (T)this.$$delegate_0.getValue();
    }
    
    @InternalCoroutinesApi
    @Nullable
    @Override
    public Object collect(@NotNull final FlowCollector<? super T> collector, @NotNull final Continuation<? super Unit> continuation) {
        return this.$$delegate_0.collect(collector, continuation);
    }
}
