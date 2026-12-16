// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import java.util.concurrent.Future;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableFutureHandle;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "future", "Ljava/util/concurrent/Future;", "(Ljava/util/concurrent/Future;)V", "dispose", "", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class DisposableFutureHandle implements DisposableHandle
{
    private final Future<?> future;
    
    @Override
    public void dispose() {
        this.future.cancel(false);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "DisposableFutureHandle[" + this.future + ']';
    }
    
    public DisposableFutureHandle(@NotNull final Future<?> future) {
        this.future = future;
    }
}
