// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.util.concurrent.CancellationException;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChildCancelledException;", "Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellationException;", "()V", "fillInStackTrace", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ChildCancelledException extends CancellationException
{
    @NotNull
    @Override
    public Throwable fillInStackTrace() {
        if (DebugKt.getDEBUG()) {
            return super.fillInStackTrace();
        }
        this.setStackTrace(new StackTraceElement[0]);
        return this;
    }
    
    public ChildCancelledException() {
        super("Child of the scoped flow was cancelled");
    }
}
