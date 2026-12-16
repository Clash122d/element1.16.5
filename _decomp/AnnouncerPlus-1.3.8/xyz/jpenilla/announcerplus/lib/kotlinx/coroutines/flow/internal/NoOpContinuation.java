// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c2\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000bH\u0016\u00f8\u0001\u0000¢\u0006\u0002\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/NoOpContinuation;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "()V", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "resumeWith", "", "result", "Lxyz/jpenilla/announcerplus/lib/kotlin/Result;", "(Ljava/lang/Object;)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class NoOpContinuation implements Continuation<Object>
{
    @NotNull
    private static final CoroutineContext context;
    public static final NoOpContinuation INSTANCE;
    
    @NotNull
    @Override
    public CoroutineContext getContext() {
        return NoOpContinuation.context;
    }
    
    @Override
    public void resumeWith(@NotNull final Object result) {
    }
    
    private NoOpContinuation() {
    }
    
    static {
        INSTANCE = new NoOpContinuation();
        context = EmptyCoroutineContext.INSTANCE;
    }
}
