// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.concurrency;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicInteger;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { """
                                                   \u0000\u0012
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005",\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005"\u0004\b\u0006\u0010\u0007¨\u0006\b""" }, d2 = { "value", "", "Ljava/util/concurrent/atomic/AtomicInteger;", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/AtomicInt;", "getValue", "(Ljava/util/concurrent/atomic/AtomicInteger;)I", "setValue", "(Ljava/util/concurrent/atomic/AtomicInteger;I)V", "stately-concurrency" })
public final class AtomicIntKt
{
    public static final int getValue(@NotNull final AtomicInteger $this$value) {
        Intrinsics.checkNotNullParameter($this$value, "<this>");
        return $this$value.get();
    }
    
    public static final void setValue(@NotNull final AtomicInteger $this$value, final int value) {
        Intrinsics.checkNotNullParameter($this$value, "<this>");
        $this$value.set(value);
    }
}
