// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.DispatchedContinuationKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0082\b\u001a\u001e\u0010\u0006\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0000\u001a>\u0010\u0006\u001a\u00020\u0001\"\u0004\b\u0000\u0010\b*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0003\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\b0\u0003H\u0007\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000b\u001ay\u0010\u0006\u001a\u00020\u0001\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\b*\u001e\b\u0001\u0012\u0004\u0012\u0002H\f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0003\u0012\u0006\u0012\u0004\u0018\u00010\n0\r2\u0006\u0010\u000e\u001a\u0002H\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\b0\u00032%\b\u0002\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015" }, d2 = { "runSafely", "", "completion", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "startCoroutineCancellable", "fatalCompletion", "T", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "R", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "receiver", "onCancellation", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "cause", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;Lkotlin/jvm/functions/Function1;)V", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class CancellableKt
{
    @InternalCoroutinesApi
    public static final <T> void startCoroutineCancellable(@NotNull final Function1<? super Continuation<? super T>, ?> $this$startCoroutineCancellable, @NotNull final Continuation<? super T> completion) {
        final int $i$f$runSafely = 0;
        try {
            final int n = 0;
            final Continuation<Object> intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super Object>)IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted((Function1<? super Continuation<? super Object>, ?>)$this$startCoroutineCancellable, (Continuation<? super Object>)completion));
            final Result.Companion companion = Result.Companion;
            DispatchedContinuationKt.resumeCancellableWith$default(intercepted, Result.constructor-impl(Unit.INSTANCE), null, 2, null);
        }
        catch (final Throwable e$iv) {
            final Result.Companion companion2 = Result.Companion;
            completion.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
        }
    }
    
    public static final <R, T> void startCoroutineCancellable(@NotNull final Function2<? super R, ? super Continuation<? super T>, ?> $this$startCoroutineCancellable, final R receiver, @NotNull final Continuation<? super T> completion, @Nullable final Function1<? super Throwable, Unit> onCancellation) {
        final int $i$f$runSafely = 0;
        try {
            final int n = 0;
            final Continuation<? super Object> intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super Object>)IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted((Function2<? super R, ? super Continuation<? super Object>, ?>)$this$startCoroutineCancellable, receiver, (Continuation<? super Object>)completion));
            final Result.Companion companion = Result.Companion;
            DispatchedContinuationKt.resumeCancellableWith(intercepted, Result.constructor-impl(Unit.INSTANCE), onCancellation);
        }
        catch (final Throwable e$iv) {
            final Result.Companion companion2 = Result.Companion;
            completion.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
        }
    }
    
    public static final void startCoroutineCancellable(@NotNull final Continuation<? super Unit> $this$startCoroutineCancellable, @NotNull final Continuation<?> fatalCompletion) {
        final int $i$f$runSafely = 0;
        try {
            final int n = 0;
            final Continuation<Object> intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super Object>)$this$startCoroutineCancellable);
            final Result.Companion companion = Result.Companion;
            DispatchedContinuationKt.resumeCancellableWith$default(intercepted, Result.constructor-impl(Unit.INSTANCE), null, 2, null);
        }
        catch (final Throwable e$iv) {
            final Result.Companion companion2 = Result.Companion;
            fatalCompletion.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
        }
    }
    
    private static final void runSafely(final Continuation<?> completion, final Function0<Unit> block) {
        final int $i$f$runSafely = 0;
        try {
            block.invoke();
        }
        catch (final Throwable e) {
            final Result.Companion companion = Result.Companion;
            completion.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
        }
    }
}
