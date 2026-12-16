// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.InlineMarker;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function4;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.CancellationException;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.ReplaceWith;
import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinNothingValueException;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0082\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\u001a\"\u0010\u000b\u001a\u00020\f*\u0006\u0012\u0002\b\u00030\u00022\u0010\b\u0002\u0010\r\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fH\u0007\u001a\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u0013H\u0007\u001am\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132D\b\b\u0010\u0015\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0002\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0016¢\u0006\u0002\b\u001cH\u0087\b\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001d\u001a\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u001fH\u0007\u001a!\u0010 \u001a\u00020!\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u0013H\u0087H\u00f8\u0001\u0000¢\u0006\u0002\u0010\"\u001a\u001e\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u001fH\u0007\u001a&\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\u0006\u0010%\u001a\u00020\u0001H\u0007\u001af\u0010&\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\b\b\u0002\u0010'\u001a\u00020(23\b\n\u0010)\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0*H\u0087\b\u00f8\u0001\u0000¢\u0006\u0002\u0010+\u001a\u0082\u0001\u0010,\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132Y\b\b\u0010)\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00120\u0002\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110(¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0-¢\u0006\u0002\b\u001cH\u0087\b\u00f8\u0001\u0000¢\u0006\u0002\u0010/\u001a'\u00100\u001a\b\u0012\u0004\u0012\u0002H\u001201\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u0013H\u0087H\u00f8\u0001\u0000¢\u0006\u0002\u0010\"\u001a'\u00102\u001a\b\u0012\u0004\u0012\u0002H\u001203\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u0013H\u0087H\u00f8\u0001\u0000¢\u0006\u0002\u0010\"\"\"\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\"\u0010\u0007\u001a\u00020\b*\u0006\u0012\u0002\b\u00030\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0004\u001a\u0004\b\u0007\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064" }, d2 = { "coroutineContext", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "getCoroutineContext$annotations", "(Lkotlinx/coroutines/flow/FlowCollector;)V", "getCoroutineContext", "(Lkotlinx/coroutines/flow/FlowCollector;)Lkotlin/coroutines/CoroutineContext;", "isActive", "", "isActive$annotations", "(Lkotlinx/coroutines/flow/FlowCollector;)Z", "cancel", "", "cause", "Ljava/util/concurrent/CancellationException;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellationException;", "cancellable", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlow;", "catch", "action", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function3;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/SharedFlow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "conflate", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/StateFlow;", "count", "", "(Lkotlinx/coroutines/flow/SharedFlow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "distinctUntilChanged", "flowOn", "context", "retry", "retries", "", "predicate", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "(Lkotlinx/coroutines/flow/SharedFlow;JLkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "retryWhen", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function4;", "attempt", "(Lkotlinx/coroutines/flow/SharedFlow;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "toList", "", "toSet", "", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class LintKt
{
    @Deprecated(level = DeprecationLevel.ERROR, message = "Applying 'cancellable' to a SharedFlow has no effect. See the SharedFlow documentation on Operator Fusion.", replaceWith = @ReplaceWith(imports = {}, expression = "this"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> cancellable(@NotNull final SharedFlow<? extends T> $this$cancellable) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Applying 'flowOn' to SharedFlow has no effect. See the SharedFlow documentation on Operator Fusion.", replaceWith = @ReplaceWith(imports = {}, expression = "this"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> flowOn(@NotNull final SharedFlow<? extends T> $this$flowOn, @NotNull final CoroutineContext context) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Applying 'conflate' to StateFlow has no effect. See the StateFlow documentation on Operator Fusion.", replaceWith = @ReplaceWith(imports = {}, expression = "this"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> conflate(@NotNull final StateFlow<? extends T> $this$conflate) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }
    
    @Deprecated(level = DeprecationLevel.ERROR, message = "Applying 'distinctUntilChanged' to StateFlow has no effect. See the StateFlow documentation on Operator Fusion.", replaceWith = @ReplaceWith(imports = {}, expression = "this"))
    @NotNull
    @java.lang.Deprecated
    public static final <T> Flow<T> distinctUntilChanged(@NotNull final StateFlow<? extends T> $this$distinctUntilChanged) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }
    
    @java.lang.Deprecated
    public static final boolean isActive(@NotNull final FlowCollector<?> $this$isActive) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }
    
    @Deprecated(message = "cancel() is resolved into the extension of outer CoroutineScope which is likely to be an error.Use currentCoroutineContext().cancel() instead or specify the receiver of cancel() explicitly", level = DeprecationLevel.ERROR, replaceWith = @ReplaceWith(imports = {}, expression = "currentCoroutineContext().cancel(cause)"))
    @java.lang.Deprecated
    public static final void cancel(@NotNull final FlowCollector<?> $this$cancel, @Nullable final CancellationException cause) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    @java.lang.Deprecated
    public static final CoroutineContext getCoroutineContext(@NotNull final FlowCollector<?> $this$coroutineContext) {
        FlowKt.noImpl();
        throw new KotlinNothingValueException();
    }
    
    @Deprecated(message = "SharedFlow never completes, so this operator has no effect.", level = DeprecationLevel.WARNING, replaceWith = @ReplaceWith(imports = {}, expression = "this"))
    @InlineOnly
    @java.lang.Deprecated
    private static final <T> Flow<T> catch(final SharedFlow<? extends T> $this$catch, final Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ?> action) {
        final int $i$f$catch = 0;
        if ($this$catch == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T>");
        }
        return FlowKt.catch((Flow<? extends T>)$this$catch, action);
    }
    
    @Deprecated(message = "SharedFlow never completes, so this operator has no effect.", level = DeprecationLevel.WARNING, replaceWith = @ReplaceWith(imports = {}, expression = "this"))
    @InlineOnly
    @java.lang.Deprecated
    private static final <T> Flow<T> retry(final SharedFlow<? extends T> $this$retry, final long retries, final Function2<? super Throwable, ? super Continuation<? super Boolean>, ?> predicate) {
        final int $i$f$retry = 0;
        if ($this$retry == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T>");
        }
        return FlowKt.retry((Flow<? extends T>)$this$retry, retries, predicate);
    }
    
    @Deprecated(message = "SharedFlow never completes, so this operator has no effect.", level = DeprecationLevel.WARNING, replaceWith = @ReplaceWith(imports = {}, expression = "this"))
    @InlineOnly
    @java.lang.Deprecated
    private static final <T> Flow<T> retryWhen(final SharedFlow<? extends T> $this$retryWhen, final Function4<? super FlowCollector<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ?> predicate) {
        final int $i$f$retryWhen = 0;
        if ($this$retryWhen == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T>");
        }
        return FlowKt.retryWhen((Flow<? extends T>)$this$retryWhen, predicate);
    }
    
    @Deprecated(message = "SharedFlow never completes, so this terminal operation never completes.", level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final <T> Object toList(final SharedFlow<? extends T> $this$toList, final Continuation<? super List<? extends T>> continuation) {
        final int $i$f$toList = 0;
        if ($this$toList == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T>");
        }
        final Flow flow = $this$toList;
        final List list = null;
        final int n = 1;
        final Object o = null;
        InlineMarker.mark(0);
        final Object list$default = FlowKt.toList$default(flow, list, continuation, n, o);
        InlineMarker.mark(1);
        return list$default;
    }
    
    @Deprecated(message = "SharedFlow never completes, so this terminal operation never completes.", level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final <T> Object toSet(final SharedFlow<? extends T> $this$toSet, final Continuation<? super Set<? extends T>> continuation) {
        final int $i$f$toSet = 0;
        if ($this$toSet == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T>");
        }
        final Flow flow = $this$toSet;
        final Set set = null;
        final int n = 1;
        final Object o = null;
        InlineMarker.mark(0);
        final Object set$default = FlowKt.toSet$default(flow, set, continuation, n, o);
        InlineMarker.mark(1);
        return set$default;
    }
    
    @Deprecated(message = "SharedFlow never completes, so this terminal operation never completes.", level = DeprecationLevel.WARNING)
    @InlineOnly
    @java.lang.Deprecated
    private static final <T> Object count(final SharedFlow<? extends T> $this$count, final Continuation<? super Integer> $completion) {
        final int $i$f$count = 0;
        if ($this$count == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T>");
        }
        final Flow $this$count2 = $this$count;
        InlineMarker.mark(0);
        final Object count = FlowKt.count((Flow<?>)$this$count2, $completion);
        InlineMarker.mark(1);
        return count;
    }
}
