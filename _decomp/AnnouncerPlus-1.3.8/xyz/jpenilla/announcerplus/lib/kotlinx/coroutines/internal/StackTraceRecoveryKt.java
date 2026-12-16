// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import java.util.ArrayDeque;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u001a\u0014\u0010\u0006\u001a\u00060\u0007j\u0002`\b2\u0006\u0010\t\u001a\u00020\u0001H\u0007\u001a9\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\r\u001a\u0002H\u000b2\u0006\u0010\u000e\u001a\u0002H\u000b2\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0010H\u0002¢\u0006\u0002\u0010\u0011\u001a\u001e\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00102\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H\u0002\u001a1\u0010\u0016\u001a\u00020\u00172\u0010\u0010\u0018\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00192\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u0010H\u0002¢\u0006\u0002\u0010\u001a\u001a\u0019\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\fH\u0080H\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001e\u001a+\u0010\u001f\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\u001d\u001a\u0002H\u000b2\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0002\u0010 \u001a\u001f\u0010!\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\u001d\u001a\u0002H\u000bH\u0000¢\u0006\u0002\u0010\"\u001a,\u0010!\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\u001d\u001a\u0002H\u000b2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030#H\u0080\b¢\u0006\u0002\u0010$\u001a \u0010%\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\u001d\u001a\u0002H\u000bH\u0080\b¢\u0006\u0002\u0010\"\u001a\u001f\u0010&\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\u0006\u0010\u001d\u001a\u0002H\u000bH\u0000¢\u0006\u0002\u0010\"\u001a1\u0010'\u001a\u0018\u0012\u0004\u0012\u0002H\u000b\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00190(\"\b\b\u0000\u0010\u000b*\u00020\f*\u0002H\u000bH\u0002¢\u0006\u0002\u0010)\u001a\u001c\u0010*\u001a\u00020+*\u00060\u0007j\u0002`\b2\n\u0010,\u001a\u00060\u0007j\u0002`\bH\u0002\u001a#\u0010-\u001a\u00020.*\f\u0012\b\u0012\u00060\u0007j\u0002`\b0\u00192\u0006\u0010/\u001a\u00020\u0001H\u0002¢\u0006\u0002\u00100\u001a\u0014\u00101\u001a\u00020\u0017*\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0000\u001a\u0010\u00102\u001a\u00020+*\u00060\u0007j\u0002`\bH\u0000\u001a\u001b\u00103\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f*\u0002H\u000bH\u0002¢\u0006\u0002\u0010\"\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\n \u0003*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0005\u001a\n \u0003*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000*\f\b\u0000\u00104\"\u00020\u00142\u00020\u0014*\f\b\u0000\u00105\"\u00020\u00072\u00020\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u00066" }, d2 = { "baseContinuationImplClass", "", "baseContinuationImplClassName", "xyz.jpenilla.announcerplus.lib.kotlin.jvm.PlatformType", "stackTraceRecoveryClass", "stackTraceRecoveryClassName", "artificialFrame", "Ljava/lang/StackTraceElement;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceElement;", "message", "createFinalException", "E", "", "cause", "result", "resultStackTrace", "Ljava/util/ArrayDeque;", "(Ljava/lang/Throwable;Ljava/lang/Throwable;Ljava/util/ArrayDeque;)Ljava/lang/Throwable;", "createStackTrace", "continuation", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/CoroutineStackFrame;", "mergeRecoveredTraces", "", "recoveredStacktrace", "", "([Ljava/lang/StackTraceElement;Ljava/util/ArrayDeque;)V", "recoverAndThrow", "", "exception", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recoverFromStackFrame", "(Ljava/lang/Throwable;Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;", "recoverStackTrace", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Throwable;", "unwrap", "unwrapImpl", "causeAndStacktrace", "Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;", "(Ljava/lang/Throwable;)Lkotlin/Pair;", "elementWiseEquals", "", "e", "frameIndex", "", "methodName", "([Ljava/lang/StackTraceElement;Ljava/lang/String;)I", "initCause", "isArtificial", "sanitizeStackTrace", "CoroutineStackFrame", "StackTraceElement", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class StackTraceRecoveryKt
{
    private static final String baseContinuationImplClass = "xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.BaseContinuationImpl";
    private static final String stackTraceRecoveryClass = "xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt";
    private static final String baseContinuationImplClassName;
    private static final String stackTraceRecoveryClassName;
    
    @NotNull
    public static final <E extends Throwable> E recoverStackTrace(@NotNull final E exception) {
        if (!DebugKt.getRECOVER_STACK_TRACES()) {
            return exception;
        }
        final Throwable tryCopyException = ExceptionsConstuctorKt.tryCopyException(exception);
        if (tryCopyException != null) {
            final Throwable copy = tryCopyException;
            return (E)sanitizeStackTrace(copy);
        }
        return exception;
    }
    
    private static final <E extends Throwable> E sanitizeStackTrace(final E $this$sanitizeStackTrace) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   java/lang/Throwable.getStackTrace:()[Ljava/lang/StackTraceElement;
        //     4: astore_1        /* stackTrace */
        //     5: aload_1         /* stackTrace */
        //     6: arraylength    
        //     7: istore_2        /* size */
        //     8: aload_1         /* stackTrace */
        //     9: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.stackTraceRecoveryClassName:Ljava/lang/String;
        //    12: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.frameIndex:([Ljava/lang/StackTraceElement;Ljava/lang/String;)I
        //    15: istore_3        /* lastIntrinsic */
        //    16: iload_3         /* lastIntrinsic */
        //    17: iconst_1       
        //    18: iadd           
        //    19: istore          startIndex
        //    21: aload_1         /* stackTrace */
        //    22: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.baseContinuationImplClassName:Ljava/lang/String;
        //    25: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.frameIndex:([Ljava/lang/StackTraceElement;Ljava/lang/String;)I
        //    28: istore          endIndex
        //    30: iload           endIndex
        //    32: iconst_m1      
        //    33: if_icmpne       40
        //    36: iconst_0       
        //    37: goto            44
        //    40: iload_2         /* size */
        //    41: iload           endIndex
        //    43: isub           
        //    44: istore          adjustment
        //    46: iload_2         /* size */
        //    47: iload_3         /* lastIntrinsic */
        //    48: isub           
        //    49: iload           adjustment
        //    51: isub           
        //    52: istore          8
        //    54: iload           8
        //    56: anewarray       Ljava/lang/StackTraceElement;
        //    59: astore          9
        //    61: iconst_0       
        //    62: istore          10
        //    64: iload           10
        //    66: iload           8
        //    68: if_icmpge       123
        //    71: aload           9
        //    73: iload           10
        //    75: iload           10
        //    77: istore          11
        //    79: istore          14
        //    81: astore          13
        //    83: iconst_0       
        //    84: istore          $i$a$-<init>-StackTraceRecoveryKt$sanitizeStackTrace$trace$1
        //    86: iload           it
        //    88: ifne            99
        //    91: ldc             "Coroutine boundary"
        //    93: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.artificialFrame:(Ljava/lang/String;)Ljava/lang/StackTraceElement;
        //    96: goto            108
        //    99: aload_1         /* stackTrace */
        //   100: iload           startIndex
        //   102: iload           it
        //   104: iadd           
        //   105: iconst_1       
        //   106: isub           
        //   107: aaload         
        //   108: astore          15
        //   110: aload           13
        //   112: iload           14
        //   114: aload           15
        //   116: aastore        
        //   117: iinc            10, 1
        //   120: goto            64
        //   123: aload           9
        //   125: astore          trace
        //   127: aload_0         /* $this$sanitizeStackTrace */
        //   128: aload           trace
        //   130: invokevirtual   java/lang/Throwable.setStackTrace:([Ljava/lang/StackTraceElement;)V
        //   133: aload_0         /* $this$sanitizeStackTrace */
        //   134: areturn        
        //    Signature:
        //  <E:Ljava/lang/Throwable;>(TE;)TE;
        //    StackMapTable: 00 06 FF 00 28 00 06 07 00 56 07 00 66 01 01 01 01 00 00 43 01 FF 00 13 00 0B 07 00 56 07 00 66 01 01 01 01 01 00 01 07 00 66 01 00 00 FF 00 22 00 0F 07 00 56 07 00 66 01 01 01 01 01 00 01 07 00 66 01 01 01 07 00 66 01 00 00 48 07 00 68 FF 00 0E 00 0B 07 00 56 07 00 66 01 01 01 01 01 00 01 07 00 66 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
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
    
    @NotNull
    public static final <E extends Throwable> E recoverStackTrace(@NotNull final E exception, @NotNull final Continuation<?> continuation) {
        final int $i$f$recoverStackTrace = 0;
        if (!DebugKt.getRECOVER_STACK_TRACES() || !(continuation instanceof CoroutineStackFrame)) {
            return exception;
        }
        return (E)recoverFromStackFrame(exception, (CoroutineStackFrame)continuation);
    }
    
    private static final <E extends Throwable> E recoverFromStackFrame(final E exception, final CoroutineStackFrame continuation) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.causeAndStacktrace:(Ljava/lang/Throwable;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //     4: astore          4
        //     6: aload           4
        //     8: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component1:()Ljava/lang/Object;
        //    11: checkcast       Ljava/lang/Throwable;
        //    14: astore_2       
        //    15: aload           4
        //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.component2:()Ljava/lang/Object;
        //    20: checkcast       [Ljava/lang/StackTraceElement;
        //    23: astore_3        /* recoveredStacktrace */
        //    24: aload_2         /* cause */
        //    25: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ExceptionsConstuctorKt.tryCopyException:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    28: dup            
        //    29: ifnull          35
        //    32: goto            38
        //    35: pop            
        //    36: aload_0         /* exception */
        //    37: areturn        
        //    38: astore          newException
        //    40: aload           newException
        //    42: invokevirtual   java/lang/Throwable.getMessage:()Ljava/lang/String;
        //    45: aload_2         /* cause */
        //    46: invokevirtual   java/lang/Throwable.getMessage:()Ljava/lang/String;
        //    49: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    52: iconst_1       
        //    53: ixor           
        //    54: ifeq            59
        //    57: aload_0         /* exception */
        //    58: areturn        
        //    59: aload_1         /* continuation */
        //    60: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.createStackTrace:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/util/ArrayDeque;
        //    63: astore          stacktrace
        //    65: aload           stacktrace
        //    67: invokevirtual   java/util/ArrayDeque.isEmpty:()Z
        //    70: ifeq            75
        //    73: aload_0         /* exception */
        //    74: areturn        
        //    75: aload_2         /* cause */
        //    76: aload_0         /* exception */
        //    77: if_acmpeq       86
        //    80: aload_3         /* recoveredStacktrace */
        //    81: aload           stacktrace
        //    83: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.mergeRecoveredTraces:([Ljava/lang/StackTraceElement;Ljava/util/ArrayDeque;)V
        //    86: aload_2         /* cause */
        //    87: aload           newException
        //    89: aload           stacktrace
        //    91: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.createFinalException:(Ljava/lang/Throwable;Ljava/lang/Throwable;Ljava/util/ArrayDeque;)Ljava/lang/Throwable;
        //    94: areturn        
        //    Signature:
        //  <E:Ljava/lang/Throwable;>(TE;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/CoroutineStackFrame;)TE;
        //    StackMapTable: 00 05 FF 00 23 00 05 07 00 56 07 00 80 07 00 56 07 00 66 07 00 8B 00 01 07 00 56 42 07 00 56 FF 00 14 00 05 07 00 56 07 00 80 07 00 56 07 00 66 07 00 56 00 00 FC 00 0F 07 00 A1 0A
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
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
    
    private static final <E extends Throwable> E createFinalException(final E cause, final E result, final ArrayDeque<StackTraceElement> resultStackTrace) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "Coroutine boundary"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.artificialFrame:(Ljava/lang/String;)Ljava/lang/StackTraceElement;
        //     6: invokevirtual   java/util/ArrayDeque.addFirst:(Ljava/lang/Object;)V
        //     9: aload_0         /* cause */
        //    10: invokevirtual   java/lang/Throwable.getStackTrace:()[Ljava/lang/StackTraceElement;
        //    13: astore_3        /* causeTrace */
        //    14: aload_3         /* causeTrace */
        //    15: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.baseContinuationImplClassName:Ljava/lang/String;
        //    18: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.frameIndex:([Ljava/lang/StackTraceElement;Ljava/lang/String;)I
        //    21: istore          size
        //    23: iload           size
        //    25: iconst_m1      
        //    26: if_icmpne       76
        //    29: aload_1         /* result */
        //    30: aload_2         /* resultStackTrace */
        //    31: checkcast       Ljava/util/Collection;
        //    34: astore          $this$toTypedArray$iv
        //    36: iconst_0       
        //    37: istore          $i$f$toTypedArray
        //    39: aload           $this$toTypedArray$iv
        //    41: astore          thisCollection$iv
        //    43: aload           thisCollection$iv
        //    45: iconst_0       
        //    46: anewarray       Ljava/lang/StackTraceElement;
        //    49: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    54: dup            
        //    55: ifnonnull       68
        //    58: new             Ljava/lang/NullPointerException;
        //    61: dup            
        //    62: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //    64: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //    67: athrow         
        //    68: checkcast       [Ljava/lang/StackTraceElement;
        //    71: invokevirtual   java/lang/Throwable.setStackTrace:([Ljava/lang/StackTraceElement;)V
        //    74: aload_1         /* result */
        //    75: areturn        
        //    76: aload_2         /* resultStackTrace */
        //    77: invokevirtual   java/util/ArrayDeque.size:()I
        //    80: iload           size
        //    82: iadd           
        //    83: anewarray       Ljava/lang/StackTraceElement;
        //    86: astore          mergedStackTrace
        //    88: iconst_0       
        //    89: istore          6
        //    91: iload           size
        //    93: istore          7
        //    95: iload           6
        //    97: iload           7
        //    99: if_icmpge       117
        //   102: aload           mergedStackTrace
        //   104: iload           i
        //   106: aload_3         /* causeTrace */
        //   107: iload           i
        //   109: aaload         
        //   110: aastore        
        //   111: iinc            i, 1
        //   114: goto            95
        //   117: iconst_0       
        //   118: istore          6
        //   120: aload_2         /* resultStackTrace */
        //   121: checkcast       Ljava/lang/Iterable;
        //   124: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   129: astore          8
        //   131: aload           8
        //   133: invokeinterface java/util/Iterator.hasNext:()Z
        //   138: ifeq            169
        //   141: aload           8
        //   143: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   148: checkcast       Ljava/lang/StackTraceElement;
        //   151: astore          element
        //   153: aload           mergedStackTrace
        //   155: iload           size
        //   157: iload           index
        //   159: iadd           
        //   160: aload           element
        //   162: aastore        
        //   163: iinc            index, 1
        //   166: goto            131
        //   169: aload_1         /* result */
        //   170: aload           mergedStackTrace
        //   172: invokevirtual   java/lang/Throwable.setStackTrace:([Ljava/lang/StackTraceElement;)V
        //   175: aload_1         /* result */
        //   176: areturn        
        //    Signature:
        //  <E:Ljava/lang/Throwable;>(TE;TE;Ljava/util/ArrayDeque<Ljava/lang/StackTraceElement;>;)TE;
        //    StackMapTable: 00 06 FF 00 44 00 08 07 00 56 07 00 56 07 00 A1 07 00 66 01 07 00 B1 01 07 00 B1 00 02 07 00 56 07 00 BF F8 00 07 FE 00 12 07 00 66 01 01 15 FF 00 0D 00 09 07 00 56 07 00 56 07 00 A1 07 00 66 01 07 00 66 01 00 07 00 CA 00 00 25
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final <E extends Throwable> Pair<E, StackTraceElement[]> causeAndStacktrace(final E $this$causeAndStacktrace) {
        final Throwable cause = $this$causeAndStacktrace.getCause();
        if (cause != null && Intrinsics.areEqual(cause.getClass(), $this$causeAndStacktrace.getClass())) {
            final Object[] $this$any$iv;
            final StackTraceElement[] currentTrace = (StackTraceElement[])($this$any$iv = $this$causeAndStacktrace.getStackTrace());
            final int $i$f$any = 0;
            for (final StackTraceElement it : $this$any$iv) {
                final Object element$iv = it;
                final int n = 0;
                if (isArtificial(it)) {
                    final boolean b = true;
                    return b ? TuplesKt.to(cause, currentTrace) : TuplesKt.to($this$causeAndStacktrace, new StackTraceElement[0]);
                }
            }
            final boolean b = false;
            return b ? TuplesKt.to(cause, currentTrace) : TuplesKt.to($this$causeAndStacktrace, new StackTraceElement[0]);
        }
        return TuplesKt.to($this$causeAndStacktrace, new StackTraceElement[0]);
    }
    
    private static final void mergeRecoveredTraces(final StackTraceElement[] recoveredStacktrace, final ArrayDeque<StackTraceElement> result) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3        /* $this$indexOfFirst$iv */
        //     2: iconst_0       
        //     3: istore          $i$f$indexOfFirst
        //     5: iconst_0       
        //     6: istore          5
        //     8: aload_3         /* $this$indexOfFirst$iv */
        //     9: arraylength    
        //    10: istore          6
        //    12: iload           5
        //    14: iload           6
        //    16: if_icmpge       47
        //    19: aload_3         /* $this$indexOfFirst$iv */
        //    20: iload           index$iv
        //    22: aaload         
        //    23: astore          it
        //    25: iconst_0       
        //    26: istore          $i$a$-indexOfFirst-StackTraceRecoveryKt$mergeRecoveredTraces$startIndex$1
        //    28: aload           it
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.isArtificial:(Ljava/lang/StackTraceElement;)Z
        //    33: ifeq            41
        //    36: iload           index$iv
        //    38: goto            48
        //    41: iinc            index$iv, 1
        //    44: goto            12
        //    47: iconst_m1      
        //    48: iconst_1       
        //    49: iadd           
        //    50: istore_2        /* startIndex */
        //    51: aload_0         /* recoveredStacktrace */
        //    52: arraylength    
        //    53: iconst_1       
        //    54: isub           
        //    55: istore_3        /* lastFrameIndex */
        //    56: iload_3         /* lastFrameIndex */
        //    57: istore          4
        //    59: iload_2         /* startIndex */
        //    60: istore          5
        //    62: iload           4
        //    64: iload           5
        //    66: if_icmplt       117
        //    69: nop            
        //    70: aload_0         /* recoveredStacktrace */
        //    71: iload           i
        //    73: aaload         
        //    74: astore          element
        //    76: aload           element
        //    78: aload_1         /* result */
        //    79: invokevirtual   java/util/ArrayDeque.getLast:()Ljava/lang/Object;
        //    82: checkcast       Ljava/lang/StackTraceElement;
        //    85: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/StackTraceRecoveryKt.elementWiseEquals:(Ljava/lang/StackTraceElement;Ljava/lang/StackTraceElement;)Z
        //    88: ifeq            96
        //    91: aload_1         /* result */
        //    92: invokevirtual   java/util/ArrayDeque.removeLast:()Ljava/lang/Object;
        //    95: pop            
        //    96: aload_1         /* result */
        //    97: aload_0         /* recoveredStacktrace */
        //    98: iload           i
        //   100: aaload         
        //   101: invokevirtual   java/util/ArrayDeque.addFirst:(Ljava/lang/Object;)V
        //   104: iload           i
        //   106: iload           5
        //   108: if_icmpeq       117
        //   111: iinc            i, -1
        //   114: goto            69
        //   117: return         
        //    Signature:
        //  ([Ljava/lang/StackTraceElement;Ljava/util/ArrayDeque<Ljava/lang/StackTraceElement;>;)V
        //    StackMapTable: 00 07 FF 00 0C 00 07 07 00 66 07 00 A1 00 07 00 66 01 01 01 00 00 FD 00 1C 07 00 68 01 F9 00 05 40 01 FF 00 14 00 06 07 00 66 07 00 A1 01 01 01 01 00 00 FC 00 1A 07 00 68 FA 00 14
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public static final Object recoverAndThrow(@NotNull final Throwable exception, @NotNull final Continuation<?> $completion) {
        final int $i$f$recoverAndThrow = 0;
        if (!DebugKt.getRECOVER_STACK_TRACES()) {
            throw exception;
        }
        final Continuation it = $completion;
        final int n = 0;
        if (!(it instanceof CoroutineStackFrame)) {
            throw exception;
        }
        throw recoverFromStackFrame(exception, (CoroutineStackFrame)it);
    }
    
    @Nullable
    private static final Object recoverAndThrow$$forInline(@NotNull final Throwable exception, @NotNull final Continuation continuation) {
        final int $i$f$recoverAndThrow = 0;
        if (!DebugKt.getRECOVER_STACK_TRACES()) {
            throw exception;
        }
        InlineMarker.mark(0);
        final Continuation it = continuation;
        final int n = 0;
        if (!(it instanceof CoroutineStackFrame)) {
            throw exception;
        }
        throw recoverFromStackFrame(exception, (CoroutineStackFrame)it);
    }
    
    @NotNull
    public static final <E extends Throwable> E unwrap(@NotNull final E exception) {
        final int $i$f$unwrap = 0;
        return (E)(DebugKt.getRECOVER_STACK_TRACES() ? unwrapImpl((Throwable)exception) : exception);
    }
    
    @NotNull
    public static final <E extends Throwable> E unwrapImpl(@NotNull final E exception) {
        final Throwable cause = exception.getCause();
        if (cause == null || (Intrinsics.areEqual(cause.getClass(), exception.getClass()) ^ true)) {
            return exception;
        }
        final Object[] $this$any$iv = exception.getStackTrace();
        final int $i$f$any = 0;
        final Object[] array = $this$any$iv;
        final int length = array.length;
        int i = 0;
        while (true) {
            while (i < length) {
                final StackTraceElement it;
                final Object element$iv = it = (StackTraceElement)array[i];
                final int n = 0;
                if (isArtificial(it)) {
                    final boolean b = true;
                    if (b) {
                        return (E)cause;
                    }
                    return exception;
                }
                else {
                    ++i;
                }
            }
            final boolean b = false;
            continue;
        }
    }
    
    private static final ArrayDeque<StackTraceElement> createStackTrace(final CoroutineStackFrame continuation) {
        final ArrayDeque stack = new ArrayDeque();
        final StackTraceElement stackTraceElement = continuation.getStackTraceElement();
        if (stackTraceElement != null) {
            final StackTraceElement it = stackTraceElement;
            final int n = 0;
            stack.add(it);
        }
        CoroutineStackFrame last = continuation;
        while (true) {
            CoroutineStackFrame coroutineStackFrame2;
            CoroutineStackFrame coroutineStackFrame;
            if (!((coroutineStackFrame = (coroutineStackFrame2 = last)) instanceof CoroutineStackFrame)) {
                coroutineStackFrame2 = (coroutineStackFrame = null);
            }
            if (coroutineStackFrame == null) {
                break;
            }
            final CoroutineStackFrame callerFrame = coroutineStackFrame2.getCallerFrame();
            if (callerFrame == null) {
                break;
            }
            last = callerFrame;
            final StackTraceElement stackTraceElement2 = last.getStackTraceElement();
            if (stackTraceElement2 == null) {
                continue;
            }
            final StackTraceElement it2 = stackTraceElement2;
            final int n2 = 0;
            stack.add(it2);
        }
        return stack;
    }
    
    @InternalCoroutinesApi
    @NotNull
    public static final StackTraceElement artificialFrame(@NotNull final String message) {
        return new StackTraceElement("\b\b\b(" + message, "\b", "\b", -1);
    }
    
    public static final boolean isArtificial(@NotNull final StackTraceElement $this$isArtificial) {
        return StringsKt__StringsJVMKt.startsWith$default($this$isArtificial.getClassName(), "\b\b\b", false, 2, null);
    }
    
    private static final int frameIndex(final StackTraceElement[] $this$frameIndex, final String methodName) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* $this$indexOfFirst$iv */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$indexOfFirst */
        //     4: iconst_0       
        //     5: istore          4
        //     7: aload_2         /* $this$indexOfFirst$iv */
        //     8: arraylength    
        //     9: istore          5
        //    11: iload           4
        //    13: iload           5
        //    15: if_icmpge       50
        //    18: aload_2         /* $this$indexOfFirst$iv */
        //    19: iload           index$iv
        //    21: aaload         
        //    22: astore          it
        //    24: iconst_0       
        //    25: istore          $i$a$-indexOfFirst-StackTraceRecoveryKt$frameIndex$1
        //    27: aload_1         /* methodName */
        //    28: aload           it
        //    30: invokevirtual   java/lang/StackTraceElement.getClassName:()Ljava/lang/String;
        //    33: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    36: ifeq            44
        //    39: iload           index$iv
        //    41: goto            51
        //    44: iinc            index$iv, 1
        //    47: goto            11
        //    50: iconst_m1      
        //    51: ireturn        
        //    StackMapTable: 00 04 FF 00 0B 00 06 07 00 66 07 01 48 07 00 66 01 01 01 00 00 FD 00 20 07 00 68 01 F9 00 05 40 01
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final boolean elementWiseEquals(final StackTraceElement $this$elementWiseEquals, final StackTraceElement e) {
        return $this$elementWiseEquals.getLineNumber() == e.getLineNumber() && Intrinsics.areEqual($this$elementWiseEquals.getMethodName(), e.getMethodName()) && Intrinsics.areEqual($this$elementWiseEquals.getFileName(), e.getFileName()) && Intrinsics.areEqual($this$elementWiseEquals.getClassName(), e.getClassName());
    }
    
    public static final void initCause(@NotNull final Throwable $this$initCause, @NotNull final Throwable cause) {
        $this$initCause.initCause(cause);
    }
    
    static {
        Object o;
        try {
            final Result.Companion companion = Result.Companion;
            final int n = 0;
            o = Result.constructor-impl(Class.forName("xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.BaseContinuationImpl").getCanonicalName());
        }
        catch (final Throwable exception) {
            final Result.Companion companion2 = Result.Companion;
            o = Result.constructor-impl(ResultKt.createFailure(exception));
        }
        final Object arg0 = o;
        final Throwable exceptionOrNull-impl = Result.exceptionOrNull-impl(arg0);
        Object o2;
        if (exceptionOrNull-impl == null) {
            o2 = arg0;
        }
        else {
            final Throwable it = exceptionOrNull-impl;
            final int n2 = 0;
            o2 = "xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        baseContinuationImplClassName = (String)o2;
        Object o3;
        try {
            final Result.Companion companion3 = Result.Companion;
            final int n3 = 0;
            o3 = Result.constructor-impl(Class.forName("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt").getCanonicalName());
        }
        catch (final Throwable exception2) {
            final Result.Companion companion4 = Result.Companion;
            o3 = Result.constructor-impl(ResultKt.createFailure(exception2));
        }
        final Object arg2 = o3;
        final Throwable exceptionOrNull-impl2 = Result.exceptionOrNull-impl(arg2);
        Object o4;
        if (exceptionOrNull-impl2 == null) {
            o4 = arg2;
        }
        else {
            final Throwable it = exceptionOrNull-impl2;
            final int n4 = 0;
            o4 = "xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        stackTraceRecoveryClassName = (String)o4;
    }
}
