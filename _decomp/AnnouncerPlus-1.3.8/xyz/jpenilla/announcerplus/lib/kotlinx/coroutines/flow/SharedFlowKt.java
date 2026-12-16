// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.ChannelFlowOperatorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a0\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b\u001a6\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00060\r\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a#\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010\u0017\u001a+\u0010\u0018\u001a\u00020\u0019*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0002\u0010\u001b\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003¨\u0006\u001c" }, d2 = { "NO_VALUE", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "getNO_VALUE$annotations", "()V", "MutableSharedFlow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableSharedFlow;", "T", "replay", "", "extraBufferCapacity", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "fuseSharedFlow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlow;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "getBufferAt", "", "", "index", "", "([Ljava/lang/Object;J)Ljava/lang/Object;", "setBufferAt", "", "item", "([Ljava/lang/Object;JLjava/lang/Object;)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class SharedFlowKt
{
    @JvmField
    @NotNull
    public static final Symbol NO_VALUE;
    
    @NotNull
    public static final <T> MutableSharedFlow<T> MutableSharedFlow(final int replay, final int extraBufferCapacity, @NotNull final BufferOverflow onBufferOverflow) {
        if (replay < 0) {
            final int n = 0;
            throw new IllegalArgumentException(("replay cannot be negative, but was " + replay).toString());
        }
        if (extraBufferCapacity < 0) {
            final int n2 = 0;
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + extraBufferCapacity).toString());
        }
        if (replay <= 0 && extraBufferCapacity <= 0 && onBufferOverflow != BufferOverflow.SUSPEND) {
            final int n3 = 0;
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + onBufferOverflow).toString());
        }
        final int bufferCapacity0 = replay + extraBufferCapacity;
        final int bufferCapacity2 = (bufferCapacity0 < 0) ? Integer.MAX_VALUE : bufferCapacity0;
        return new SharedFlowImpl<T>(replay, bufferCapacity2, onBufferOverflow);
    }
    
    private static final Object getBufferAt(final Object[] $this$getBufferAt, final long index) {
        return $this$getBufferAt[(int)index & $this$getBufferAt.length - 1];
    }
    
    private static final void setBufferAt(final Object[] $this$setBufferAt, final long index, final Object item) {
        $this$setBufferAt[(int)index & $this$setBufferAt.length - 1] = item;
    }
    
    @NotNull
    public static final <T> Flow<T> fuseSharedFlow(@NotNull final SharedFlow<? extends T> $this$fuseSharedFlow, @NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        if ((capacity == 0 || capacity == -3) && onBufferOverflow == BufferOverflow.SUSPEND) {
            return (Flow<T>)$this$fuseSharedFlow;
        }
        return (Flow)new ChannelFlowOperatorImpl($this$fuseSharedFlow, context, capacity, onBufferOverflow);
    }
    
    static {
        NO_VALUE = new Symbol("NO_VALUE");
    }
}
