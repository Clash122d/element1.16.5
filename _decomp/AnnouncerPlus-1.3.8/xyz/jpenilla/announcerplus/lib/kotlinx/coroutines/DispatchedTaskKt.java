// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.InlineMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.DispatchedContinuation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000<\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0000\u001a.\u0010\u0011\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0000\u001a\u0010\u0010\u0015\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\u000fH\u0002\u001a\u0019\u0010\u0016\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0080\b\u001a'\u0010\u0019\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u001dH\u0080\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0018\u0010\b\u001a\u00020\t*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\n\"\u0018\u0010\u000b\u001a\u00020\t*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\n¨\u0006\u001e" }, d2 = { "MODE_ATOMIC", "", "MODE_CANCELLABLE", "getMODE_CANCELLABLE$annotations", "()V", "MODE_CANCELLABLE_REUSABLE", "MODE_UNDISPATCHED", "MODE_UNINITIALIZED", "isCancellableMode", "", "(I)Z", "isReusableMode", "dispatch", "", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;", "mode", "resume", "delegate", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "undispatched", "resumeUnconfined", "resumeWithStackTrace", "exception", "", "runUnconfinedEventLoop", "eventLoop", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class DispatchedTaskKt
{
    public static final int MODE_ATOMIC = 0;
    public static final int MODE_CANCELLABLE = 1;
    public static final int MODE_CANCELLABLE_REUSABLE = 2;
    public static final int MODE_UNDISPATCHED = 4;
    public static final int MODE_UNINITIALIZED = -1;
    
    public static final boolean isCancellableMode(final int $this$isCancellableMode) {
        return $this$isCancellableMode == 1 || $this$isCancellableMode == 2;
    }
    
    public static final boolean isReusableMode(final int $this$isReusableMode) {
        return $this$isReusableMode == 2;
    }
    
    public static final <T> void dispatch(@NotNull final DispatchedTask<? super T> $this$dispatch, final int mode) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (mode == -1) {
                throw new AssertionError();
            }
        }
        final Continuation delegate = $this$dispatch.getDelegate$kotlinx_coroutines_core();
        final boolean undispatched = mode == 4;
        if (!undispatched && delegate instanceof DispatchedContinuation && isCancellableMode(mode) == isCancellableMode($this$dispatch.resumeMode)) {
            final CoroutineDispatcher dispatcher = ((DispatchedContinuation)delegate).dispatcher;
            final CoroutineContext context = delegate.getContext();
            if (dispatcher.isDispatchNeeded(context)) {
                dispatcher.dispatch(context, $this$dispatch);
            }
            else {
                resumeUnconfined($this$dispatch);
            }
        }
        else {
            resume((DispatchedTask<? super Object>)$this$dispatch, delegate, undispatched);
        }
    }
    
    public static final <T> void resume(@NotNull final DispatchedTask<? super T> $this$resume, @NotNull final Continuation<? super T> delegate, final boolean undispatched) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask.takeState$kotlinx_coroutines_core:()Ljava/lang/Object;
        //     4: astore_3        /* state */
        //     5: aload_0         /* $this$resume */
        //     6: aload_3         /* state */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask.getExceptionalResult$kotlinx_coroutines_core:(Ljava/lang/Object;)Ljava/lang/Throwable;
        //    10: astore          exception
        //    12: aload           exception
        //    14: ifnull          36
        //    17: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //    20: astore          6
        //    22: iconst_0       
        //    23: istore          7
        //    25: aload           exception
        //    27: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    33: goto            56
        //    36: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //    39: astore          6
        //    41: aload_0         /* $this$resume */
        //    42: aload_3         /* state */
        //    43: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask.getSuccessfulResult$kotlinx_coroutines_core:(Ljava/lang/Object;)Ljava/lang/Object;
        //    46: astore          7
        //    48: iconst_0       
        //    49: istore          8
        //    51: aload           7
        //    53: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    56: astore          result
        //    58: nop            
        //    59: iload_2         /* undispatched */
        //    60: ifeq            159
        //    63: aload_1         /* delegate */
        //    64: dup            
        //    65: ifnonnull       78
        //    68: new             Ljava/lang/NullPointerException;
        //    71: dup            
        //    72: ldc             "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T>"
        //    74: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //    77: athrow         
        //    78: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation;
        //    81: astore          this_$iv
        //    83: iconst_0       
        //    84: istore          $i$f$resumeUndispatchedWith
        //    86: aload           this_$iv
        //    88: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //    91: astore          8
        //    93: aload           this_$iv
        //    95: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //    98: astore          countOrElement$iv$iv
        //   100: iconst_0       
        //   101: istore          $i$f$withCoroutineContext
        //   103: aload           context$iv$iv
        //   105: aload           countOrElement$iv$iv
        //   107: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   110: astore          oldValue$iv$iv
        //   112: nop            
        //   113: iconst_0       
        //   114: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatchedWith$1$iv
        //   116: aload           this_$iv
        //   118: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.continuation:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   121: aload           result
        //   123: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   128: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   131: astore          13
        //   133: aload           context$iv$iv
        //   135: aload           oldValue$iv$iv
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   140: goto            155
        //   143: astore          13
        //   145: aload           context$iv$iv
        //   147: aload           oldValue$iv$iv
        //   149: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   152: aload           13
        //   154: athrow         
        //   155: nop            
        //   156: goto            167
        //   159: aload_1         /* delegate */
        //   160: aload           result
        //   162: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   167: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask<-TT;>;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;Z)V
        //    StackMapTable: 00 07 FD 00 24 07 00 04 07 00 42 FF 00 13 00 07 07 00 44 07 00 4A 01 07 00 04 07 00 42 00 07 00 8F 00 01 07 00 04 FF 00 15 00 07 07 00 44 07 00 4A 01 07 00 04 07 00 42 07 00 04 07 00 8F 00 01 07 00 4A FF 00 40 00 0C 07 00 44 07 00 4A 01 07 00 04 07 00 42 07 00 04 07 00 4C 01 07 00 66 07 00 04 01 07 00 04 00 01 07 00 42 FD 00 0B 01 07 00 AA FF 00 03 00 07 07 00 44 07 00 4A 01 07 00 04 07 00 42 07 00 04 07 00 8F 00 00 FF 00 07 00 07 07 00 44 07 00 4A 01 07 00 04 07 00 42 07 00 04 07 00 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  112    133    143    155    Any
        //  143    145    143    155    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final void resumeUnconfined(final DispatchedTask<?> $this$resumeUnconfined) {
        final EventLoop eventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
        if (eventLoop.isUnconfinedLoopActive()) {
            eventLoop.dispatchUnconfined($this$resumeUnconfined);
        }
        else {
            final DispatchedTask $this$runUnconfinedEventLoop$iv = $this$resumeUnconfined;
            final int $i$f$runUnconfinedEventLoop = 0;
            eventLoop.incrementUseCount(true);
            try {
                final int n = 0;
                resume($this$resumeUnconfined, $this$resumeUnconfined.getDelegate$kotlinx_coroutines_core(), true);
                while (eventLoop.processUnconfinedEvent()) {}
            }
            catch (final Throwable e$iv) {
                $this$runUnconfinedEventLoop$iv.handleFatalException$kotlinx_coroutines_core(e$iv, null);
            }
            finally {
                eventLoop.decrementUseCount(true);
            }
        }
    }
    
    public static final void runUnconfinedEventLoop(@NotNull final DispatchedTask<?> $this$runUnconfinedEventLoop, @NotNull final EventLoop eventLoop, @NotNull final Function0<Unit> block) {
        final int $i$f$runUnconfinedEventLoop = 0;
        eventLoop.incrementUseCount(true);
        try {
            block.invoke();
            while (eventLoop.processUnconfinedEvent()) {}
        }
        catch (final Throwable e) {
            $this$runUnconfinedEventLoop.handleFatalException$kotlinx_coroutines_core(e, null);
        }
        finally {
            InlineMarker.finallyStart(1);
            eventLoop.decrementUseCount(true);
            InlineMarker.finallyEnd(1);
        }
    }
    
    public static final void resumeWithStackTrace(@NotNull final Continuation<?> $this$resumeWithStackTrace, @NotNull final Throwable exception) {
        final int $i$f$resumeWithStackTrace = 0;
        final Result.Companion companion = Result.Companion;
        final int $i$f$recoverStackTrace = 0;
        $this$resumeWithStackTrace.resumeWith(Result.constructor-impl(ResultKt.createFailure((!DebugKt.getRECOVER_STACK_TRACES() || !($this$resumeWithStackTrace instanceof CoroutineStackFrame)) ? exception : StackTraceRecoveryKt.access$recoverFromStackFrame(exception, (CoroutineStackFrame)$this$resumeWithStackTrace))));
    }
}
