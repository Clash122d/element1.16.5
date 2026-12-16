// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.concurrency;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.atomic.AtomicReference;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { """
                                                   \u0000\u0010
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005">\u0010\u0000\u001a\u0002H\u0001"\u0004\b\u0000\u0010\u0001*\u0012\u0012\u0004\u0012\u0002H\u00010\u0002j\b\u0012\u0004\u0012\u0002H\u0001`\u00032\u0006\u0010\u0000\u001a\u00028\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005"\u0004\b\u0006\u0010\u0007¨\u0006\b""" }, d2 = { "value", "T", "Ljava/util/concurrent/atomic/AtomicReference;", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/AtomicReference;", "getValue", "(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Object;", "setValue", "(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;)V", "stately-concurrency" })
public final class AtomicReferenceKt
{
    public static final <T> T getValue(@NotNull final AtomicReference<T> $this$value) {
        Intrinsics.checkNotNullParameter($this$value, "<this>");
        return $this$value.get();
    }
    
    public static final <T> void setValue(@NotNull final AtomicReference<T> $this$value, final T value) {
        Intrinsics.checkNotNullParameter($this$value, "<this>");
        $this$value.set(value);
    }
}
