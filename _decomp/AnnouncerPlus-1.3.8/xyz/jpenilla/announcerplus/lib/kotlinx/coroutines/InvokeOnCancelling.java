// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00010\u0011B8\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012'\u0010\n\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\t¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR7\u0010\n\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\t8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f¨\u0006\u0010" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/InvokeOnCancelling;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "job", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "cause", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandler;", "handler", "<init>", "(Lkotlinx/coroutines/Job;Lkotlin/jvm/functions/Function1;)V", "invoke", "(Ljava/lang/Throwable;)V", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobCancellingNode;" })
final class InvokeOnCancelling extends JobCancellingNode<Job>
{
    private volatile int _invoked;
    private static final AtomicIntegerFieldUpdater _invoked$FU;
    private final Function1<Throwable, Unit> handler;
    
    @Override
    public void invoke(@Nullable final Throwable cause) {
        if (InvokeOnCancelling._invoked$FU.compareAndSet(this, 0, 1)) {
            this.handler.invoke(cause);
        }
    }
    
    public InvokeOnCancelling(@NotNull final Job job, @NotNull final Function1<? super Throwable, Unit> handler) {
        super(job);
        this.handler = (Function1<Throwable, Unit>)handler;
        this._invoked = 0;
    }
    
    static {
        _invoked$FU = AtomicIntegerFieldUpdater.newUpdater(InvokeOnCancelling.class, "_invoked");
    }
}
