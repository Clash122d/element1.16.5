// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletableDeferred;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Deferred;", "complete", "", "value", "(Ljava/lang/Object;)Z", "completeExceptionally", "exception", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public interface CompletableDeferred<T> extends Deferred<T>
{
    boolean complete(final T p0);
    
    boolean completeExceptionally(@NotNull final Throwable p0);
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 3)
    public static final class DefaultImpls
    {
        @Deprecated(message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.", level = DeprecationLevel.ERROR)
        @NotNull
        @java.lang.Deprecated
        public static <T> Job plus(@NotNull final CompletableDeferred<T> $this, @NotNull final Job other) {
            return Deferred.DefaultImpls.plus((Deferred<?>)$this, other);
        }
        
        @NotNull
        public static <T> CoroutineContext plus(@NotNull final CompletableDeferred<T> $this, @NotNull final CoroutineContext context) {
            return Deferred.DefaultImpls.plus((Deferred<?>)$this, context);
        }
        
        public static <T, R> R fold(@NotNull final CompletableDeferred<T> $this, final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
            return Deferred.DefaultImpls.fold((Deferred<?>)$this, initial, operation);
        }
        
        @Nullable
        public static <T, E extends Element> E get(@NotNull final CompletableDeferred<T> $this, @NotNull final CoroutineContext.Key<E> key) {
            return Deferred.DefaultImpls.get((Deferred<?>)$this, key);
        }
        
        @NotNull
        public static <T> CoroutineContext minusKey(@NotNull final CompletableDeferred<T> $this, @NotNull final CoroutineContext.Key<?> key) {
            return Deferred.DefaultImpls.minusKey((Deferred<?>)$this, key);
        }
    }
}
