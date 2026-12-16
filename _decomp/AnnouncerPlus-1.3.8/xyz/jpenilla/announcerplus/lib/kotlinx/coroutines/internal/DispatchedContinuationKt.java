// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.EventLoop;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.InlineMarker;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DispatchedTask;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.ThreadLocalEventLoop;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\u0006\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0082\b\u001aU\u0010\u0011\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00120\u00152%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0017H\u0007\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a\u0012\u0010\u001d\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00100\bH\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e" }, d2 = { "REUSABLE_CLAIMED", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "getREUSABLE_CLAIMED$annotations", "()V", "UNDEFINED", "getUNDEFINED$annotations", "executeUnconfined", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation;", "contState", "", "mode", "", "doYield", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "", "resumeCancellableWith", "T", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "result", "Lxyz/jpenilla/announcerplus/lib/kotlin/Result;", "onCancellation", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/ParameterName;", "name", "cause", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "yieldUndispatched", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class DispatchedContinuationKt
{
    private static final Symbol UNDEFINED;
    @JvmField
    @NotNull
    public static final Symbol REUSABLE_CLAIMED;
    
    @InternalCoroutinesApi
    public static final <T> void resumeCancellableWith(@NotNull final Continuation<? super T> $this$resumeCancellableWith, @NotNull final Object result, @Nullable final Function1<? super Throwable, Unit> onCancellation) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3       
        //     2: aload_3        
        //     3: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation;
        //     6: ifeq            430
        //     9: aload_0         /* $this$resumeCancellableWith */
        //    10: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation;
        //    13: astore          this_$iv
        //    15: iconst_0       
        //    16: istore          $i$f$resumeCancellableWith
        //    18: aload_1         /* result */
        //    19: aload_2         /* onCancellation */
        //    20: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletionStateKt.toState:(Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Ljava/lang/Object;
        //    23: astore          state$iv
        //    25: aload           this_$iv
        //    27: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.dispatcher:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;
        //    30: aload           this_$iv
        //    32: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //    35: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher.isDispatchNeeded:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;)Z
        //    38: ifeq            75
        //    41: aload           this_$iv
        //    43: aload           state$iv
        //    45: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation._state:Ljava/lang/Object;
        //    48: aload           this_$iv
        //    50: iconst_1       
        //    51: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.resumeMode:I
        //    54: aload           this_$iv
        //    56: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.dispatcher:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher;
        //    59: aload           this_$iv
        //    61: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //    64: aload           this_$iv
        //    66: checkcast       Ljava/lang/Runnable;
        //    69: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineDispatcher.dispatch:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
        //    72: goto            427
        //    75: aload           this_$iv
        //    77: astore          7
        //    79: iconst_1       
        //    80: istore          mode$iv$iv
        //    82: iconst_0       
        //    83: istore          doYield$iv$iv
        //    85: iconst_0       
        //    86: istore          $i$f$executeUnconfined
        //    88: iconst_0       
        //    89: istore          11
        //    91: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    94: ifeq            115
        //    97: iconst_0       
        //    98: istore          $i$a$-assert-DispatchedContinuationKt$executeUnconfined$1$iv$iv
        //   100: iconst_1       
        //   101: ifne            115
        //   104: new             Ljava/lang/AssertionError;
        //   107: dup            
        //   108: invokespecial   java/lang/AssertionError.<init>:()V
        //   111: checkcast       Ljava/lang/Throwable;
        //   114: athrow         
        //   115: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop;
        //   118: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop;
        //   121: astore          eventLoop$iv$iv
        //   123: nop            
        //   124: aload           eventLoop$iv$iv
        //   126: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.isUnconfinedLoopActive:()Z
        //   129: ifeq            159
        //   132: aload           $this$executeUnconfined$iv$iv
        //   134: aload           state$iv
        //   136: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation._state:Ljava/lang/Object;
        //   139: aload           $this$executeUnconfined$iv$iv
        //   141: iload           mode$iv$iv
        //   143: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.resumeMode:I
        //   146: aload           eventLoop$iv$iv
        //   148: aload           $this$executeUnconfined$iv$iv
        //   150: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;
        //   153: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.dispatchUnconfined:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;)V
        //   156: goto            426
        //   159: aload           $this$executeUnconfined$iv$iv
        //   161: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;
        //   164: astore          $this$runUnconfinedEventLoop$iv$iv$iv
        //   166: iconst_0       
        //   167: istore          $i$f$runUnconfinedEventLoop
        //   169: aload           eventLoop$iv$iv
        //   171: iconst_1       
        //   172: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.incrementUseCount:(Z)V
        //   175: nop            
        //   176: iconst_0       
        //   177: istore          $i$a$-executeUnconfined-DispatchedContinuation$resumeCancellableWith$1$iv
        //   179: aload           this_$iv
        //   181: astore          15
        //   183: aload           state$iv
        //   185: astore          state$iv$iv
        //   187: iconst_0       
        //   188: istore          $i$f$resumeCancelled
        //   190: aload           this_$iv$iv
        //   192: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //   195: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job.Key:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job$Key;
        //   198: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;
        //   201: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext.get:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Key;)Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext$Element;
        //   206: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;
        //   209: astore          job$iv$iv
        //   211: aload           job$iv$iv
        //   213: ifnull          284
        //   216: aload           job$iv$iv
        //   218: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job.isActive:()Z
        //   223: ifne            284
        //   226: aload           job$iv$iv
        //   228: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job.getCancellationException:()Ljava/util/concurrent/CancellationException;
        //   233: astore          cause$iv$iv
        //   235: aload           this_$iv$iv
        //   237: aload           state$iv$iv
        //   239: aload           cause$iv$iv
        //   241: checkcast       Ljava/lang/Throwable;
        //   244: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.cancelCompletedResult$kotlinx_coroutines_core:(Ljava/lang/Object;Ljava/lang/Throwable;)V
        //   247: aload           this_$iv$iv
        //   249: astore          20
        //   251: iconst_0       
        //   252: istore          21
        //   254: aload           20
        //   256: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   259: astore          22
        //   261: iconst_0       
        //   262: istore          23
        //   264: aload           cause$iv$iv
        //   266: checkcast       Ljava/lang/Throwable;
        //   269: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   272: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   275: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   280: iconst_1       
        //   281: goto            285
        //   284: iconst_0       
        //   285: ifne            368
        //   288: aload           this_$iv
        //   290: astore          15
        //   292: aload_1         /* result */
        //   293: astore          result$iv$iv
        //   295: iconst_0       
        //   296: istore          $i$f$resumeUndispatchedWith
        //   298: aload           this_$iv$iv
        //   300: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //   303: astore          18
        //   305: aload           this_$iv$iv
        //   307: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //   310: astore          countOrElement$iv$iv$iv
        //   312: iconst_0       
        //   313: istore          $i$f$withCoroutineContext
        //   315: aload           context$iv$iv$iv
        //   317: aload           countOrElement$iv$iv$iv
        //   319: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   322: astore          oldValue$iv$iv$iv
        //   324: nop            
        //   325: iconst_0       
        //   326: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatchedWith$1$iv$iv
        //   328: aload           this_$iv$iv
        //   330: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.continuation:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   333: aload           result$iv$iv
        //   335: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   340: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   343: astore          23
        //   345: aload           context$iv$iv$iv
        //   347: aload           oldValue$iv$iv$iv
        //   349: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   352: goto            367
        //   355: astore          23
        //   357: aload           context$iv$iv$iv
        //   359: aload           oldValue$iv$iv$iv
        //   361: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   364: aload           23
        //   366: athrow         
        //   367: nop            
        //   368: nop            
        //   369: nop            
        //   370: aload           eventLoop$iv$iv
        //   372: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.processUnconfinedEvent:()Z
        //   375: ifne            381
        //   378: goto            384
        //   381: goto            369
        //   384: aload           eventLoop$iv$iv
        //   386: iconst_1       
        //   387: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   390: goto            423
        //   393: astore          e$iv$iv$iv
        //   395: aload           $this$runUnconfinedEventLoop$iv$iv$iv
        //   397: aload           e$iv$iv$iv
        //   399: aconst_null    
        //   400: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask.handleFatalException$kotlinx_coroutines_core:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   403: aload           eventLoop$iv$iv
        //   405: iconst_1       
        //   406: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   409: goto            423
        //   412: astore          24
        //   414: aload           eventLoop$iv$iv
        //   416: iconst_1       
        //   417: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   420: aload           24
        //   422: athrow         
        //   423: nop            
        //   424: nop            
        //   425: nop            
        //   426: nop            
        //   427: goto            437
        //   430: aload_0         /* $this$resumeCancellableWith */
        //   431: aload_1         /* result */
        //   432: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   437: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;>;)V
        //    StackMapTable: 00 12 FF 00 4B 00 07 07 00 5A 07 00 04 07 00 5C 07 00 5A 07 00 36 01 07 00 04 00 00 FF 00 27 00 0C 07 00 5A 07 00 04 07 00 5C 07 00 5A 07 00 36 01 07 00 04 07 00 36 01 01 01 01 00 00 FF 00 2B 00 0C 07 00 5A 07 00 04 07 00 5C 07 00 5A 07 00 36 01 07 00 04 07 00 36 01 01 01 07 00 73 00 00 FF 00 7C 00 13 07 00 5A 07 00 04 07 00 5C 07 00 5A 07 00 36 01 07 00 04 07 00 36 01 01 01 07 00 73 07 00 78 01 01 07 00 36 07 00 04 01 07 00 82 00 00 40 01 FF 00 45 00 16 07 00 5A 07 00 04 07 00 5C 07 00 5A 07 00 36 01 07 00 04 07 00 36 01 01 01 07 00 73 07 00 78 01 01 07 00 36 07 00 04 01 07 00 8A 07 00 04 01 07 00 04 00 01 07 00 34 FD 00 0B 01 07 00 BB FF 00 00 00 13 07 00 5A 07 00 04 07 00 5C 07 00 5A 07 00 36 01 07 00 04 07 00 36 01 01 01 07 00 73 07 00 78 01 01 07 00 36 07 00 04 01 07 00 04 00 00 00 0B 02 FF 00 08 00 0E 07 00 5A 07 00 04 07 00 5C 07 00 5A 07 00 36 01 07 00 04 07 00 36 01 01 01 07 00 73 07 00 78 01 00 01 07 00 34 52 07 00 34 0A F9 00 02 FF 00 00 00 07 07 00 5A 07 00 04 07 00 5C 07 00 5A 07 00 36 01 07 00 04 00 00 F8 00 02 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  324    345    355    367    Any
        //  355    357    355    367    Any
        //  175    384    393    412    Ljava/lang/Throwable;
        //  175    384    412    423    Any
        //  393    403    412    423    Any
        //  412    414    412    423    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final boolean yieldUndispatched(@NotNull final DispatchedContinuation<? super Unit> $this$yieldUndispatched) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1       
        //     2: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //     5: astore_2       
        //     6: iconst_1       
        //     7: istore_3       
        //     8: iconst_1       
        //     9: istore          doYield$iv
        //    11: iconst_0       
        //    12: istore          $i$f$executeUnconfined
        //    14: iconst_0       
        //    15: istore          6
        //    17: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    20: ifeq            41
        //    23: iconst_0       
        //    24: istore          $i$a$-assert-DispatchedContinuationKt$executeUnconfined$1$iv
        //    26: iconst_1       
        //    27: ifne            41
        //    30: new             Ljava/lang/AssertionError;
        //    33: dup            
        //    34: invokespecial   java/lang/AssertionError.<init>:()V
        //    37: checkcast       Ljava/lang/Throwable;
        //    40: athrow         
        //    41: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop;
        //    44: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop;
        //    47: astore          eventLoop$iv
        //    49: aload           eventLoop$iv
        //    51: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.isUnconfinedQueueEmpty:()Z
        //    54: ifeq            61
        //    57: iconst_0       
        //    58: goto            173
        //    61: aload           eventLoop$iv
        //    63: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.isUnconfinedLoopActive:()Z
        //    66: ifeq            92
        //    69: aload_1         /* $this$executeUnconfined$iv */
        //    70: aload_2         /* contState$iv */
        //    71: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation._state:Ljava/lang/Object;
        //    74: aload_1         /* $this$executeUnconfined$iv */
        //    75: iload_3         /* mode$iv */
        //    76: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.resumeMode:I
        //    79: aload           eventLoop$iv
        //    81: aload_1         /* $this$executeUnconfined$iv */
        //    82: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;
        //    85: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.dispatchUnconfined:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;)V
        //    88: iconst_1       
        //    89: goto            173
        //    92: aload_1         /* $this$executeUnconfined$iv */
        //    93: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask;
        //    96: astore          $this$runUnconfinedEventLoop$iv$iv
        //    98: iconst_0       
        //    99: istore          $i$f$runUnconfinedEventLoop
        //   101: aload           eventLoop$iv
        //   103: iconst_1       
        //   104: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.incrementUseCount:(Z)V
        //   107: nop            
        //   108: iconst_0       
        //   109: istore          $i$a$-executeUnconfined-DispatchedContinuationKt$yieldUndispatched$1
        //   111: aload_0         /* $this$yieldUndispatched */
        //   112: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation.run:()V
        //   115: nop            
        //   116: nop            
        //   117: aload           eventLoop$iv
        //   119: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.processUnconfinedEvent:()Z
        //   122: ifne            128
        //   125: goto            131
        //   128: goto            116
        //   131: aload           eventLoop$iv
        //   133: iconst_1       
        //   134: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   137: goto            170
        //   140: astore          e$iv$iv
        //   142: aload           $this$runUnconfinedEventLoop$iv$iv
        //   144: aload           e$iv$iv
        //   146: aconst_null    
        //   147: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DispatchedTask.handleFatalException$kotlinx_coroutines_core:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   150: aload           eventLoop$iv
        //   152: iconst_1       
        //   153: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   156: goto            170
        //   159: astore          10
        //   161: aload           eventLoop$iv
        //   163: iconst_1       
        //   164: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   167: aload           10
        //   169: athrow         
        //   170: nop            
        //   171: iconst_0       
        //   172: nop            
        //   173: ireturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/DispatchedContinuation<-Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;>;)Z
        //    StackMapTable: 00 0A FF 00 29 00 07 07 00 36 07 00 36 07 00 BB 01 01 01 01 00 00 FF 00 13 00 07 07 00 36 07 00 36 07 00 BB 01 01 01 07 00 73 00 00 1E FE 00 17 07 00 78 01 01 0B 02 FF 00 08 00 09 07 00 36 07 00 36 07 00 BB 01 01 01 07 00 73 07 00 78 01 00 01 07 00 34 52 07 00 34 0A FF 00 02 00 07 07 00 36 07 00 36 07 00 BB 01 01 01 07 00 73 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  107    131    140    159    Ljava/lang/Throwable;
        //  107    131    159    170    Any
        //  140    150    159    170    Any
        //  159    161    159    170    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final boolean executeUnconfined(final DispatchedContinuation<?> $this$executeUnconfined, final Object contState, final int mode, final boolean doYield, final Function0<Unit> block) {
        final int $i$f$executeUnconfined = 0;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (mode == -1) {
                throw new AssertionError();
            }
        }
        final EventLoop eventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
        if (doYield && eventLoop.isUnconfinedQueueEmpty()) {
            return false;
        }
        boolean b;
        if (eventLoop.isUnconfinedLoopActive()) {
            $this$executeUnconfined._state = contState;
            $this$executeUnconfined.resumeMode = mode;
            eventLoop.dispatchUnconfined($this$executeUnconfined);
            b = true;
        }
        else {
            final DispatchedTask $this$runUnconfinedEventLoop$iv = $this$executeUnconfined;
            final int $i$f$runUnconfinedEventLoop = 0;
            eventLoop.incrementUseCount(true);
            try {
                block.invoke();
                while (eventLoop.processUnconfinedEvent()) {}
            }
            catch (final Throwable e$iv) {
                $this$runUnconfinedEventLoop$iv.handleFatalException$kotlinx_coroutines_core(e$iv, null);
            }
            finally {
                InlineMarker.finallyStart(1);
                eventLoop.decrementUseCount(true);
                InlineMarker.finallyEnd(1);
            }
            b = false;
        }
        return b;
    }
    
    static {
        UNDEFINED = new Symbol("UNDEFINED");
        REUSABLE_CLAIMED = new Symbol("REUSABLE_CLAIMED");
    }
}
