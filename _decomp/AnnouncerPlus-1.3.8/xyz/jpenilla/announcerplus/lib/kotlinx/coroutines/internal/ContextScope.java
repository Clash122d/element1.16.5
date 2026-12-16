// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScope;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ContextScope;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)V", "coroutineContext", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "toString", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ContextScope implements CoroutineScope
{
    @NotNull
    private final CoroutineContext coroutineContext;
    
    @NotNull
    @Override
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CoroutineScope(coroutineContext=" + this.getCoroutineContext() + ')';
    }
    
    public ContextScope(@NotNull final CoroutineContext context) {
        this.coroutineContext = context;
    }
}
