// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.Flow;
import xyz.jpenilla.announcerplus.lib.kotlin.BuilderInference;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowCollector;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ScopeCoroutine;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aN\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022/\b\u0005\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tH\u0081\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\n\u001a\u0018\u0010\u000b\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\r\u001a\u00020\u000eH\u0001\u001a\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0080\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012" }, d2 = { "unsafeFlow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "T", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "checkContext", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/SafeCollector;", "currentContext", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "transitiveCoroutineParent", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "collectJob", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class SafeCollector_commonKt
{
    @JvmName(name = "checkContext")
    public static final void checkContext(@NotNull final SafeCollector<?> $this$checkContext, @NotNull final CoroutineContext currentContext) {
        final int result = currentContext.fold(0, (Function2<? super Integer, ? super CoroutineContext.Element, ? extends Integer>)new SafeCollector_commonKt$checkContext$result.SafeCollector_commonKt$checkContext$result$1((SafeCollector)$this$checkContext)).intValue();
        if (result != $this$checkContext.collectContextSize) {
            throw new IllegalStateException(("Flow invariant is violated:\n" + "\t\tFlow was collected in " + $this$checkContext.collectContext + ",\n" + "\t\tbut emission happened in " + currentContext + ".\n" + "\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
        }
    }
    
    @Nullable
    public static final Job transitiveCoroutineParent(@Nullable Job $this$transitiveCoroutineParent, @Nullable final Job collectJob) {
        while ($this$transitiveCoroutineParent != null) {
            if ($this$transitiveCoroutineParent == collectJob) {
                return $this$transitiveCoroutineParent;
            }
            if (!($this$transitiveCoroutineParent instanceof ScopeCoroutine)) {
                return $this$transitiveCoroutineParent;
            }
            $this$transitiveCoroutineParent = ((ScopeCoroutine)$this$transitiveCoroutineParent).getParent$kotlinx_coroutines_core();
        }
        return null;
    }
    
    @PublishedApi
    @NotNull
    public static final <T> Flow<T> unsafeFlow(@BuilderInference @NotNull final Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ?> block) {
        final int $i$f$unsafeFlow = 0;
        return (Flow<T>)new SafeCollector_commonKt$unsafeFlow.SafeCollector_commonKt$unsafeFlow$1((Function2)block);
    }
}
