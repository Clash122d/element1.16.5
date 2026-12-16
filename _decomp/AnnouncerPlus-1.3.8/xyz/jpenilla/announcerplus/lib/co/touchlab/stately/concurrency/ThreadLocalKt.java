// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.concurrency;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { """
                                                   \u0000\u0010
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005"B\u0010\u0000\u001a\u0004\u0018\u0001H\u0001"\u0004\b\u0000\u0010\u0001*\u0012\u0012\u0004\u0012\u0002H\u00010\u0002j\b\u0012\u0004\u0012\u0002H\u0001`\u00032\b\u0010\u0000\u001a\u0004\u0018\u00018\u00008F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005"\u0004\b\u0006\u0010\u0007¨\u0006\b""" }, d2 = { "value", "T", "Ljava/lang/ThreadLocal;", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/ThreadLocalRef;", "getValue", "(Ljava/lang/ThreadLocal;)Ljava/lang/Object;", "setValue", "(Ljava/lang/ThreadLocal;Ljava/lang/Object;)V", "stately-concurrency" })
public final class ThreadLocalKt
{
    @Nullable
    public static final <T> T getValue(@NotNull final ThreadLocal<T> $this$value) {
        Intrinsics.checkNotNullParameter($this$value, "<this>");
        return $this$value.get();
    }
    
    public static final <T> void setValue(@NotNull final ThreadLocal<T> $this$value, @Nullable final T value) {
        Intrinsics.checkNotNullParameter($this$value, "<this>");
        $this$value.set(value);
    }
}
