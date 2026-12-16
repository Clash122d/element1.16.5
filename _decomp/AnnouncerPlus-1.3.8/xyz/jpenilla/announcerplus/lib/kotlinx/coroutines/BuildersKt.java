// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 4, d1 = { "xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/BuildersKt__BuildersKt", "xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/BuildersKt__Builders_commonKt" })
public final class BuildersKt
{
    public static final <T> T runBlocking(@NotNull final CoroutineContext context, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block) throws InterruptedException {
        return BuildersKt__BuildersKt.runBlocking(context, block);
    }
    
    @Nullable
    public static final <T> Object withContext(@NotNull final CoroutineContext context, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> $completion) {
        return BuildersKt__Builders_commonKt.withContext(context, (Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)$completion);
    }
    
    @NotNull
    public static final <T> Deferred<T> async(@NotNull final CoroutineScope $this$async, @NotNull final CoroutineContext context, @NotNull final CoroutineStart start, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block) {
        return BuildersKt__Builders_commonKt.async($this$async, context, start, block);
    }
    
    @Nullable
    public static final <T> Object invoke(@NotNull final CoroutineDispatcher $this$invoke, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> $completion) {
        return BuildersKt__Builders_commonKt.invoke($this$invoke, (Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)$completion);
    }
    
    @Nullable
    private static final Object invoke$$forInline(@NotNull final CoroutineDispatcher $this$invoke, @NotNull final Function2 block, @NotNull final Continuation $completion) {
        return BuildersKt__Builders_commonKt.invoke($this$invoke, (Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)$completion);
    }
    
    @NotNull
    public static final Job launch(@NotNull final CoroutineScope $this$launch, @NotNull final CoroutineContext context, @NotNull final CoroutineStart start, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ?> block) {
        return BuildersKt__Builders_commonKt.launch($this$launch, context, start, block);
    }
}
