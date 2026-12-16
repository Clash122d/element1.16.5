// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicInteger;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\".\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u00032\u0006\u0010\u0000\u001a\u00020\u00018\u00c0\u0002@\u00c0\u0002X\u0080\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b" }, d2 = { "value", "", "Ljava/util/concurrent/atomic/AtomicInteger;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LocalAtomicInt;", "getValue", "(Ljava/util/concurrent/atomic/AtomicInteger;)I", "setValue", "(Ljava/util/concurrent/atomic/AtomicInteger;I)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class LocalAtomics_commonKt
{
    public static final int getValue(@NotNull final AtomicInteger $this$value) {
        final int $i$f$getValue = 0;
        return $this$value.get();
    }
    
    public static final void setValue(@NotNull final AtomicInteger $this$value, final int value) {
        final int $i$f$setValue = 0;
        $this$value.set(value);
    }
}
