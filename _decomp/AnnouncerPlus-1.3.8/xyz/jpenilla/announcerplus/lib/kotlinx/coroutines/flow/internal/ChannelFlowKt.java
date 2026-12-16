// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal;

import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.FlowCollector;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.Flow;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a[\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00072\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tH\u0080@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00010\r\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u000eH\u0000\u001a&\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0010\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012" }, d2 = { "withContextUndispatched", "T", "V", "newContext", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "value", "countOrElement", "", "block", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function2;", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "asChannelFlow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/ChannelFlow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "withUndispatchedContextCollector", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "emitContext", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public final class ChannelFlowKt
{
    @NotNull
    public static final <T> ChannelFlow<T> asChannelFlow(@NotNull final Flow<? extends T> $this$asChannelFlow) {
        ChannelFlow channelFlow = (ChannelFlow)$this$asChannelFlow;
        if (!($this$asChannelFlow instanceof ChannelFlow)) {
            channelFlow = null;
        }
        ChannelFlow channelFlow2;
        if ((channelFlow2 = channelFlow) == null) {
            channelFlow2 = new ChannelFlowOperatorImpl($this$asChannelFlow, null, 0, null, 14, null);
        }
        return channelFlow2;
    }
    
    private static final <T> FlowCollector<T> withUndispatchedContextCollector(final FlowCollector<? super T> $this$withUndispatchedContextCollector, final CoroutineContext emitContext) {
        if (!($this$withUndispatchedContextCollector instanceof SendingCollector)) {
            if (!($this$withUndispatchedContextCollector instanceof NopCollector)) {
                final FlowCollector<? super Object> flowCollector = new UndispatchedContextCollector<Object>((FlowCollector<? super Object>)$this$withUndispatchedContextCollector, emitContext);
                return (FlowCollector<T>)flowCollector;
            }
        }
        final FlowCollector<? super Object> flowCollector = (FlowCollector<? super Object>)$this$withUndispatchedContextCollector;
        return (FlowCollector<T>)flowCollector;
    }
    
    @Nullable
    public static final <T, V> Object withContextUndispatched(@NotNull final CoroutineContext newContext, final V value, @NotNull final Object countOrElement, @NotNull final Function2<? super V, ? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: astore          uCont
        //     4: iconst_0       
        //     5: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-ChannelFlowKt$withContextUndispatched$2
        //     7: aload_0         /* newContext */
        //     8: astore          7
        //    10: aload_2         /* countOrElement */
        //    11: astore          countOrElement$iv
        //    13: iconst_0       
        //    14: istore          $i$f$withCoroutineContext
        //    16: aload           context$iv
        //    18: aload           countOrElement$iv
        //    20: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //    23: astore          oldValue$iv
        //    25: nop            
        //    26: iconst_0       
        //    27: istore          $i$a$-withCoroutineContext-ChannelFlowKt$withContextUndispatched$2$1
        //    29: aload_3         /* block */
        //    30: astore          12
        //    32: aload_1         /* value */
        //    33: astore          13
        //    35: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/StackFrameContinuation;
        //    38: dup            
        //    39: aload           uCont
        //    41: aload_0         /* newContext */
        //    42: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/StackFrameContinuation.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;)V
        //    45: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    48: astore          14
        //    50: iconst_0       
        //    51: istore          15
        //    53: aload           12
        //    55: dup            
        //    56: ifnonnull       69
        //    59: new             Ljava/lang/NullPointerException;
        //    62: dup            
        //    63: ldc             "null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?"
        //    65: invokespecial   java/lang/NullPointerException.<init>:(Ljava/lang/String;)V
        //    68: athrow         
        //    69: iconst_2       
        //    70: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/TypeIntrinsics.beforeCheckcastToFunctionOfArity:(Ljava/lang/Object;I)Ljava/lang/Object;
        //    73: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;
        //    76: aload           13
        //    78: aload           14
        //    80: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2.invoke:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    85: astore          16
        //    87: aload           context$iv
        //    89: aload           oldValue$iv
        //    91: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //    94: aload           16
        //    96: goto            111
        //    99: astore          16
        //   101: aload           context$iv
        //   103: aload           oldValue$iv
        //   105: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   108: aload           16
        //   110: athrow         
        //   111: dup            
        //   112: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   115: if_acmpne       123
        //   118: aload           $completion
        //   120: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //   123: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;V:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;TV;Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2<-TV;-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;*>;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;)Ljava/lang/Object; [from metadata: <T:Ljava/lang/Object;V:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;TV;Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2<-TV;-Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;+Ljava/lang/Object;>;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-TT;>;)Ljava/lang/Object;]
        //  
        //    StackMapTable: 00 04 FF 00 45 00 10 07 00 59 07 00 04 07 00 04 07 00 5B 07 00 50 07 00 50 01 07 00 59 07 00 04 01 07 00 04 01 07 00 5B 07 00 04 07 00 50 01 00 01 07 00 5B FF 00 1D 00 0B 07 00 59 07 00 04 07 00 04 07 00 5B 07 00 50 07 00 50 01 07 00 59 07 00 04 01 07 00 04 00 01 07 00 6B FF 00 0B 00 11 07 00 59 07 00 04 07 00 04 07 00 5B 07 00 50 07 00 50 01 07 00 59 07 00 04 01 07 00 04 01 07 00 5B 07 00 04 07 00 50 01 07 00 04 00 01 07 00 04 4B 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  25     87     99     111    Any
        //  99     101    99     111    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:547)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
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
}
