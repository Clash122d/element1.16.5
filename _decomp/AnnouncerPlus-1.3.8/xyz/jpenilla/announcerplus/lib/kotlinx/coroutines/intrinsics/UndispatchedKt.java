// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.intrinsics;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ScopeCoroutine;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.TypeIntrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\u001a\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0082\b\u001a>\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\t\u001aR\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0002*\u001e\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u0006\u0010\f\u001a\u0002H\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\r\u001a>\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\t\u001aR\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0002*\u001e\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u0006\u0010\f\u001a\u0002H\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\r\u001aY\u0010\u000f\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\f\u001a\u0002H\n2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0002\b\u0011H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aY\u0010\u0013\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\f\u001a\u0002H\n2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0002\b\u0011H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a?\u0010\u0014\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00062\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019H\u0082\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a" }, d2 = { "startDirect", "", "T", "completion", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "startCoroutineUndispatched", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "R", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "startCoroutineUnintercepted", "startUndispatchedOrReturn", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/internal/ScopeCoroutine;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "startUndispatchedOrReturnIgnoreTimeout", "undispatchedResult", "shouldThrow", "", "", "startBlock", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function0;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class UndispatchedKt
{
    public static final <T> void startCoroutineUnintercepted(@NotNull final Function1<? super Continuation<? super T>, ?> $this$startCoroutineUnintercepted, @NotNull final Continuation<? super T> completion) {
        final int $i$f$startDirect = 0;
        final int $i$f$probeCoroutineCreated = 0;
        final Continuation actualCompletion$iv = DebugProbesKt.probeCoroutineCreated((Continuation<? super Object>)completion);
        Object invoke;
        try {
            final Continuation actualCompletion = actualCompletion$iv;
            final int n = 0;
            if ($this$startCoroutineUnintercepted == null) {
                throw new NullPointerException("null cannot be cast to non-null type (kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
            }
            invoke = ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$startCoroutineUnintercepted, 1)).invoke(actualCompletion);
        }
        catch (final Throwable e$iv) {
            final Continuation continuation = actualCompletion$iv;
            final Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
            return;
        }
        final Object value$iv = invoke;
        if (value$iv != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            final Continuation continuation2 = actualCompletion$iv;
            final Object value = value$iv;
            final Continuation continuation3 = continuation2;
            final Result.Companion companion2 = Result.Companion;
            continuation3.resumeWith(Result.constructor-impl(value));
        }
    }
    
    public static final <R, T> void startCoroutineUnintercepted(@NotNull final Function2<? super R, ? super Continuation<? super T>, ?> $this$startCoroutineUnintercepted, final R receiver, @NotNull final Continuation<? super T> completion) {
        final int $i$f$startDirect = 0;
        final int $i$f$probeCoroutineCreated = 0;
        final Continuation actualCompletion$iv = DebugProbesKt.probeCoroutineCreated((Continuation<? super Object>)completion);
        Object invoke;
        try {
            final Continuation actualCompletion = actualCompletion$iv;
            final int n = 0;
            if ($this$startCoroutineUnintercepted == null) {
                throw new NullPointerException("null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
            }
            invoke = ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$startCoroutineUnintercepted, 2)).invoke(receiver, actualCompletion);
        }
        catch (final Throwable e$iv) {
            final Continuation continuation = actualCompletion$iv;
            final Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
            return;
        }
        final Object value$iv = invoke;
        if (value$iv != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            final Continuation continuation2 = actualCompletion$iv;
            final Object value = value$iv;
            final Continuation continuation3 = continuation2;
            final Result.Companion companion2 = Result.Companion;
            continuation3.resumeWith(Result.constructor-impl(value));
        }
    }
    
    public static final <T> void startCoroutineUndispatched(@NotNull final Function1<? super Continuation<? super T>, ?> $this$startCoroutineUndispatched, @NotNull final Continuation<? super T> completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_2        /* $i$f$startDirect */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$probeCoroutineCreated */
        //     4: aload_1         /* completion */
        //     5: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineCreated:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //     8: astore          actualCompletion$iv
        //    10: nop            
        //    11: aload           actualCompletion$iv
        //    13: astore          actualCompletion
        //    15: iconst_0       
        //    16: istore          $i$a$-startDirect-UndispatchedKt$startCoroutineUndispatched$1
        //    18: aload_1         /* completion */
        //    19: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //    24: astore          7
        //    26: aconst_null    
        //    27: astore          countOrElement$iv
        //    29: iconst_0       
        //    30: istore          $i$f$withCoroutineContext
        //    32: aload           context$iv
        //    34: aload           countOrElement$iv
        //    36: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //    39: astore          oldValue$iv
        //    41: nop            
        //    42: iconst_0       
        //    43: istore          $i$a$-withCoroutineContext-UndispatchedKt$startCoroutineUndispatched$1$1
        //    45: aload_0         /* $this$startCoroutineUndispatched */
        //    46: astore          12
        //    48: aload           actualCompletion
        //    50: astore          13
        //    52: iconst_0       
        //    53: istore          14
        //    55: aload           12
        //    57: dup            
        //    58: ifnonnull       71
        //    61: new             Ljava/lang/NullPointerException;
        //    64: dup            
        //    65: ldc             "null cannot be cast to non-null type (kotlin.coroutines.Continuation<T>) -> kotlin.Any?"
        //    67: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //    70: athrow         
        //    71: iconst_1       
        //    72: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/TypeIntrinsics.beforeCheckcastToFunctionOfArity:(Ljava/lang/Object;I)Ljava/lang/Object;
        //    75: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    78: aload           13
        //    80: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    85: astore          15
        //    87: aload           context$iv
        //    89: aload           oldValue$iv
        //    91: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //    94: aload           15
        //    96: goto            111
        //    99: astore          15
        //   101: aload           context$iv
        //   103: aload           oldValue$iv
        //   105: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   108: aload           15
        //   110: athrow         
        //   111: astore          16
        //   113: goto            151
        //   116: astore          e$iv
        //   118: aload           actualCompletion$iv
        //   120: astore          5
        //   122: iconst_0       
        //   123: istore          6
        //   125: aload           5
        //   127: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   130: astore          7
        //   132: iconst_0       
        //   133: istore          8
        //   135: aload           e$iv
        //   137: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   140: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   143: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   148: goto            192
        //   151: aload           16
        //   153: astore_3        /* value$iv */
        //   154: aload_3         /* value$iv */
        //   155: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   158: if_acmpeq       191
        //   161: aload           actualCompletion$iv
        //   163: astore          16
        //   165: aload_3         /* value$iv */
        //   166: astore          17
        //   168: iconst_0       
        //   169: istore          5
        //   171: aload           16
        //   173: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   176: astore          6
        //   178: iconst_0       
        //   179: istore          7
        //   181: aload           17
        //   183: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   186: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   191: nop            
        //   192: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;*>;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;)V [from metadata: <T:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;+Ljava/lang/Object;>;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;)V]
        //  
        //    StackMapTable: 00 07 FF 00 47 00 0F 07 00 3E 07 00 40 01 01 07 00 40 07 00 40 01 07 00 86 05 01 07 00 04 01 07 00 3E 07 00 40 01 00 01 07 00 3E FF 00 1B 00 0B 07 00 3E 07 00 40 01 01 07 00 40 07 00 40 01 07 00 86 05 01 07 00 04 00 01 07 00 2E FF 00 0B 00 10 07 00 3E 07 00 40 01 01 07 00 40 07 00 40 01 07 00 86 05 01 07 00 04 01 07 00 3E 07 00 40 01 07 00 04 00 01 07 00 04 FF 00 04 00 05 07 00 3E 07 00 40 01 01 07 00 40 00 01 07 00 2E FF 00 22 00 11 07 00 3E 07 00 40 01 01 07 00 40 07 00 40 01 07 00 86 05 01 07 00 04 01 07 00 3E 07 00 40 01 07 00 04 07 00 04 00 00 FF 00 27 00 11 07 00 3E 07 00 40 01 07 00 04 07 00 40 00 00 00 05 01 07 00 04 01 07 00 3E 07 00 40 01 07 00 04 07 00 04 00 00 FF 00 00 00 05 07 00 3E 07 00 40 01 00 07 00 40 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  41     87     99     111    Any
        //  99     101    99     111    Any
        //  10     113    116    151    Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final <R, T> void startCoroutineUndispatched(@NotNull final Function2<? super R, ? super Continuation<? super T>, ?> $this$startCoroutineUndispatched, final R receiver, @NotNull final Continuation<? super T> completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_3        /* $i$f$startDirect */
        //     2: iconst_0       
        //     3: istore          $i$f$probeCoroutineCreated
        //     5: aload_2         /* completion */
        //     6: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineCreated:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //     9: astore          actualCompletion$iv
        //    11: nop            
        //    12: aload           actualCompletion$iv
        //    14: astore          actualCompletion
        //    16: iconst_0       
        //    17: istore          $i$a$-startDirect-UndispatchedKt$startCoroutineUndispatched$2
        //    19: aload_2         /* completion */
        //    20: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.getContext:()Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;
        //    25: astore          8
        //    27: aconst_null    
        //    28: astore          countOrElement$iv
        //    30: iconst_0       
        //    31: istore          $i$f$withCoroutineContext
        //    33: aload           context$iv
        //    35: aload           countOrElement$iv
        //    37: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //    40: astore          oldValue$iv
        //    42: nop            
        //    43: iconst_0       
        //    44: istore          $i$a$-withCoroutineContext-UndispatchedKt$startCoroutineUndispatched$2$1
        //    46: aload_0         /* $this$startCoroutineUndispatched */
        //    47: astore          13
        //    49: aload_1         /* receiver */
        //    50: astore          14
        //    52: aload           actualCompletion
        //    54: astore          15
        //    56: iconst_0       
        //    57: istore          16
        //    59: aload           13
        //    61: dup            
        //    62: ifnonnull       75
        //    65: new             Ljava/lang/NullPointerException;
        //    68: dup            
        //    69: ldc             "null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?"
        //    71: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //    74: athrow         
        //    75: iconst_2       
        //    76: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/TypeIntrinsics.beforeCheckcastToFunctionOfArity:(Ljava/lang/Object;I)Ljava/lang/Object;
        //    79: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //    82: aload           14
        //    84: aload           15
        //    86: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2.invoke:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    91: astore          17
        //    93: aload           context$iv
        //    95: aload           oldValue$iv
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   100: aload           17
        //   102: goto            117
        //   105: astore          17
        //   107: aload           context$iv
        //   109: aload           oldValue$iv
        //   111: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   114: aload           17
        //   116: athrow         
        //   117: astore          18
        //   119: goto            157
        //   122: astore          e$iv
        //   124: aload           actualCompletion$iv
        //   126: astore          20
        //   128: iconst_0       
        //   129: istore          6
        //   131: aload           20
        //   133: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   136: astore          7
        //   138: iconst_0       
        //   139: istore          8
        //   141: aload           e$iv
        //   143: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   146: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   149: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   154: goto            201
        //   157: aload           18
        //   159: astore          value$iv
        //   161: aload           value$iv
        //   163: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   166: if_acmpeq       200
        //   169: aload           actualCompletion$iv
        //   171: astore          18
        //   173: aload           value$iv
        //   175: astore          19
        //   177: iconst_0       
        //   178: istore          20
        //   180: aload           18
        //   182: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   185: astore          6
        //   187: iconst_0       
        //   188: istore          7
        //   190: aload           19
        //   192: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   195: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   200: nop            
        //   201: return         
        //    Signature:
        //  <R:Ljava/lang/Object;T:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2<-TR;-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;*>;TR;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;)V [from metadata: <R:Ljava/lang/Object;T:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2<-TR;-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;+Ljava/lang/Object;>;TR;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;)V]
        //  
        //    StackMapTable: 00 07 FF 00 4B 00 11 07 00 75 07 00 04 07 00 40 01 01 07 00 40 07 00 40 01 07 00 86 05 01 07 00 04 01 07 00 75 07 00 04 07 00 40 01 00 01 07 00 75 FF 00 1D 00 0C 07 00 75 07 00 04 07 00 40 01 01 07 00 40 07 00 40 01 07 00 86 05 01 07 00 04 00 01 07 00 2E FF 00 0B 00 12 07 00 75 07 00 04 07 00 40 01 01 07 00 40 07 00 40 01 07 00 86 05 01 07 00 04 01 07 00 75 07 00 04 07 00 40 01 07 00 04 00 01 07 00 04 FF 00 04 00 06 07 00 75 07 00 04 07 00 40 01 01 07 00 40 00 01 07 00 2E FF 00 22 00 13 07 00 75 07 00 04 07 00 40 01 01 07 00 40 07 00 40 01 07 00 86 05 01 07 00 04 01 07 00 75 07 00 04 07 00 40 01 07 00 04 07 00 04 00 00 FF 00 2A 00 13 07 00 75 07 00 04 07 00 40 01 07 00 04 07 00 40 07 00 04 01 07 00 86 05 01 07 00 04 01 07 00 75 07 00 04 07 00 40 01 07 00 04 07 00 04 00 00 FF 00 00 00 06 07 00 75 07 00 04 07 00 40 01 00 07 00 40 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  42     93     105    117    Any
        //  105    107    105    117    Any
        //  11     119    122    157    Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
        //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
        //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
        //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
        //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
        //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final <T> void startDirect(final Continuation<? super T> completion, final Function1<? super Continuation<? super T>, ?> block) {
        final int $i$f$startDirect = 0;
        final int $i$f$probeCoroutineCreated = 0;
        final Continuation actualCompletion = DebugProbesKt.probeCoroutineCreated((Continuation<? super Object>)completion);
        Object invoke;
        try {
            invoke = block.invoke(actualCompletion);
        }
        catch (final Throwable e) {
            final Continuation continuation = actualCompletion;
            final Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
            return;
        }
        final Object value = invoke;
        if (value != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            final Continuation continuation2 = actualCompletion;
            final Object value2 = value;
            final Continuation continuation3 = continuation2;
            final Result.Companion companion2 = Result.Companion;
            continuation3.resumeWith(Result.constructor-impl(value2));
        }
    }
    
    @Nullable
    public static final <T, R> Object startUndispatchedOrReturn(@NotNull final ScopeCoroutine<? super T> $this$startUndispatchedOrReturn, final R receiver, @NotNull final Function2<? super R, ? super Continuation<? super T>, ?> block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine.initParentJob$kotlinx_coroutines_core:()V
        //     4: aload_0         /* $this$startUndispatchedOrReturn */
        //     5: astore_3        /* $this$undispatchedResult$iv */
        //     6: iconst_0       
        //     7: istore          $i$f$undispatchedResult
        //     9: nop            
        //    10: iconst_0       
        //    11: istore          $i$a$-undispatchedResult-UndispatchedKt$startUndispatchedOrReturn$2
        //    13: aload_2         /* block */
        //    14: astore          6
        //    16: aload_1         /* receiver */
        //    17: astore          7
        //    19: aload_0         /* $this$startUndispatchedOrReturn */
        //    20: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    23: astore          8
        //    25: iconst_0       
        //    26: istore          9
        //    28: aload           6
        //    30: dup            
        //    31: ifnonnull       44
        //    34: new             Ljava/lang/NullPointerException;
        //    37: dup            
        //    38: ldc             "null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?"
        //    40: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //    43: athrow         
        //    44: iconst_2       
        //    45: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/TypeIntrinsics.beforeCheckcastToFunctionOfArity:(Ljava/lang/Object;I)Ljava/lang/Object;
        //    48: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //    51: aload           7
        //    53: aload           8
        //    55: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2.invoke:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    60: astore          10
        //    62: goto            81
        //    65: astore          e$iv
        //    67: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //    70: dup            
        //    71: aload           e$iv
        //    73: iconst_0       
        //    74: iconst_2       
        //    75: aconst_null    
        //    76: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    79: astore          10
        //    81: aload           10
        //    83: astore          result$iv
        //    85: aload           result$iv
        //    87: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    90: if_acmpne       99
        //    93: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    96: goto            264
        //    99: aload_3         /* $this$undispatchedResult$iv */
        //   100: aload           result$iv
        //   102: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core:(Ljava/lang/Object;)Ljava/lang/Object;
        //   105: astore          state$iv
        //   107: aload           state$iv
        //   109: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.COMPLETING_WAITING_CHILDREN:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   112: if_acmpne       121
        //   115: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   118: goto            264
        //   121: aload           state$iv
        //   123: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   126: ifeq            258
        //   129: nop            
        //   130: aload           state$iv
        //   132: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   135: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   138: astore          it
        //   140: iconst_0       
        //   141: istore          $i$a$-undispatchedResult-UndispatchedKt$startUndispatchedOrReturn$1
        //   143: iconst_1       
        //   144: ifeq            196
        //   147: aload           state$iv
        //   149: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   152: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   155: astore          11
        //   157: aload_3         /* $this$undispatchedResult$iv */
        //   158: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   161: astore          continuation$iv$iv
        //   163: iconst_0       
        //   164: istore          $i$f$recoverStackTrace
        //   166: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getRECOVER_STACK_TRACES:()Z
        //   169: ifeq            180
        //   172: aload           continuation$iv$iv
        //   174: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   177: ifne            185
        //   180: aload           exception$iv$iv
        //   182: goto            195
        //   185: aload           exception$iv$iv
        //   187: aload           continuation$iv$iv
        //   189: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   192: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.access$recoverFromStackFrame:(Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;
        //   195: athrow         
        //   196: aload           result$iv
        //   198: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   201: ifeq            253
        //   204: aload           result$iv
        //   206: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   209: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   212: astore          11
        //   214: aload_3         /* $this$undispatchedResult$iv */
        //   215: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   218: astore          continuation$iv$iv
        //   220: iconst_0       
        //   221: istore          $i$f$recoverStackTrace
        //   223: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getRECOVER_STACK_TRACES:()Z
        //   226: ifeq            237
        //   229: aload           continuation$iv$iv
        //   231: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   234: ifne            242
        //   237: aload           exception$iv$iv
        //   239: goto            252
        //   242: aload           exception$iv$iv
        //   244: aload           continuation$iv$iv
        //   246: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   249: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.access$recoverFromStackFrame:(Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;
        //   252: athrow         
        //   253: aload           result$iv
        //   255: goto            264
        //   258: aload           state$iv
        //   260: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.unboxState:(Ljava/lang/Object;)Ljava/lang/Object;
        //   263: nop            
        //   264: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine<-TT;>;TR;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2<-TR;-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;*>;)Ljava/lang/Object; [from metadata: <T:Ljava/lang/Object;R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine<-TT;>;TR;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2<-TR;-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;+Ljava/lang/Object;>;)Ljava/lang/Object;]
        //  
        //    StackMapTable: 00 0F FF 00 2C 00 0A 07 00 9D 07 00 04 07 00 75 07 00 9D 01 01 07 00 75 07 00 04 07 00 40 01 00 01 07 00 75 FF 00 14 00 05 07 00 9D 07 00 04 07 00 75 07 00 9D 01 00 01 07 00 2E FF 00 0F 00 0B 07 00 9D 07 00 04 07 00 75 07 00 9D 01 00 00 00 00 00 07 00 04 00 00 FD 00 11 00 07 00 04 15 FF 00 3A 00 0F 07 00 9D 07 00 04 07 00 75 07 00 9D 01 07 00 2E 01 00 00 00 07 00 04 07 00 2E 07 00 04 07 00 40 01 00 00 04 49 07 00 2E FF 00 00 00 0D 07 00 9D 07 00 04 07 00 75 07 00 9D 01 07 00 2E 01 00 00 00 07 00 04 00 07 00 04 00 00 FF 00 28 00 0F 07 00 9D 07 00 04 07 00 75 07 00 9D 01 07 00 2E 01 00 00 00 07 00 04 07 00 2E 07 00 04 07 00 40 01 00 00 04 49 07 00 2E FF 00 00 00 0D 07 00 9D 07 00 04 07 00 75 07 00 9D 01 07 00 2E 01 00 00 00 07 00 04 00 07 00 04 00 00 FF 00 04 00 0D 07 00 9D 07 00 04 07 00 75 07 00 9D 01 00 00 00 00 00 07 00 04 00 07 00 04 00 00 45 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  9      62     65     81     Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public static final <T, R> Object startUndispatchedOrReturnIgnoreTimeout(@NotNull final ScopeCoroutine<? super T> $this$startUndispatchedOrReturnIgnoreTimeout, final R receiver, @NotNull final Function2<? super R, ? super Continuation<? super T>, ?> block) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine.initParentJob$kotlinx_coroutines_core:()V
        //     4: aload_0         /* $this$startUndispatchedOrReturnIgnoreTimeout */
        //     5: astore_3        /* $this$undispatchedResult$iv */
        //     6: iconst_0       
        //     7: istore          $i$f$undispatchedResult
        //     9: nop            
        //    10: iconst_0       
        //    11: istore          $i$a$-undispatchedResult-UndispatchedKt$startUndispatchedOrReturnIgnoreTimeout$2
        //    13: aload_2         /* block */
        //    14: astore          6
        //    16: aload_1         /* receiver */
        //    17: astore          7
        //    19: aload_0         /* $this$startUndispatchedOrReturnIgnoreTimeout */
        //    20: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    23: astore          8
        //    25: iconst_0       
        //    26: istore          9
        //    28: aload           6
        //    30: dup            
        //    31: ifnonnull       44
        //    34: new             Ljava/lang/NullPointerException;
        //    37: dup            
        //    38: ldc             "null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?"
        //    40: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //    43: athrow         
        //    44: iconst_2       
        //    45: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/TypeIntrinsics.beforeCheckcastToFunctionOfArity:(Ljava/lang/Object;I)Ljava/lang/Object;
        //    48: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //    51: aload           7
        //    53: aload           8
        //    55: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2.invoke:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    60: astore          10
        //    62: goto            81
        //    65: astore          e$iv
        //    67: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //    70: dup            
        //    71: aload           e$iv
        //    73: iconst_0       
        //    74: iconst_2       
        //    75: aconst_null    
        //    76: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    79: astore          10
        //    81: aload           10
        //    83: astore          result$iv
        //    85: aload           result$iv
        //    87: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    90: if_acmpne       99
        //    93: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    96: goto            288
        //    99: aload_3         /* $this$undispatchedResult$iv */
        //   100: aload           result$iv
        //   102: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core:(Ljava/lang/Object;)Ljava/lang/Object;
        //   105: astore          state$iv
        //   107: aload           state$iv
        //   109: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.COMPLETING_WAITING_CHILDREN:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   112: if_acmpne       121
        //   115: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   118: goto            288
        //   121: aload           state$iv
        //   123: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   126: ifeq            282
        //   129: nop            
        //   130: aload           state$iv
        //   132: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   135: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   138: astore          e
        //   140: iconst_0       
        //   141: istore          $i$a$-undispatchedResult-UndispatchedKt$startUndispatchedOrReturnIgnoreTimeout$1
        //   143: aload           e
        //   145: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCancellationException;
        //   148: ifeq            163
        //   151: aload           e
        //   153: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCancellationException;
        //   156: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/TimeoutCancellationException.coroutine:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/Job;
        //   159: aload_0         /* $this$startUndispatchedOrReturnIgnoreTimeout */
        //   160: if_acmpeq       167
        //   163: iconst_1       
        //   164: goto            168
        //   167: iconst_0       
        //   168: ifeq            220
        //   171: aload           state$iv
        //   173: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   176: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   179: astore          11
        //   181: aload_3         /* $this$undispatchedResult$iv */
        //   182: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   185: astore          continuation$iv$iv
        //   187: iconst_0       
        //   188: istore          $i$f$recoverStackTrace
        //   190: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getRECOVER_STACK_TRACES:()Z
        //   193: ifeq            204
        //   196: aload           continuation$iv$iv
        //   198: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   201: ifne            209
        //   204: aload           exception$iv$iv
        //   206: goto            219
        //   209: aload           exception$iv$iv
        //   211: aload           continuation$iv$iv
        //   213: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   216: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.access$recoverFromStackFrame:(Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;
        //   219: athrow         
        //   220: aload           result$iv
        //   222: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   225: ifeq            277
        //   228: aload           result$iv
        //   230: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   233: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   236: astore          11
        //   238: aload_3         /* $this$undispatchedResult$iv */
        //   239: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   242: astore          continuation$iv$iv
        //   244: iconst_0       
        //   245: istore          $i$f$recoverStackTrace
        //   247: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getRECOVER_STACK_TRACES:()Z
        //   250: ifeq            261
        //   253: aload           continuation$iv$iv
        //   255: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   258: ifne            266
        //   261: aload           exception$iv$iv
        //   263: goto            276
        //   266: aload           exception$iv$iv
        //   268: aload           continuation$iv$iv
        //   270: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   273: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.access$recoverFromStackFrame:(Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;
        //   276: athrow         
        //   277: aload           result$iv
        //   279: goto            288
        //   282: aload           state$iv
        //   284: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.unboxState:(Ljava/lang/Object;)Ljava/lang/Object;
        //   287: nop            
        //   288: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine<-TT;>;TR;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2<-TR;-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;*>;)Ljava/lang/Object; [from metadata: <T:Ljava/lang/Object;R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine<-TT;>;TR;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2<-TR;-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;+Ljava/lang/Object;>;)Ljava/lang/Object;]
        //  
        //    StackMapTable: 00 12 FF 00 2C 00 0A 07 00 9D 07 00 04 07 00 75 07 00 9D 01 01 07 00 75 07 00 04 07 00 40 01 00 01 07 00 75 FF 00 14 00 05 07 00 9D 07 00 04 07 00 75 07 00 9D 01 00 01 07 00 2E FF 00 0F 00 0B 07 00 9D 07 00 04 07 00 75 07 00 9D 01 00 00 00 00 00 07 00 04 00 00 FD 00 11 00 07 00 04 15 FF 00 29 00 0D 07 00 9D 07 00 04 07 00 75 07 00 9D 01 07 00 2E 01 00 00 00 07 00 04 00 07 00 04 00 00 03 40 01 FF 00 23 00 0F 07 00 9D 07 00 04 07 00 75 07 00 9D 01 07 00 2E 01 00 00 00 07 00 04 07 00 2E 07 00 04 07 00 40 01 00 00 04 49 07 00 2E FF 00 00 00 0D 07 00 9D 07 00 04 07 00 75 07 00 9D 01 07 00 2E 01 00 00 00 07 00 04 00 07 00 04 00 00 FF 00 28 00 0F 07 00 9D 07 00 04 07 00 75 07 00 9D 01 07 00 2E 01 00 00 00 07 00 04 07 00 2E 07 00 04 07 00 40 01 00 00 04 49 07 00 2E FF 00 00 00 0D 07 00 9D 07 00 04 07 00 75 07 00 9D 01 07 00 2E 01 00 00 00 07 00 04 00 07 00 04 00 00 FF 00 04 00 0D 07 00 9D 07 00 04 07 00 75 07 00 9D 01 00 00 00 00 00 07 00 04 00 07 00 04 00 00 45 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  9      62     65     81     Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final <T> Object undispatchedResult(final ScopeCoroutine<? super T> $this$undispatchedResult, final Function1<? super Throwable, Boolean> shouldThrow, final Function0<?> startBlock) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_3        /* $i$f$undispatchedResult */
        //     3: nop            
        //     4: aload_2         /* startBlock */
        //     5: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    10: astore          5
        //    12: goto            31
        //    15: astore          e
        //    17: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //    20: dup            
        //    21: aload           e
        //    23: iconst_0       
        //    24: iconst_2       
        //    25: aconst_null    
        //    26: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //    29: astore          5
        //    31: aload           5
        //    33: astore          result
        //    35: aload           result
        //    37: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    40: if_acmpne       47
        //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    46: areturn        
        //    47: aload_0         /* $this$undispatchedResult */
        //    48: aload           result
        //    50: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine.makeCompletingOnce$kotlinx_coroutines_core:(Ljava/lang/Object;)Ljava/lang/Object;
        //    53: astore          state
        //    55: aload           state
        //    57: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.COMPLETING_WAITING_CHILDREN:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //    60: if_acmpne       67
        //    63: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    66: areturn        
        //    67: aload           state
        //    69: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //    72: ifeq            210
        //    75: nop            
        //    76: aload_1         /* shouldThrow */
        //    77: aload           state
        //    79: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //    82: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //    85: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    90: checkcast       Ljava/lang/Boolean;
        //    93: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    96: ifeq            148
        //    99: aload           state
        //   101: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   104: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   107: astore          6
        //   109: aload_0         /* $this$undispatchedResult */
        //   110: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   113: astore          continuation$iv
        //   115: iconst_0       
        //   116: istore          $i$f$recoverStackTrace
        //   118: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getRECOVER_STACK_TRACES:()Z
        //   121: ifeq            132
        //   124: aload           continuation$iv
        //   126: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   129: ifne            137
        //   132: aload           exception$iv
        //   134: goto            147
        //   137: aload           exception$iv
        //   139: aload           continuation$iv
        //   141: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   144: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.access$recoverFromStackFrame:(Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;
        //   147: athrow         
        //   148: aload           result
        //   150: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   153: ifeq            205
        //   156: aload           result
        //   158: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally;
        //   161: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   164: astore          6
        //   166: aload_0         /* $this$undispatchedResult */
        //   167: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine.uCont:Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   170: astore          continuation$iv
        //   172: iconst_0       
        //   173: istore          $i$f$recoverStackTrace
        //   175: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getRECOVER_STACK_TRACES:()Z
        //   178: ifeq            189
        //   181: aload           continuation$iv
        //   183: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   186: ifne            194
        //   189: aload           exception$iv
        //   191: goto            204
        //   194: aload           exception$iv
        //   196: aload           continuation$iv
        //   198: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;
        //   201: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.access$recoverFromStackFrame:(Ljava/lang/Throwable;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;
        //   204: athrow         
        //   205: aload           result
        //   207: goto            215
        //   210: aload           state
        //   212: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/JobSupportKt.unboxState:(Ljava/lang/Object;)Ljava/lang/Object;
        //   215: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine<-TT;>;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/lang/Throwable;Ljava/lang/Boolean;>;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0<*>;)Ljava/lang/Object; [from metadata: <T:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ScopeCoroutine<-TT;>;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/lang/Throwable;Ljava/lang/Boolean;>;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0<+Ljava/lang/Object;>;)Ljava/lang/Object;]
        //  
        //    StackMapTable: 00 0E FF 00 0F 00 04 07 00 9D 07 00 3E 07 00 DE 01 00 01 07 00 2E FD 00 0F 00 07 00 04 FF 00 0F 00 06 07 00 9D 07 00 3E 07 00 DE 01 07 00 04 07 00 04 00 00 13 FE 00 40 07 00 2E 07 00 40 01 04 49 07 00 2E F8 00 00 FE 00 28 07 00 2E 07 00 40 01 04 49 07 00 2E F8 00 00 04 44 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  3      12     15     31     Ljava/lang/Throwable;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
