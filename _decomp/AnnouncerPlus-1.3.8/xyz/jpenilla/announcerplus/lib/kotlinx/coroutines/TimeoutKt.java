// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines;

import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics.UndispatchedKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ScopeCoroutine;
import xyz.jpenilla.announcerplus.lib.kotlin.time.ExperimentalTime;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a_\u0010\u0006\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\b\"\b\b\u0001\u0010\t*\u0002H\b2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t0\n2'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0002\b\u000fH\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0010\u001aU\u0010\u0011\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\u0012\u001a\u00020\u00032'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0002\b\u000fH\u0086@\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0002\u0010\u0013\u001aZ\u0010\u0011\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\u0014\u001a\u00020\u00152'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0002\b\u000fH\u0087@\u00f8\u0001\u0000\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aJ\u0010\u0018\u001a\u0004\u0018\u0001H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\u0012\u001a\u00020\u00032'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0002\b\u000fH\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0013\u001aO\u0010\u0018\u001a\u0004\u0018\u0001H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\u0014\u001a\u00020\u00152'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0002\b\u000fH\u0087@\u00f8\u0001\u0000\u00f8\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a" }, d2 = { "TimeoutCancellationException", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCancellationException;", "time", "", "coroutine", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;", "setupTimeout", "", "U", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCoroutine;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/TimeoutCoroutine;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "withTimeout", "timeMillis", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timeout", "Lxyz/jpenilla/announcerplus/lib/kotlin/time/Duration;", "withTimeout-lwyi7ZQ", "(DLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withTimeoutOrNull", "withTimeoutOrNull-lwyi7ZQ", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class TimeoutKt
{
    @Nullable
    public static final <T> Object withTimeout(final long timeMillis, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> $completion) {
        if (timeMillis <= 0L) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        final Continuation uCont = $completion;
        final int n = 0;
        final Object setupTimeout = setupTimeout((TimeoutCoroutine<Object, ? super Object>)new TimeoutCoroutine<Object, Object>(timeMillis, uCont), (Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)block);
        if (setupTimeout == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return setupTimeout;
    }
    
    @ExperimentalTime
    @Nullable
    public static final <T> Object withTimeout-lwyi7ZQ(final double timeout, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> $completion) {
        return withTimeout(DelayKt.toDelayMillis-LRDsOJo(timeout), (Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)$completion);
    }
    
    @Nullable
    public static final <T> Object withTimeoutOrNull(final long timeMillis, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1;
        //     4: ifeq            39
        //     7: aload_3         /* $completion */
        //     8: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1;
        //    11: astore          9
        //    13: aload           9
        //    15: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.label:I
        //    18: ldc             -2147483648
        //    20: iand           
        //    21: ifeq            39
        //    24: aload           9
        //    26: dup            
        //    27: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.label:I
        //    30: ldc             -2147483648
        //    32: isub           
        //    33: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.label:I
        //    36: goto            49
        //    39: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1;
        //    42: dup            
        //    43: aload_3         /* $completion */
        //    44: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //    47: astore          $continuation
        //    49: aload           $continuation
        //    51: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.result:Ljava/lang/Object;
        //    54: astore          $result
        //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    59: astore          10
        //    61: aload           $continuation
        //    63: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.label:I
        //    66: tableswitch {
        //                0: 88
        //                1: 205
        //          default: 265
        //        }
        //    88: aload           $result
        //    90: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
        //    93: lload_0         /* timeMillis */
        //    94: lconst_0       
        //    95: lcmp           
        //    96: ifgt            101
        //    99: aconst_null    
        //   100: areturn        
        //   101: new             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Ref$ObjectRef;
        //   104: dup            
        //   105: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Ref$ObjectRef.<init>:()V
        //   108: astore          4
        //   110: aload           4
        //   112: aconst_null    
        //   113: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCoroutine;
        //   116: putfield        xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   119: nop            
        //   120: aload           $continuation
        //   122: lload_0         /* timeMillis */
        //   123: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.J$0:J
        //   126: aload           $continuation
        //   128: aload_2         /* block */
        //   129: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.L$0:Ljava/lang/Object;
        //   132: aload           $continuation
        //   134: aload           coroutine
        //   136: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.L$1:Ljava/lang/Object;
        //   139: aload           $continuation
        //   141: iconst_1       
        //   142: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.label:I
        //   145: aload           $continuation
        //   147: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   150: astore          uCont
        //   152: iconst_0       
        //   153: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-TimeoutKt$withTimeoutOrNull$2
        //   155: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCoroutine;
        //   158: dup            
        //   159: lload_0         /* timeMillis */
        //   160: aload           uCont
        //   162: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCoroutine.<init>:(JLxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //   165: astore          timeoutCoroutine
        //   167: aload           coroutine
        //   169: aload           timeoutCoroutine
        //   171: putfield        xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   174: aload           timeoutCoroutine
        //   176: aload_2         /* block */
        //   177: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt.setupTimeout:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCoroutine;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;)Ljava/lang/Object;
        //   180: nop            
        //   181: dup            
        //   182: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   185: if_acmpne       196
        //   188: aload           $continuation
        //   190: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   193: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //   196: dup            
        //   197: aload           10
        //   199: if_acmpne       238
        //   202: aload           10
        //   204: areturn        
        //   205: aload           $continuation
        //   207: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.L$1:Ljava/lang/Object;
        //   210: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Ref$ObjectRef;
        //   213: astore          coroutine
        //   215: aload           $continuation
        //   217: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.L$0:Ljava/lang/Object;
        //   220: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //   223: astore_2        /* block */
        //   224: aload           $continuation
        //   226: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.J$0:J
        //   229: lstore_0        /* timeMillis */
        //   230: nop            
        //   231: aload           $result
        //   233: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
        //   236: aload           $result
        //   238: areturn        
        //   239: astore          e
        //   241: aload           e
        //   243: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCancellationException.coroutine:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;
        //   246: aload           coroutine
        //   248: getfield        xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   251: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCoroutine;
        //   254: if_acmpne       259
        //   257: aconst_null    
        //   258: areturn        
        //   259: aload           e
        //   261: checkcast       Ljava/lang/Throwable;
        //   264: athrow         
        //   265: new             Ljava/lang/IllegalStateException;
        //   268: dup            
        //   269: ldc             "call to 'resume' before 'invoke' with coroutine"
        //   271: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   274: athrow         
        //    Signature:
        //  <T:Ljava/lang/Object;>(JLxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2<-Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;*>;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;)Ljava/lang/Object; [from metadata: <T:Ljava/lang/Object;>(JLxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2<-Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CoroutineScope;-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;+Ljava/lang/Object;>;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;)Ljava/lang/Object;]
        //  
        //    StackMapTable: 00 0A 27 FF 00 09 00 09 04 07 00 51 07 00 53 00 00 00 00 00 07 00 2D 00 00 FF 00 26 00 0A 04 07 00 51 07 00 53 00 00 00 00 07 00 04 07 00 2D 07 00 04 00 00 0C FF 00 5E 00 0A 04 07 00 51 07 00 53 07 00 77 07 00 53 01 07 00 3D 07 00 04 07 00 2D 07 00 04 00 01 07 00 04 FF 00 08 00 0A 04 07 00 51 07 00 53 00 00 00 00 07 00 04 07 00 2D 07 00 04 00 00 FF 00 20 00 0A 04 07 00 51 07 00 53 07 00 77 00 00 00 07 00 04 07 00 2D 07 00 04 00 01 07 00 04 40 07 00 33 FF 00 13 00 0A 04 07 00 51 07 00 53 07 00 77 07 00 33 00 00 07 00 04 07 00 2D 07 00 04 00 00 FF 00 05 00 0A 04 07 00 51 07 00 53 00 00 00 00 07 00 04 07 00 2D 07 00 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                                                            
        //  -----  -----  -----  -----  --------------------------------------------------------------------------------
        //  119    196    239    265    Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCancellationException;
        //  230    239    239    265    Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCancellationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @ExperimentalTime
    @Nullable
    public static final <T> Object withTimeoutOrNull-lwyi7ZQ(final double timeout, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> $completion) {
        return withTimeoutOrNull(DelayKt.toDelayMillis-LRDsOJo(timeout), (Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)block, (Continuation<? super Object>)$completion);
    }
    
    private static final <U, T extends U> Object setupTimeout(final TimeoutCoroutine<U, ? super T> coroutine, final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block) {
        final Continuation cont = coroutine.uCont;
        final CoroutineContext context = cont.getContext();
        JobKt.disposeOnCompletion(coroutine, DelayKt.getDelay(context).invokeOnTimeout(coroutine.time, coroutine, coroutine.getContext()));
        return UndispatchedKt.startUndispatchedOrReturnIgnoreTimeout((ScopeCoroutine<? super Object>)coroutine, (TimeoutCoroutine)coroutine, (Function2<? super TimeoutCoroutine, ? super Continuation<? super Object>, ?>)block);
    }
    
    @NotNull
    public static final TimeoutCancellationException TimeoutCancellationException(final long time, @NotNull final Job coroutine) {
        return new TimeoutCancellationException("Timed out waiting for " + time + " ms", coroutine);
    }
}
