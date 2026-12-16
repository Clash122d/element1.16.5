// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.util.concurrent.CancellationException;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\n\u0010\u000b\u001a\u0004\u0018\u00010\u0000H\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016R\u0010\u0010\b\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CopyableThrowable;", "message", "", "cause", "", "job", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "(Ljava/lang/String;Ljava/lang/Throwable;Lkotlinx/coroutines/Job;)V", "createCopy", "equals", "", "other", "", "fillInStackTrace", "hashCode", "", "toString", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class JobCancellationException extends CancellationException implements CopyableThrowable<JobCancellationException>
{
    @JvmField
    @NotNull
    public final Job job;
    
    @NotNull
    @Override
    public Throwable fillInStackTrace() {
        if (DebugKt.getDEBUG()) {
            return super.fillInStackTrace();
        }
        this.setStackTrace(new StackTraceElement[0]);
        return this;
    }
    
    @Nullable
    @Override
    public JobCancellationException createCopy() {
        if (DebugKt.getDEBUG()) {
            final String message = this.getMessage();
            Intrinsics.checkNotNull(message);
            return new JobCancellationException(message, this, this.job);
        }
        return null;
    }
    
    @NotNull
    @Override
    public String toString() {
        return super.toString() + "; job=" + this.job;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other == this || (other instanceof JobCancellationException && Intrinsics.areEqual(((JobCancellationException)other).getMessage(), this.getMessage()) && Intrinsics.areEqual(((JobCancellationException)other).job, this.job) && Intrinsics.areEqual(((JobCancellationException)other).getCause(), this.getCause()));
    }
    
    @Override
    public int hashCode() {
        final String message = this.getMessage();
        Intrinsics.checkNotNull(message);
        final int n = (message.hashCode() * 31 + this.job.hashCode()) * 31;
        final Throwable cause = this.getCause();
        return n + ((cause != null) ? cause.hashCode() : 0);
    }
    
    public JobCancellationException(@NotNull final String message, @Nullable final Throwable cause, @NotNull final Job job) {
        super(message);
        this.job = job;
        if (cause != null) {
            this.initCause(cause);
        }
    }
}
