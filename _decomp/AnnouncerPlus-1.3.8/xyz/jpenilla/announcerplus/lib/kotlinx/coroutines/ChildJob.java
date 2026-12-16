// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;

@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0006" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ChildJob;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "parentCancelled", "", "parentJob", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ParentJob;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
@InternalCoroutinesApi
public interface ChildJob extends Job
{
    @InternalCoroutinesApi
    void parentCancelled(@NotNull final ParentJob p0);
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 3)
    public static final class DefaultImpls
    {
        @Deprecated(message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.", level = DeprecationLevel.ERROR)
        @NotNull
        @java.lang.Deprecated
        public static Job plus(@NotNull final ChildJob $this, @NotNull final Job other) {
            return Job.DefaultImpls.plus($this, other);
        }
        
        @NotNull
        public static CoroutineContext plus(@NotNull final ChildJob $this, @NotNull final CoroutineContext context) {
            return Job.DefaultImpls.plus($this, context);
        }
        
        public static <R> R fold(@NotNull final ChildJob $this, final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
            return Job.DefaultImpls.fold($this, initial, operation);
        }
        
        @Nullable
        public static <E extends Element> E get(@NotNull final ChildJob $this, @NotNull final CoroutineContext.Key<E> key) {
            return Job.DefaultImpls.get($this, key);
        }
        
        @NotNull
        public static CoroutineContext minusKey(@NotNull final ChildJob $this, @NotNull final CoroutineContext.Key<?> key) {
            return Job.DefaultImpls.minusKey($this, key);
        }
    }
}
