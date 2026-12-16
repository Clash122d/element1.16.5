// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.DispatchedContinuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000\u001a3\u0010\u0005\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u00022\u001a\b\u0004\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0086H\u00f8\u0001\u0000¢\u0006\u0002\u0010\n\u001a3\u0010\u000b\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u00022\u001a\b\u0004\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0080H\u00f8\u0001\u0000¢\u0006\u0002\u0010\n\u001a\u0018\u0010\f\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\r\u001a\u00020\u000eH\u0007\u001a\u0018\u0010\u000f\u001a\u00020\t*\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012" }, d2 = { "getOrCreateCancellableContinuation", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl;", "T", "delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "suspendCancellableCoroutine", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suspendCancellableCoroutineReusable", "disposeOnCancellation", "handle", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "removeOnCancellation", "node", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/LockFreeLinkedListNode;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class CancellableContinuationKt
{
    @Nullable
    public static final <T> Object suspendCancellableCoroutine(@NotNull final Function1<? super CancellableContinuation<? super T>, Unit> block, @NotNull final Continuation<? super T> $completion) {
        final int $i$f$suspendCancellableCoroutine = 0;
        final Continuation uCont = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont), 1);
        cancellable.initCancellability();
        block.invoke(cancellable);
        final Object result = cancellable.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    @Nullable
    private static final Object suspendCancellableCoroutine$$forInline(@NotNull final Function1 block, @NotNull final Continuation frame) {
        final int $i$f$suspendCancellableCoroutine = 0;
        InlineMarker.mark(0);
        final Continuation uCont = frame;
        final int n = 0;
        final CancellableContinuationImpl cancellable = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont), 1);
        cancellable.initCancellability();
        block.invoke(cancellable);
        final Object result = cancellable.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(frame);
        }
        InlineMarker.mark(1);
        return result;
    }
    
    @Nullable
    public static final <T> Object suspendCancellableCoroutineReusable(@NotNull final Function1<? super CancellableContinuation<? super T>, Unit> block, @NotNull final Continuation<? super T> $completion) {
        final int $i$f$suspendCancellableCoroutineReusable = 0;
        final Continuation uCont = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable = getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(uCont));
        block.invoke(cancellable);
        final Object result = cancellable.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    @Nullable
    private static final Object suspendCancellableCoroutineReusable$$forInline(@NotNull final Function1 block, @NotNull final Continuation frame) {
        final int $i$f$suspendCancellableCoroutineReusable = 0;
        InlineMarker.mark(0);
        final Continuation uCont = frame;
        final int n = 0;
        final CancellableContinuationImpl cancellable = getOrCreateCancellableContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(uCont));
        block.invoke(cancellable);
        final Object result = cancellable.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(frame);
        }
        InlineMarker.mark(1);
        return result;
    }
    
    @NotNull
    public static final <T> CancellableContinuationImpl<T> getOrCreateCancellableContinuation(@NotNull final Continuation<? super T> delegate) {
        if (!(delegate instanceof DispatchedContinuation)) {
            return new CancellableContinuationImpl<T>((Continuation<? super Object>)delegate, 2);
        }
        final CancellableContinuationImpl claimReusableCancellableContinuation = ((DispatchedContinuation)delegate).claimReusableCancellableContinuation();
        if (claimReusableCancellableContinuation != null) {
            final CancellableContinuationImpl it = claimReusableCancellableContinuation;
            final int n = 0;
            final CancellableContinuationImpl cancellableContinuationImpl = it.resetStateReusable() ? it : null;
            if (cancellableContinuationImpl != null) {
                return cancellableContinuationImpl;
            }
        }
        return new CancellableContinuationImpl<T>(delegate, 2);
    }
    
    public static final void removeOnCancellation(@NotNull final CancellableContinuation<?> $this$removeOnCancellation, @NotNull final LockFreeLinkedListNode node) {
        final CancelHandlerBase $this$asHandler$iv = new RemoveOnCancel(node);
        final int $i$f$getAsHandler = 0;
        $this$removeOnCancellation.invokeOnCancellation($this$asHandler$iv);
    }
    
    @InternalCoroutinesApi
    public static final void disposeOnCancellation(@NotNull final CancellableContinuation<?> $this$disposeOnCancellation, @NotNull final DisposableHandle handle) {
        final CancelHandlerBase $this$asHandler$iv = new DisposeOnCancel(handle);
        final int $i$f$getAsHandler = 0;
        $this$disposeOnCancellation.invokeOnCancellation($this$asHandler$iv);
    }
}
