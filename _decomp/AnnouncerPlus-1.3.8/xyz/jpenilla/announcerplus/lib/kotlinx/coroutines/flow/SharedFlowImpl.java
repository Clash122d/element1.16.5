// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DisposableHandle;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.jvm.internal.DebugProbesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuation;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImpl;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.AbstractSharedFlowKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.JobKt;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.CoroutineContext;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.Job;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.BufferOverflow;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.FusibleFlow;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.flow.internal.AbstractSharedFlow;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\b\u0012\u0004\u0012\u0002H\u00010\u0006:\u0001bB\u001d\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0019\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0003H\u0082@\u00f8\u0001\u0000¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020'H\u0002J\u001f\u0010.\u001a\u00020'2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u00101J\u0010\u00102\u001a\u00020'2\u0006\u00103\u001a\u00020\u0012H\u0002J\b\u00104\u001a\u00020\u0003H\u0014J\u001d\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e2\u0006\u00106\u001a\u00020\bH\u0014¢\u0006\u0002\u00107J\b\u00108\u001a\u00020'H\u0002J\u0019\u00109\u001a\u00020'2\u0006\u0010:\u001a\u00028\u0000H\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u0010;J\u0019\u0010<\u001a\u00020'2\u0006\u0010:\u001a\u00028\u0000H\u0082@\u00f8\u0001\u0000¢\u0006\u0002\u0010;J\u0012\u0010=\u001a\u00020'2\b\u0010>\u001a\u0004\u0018\u00010\u000fH\u0002J1\u0010?\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020'\u0018\u00010@0\u000e2\u0014\u0010A\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020'\u0018\u00010@0\u000eH\u0002¢\u0006\u0002\u0010BJ&\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000D2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010H\u001a\u0004\u0018\u00010\u000f2\u0006\u0010I\u001a\u00020\u0012H\u0002J7\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0010\u0010K\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2\u0006\u0010L\u001a\u00020\b2\u0006\u0010M\u001a\u00020\bH\u0002¢\u0006\u0002\u0010NJ\b\u0010O\u001a\u00020'H\u0016J\u0015\u0010P\u001a\u00020Q2\u0006\u0010:\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010RJ\u0015\u0010S\u001a\u00020Q2\u0006\u0010:\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010RJ\u0015\u0010T\u001a\u00020Q2\u0006\u0010:\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010RJ\u0010\u0010U\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0003H\u0002J\u0012\u0010V\u001a\u0004\u0018\u00010\u000f2\u0006\u0010(\u001a\u00020\u0003H\u0002J(\u0010W\u001a\u00020'2\u0006\u0010X\u001a\u00020\u00122\u0006\u0010Y\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00122\u0006\u0010[\u001a\u00020\u0012H\u0002J%\u0010\\\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020'\u0018\u00010@0\u000e2\u0006\u0010]\u001a\u00020\u0012H\u0000¢\u0006\u0004\b^\u0010_J\r\u0010`\u001a\u00020\u0012H\u0000¢\u0006\u0002\baR\u001a\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u000e\u0010\u0018\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006c" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;", "T", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowSlot;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/MutableSharedFlow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/CancellableFlow;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/FusibleFlow;", "replay", "", "bufferCapacity", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "(IILkotlinx/coroutines/channels/BufferOverflow;)V", "buffer", "", "", "[Ljava/lang/Object;", "bufferEndIndex", "", "getBufferEndIndex", "()J", "bufferSize", "head", "getHead", "minCollectorIndex", "queueEndIndex", "getQueueEndIndex", "queueSize", "replayCache", "", "getReplayCache", "()Ljava/util/List;", "replayIndex", "replaySize", "getReplaySize", "()I", "totalSize", "getTotalSize", "awaitValue", "", "slot", "(Lkotlinx/coroutines/flow/SharedFlowSlot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelEmitter", "emitter", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl$Emitter;", "cleanupTailLocked", "collect", "collector", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "correctCollectorIndexesOnDropOldest", "newHead", "createSlot", "createSlotArray", "size", "(I)[Lkotlinx/coroutines/flow/SharedFlowSlot;", "dropOldestLocked", "emit", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitSuspend", "enqueueLocked", "item", "findSlotsToResumeLocked", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "resumesIn", "([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;", "fuse", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/Flow;", "context", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/CoroutineContext;", "capacity", "getPeekedValueLockedAt", "index", "growBuffer", "curBuffer", "curSize", "newSize", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "resetReplayCache", "tryEmit", "", "(Ljava/lang/Object;)Z", "tryEmitLocked", "tryEmitNoCollectorsLocked", "tryPeekLocked", "tryTakeValue", "updateBufferLocked", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "updateCollectorIndexLocked", "oldIndex", "updateCollectorIndexLocked$kotlinx_coroutines_core", "(J)[Lkotlin/coroutines/Continuation;", "updateNewCollectorIndexLocked", "updateNewCollectorIndexLocked$kotlinx_coroutines_core", "Emitter", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
final class SharedFlowImpl<T> extends AbstractSharedFlow<SharedFlowSlot> implements MutableSharedFlow<T>, CancellableFlow<T>, FusibleFlow<T>
{
    private Object[] buffer;
    private long replayIndex;
    private long minCollectorIndex;
    private int bufferSize;
    private int queueSize;
    private final int replay;
    private final int bufferCapacity;
    private final BufferOverflow onBufferOverflow;
    
    private final long getHead() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }
    
    private final int getReplaySize() {
        return (int)(this.getHead() + this.bufferSize - this.replayIndex);
    }
    
    private final int getTotalSize() {
        return this.bufferSize + this.queueSize;
    }
    
    private final long getBufferEndIndex() {
        return this.getHead() + this.bufferSize;
    }
    
    private final long getQueueEndIndex() {
        return this.getHead() + this.bufferSize + this.queueSize;
    }
    
    @NotNull
    @Override
    public List<T> getReplayCache() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* lock$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$synchronized */
        //     4: iconst_0       
        //     5: istore_3       
        //     6: iconst_0       
        //     7: istore          4
        //     9: aload_1         /* lock$iv */
        //    10: monitorenter   
        //    11: nop            
        //    12: iconst_0       
        //    13: istore          $i$a$-synchronized-SharedFlowImpl$replayCache$1
        //    15: aload_0         /* this */
        //    16: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.getReplaySize:()I
        //    19: istore          replaySize
        //    21: iload           replaySize
        //    23: ifne            36
        //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    29: astore          14
        //    31: aload_1        
        //    32: monitorexit    
        //    33: aload           14
        //    35: areturn        
        //    36: new             Ljava/util/ArrayList;
        //    39: dup            
        //    40: iload           replaySize
        //    42: invokespecial   java/util/ArrayList.<init>:(I)V
        //    45: astore          result
        //    47: aload_0         /* this */
        //    48: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.buffer:[Ljava/lang/Object;
        //    51: dup            
        //    52: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    55: astore          buffer
        //    57: iconst_0       
        //    58: istore          9
        //    60: iload           replaySize
        //    62: istore          10
        //    64: iload           9
        //    66: iload           10
        //    68: if_icmpge       112
        //    71: aload           result
        //    73: checkcast       Ljava/util/Collection;
        //    76: astore          11
        //    78: aload           buffer
        //    80: aload_0         /* this */
        //    81: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.replayIndex:J
        //    84: iload           i
        //    86: i2l            
        //    87: ladd           
        //    88: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowKt.access$getBufferAt:([Ljava/lang/Object;J)Ljava/lang/Object;
        //    91: astore          12
        //    93: iconst_0       
        //    94: istore          13
        //    96: aload           11
        //    98: aload           12
        //   100: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   105: pop            
        //   106: iinc            i, 1
        //   109: goto            64
        //   112: aload           result
        //   114: nop            
        //   115: astore          4
        //   117: aload_1         /* lock$iv */
        //   118: monitorexit    
        //   119: aload           4
        //   121: goto            131
        //   124: astore          4
        //   126: aload_1         /* lock$iv */
        //   127: monitorexit    
        //   128: aload           4
        //   130: athrow         
        //   131: checkcast       Ljava/util/List;
        //   134: areturn        
        //    Signature:
        //  ()Ljava/util/List<TT;>;
        //    StackMapTable: 00 05 FF 00 24 00 07 07 00 02 07 00 02 01 01 01 01 01 00 00 FF 00 1B 00 0B 07 00 02 07 00 02 01 01 01 01 01 07 00 97 07 00 A4 01 01 00 00 2F FF 00 0B 00 04 07 00 02 07 00 02 01 01 00 01 07 00 B1 FF 00 06 00 0B 07 00 02 07 00 02 01 01 07 00 97 01 01 07 00 97 07 00 A4 01 01 00 01 07 00 97
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  11     31     124    131    Any
        //  36     117    124    131    Any
        //  124    126    124    131    Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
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
    
    @Nullable
    @Override
    public Object collect(@NotNull FlowCollector<? super T> collector, @NotNull final Continuation<? super Unit> $completion) {
        final Continuation $continuation;
        Label_0050: {
            if ($completion instanceof SharedFlowImpl$collect.SharedFlowImpl$collect$1) {
                final SharedFlowImpl$collect.SharedFlowImpl$collect$1 sharedFlowImpl$collect$1 = (SharedFlowImpl$collect.SharedFlowImpl$collect$1)$completion;
                if ((sharedFlowImpl$collect$1.label & Integer.MIN_VALUE) != 0x0) {
                    final SharedFlowImpl$collect.SharedFlowImpl$collect$1 sharedFlowImpl$collect$2 = sharedFlowImpl$collect$1;
                    sharedFlowImpl$collect$2.label -= Integer.MIN_VALUE;
                    break Label_0050;
                }
            }
            $continuation = (Continuation)new SharedFlowImpl$collect.SharedFlowImpl$collect$1(this, (Continuation)$completion);
        }
        final Object $result = ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
    Label_0299_Outer:
        while (true) {
        Label_0159_Outer:
            while (true) {
                while (true) {
                    switch (((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).label) {
                        case 0: {
                            ResultKt.throwOnFailure($result);
                            SharedFlowSlot slot = this.allocateSlot();
                            try {
                                SubscribedFlowCollector subscribedFlowCollector;
                                Continuation $completion2;
                                int $i$f$currentCoroutineContext;
                                Job collectorJob;
                                Object newValue;
                                Job $this$ensureActive;
                                SubscribedFlowCollector subscribedFlowCollector2;
                                Object o;
                                Continuation continuation;
                                SharedFlowImpl sharedFlowImpl;
                                SharedFlowSlot slot2;
                                Continuation $completion3;
                                Label_0477_Outer:Label_0351_Outer:
                                while (true) {
                                    if (collector instanceof SubscribedFlowCollector) {
                                        subscribedFlowCollector = (SubscribedFlowCollector)collector;
                                        $completion2 = $continuation;
                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$0 = this;
                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$1 = collector;
                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$2 = slot;
                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).label = 1;
                                        if (subscribedFlowCollector.onSubscription($completion2) == coroutine_SUSPENDED) {
                                            return coroutine_SUSPENDED;
                                        }
                                    }
                                    $i$f$currentCoroutineContext = 0;
                                    collectorJob = $continuation.getContext().get((CoroutineContext.Key<Job>)Job.Key);
                                    while (true) {
                                        while (true) {
                                            while (true) {
                                                newValue = null;
                                                while (true) {
                                                    newValue = this.tryTakeValue(slot);
                                                    if (newValue != SharedFlowKt.NO_VALUE) {
                                                        $this$ensureActive = collectorJob;
                                                        if ($this$ensureActive != null) {
                                                            JobKt.ensureActive($this$ensureActive);
                                                        }
                                                        subscribedFlowCollector2 = (SubscribedFlowCollector)collector;
                                                        o = newValue;
                                                        continuation = $continuation;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$0 = this;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$1 = collector;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$2 = slot;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$3 = collectorJob;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$4 = newValue;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).label = 3;
                                                        if (subscribedFlowCollector2.emit(o, continuation) == coroutine_SUSPENDED) {
                                                            return coroutine_SUSPENDED;
                                                        }
                                                        break;
                                                    }
                                                    else {
                                                        sharedFlowImpl = this;
                                                        slot2 = slot;
                                                        $completion3 = $continuation;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$0 = this;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$1 = collector;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$2 = slot;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$3 = collectorJob;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$4 = newValue;
                                                        ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).label = 2;
                                                        if (sharedFlowImpl.awaitValue(slot2, $completion3) == coroutine_SUSPENDED) {
                                                            return coroutine_SUSPENDED;
                                                        }
                                                    }
                                                }
                                            }
                                            newValue = ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$4;
                                            collectorJob = (Job)((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$3;
                                            slot = (SharedFlowSlot)((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$2;
                                            collector = (FlowCollector)((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$1;
                                            this = (SharedFlowImpl)((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$0;
                                            ResultKt.throwOnFailure($result);
                                            continue Label_0351_Outer;
                                        }
                                        newValue = ((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$4;
                                        collectorJob = (Job)((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$3;
                                        slot = (SharedFlowSlot)((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$2;
                                        collector = (FlowCollector)((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$1;
                                        this = (SharedFlowImpl)((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$0;
                                        ResultKt.throwOnFailure($result);
                                        continue Label_0299_Outer;
                                    }
                                    slot = (SharedFlowSlot)((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$2;
                                    collector = (FlowCollector)((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$1;
                                    this = (SharedFlowImpl)((SharedFlowImpl$collect.SharedFlowImpl$collect$1)$continuation).L$0;
                                    ResultKt.throwOnFailure($result);
                                    continue Label_0477_Outer;
                                }
                            }
                            finally {
                                this.freeSlot(slot);
                            }
                            break;
                        }
                        case 1: {
                            continue;
                        }
                        case 2: {
                            continue Label_0159_Outer;
                        }
                        case 3: {
                            continue Label_0299_Outer;
                        }
                    }
                    break;
                }
                break;
            }
            break;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    @Override
    public boolean tryEmit(final T value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: astore_2        /* resumes */
        //     4: aload_0         /* this */
        //     5: astore          lock$iv
        //     7: iconst_0       
        //     8: istore          $i$f$synchronized
        //    10: iconst_0       
        //    11: istore          6
        //    13: iconst_0       
        //    14: istore          7
        //    16: aload           lock$iv
        //    18: monitorenter   
        //    19: nop            
        //    20: iconst_0       
        //    21: istore          $i$a$-synchronized-SharedFlowImpl$tryEmit$emitted$1
        //    23: aload_0         /* this */
        //    24: aload_1         /* value */
        //    25: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.tryEmitLocked:(Ljava/lang/Object;)Z
        //    28: ifeq            41
        //    31: aload_0         /* this */
        //    32: aload_2         /* resumes */
        //    33: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.findSlotsToResumeLocked:([Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)[Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    36: astore_2        /* resumes */
        //    37: iconst_1       
        //    38: goto            42
        //    41: iconst_0       
        //    42: istore          7
        //    44: aload           lock$iv
        //    46: monitorexit    
        //    47: iload           7
        //    49: goto            60
        //    52: astore          7
        //    54: aload           lock$iv
        //    56: monitorexit    
        //    57: aload           7
        //    59: athrow         
        //    60: nop            
        //    61: istore_3        /* emitted */
        //    62: aload_2         /* resumes */
        //    63: astore          6
        //    65: aload           6
        //    67: arraylength    
        //    68: istore          7
        //    70: iconst_0       
        //    71: istore          5
        //    73: iload           5
        //    75: iload           7
        //    77: if_icmpge       133
        //    80: aload           6
        //    82: iload           5
        //    84: aaload         
        //    85: astore          cont
        //    87: aload           cont
        //    89: dup            
        //    90: ifnull          126
        //    93: astore          8
        //    95: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //    98: astore          9
        //   100: iconst_0       
        //   101: istore          10
        //   103: aload           8
        //   105: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   108: astore          11
        //   110: iconst_0       
        //   111: istore          12
        //   113: aload           9
        //   115: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   118: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   123: goto            127
        //   126: pop            
        //   127: iinc            5, 1
        //   130: goto            73
        //   133: iload_3         /* emitted */
        //   134: ireturn        
        //    Signature:
        //  (TT;)Z
        //    StackMapTable: 00 08 FF 00 29 00 09 07 00 02 07 00 D2 07 01 38 00 07 00 02 01 01 01 01 00 00 40 01 FF 00 09 00 07 07 00 02 07 00 D2 07 01 38 00 07 00 02 01 01 00 01 07 00 B1 FF 00 07 00 09 07 00 02 07 00 D2 07 01 38 00 07 00 02 01 01 01 01 00 01 01 FF 00 0C 00 08 07 00 02 07 00 D2 07 01 38 01 07 00 D2 01 07 01 38 01 00 00 FF 00 34 00 08 07 00 02 07 00 D2 07 01 38 01 07 00 C8 01 07 01 38 01 00 01 07 00 C8 00 FF 00 05 00 08 07 00 02 07 00 D2 07 01 38 01 07 00 D2 01 07 01 38 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  19     44     52     60     Any
        //  52     54     52     60     Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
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
    
    @Nullable
    @Override
    public Object emit(final T value, @NotNull final Continuation<? super Unit> $completion) {
        if (this.tryEmit(value)) {
            return Unit.INSTANCE;
        }
        final Object emitSuspend = this.emitSuspend(value, $completion);
        if (emitSuspend == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return emitSuspend;
        }
        return Unit.INSTANCE;
    }
    
    private final boolean tryEmitLocked(final T value) {
        if (this.getNCollectors() == 0) {
            return this.tryEmitNoCollectorsLocked(value);
        }
        if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            switch (SharedFlowImpl$WhenMappings.$EnumSwitchMapping$0[this.onBufferOverflow.ordinal()]) {
                case 1: {
                    return false;
                }
                case 2: {
                    return true;
                }
            }
        }
        this.enqueueLocked(value);
        this.bufferSize++;
        if (this.bufferSize > this.bufferCapacity) {
            this.dropOldestLocked();
        }
        if (this.getReplaySize() > this.replay) {
            this.updateBufferLocked(this.replayIndex + 1L, this.minCollectorIndex, this.getBufferEndIndex(), this.getQueueEndIndex());
        }
        return true;
    }
    
    private final boolean tryEmitNoCollectorsLocked(final T value) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.getNCollectors() != 0) {
                throw new AssertionError();
            }
        }
        if (this.replay == 0) {
            return true;
        }
        this.enqueueLocked(value);
        this.bufferSize++;
        if (this.bufferSize > this.replay) {
            this.dropOldestLocked();
        }
        this.minCollectorIndex = this.getHead() + this.bufferSize;
        return true;
    }
    
    private final void dropOldestLocked() {
        final Object[] buffer = this.buffer;
        Intrinsics.checkNotNull(buffer);
        SharedFlowKt.access$setBufferAt(buffer, this.getHead(), null);
        this.bufferSize--;
        final long newHead = this.getHead() + 1L;
        if (this.replayIndex < newHead) {
            this.replayIndex = newHead;
        }
        if (this.minCollectorIndex < newHead) {
            this.correctCollectorIndexesOnDropOldest(newHead);
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.getHead() != newHead) {
                throw new AssertionError();
            }
        }
    }
    
    private final void correctCollectorIndexesOnDropOldest(final long newHead) {
        final AbstractSharedFlow this_$iv = this;
        final int $i$f$forEachSlotLocked = 0;
        if (AbstractSharedFlow.access$getNCollectors$p(this_$iv) != 0) {
            final AbstractSharedFlowSlot[] access$getSlots$p = AbstractSharedFlow.access$getSlots$p(this_$iv);
            if (access$getSlots$p != null) {
                final Object[] $this$forEach$iv$iv = access$getSlots$p;
                final int $i$f$forEach = 0;
                for (final AbstractSharedFlowSlot slot$iv : $this$forEach$iv$iv) {
                    final Object element$iv$iv = slot$iv;
                    final int n = 0;
                    if (slot$iv != null) {
                        final SharedFlowSlot slot = (SharedFlowSlot)slot$iv;
                        final int n2 = 0;
                        if (slot.index >= 0L && slot.index < newHead) {
                            slot.index = newHead;
                        }
                    }
                }
            }
        }
        this.minCollectorIndex = newHead;
    }
    
    private final void enqueueLocked(final Object item) {
        final int curSize = this.getTotalSize();
        final Object[] curBuffer = this.buffer;
        final Object[] buffer = (curBuffer == null) ? this.growBuffer(null, 0, 2) : ((curSize >= curBuffer.length) ? this.growBuffer(curBuffer, curSize, curBuffer.length * 2) : curBuffer);
        SharedFlowKt.access$setBufferAt(buffer, this.getHead() + curSize, item);
    }
    
    private final Object[] growBuffer(final Object[] curBuffer, final int curSize, final int newSize) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ifle            8
        //     4: iconst_1       
        //     5: goto            9
        //     8: iconst_0       
        //     9: istore          4
        //    11: iconst_0       
        //    12: istore          5
        //    14: iconst_0       
        //    15: istore          6
        //    17: iload           4
        //    19: ifne            46
        //    22: iconst_0       
        //    23: istore          $i$a$-check-SharedFlowImpl$growBuffer$1
        //    25: ldc_w           "Buffer size overflow"
        //    28: astore          6
        //    30: new             Ljava/lang/IllegalStateException;
        //    33: dup            
        //    34: aload           6
        //    36: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    39: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //    42: checkcast       Ljava/lang/Throwable;
        //    45: athrow         
        //    46: iload_3         /* newSize */
        //    47: anewarray       Ljava/lang/Object;
        //    50: astore          5
        //    52: iconst_0       
        //    53: istore          6
        //    55: iconst_0       
        //    56: istore          7
        //    58: aload           5
        //    60: astore          it
        //    62: iconst_0       
        //    63: istore          $i$a$-also-SharedFlowImpl$growBuffer$newBuffer$1
        //    65: aload_0         /* this */
        //    66: aload           it
        //    68: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.buffer:[Ljava/lang/Object;
        //    71: aload           5
        //    73: astore          newBuffer
        //    75: aload_1         /* curBuffer */
        //    76: ifnonnull       82
        //    79: aload           newBuffer
        //    81: areturn        
        //    82: aload_0         /* this */
        //    83: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.getHead:()J
        //    86: lstore          head
        //    88: iconst_0       
        //    89: istore          7
        //    91: iload_2         /* curSize */
        //    92: istore          8
        //    94: iload           7
        //    96: iload           8
        //    98: if_icmpge       128
        //   101: aload           newBuffer
        //   103: lload           head
        //   105: iload           i
        //   107: i2l            
        //   108: ladd           
        //   109: aload_1         /* curBuffer */
        //   110: lload           head
        //   112: iload           i
        //   114: i2l            
        //   115: ladd           
        //   116: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowKt.access$getBufferAt:([Ljava/lang/Object;J)Ljava/lang/Object;
        //   119: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowKt.access$setBufferAt:([Ljava/lang/Object;JLjava/lang/Object;)V
        //   122: iinc            i, 1
        //   125: goto            94
        //   128: aload           newBuffer
        //   130: areturn        
        //    StackMapTable: 00 06 08 40 01 FE 00 24 01 01 01 FF 00 23 00 0A 07 00 02 07 00 A4 01 01 07 00 A4 07 00 A4 01 01 07 00 A4 01 00 00 FF 00 0B 00 09 07 00 02 07 00 A4 01 01 07 00 A4 04 01 01 01 00 00 21
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    final /* synthetic */ Object emitSuspend(final T value, @NotNull final Continuation<? super Unit> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_3        /* $i$f$suspendCancellableCoroutine */
        //     2: aload_2         /* $completion */
        //     3: astore          uCont$iv
        //     5: iconst_0       
        //     6: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-CancellableContinuationKt$suspendCancellableCoroutine$2$iv
        //     8: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl;
        //    11: dup            
        //    12: aload           uCont$iv
        //    14: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    17: iconst_1       
        //    18: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;I)V
        //    21: astore          cancellable$iv
        //    23: aload           cancellable$iv
        //    25: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.initCancellability:()V
        //    28: aload           cancellable$iv
        //    30: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;
        //    33: astore          cont
        //    35: iconst_0       
        //    36: istore          $i$a$-suspendCancellableCoroutine-SharedFlowImpl$emitSuspend$2
        //    38: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/internal/AbstractSharedFlowKt.EMPTY_RESUMES:[Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    41: astore          resumes
        //    43: aload_0         /* this */
        //    44: astore          lock$iv
        //    46: iconst_0       
        //    47: istore          $i$f$synchronized
        //    49: iconst_0       
        //    50: istore          12
        //    52: iconst_0       
        //    53: istore          13
        //    55: aload           lock$iv
        //    57: monitorenter   
        //    58: nop            
        //    59: iconst_0       
        //    60: istore          $i$a$-synchronized-SharedFlowImpl$emitSuspend$2$emitter$1
        //    62: aload_0         /* this */
        //    63: aload_1         /* value */
        //    64: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.access$tryEmitLocked:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;Ljava/lang/Object;)Z
        //    67: ifeq            117
        //    70: aload           cont
        //    72: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    75: astore          15
        //    77: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //    80: astore          16
        //    82: iconst_0       
        //    83: istore          17
        //    85: aload           15
        //    87: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //    90: astore          18
        //    92: iconst_0       
        //    93: istore          19
        //    95: aload           16
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   100: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   105: aload_0         /* this */
        //   106: aload           resumes
        //   108: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.access$findSlotsToResumeLocked:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;[Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)[Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   111: astore          resumes
        //   113: aconst_null    
        //   114: goto            193
        //   117: new             Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl$Emitter;
        //   120: dup            
        //   121: aload_0         /* this */
        //   122: aload_0         /* this */
        //   123: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.access$getHead$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;)J
        //   126: aload_0         /* this */
        //   127: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.access$getTotalSize$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;)I
        //   130: i2l            
        //   131: ladd           
        //   132: aload_1         /* value */
        //   133: aload           cont
        //   135: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   138: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl$Emitter.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;JLjava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //   141: astore          15
        //   143: iconst_0       
        //   144: istore          16
        //   146: iconst_0       
        //   147: istore          17
        //   149: aload           15
        //   151: astore          it
        //   153: iconst_0       
        //   154: istore          $i$a$-also-SharedFlowImpl$emitSuspend$2$emitter$1$1
        //   156: aload_0         /* this */
        //   157: aload           it
        //   159: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.access$enqueueLocked:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;Ljava/lang/Object;)V
        //   162: aload_0         /* this */
        //   163: dup            
        //   164: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.access$getQueueSize$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;)I
        //   167: dup            
        //   168: istore          20
        //   170: iconst_1       
        //   171: iadd           
        //   172: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.access$setQueueSize$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;I)V
        //   175: aload_0         /* this */
        //   176: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.access$getBufferCapacity$p:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;)I
        //   179: ifne            190
        //   182: aload_0         /* this */
        //   183: aload           resumes
        //   185: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.access$findSlotsToResumeLocked:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;[Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)[Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //   188: astore          resumes
        //   190: nop            
        //   191: aload           15
        //   193: astore          13
        //   195: aload           lock$iv
        //   197: monitorexit    
        //   198: aload           13
        //   200: goto            211
        //   203: astore          13
        //   205: aload           lock$iv
        //   207: monitorexit    
        //   208: aload           13
        //   210: athrow         
        //   211: nop            
        //   212: astore          emitter
        //   214: aload           emitter
        //   216: dup            
        //   217: ifnull          248
        //   220: astore          10
        //   222: iconst_0       
        //   223: istore          11
        //   225: iconst_0       
        //   226: istore          12
        //   228: aload           10
        //   230: astore          it
        //   232: iconst_0       
        //   233: istore          $i$a$-let-SharedFlowImpl$emitSuspend$2$1
        //   235: aload           cont
        //   237: aload           it
        //   239: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;
        //   242: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationKt.disposeOnCancellation:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuation;Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;)V
        //   245: goto            249
        //   248: pop            
        //   249: aload           resumes
        //   251: astore          12
        //   253: aload           12
        //   255: arraylength    
        //   256: istore          13
        //   258: iconst_0       
        //   259: istore          11
        //   261: iload           11
        //   263: iload           13
        //   265: if_icmpge       321
        //   268: aload           12
        //   270: iload           11
        //   272: aaload         
        //   273: astore          cont
        //   275: aload           cont
        //   277: dup            
        //   278: ifnull          314
        //   281: astore          14
        //   283: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   286: astore          15
        //   288: iconst_0       
        //   289: istore          16
        //   291: aload           14
        //   293: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   296: astore          17
        //   298: iconst_0       
        //   299: istore          18
        //   301: aload           15
        //   303: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   306: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   311: goto            315
        //   314: pop            
        //   315: iinc            11, 1
        //   318: goto            261
        //   321: nop            
        //   322: aload           cancellable$iv
        //   324: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/CancellableContinuationImpl.getResult:()Ljava/lang/Object;
        //   327: nop            
        //   328: dup            
        //   329: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   332: if_acmpne       339
        //   335: aload_2         /* $completion */
        //   336: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;)V
        //   339: nop            
        //   340: areturn        
        //    Signature:
        //  (TT;Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation<-Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;>;)Ljava/lang/Object;
        //    StackMapTable: 00 0C FF 00 75 00 0F 07 00 02 07 00 D2 07 00 C8 01 07 00 C8 01 07 01 AF 07 01 BB 01 07 01 38 07 00 02 01 01 01 01 00 00 FF 00 48 00 15 07 00 02 07 00 D2 07 00 C8 01 07 00 C8 01 07 01 AF 07 01 BB 01 07 01 38 07 00 02 01 01 01 01 07 00 77 01 01 07 00 77 01 01 00 00 FF 00 02 00 14 07 00 02 07 00 D2 07 00 C8 01 07 00 C8 01 07 01 AF 07 01 BB 01 07 01 38 07 00 02 01 01 01 01 07 00 D2 00 01 07 00 D2 01 00 01 07 00 77 FF 00 09 00 0D 07 00 02 07 00 D2 07 00 C8 01 07 00 C8 01 07 01 AF 07 01 BB 01 07 01 38 07 00 02 01 01 00 01 07 00 B1 FF 00 07 00 14 07 00 02 07 00 D2 07 00 C8 01 07 00 C8 01 07 01 AF 07 01 BB 01 07 01 38 07 00 02 01 01 07 00 77 01 07 00 D2 00 01 07 00 D2 01 00 01 07 00 77 FF 00 24 00 16 07 00 02 07 00 D2 07 00 C8 01 07 00 C8 01 07 01 AF 07 01 BB 01 07 01 38 07 00 02 01 01 07 00 77 01 07 00 D2 00 01 07 00 D2 01 00 07 00 77 00 01 07 00 77 FF 00 00 00 16 07 00 02 07 00 D2 07 00 C8 01 07 00 C8 01 07 01 AF 07 01 BB 01 07 01 38 07 00 D2 01 01 07 00 77 01 07 00 D2 00 01 07 00 D2 01 00 07 00 77 00 00 FF 00 0B 00 16 07 00 02 07 00 D2 07 00 C8 01 07 00 C8 01 07 01 AF 07 01 BB 01 07 01 38 07 00 D2 01 07 01 38 01 00 07 00 D2 00 00 00 01 00 07 00 77 00 00 FF 00 34 00 16 07 00 02 07 00 D2 07 00 C8 01 07 00 C8 01 07 01 AF 07 01 BB 01 07 01 38 07 00 C8 01 07 01 38 01 00 07 00 D2 00 00 00 01 00 07 00 77 00 01 07 00 C8 00 FF 00 05 00 16 07 00 02 07 00 D2 07 00 C8 01 07 00 C8 01 07 01 AF 07 01 BB 01 07 01 38 07 00 D2 01 07 01 38 01 00 07 00 D2 00 00 00 01 00 07 00 77 00 00 51 07 00 D2
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  58     195    203    211    Any
        //  203    205    203    211    Any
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
    
    private final void cancelEmitter(final Emitter emitter) {
        final Object lock$iv = this;
        final int $i$f$synchronized = 0;
        synchronized (lock$iv) {
            final int n = 0;
            if (emitter.index < this.getHead()) {
                return;
            }
            final Object[] buffer2 = this.buffer;
            Intrinsics.checkNotNull(buffer2);
            final Object[] buffer = buffer2;
            if (SharedFlowKt.access$getBufferAt(buffer, emitter.index) != emitter) {
                return;
            }
            SharedFlowKt.access$setBufferAt(buffer, emitter.index, SharedFlowKt.NO_VALUE);
            this.cleanupTailLocked();
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final long updateNewCollectorIndexLocked$kotlinx_coroutines_core() {
        final long index = this.replayIndex;
        if (index < this.minCollectorIndex) {
            this.minCollectorIndex = index;
        }
        return index;
    }
    
    @NotNull
    public final Continuation<Unit>[] updateCollectorIndexLocked$kotlinx_coroutines_core(final long oldIndex) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (oldIndex < this.minCollectorIndex) {
                throw new AssertionError();
            }
        }
        if (oldIndex > this.minCollectorIndex) {
            return AbstractSharedFlowKt.EMPTY_RESUMES;
        }
        final long head = this.getHead();
        long newMinCollectorIndex = head + this.bufferSize;
        if (this.bufferCapacity == 0 && this.queueSize > 0) {
            newMinCollectorIndex++;
        }
        final AbstractSharedFlow this_$iv = this;
        final int $i$f$forEachSlotLocked = 0;
        if (AbstractSharedFlow.access$getNCollectors$p(this_$iv) != 0) {
            final AbstractSharedFlowSlot[] access$getSlots$p = AbstractSharedFlow.access$getSlots$p(this_$iv);
            if (access$getSlots$p != null) {
                final Object[] $this$forEach$iv$iv = access$getSlots$p;
                final int $i$f$forEach = 0;
                for (final AbstractSharedFlowSlot slot$iv : $this$forEach$iv$iv) {
                    final Object element$iv$iv = slot$iv;
                    final int n2 = 0;
                    if (slot$iv != null) {
                        final SharedFlowSlot slot = (SharedFlowSlot)slot$iv;
                        final int n3 = 0;
                        if (slot.index >= 0L && slot.index < newMinCollectorIndex) {
                            newMinCollectorIndex = slot.index;
                        }
                    }
                }
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n4 = 0;
            if (newMinCollectorIndex < this.minCollectorIndex) {
                throw new AssertionError();
            }
        }
        if (newMinCollectorIndex <= this.minCollectorIndex) {
            return AbstractSharedFlowKt.EMPTY_RESUMES;
        }
        long newBufferEndIndex = this.getBufferEndIndex();
        int n5;
        if (this.getNCollectors() > 0) {
            final int newBufferSize0 = (int)(newBufferEndIndex - newMinCollectorIndex);
            n5 = Math.min(this.queueSize, this.bufferCapacity - newBufferSize0);
        }
        else {
            n5 = this.queueSize;
        }
        final int maxResumeCount = n5;
        Continuation[] resumes = AbstractSharedFlowKt.EMPTY_RESUMES;
        final long newQueueEndIndex = newBufferEndIndex + this.queueSize;
        if (maxResumeCount > 0) {
            resumes = new Continuation[maxResumeCount];
            int resumeCount = 0;
            final Object[] buffer2 = this.buffer;
            Intrinsics.checkNotNull(buffer2);
            final Object[] buffer = buffer2;
            while (newBufferEndIndex < newQueueEndIndex) {
                final long curEmitterIndex;
                final Object emitter = SharedFlowKt.access$getBufferAt(buffer, curEmitterIndex);
                if (emitter != SharedFlowKt.NO_VALUE) {
                    final Object o = emitter;
                    if (o == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    }
                    final Emitter emitter2 = (Emitter)o;
                    resumes[resumeCount++] = ((Emitter)emitter).cont;
                    SharedFlowKt.access$setBufferAt(buffer, curEmitterIndex, SharedFlowKt.NO_VALUE);
                    SharedFlowKt.access$setBufferAt(buffer, newBufferEndIndex, ((Emitter)emitter).value);
                    newBufferEndIndex++;
                    if (resumeCount >= maxResumeCount) {
                        break;
                    }
                }
                ++curEmitterIndex;
            }
        }
        final int newBufferSize2 = (int)(newBufferEndIndex - head);
        if (this.getNCollectors() == 0) {
            newMinCollectorIndex = newBufferEndIndex;
        }
        long newReplayIndex = Math.max(this.replayIndex, newBufferEndIndex - Math.min(this.replay, newBufferSize2));
        if (this.bufferCapacity == 0 && newReplayIndex < newQueueEndIndex) {
            final Object[] buffer3 = this.buffer;
            Intrinsics.checkNotNull(buffer3);
            if (Intrinsics.areEqual(SharedFlowKt.access$getBufferAt(buffer3, newReplayIndex), SharedFlowKt.NO_VALUE)) {
                newBufferEndIndex++;
                newReplayIndex++;
            }
        }
        this.updateBufferLocked(newReplayIndex, newMinCollectorIndex, newBufferEndIndex, newQueueEndIndex);
        this.cleanupTailLocked();
        if (resumes.length != 0) {
            resumes = this.findSlotsToResumeLocked(resumes);
        }
        return resumes;
    }
    
    private final void updateBufferLocked(final long newReplayIndex, final long newMinCollectorIndex, final long newBufferEndIndex, final long newQueueEndIndex) {
        final long newHead = Math.min(newMinCollectorIndex, newReplayIndex);
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (newHead < this.getHead()) {
                throw new AssertionError();
            }
        }
        while (this.getHead() < newHead) {
            final Object[] buffer = this.buffer;
            Intrinsics.checkNotNull(buffer);
            final long index;
            SharedFlowKt.access$setBufferAt(buffer, index, null);
            ++index;
        }
        this.replayIndex = newReplayIndex;
        this.minCollectorIndex = newMinCollectorIndex;
        this.bufferSize = (int)(newBufferEndIndex - newHead);
        this.queueSize = (int)(newQueueEndIndex - newBufferEndIndex);
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (this.bufferSize < 0) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n3 = 0;
            if (this.queueSize < 0) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n4 = 0;
            if (this.replayIndex > this.getHead() + this.bufferSize) {
                throw new AssertionError();
            }
        }
    }
    
    private final void cleanupTailLocked() {
        if (this.bufferCapacity == 0 && this.queueSize <= 1) {
            return;
        }
        final Object[] buffer2 = this.buffer;
        Intrinsics.checkNotNull(buffer2);
        final Object[] buffer = buffer2;
        while (this.queueSize > 0 && SharedFlowKt.access$getBufferAt(buffer, this.getHead() + this.getTotalSize() - 1L) == SharedFlowKt.NO_VALUE) {
            this.queueSize--;
            SharedFlowKt.access$setBufferAt(buffer, this.getHead() + this.getTotalSize(), null);
        }
    }
    
    private final Object tryTakeValue(final SharedFlowSlot slot) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: astore_2        /* resumes */
        //     4: aload_0         /* this */
        //     5: astore          lock$iv
        //     7: iconst_0       
        //     8: istore          $i$f$synchronized
        //    10: iconst_0       
        //    11: istore          6
        //    13: iconst_0       
        //    14: istore          7
        //    16: aload           lock$iv
        //    18: monitorenter   
        //    19: nop            
        //    20: iconst_0       
        //    21: istore          $i$a$-synchronized-SharedFlowImpl$tryTakeValue$value$1
        //    23: aload_0         /* this */
        //    24: aload_1         /* slot */
        //    25: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.tryPeekLocked:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowSlot;)J
        //    28: lstore          index
        //    30: lload           index
        //    32: lconst_0       
        //    33: lcmp           
        //    34: ifge            43
        //    37: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowKt.NO_VALUE:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //    40: goto            75
        //    43: aload_1         /* slot */
        //    44: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowSlot.index:J
        //    47: lstore          oldIndex
        //    49: aload_0         /* this */
        //    50: lload           index
        //    52: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.getPeekedValueLockedAt:(J)Ljava/lang/Object;
        //    55: astore          newValue
        //    57: aload_1         /* slot */
        //    58: lload           index
        //    60: lconst_1       
        //    61: ladd           
        //    62: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowSlot.index:J
        //    65: aload_0         /* this */
        //    66: lload           oldIndex
        //    68: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl.updateCollectorIndexLocked$kotlinx_coroutines_core:(J)[Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;
        //    71: astore_2        /* resumes */
        //    72: aload           newValue
        //    74: nop            
        //    75: astore          7
        //    77: aload           lock$iv
        //    79: monitorexit    
        //    80: aload           7
        //    82: goto            93
        //    85: astore          7
        //    87: aload           lock$iv
        //    89: monitorexit    
        //    90: aload           7
        //    92: athrow         
        //    93: nop            
        //    94: astore_3        /* value */
        //    95: aload_2         /* resumes */
        //    96: astore          6
        //    98: aload           6
        //   100: arraylength    
        //   101: istore          7
        //   103: iconst_0       
        //   104: istore          5
        //   106: iload           5
        //   108: iload           7
        //   110: if_icmpge       166
        //   113: aload           6
        //   115: iload           5
        //   117: aaload         
        //   118: astore          resume
        //   120: aload           resume
        //   122: dup            
        //   123: ifnull          159
        //   126: astore          8
        //   128: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   131: astore          9
        //   133: iconst_0       
        //   134: istore          10
        //   136: aload           8
        //   138: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Result.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/Result$Companion;
        //   141: astore          11
        //   143: iconst_0       
        //   144: istore          12
        //   146: aload           9
        //   148: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   151: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   156: goto            160
        //   159: pop            
        //   160: iinc            5, 1
        //   163: goto            106
        //   166: aload_3         /* value */
        //   167: areturn        
        //    StackMapTable: 00 08 FF 00 2B 00 0A 07 00 02 07 00 DD 07 01 38 00 07 00 02 01 01 01 01 04 00 00 5F 07 00 D2 FF 00 09 00 07 07 00 02 07 00 DD 07 01 38 00 07 00 02 01 01 00 01 07 00 B1 FF 00 07 00 0A 07 00 02 07 00 DD 07 01 38 00 07 00 02 01 01 07 00 D2 01 04 00 01 07 00 D2 FF 00 0C 00 08 07 00 02 07 00 DD 07 01 38 07 00 D2 07 00 D2 01 07 01 38 01 00 00 FF 00 34 00 08 07 00 02 07 00 DD 07 01 38 07 00 D2 07 00 C8 01 07 01 38 01 00 01 07 00 C8 00 FF 00 05 00 08 07 00 02 07 00 DD 07 01 38 07 00 D2 07 00 D2 01 07 01 38 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  19     77     85     93     Any
        //  85     87     85     93     Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:414)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:484)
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
    
    private final long tryPeekLocked(final SharedFlowSlot slot) {
        final long index = slot.index;
        if (index < this.getBufferEndIndex()) {
            return index;
        }
        if (this.bufferCapacity > 0) {
            return -1L;
        }
        if (index > this.getHead()) {
            return -1L;
        }
        if (this.queueSize == 0) {
            return -1L;
        }
        return index;
    }
    
    private final Object getPeekedValueLockedAt(final long index) {
        final Object[] buffer = this.buffer;
        Intrinsics.checkNotNull(buffer);
        final Object item = SharedFlowKt.access$getBufferAt(buffer, index);
        return (item instanceof Emitter) ? ((Emitter)item).value : item;
    }
    
    @Nullable
    final /* synthetic */ Object awaitValue(@NotNull final SharedFlowSlot slot, @NotNull final Continuation<? super Unit> $completion) {
        final int $i$f$suspendCancellableCoroutine = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuation cont = cancellable$iv;
        final int n2 = 0;
        final Object lock$iv = this;
        final int $i$f$synchronized = 0;
        synchronized (lock$iv) {
            final int n3 = 0;
            final long index = this.tryPeekLocked(slot);
            if (index < 0L) {
                slot.cont = cont;
                slot.cont = cont;
            }
            else {
                final Continuation continuation = cont;
                final Unit instance = Unit.INSTANCE;
                final Continuation continuation2 = continuation;
                final Result.Companion companion = Result.Companion;
                continuation2.resumeWith(Result.constructor-impl(instance));
            }
            final Unit instance2 = Unit.INSTANCE;
        }
        final Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    private final Continuation<Unit>[] findSlotsToResumeLocked(final Continuation<Unit>[] resumesIn) {
        Object resumes = resumesIn;
        int resumeCount = resumesIn.length;
        final AbstractSharedFlow this_$iv = this;
        final int $i$f$forEachSlotLocked = 0;
        if (AbstractSharedFlow.access$getNCollectors$p(this_$iv) != 0) {
            final AbstractSharedFlowSlot[] access$getSlots$p = AbstractSharedFlow.access$getSlots$p(this_$iv);
            if (access$getSlots$p != null) {
                final Object[] $this$forEach$iv$iv = access$getSlots$p;
                final int $i$f$forEach = 0;
                for (final AbstractSharedFlowSlot slot$iv : $this$forEach$iv$iv) {
                    final Object element$iv$iv = slot$iv;
                    final int n = 0;
                    if (slot$iv != null) {
                        final SharedFlowSlot slot = (SharedFlowSlot)slot$iv;
                        final int n2 = 0;
                        final Continuation<? super Unit> cont2 = slot.cont;
                        if (cont2 != null) {
                            final Continuation cont = cont2;
                            if (this.tryPeekLocked(slot) >= 0L) {
                                if (resumeCount >= resumes.length) {
                                    final Continuation<Unit>[] copy = Arrays.copyOf((Continuation<Unit>[])resumes, Math.max(2, 2 * resumes.length));
                                    Intrinsics.checkNotNullExpressionValue(copy, "java.util.Arrays.copyOf(this, newSize)");
                                    resumes = copy;
                                }
                                final Object o = resumes;
                                final int n3;
                                resumeCount = (n3 = resumeCount) + 1;
                                o[n3] = cont;
                                slot.cont = null;
                            }
                        }
                    }
                }
            }
        }
        return (Continuation<Unit>[])resumes;
    }
    
    @NotNull
    @Override
    protected SharedFlowSlot createSlot() {
        return new SharedFlowSlot();
    }
    
    @NotNull
    @Override
    protected SharedFlowSlot[] createSlotArray(final int size) {
        return new SharedFlowSlot[size];
    }
    
    @Override
    public void resetReplayCache() {
        final Object lock$iv = this;
        final int $i$f$synchronized = 0;
        synchronized (lock$iv) {
            final int n = 0;
            this.updateBufferLocked(this.getBufferEndIndex(), this.minCollectorIndex, this.getBufferEndIndex(), this.getQueueEndIndex());
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    @NotNull
    @Override
    public Flow<T> fuse(@NotNull final CoroutineContext context, final int capacity, @NotNull final BufferOverflow onBufferOverflow) {
        return SharedFlowKt.fuseSharedFlow((SharedFlow<? extends T>)this, context, capacity, onBufferOverflow);
    }
    
    public SharedFlowImpl(final int replay, final int bufferCapacity, @NotNull final BufferOverflow onBufferOverflow) {
        this.replay = replay;
        this.bufferCapacity = bufferCapacity;
        this.onBufferOverflow = onBufferOverflow;
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B1\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\nH\u0016R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl$Emitter;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DisposableHandle;", "flow", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/flow/SharedFlowImpl;", "index", "", "value", "", "cont", "Lxyz/jpenilla/announcerplus/lib/kotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/SharedFlowImpl;JLjava/lang/Object;Lkotlin/coroutines/Continuation;)V", "dispose", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    private static final class Emitter implements DisposableHandle
    {
        @JvmField
        @NotNull
        public final SharedFlowImpl<?> flow;
        @JvmField
        public long index;
        @JvmField
        @Nullable
        public final Object value;
        @JvmField
        @NotNull
        public final Continuation<Unit> cont;
        
        @Override
        public void dispose() {
            ((SharedFlowImpl<Object>)this.flow).cancelEmitter(this);
        }
        
        public Emitter(@NotNull final SharedFlowImpl<?> flow, final long index, @Nullable final Object value, @NotNull final Continuation<? super Unit> cont) {
            this.flow = flow;
            this.index = index;
            this.value = value;
            this.cont = (Continuation<Unit>)cont;
        }
    }
}
