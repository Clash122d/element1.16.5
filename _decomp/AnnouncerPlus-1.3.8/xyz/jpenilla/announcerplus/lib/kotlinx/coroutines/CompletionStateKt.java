// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0007\u001aI\u0010\b\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012%\b\u0002\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0010\u001a.\u0010\b\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014" }, d2 = { "recoverResult", "Lxyz/jpenilla/announcerplus/lib/kotlin/Result;", "T", "state", "", "uCont", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toState", "onCancellation", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "cause", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "caller", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class CompletionStateKt
{
    @Nullable
    public static final <T> Object toState(@NotNull final Object $this$toState, @Nullable final Function1<? super Throwable, Unit> onCancellation) {
        final Throwable exceptionOrNull-impl = Result.exceptionOrNull-impl($this$toState);
        Object o;
        if (exceptionOrNull-impl == null) {
            final Object it = $this$toState;
            final int n = 0;
            o = ((onCancellation != null) ? new CompletedWithCancellation(it, onCancellation) : it);
        }
        else {
            final Throwable it2 = exceptionOrNull-impl;
            final int n2 = 0;
            o = new CompletedExceptionally(it2, false, 2, null);
        }
        return o;
    }
    
    @Nullable
    public static final <T> Object toState(@NotNull final Object $this$toState, @NotNull final CancellableContinuation<?> caller) {
        final Throwable exceptionOrNull-impl = Result.exceptionOrNull-impl($this$toState);
        Object o;
        if (exceptionOrNull-impl == null) {
            final Object it = $this$toState;
            final int n = 0;
            o = it;
        }
        else {
            final Throwable it2 = exceptionOrNull-impl;
            final int n2 = 0;
            final Continuation continuation$iv;
            o = new CompletedExceptionally((!DebugKt.getRECOVER_STACK_TRACES() || !(continuation$iv instanceof CoroutineStackFrame)) ? it2 : StackTraceRecoveryKt.access$recoverFromStackFrame(it2, (CoroutineStackFrame)continuation$iv), false, 2, null);
            continuation$iv = caller;
            final int $i$f$recoverStackTrace = 0;
        }
        return o;
    }
    
    @NotNull
    public static final <T> Object recoverResult(@Nullable final Object state, @NotNull final Continuation<? super T> uCont) {
        Object o;
        if (state instanceof CompletedExceptionally) {
            final Result.Companion companion = Result.Companion;
            final Throwable exception$iv = ((CompletedExceptionally)state).cause;
            final int $i$f$recoverStackTrace = 0;
            o = Result.constructor-impl(ResultKt.createFailure((!DebugKt.getRECOVER_STACK_TRACES() || !(uCont instanceof CoroutineStackFrame)) ? exception$iv : StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv, (CoroutineStackFrame)uCont)));
        }
        else {
            final Result.Companion companion2 = Result.Companion;
            o = Result.constructor-impl(state);
        }
        return o;
    }
}
