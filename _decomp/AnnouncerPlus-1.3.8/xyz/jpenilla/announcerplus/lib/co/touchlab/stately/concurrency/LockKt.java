// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.concurrency;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.InlineMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.locks.ReentrantLock;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { """
                                                   \u0000\u0016
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u001a-\u0010\u0000\u001a\u0002H\u0001"\u0004\b\u0000\u0010\u0001*\u00060\u0002j\u0002`\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0005H\u0086\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0007
                                                   \u0005\b\u009920\u0001¨\u0006\u0007""" }, d2 = { "withLock", "T", "Ljava/util/concurrent/locks/ReentrantLock;", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/Lock;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "(Ljava/util/concurrent/locks/ReentrantLock;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "stately-concurrency" })
public final class LockKt
{
    public static final <T> T withLock(@NotNull final ReentrantLock $this$withLock, @NotNull final Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter($this$withLock, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        final int $i$f$withLock = 0;
        $this$withLock.lock();
        try {
            return (T)block.invoke();
        }
        finally {
            InlineMarker.finallyStart(1);
            $this$withLock.unlock();
            InlineMarker.finallyEnd(1);
        }
    }
}
