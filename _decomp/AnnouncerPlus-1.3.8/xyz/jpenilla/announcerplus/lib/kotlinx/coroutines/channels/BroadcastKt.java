// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.EmptyCoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineContextKt;
import xyz.jpenilla.announcerplus.lib.kotlin.BuilderInference;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.AbstractCoroutineContextElement;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineExceptionHandler;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScopeKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Dispatchers;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.GlobalScope;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineScope;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u009c\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2-\b\u0002\u0010\n\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bj\u0004\u0018\u0001`\u00112/\b\u0001\u0010\u0012\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013¢\u0006\u0002\b\u0017\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a0\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00192\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a" }, d2 = { "broadcast", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BroadcastChannel;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "", "start", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineStart;", "onCompletion", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "cause", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionHandler;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ProducerScope;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/BroadcastChannel;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveChannel;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class BroadcastKt
{
    @NotNull
    public static final <E> BroadcastChannel<E> broadcast(@NotNull final ReceiveChannel<? extends E> $this$broadcast, final int capacity, @NotNull final CoroutineStart start) {
        final CoroutineScope plus = CoroutineScopeKt.plus(GlobalScope.INSTANCE, Dispatchers.getUnconfined());
        final int $i$f$CoroutineExceptionHandler = 0;
        final CoroutineScope scope = CoroutineScopeKt.plus(plus, new CoroutineExceptionHandler((CoroutineContext.Key)CoroutineExceptionHandler.Key) {
            @Override
            public void handleException(@NotNull final CoroutineContext context, @NotNull final Throwable exception) {
                final CoroutineContext $noName_0 = context;
                final int n = 0;
            }
        });
        return broadcast$default(scope, null, capacity, start, (Function1)new BroadcastKt$broadcast.BroadcastKt$broadcast$1((ReceiveChannel)$this$broadcast), (Function2)new BroadcastKt$broadcast.BroadcastKt$broadcast$2((ReceiveChannel)$this$broadcast, (Continuation)null), 1, null);
    }
    
    @NotNull
    public static final <E> BroadcastChannel<E> broadcast(@NotNull final CoroutineScope $this$broadcast, @NotNull final CoroutineContext context, final int capacity, @NotNull final CoroutineStart start, @Nullable final Function1<? super Throwable, Unit> onCompletion, @BuilderInference @NotNull final Function2<? super ProducerScope<? super E>, ? super Continuation<? super Unit>, ?> block) {
        final CoroutineContext newContext = CoroutineContextKt.newCoroutineContext($this$broadcast, context);
        final BroadcastChannel channel = BroadcastChannelKt.BroadcastChannel(capacity);
        final BroadcastCoroutine coroutine = start.isLazy() ? new LazyBroadcastCoroutine(newContext, channel, block) : new BroadcastCoroutine(newContext, channel, true);
        if (onCompletion != null) {
            coroutine.invokeOnCompletion(onCompletion);
        }
        coroutine.start(start, coroutine, block);
        return coroutine;
    }
    
    public static /* synthetic */ BroadcastChannel broadcast$default(final CoroutineScope $this$broadcast, CoroutineContext context, int capacity, CoroutineStart lazy, Function1 onCompletion, final Function2 block, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            context = EmptyCoroutineContext.INSTANCE;
        }
        if ((n & 0x2) != 0x0) {
            capacity = 1;
        }
        if ((n & 0x4) != 0x0) {
            lazy = CoroutineStart.LAZY;
        }
        if ((n & 0x8) != 0x0) {
            onCompletion = null;
        }
        return broadcast($this$broadcast, context, capacity, lazy, (Function1<? super Throwable, Unit>)onCompletion, (Function2<? super ProducerScope<? super Object>, ? super Continuation<? super Unit>, ?>)block);
    }
}
