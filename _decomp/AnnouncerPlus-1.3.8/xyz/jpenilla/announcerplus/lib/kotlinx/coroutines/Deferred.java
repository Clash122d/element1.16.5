// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectClause1;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0000\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0011\u0010\u0007\u001a\u00028\u0000H¦@\u00f8\u0001\u0000¢\u0006\u0002\u0010\bJ\r\u0010\t\u001a\u00028\u0000H'¢\u0006\u0002\u0010\nJ\n\u0010\u000b\u001a\u0004\u0018\u00010\fH'R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Deferred;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "onAwait", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectClause1;", "getOnAwait", "()Lkotlinx/coroutines/selects/SelectClause1;", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompleted", "()Ljava/lang/Object;", "getCompletionExceptionOrNull", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public interface Deferred<T> extends Job
{
    @Nullable
    Object await(@NotNull final Continuation<? super T> p0);
    
    @NotNull
    SelectClause1<T> getOnAwait();
    
    @ExperimentalCoroutinesApi
    T getCompleted();
    
    @ExperimentalCoroutinesApi
    @Nullable
    Throwable getCompletionExceptionOrNull();
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 3)
    public static final class DefaultImpls
    {
        @Deprecated(message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.", level = DeprecationLevel.ERROR)
        @NotNull
        @java.lang.Deprecated
        public static <T> Job plus(@NotNull final Deferred<? extends T> $this, @NotNull final Job other) {
            return Job.DefaultImpls.plus($this, other);
        }
        
        @NotNull
        public static <T> CoroutineContext plus(@NotNull final Deferred<? extends T> $this, @NotNull final CoroutineContext context) {
            return Job.DefaultImpls.plus($this, context);
        }
        
        public static <T, R> R fold(@NotNull final Deferred<? extends T> $this, final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
            return Job.DefaultImpls.fold($this, initial, operation);
        }
        
        @Nullable
        public static <T, E extends Element> E get(@NotNull final Deferred<? extends T> $this, @NotNull final CoroutineContext.Key<E> key) {
            return Job.DefaultImpls.get($this, key);
        }
        
        @NotNull
        public static <T> CoroutineContext minusKey(@NotNull final Deferred<? extends T> $this, @NotNull final CoroutineContext.Key<?> key) {
            return Job.DefaultImpls.minusKey($this, key);
        }
    }
}
