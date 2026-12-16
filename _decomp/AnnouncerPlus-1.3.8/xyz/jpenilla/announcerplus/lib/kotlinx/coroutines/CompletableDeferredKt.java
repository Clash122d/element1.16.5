// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0004\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a,\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\n\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f" }, d2 = { "CompletableDeferred", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletableDeferred;", "T", "value", "(Ljava/lang/Object;)Lkotlinx/coroutines/CompletableDeferred;", "parent", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "completeWith", "", "result", "Lxyz/jpenilla/announcerplus/lib/kotlin/Result;", "(Lkotlinx/coroutines/CompletableDeferred;Ljava/lang/Object;)Z", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class CompletableDeferredKt
{
    public static final <T> boolean completeWith(@NotNull final CompletableDeferred<T> $this$completeWith, @NotNull final Object result) {
        final Throwable exceptionOrNull-impl = Result.exceptionOrNull-impl(result);
        boolean b;
        if (exceptionOrNull-impl == null) {
            final Object it = result;
            final int n = 0;
            b = $this$completeWith.complete((T)it);
        }
        else {
            final Throwable it2 = exceptionOrNull-impl;
            final int n2 = 0;
            b = $this$completeWith.completeExceptionally(it2);
        }
        return b;
    }
    
    @NotNull
    public static final <T> CompletableDeferred<T> CompletableDeferred(@Nullable final Job parent) {
        return new CompletableDeferredImpl<T>(parent);
    }
    
    @NotNull
    public static final <T> CompletableDeferred<T> CompletableDeferred(final T value) {
        final CompletableDeferredImpl $this$apply = new CompletableDeferredImpl(null);
        final int n = 0;
        $this$apply.complete(value);
        return $this$apply;
    }
}
