// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.util.concurrent.CancellationException;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u000f\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\n\u0010\n\u001a\u0004\u0018\u00010\u0000H\u0016R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CopyableThrowable;", "message", "", "(Ljava/lang/String;)V", "coroutine", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "(Ljava/lang/String;Lkotlinx/coroutines/Job;)V", "createCopy", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class TimeoutCancellationException extends CancellationException implements CopyableThrowable<TimeoutCancellationException>
{
    @JvmField
    @Nullable
    public final Job coroutine;
    
    @Nullable
    @Override
    public TimeoutCancellationException createCopy() {
        String message;
        if ((message = this.getMessage()) == null) {
            message = "";
        }
        final TimeoutCancellationException it = new TimeoutCancellationException(message, this.coroutine);
        final int n = 0;
        it.initCause(this);
        return it;
    }
    
    public TimeoutCancellationException(@NotNull final String message, @Nullable final Job coroutine) {
        super(message);
        this.coroutine = coroutine;
    }
    
    public TimeoutCancellationException(@NotNull final String message) {
        this(message, (Job)null);
    }
}
