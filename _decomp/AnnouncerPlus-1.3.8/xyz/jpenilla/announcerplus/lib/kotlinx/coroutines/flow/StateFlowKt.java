// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.NullSurrogateKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u0002H\b¢\u0006\u0002\u0010\n\u001a6\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\b0\f\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a\u001a\u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00110\u00072\u0006\u0010\u0016\u001a\u00020\u0011H\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003¨\u0006\u0017" }, d2 = { "NONE", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "getNONE$annotations", "()V", "PENDING", "getPENDING$annotations", "MutableStateFlow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableStateFlow;", "T", "value", "(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;", "fuseStateFlow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlow;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "increment", "", "delta", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class StateFlowKt
{
    private static final Symbol NONE;
    private static final Symbol PENDING;
    
    @NotNull
    public static final <T> MutableStateFlow<T> MutableStateFlow(final T value) {
        Object null = value;
        if (value == null) {
            null = NullSurrogateKt.NULL;
        }
        return new StateFlowImpl<T>(null);
    }
    
    public static final void increment(@NotNull final MutableStateFlow<Integer> $this$increment, final int delta) {
        int current;
        do {
            current = $this$increment.getValue().intValue();
        } while (!$this$increment.compareAndSet(current, current + delta));
    }
    
    @NotNull
    public static final <T> Flow<T> fuseStateFlow(@NotNull final StateFlow<? extends T> $this$fuseStateFlow, @NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (capacity == -1) {
                throw new AssertionError();
            }
        }
        final int n2 = 1;
        Label_0061: {
            if (0 <= capacity) {
                if (n2 >= capacity) {
                    break Label_0061;
                }
            }
            if (capacity != -2) {
                return SharedFlowKt.fuseSharedFlow((SharedFlow<? extends T>)$this$fuseStateFlow, context, capacity, onBufferOverflow);
            }
        }
        if (onBufferOverflow == BufferOverflow.DROP_OLDEST) {
            return (Flow<T>)$this$fuseStateFlow;
        }
        return SharedFlowKt.fuseSharedFlow((SharedFlow<? extends T>)$this$fuseStateFlow, context, capacity, onBufferOverflow);
    }
    
    static {
        NONE = new Symbol("NONE");
        PENDING = new Symbol("PENDING");
    }
}
