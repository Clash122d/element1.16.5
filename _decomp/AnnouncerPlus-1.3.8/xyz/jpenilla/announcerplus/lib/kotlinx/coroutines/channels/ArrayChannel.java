// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.OnUndeliveredElementKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.UndeliveredElementException;
import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.AtomicDesc;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.Symbol;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.CancellableContinuationImplKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.LockFreeLinkedListNode;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000CB9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012 \u0010\t\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\r\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\u00172\u0006\u0010\r\u001a\u00028\u00002\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0014¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0012H\u0014¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u0004\u0018\u00010\u00172\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0014¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b*\u0010+R\u001e\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020/8T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0016\u00104\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0016\u00105\u001a\u00020\u00128D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00128D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b7\u00106R\u0016\u00108\u001a\u00020\u00128D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b8\u00106R\u0016\u00109\u001a\u00020\u00128D@\u0004X\u0084\u0004¢\u0006\u0006\u001a\u0004\b9\u00106R\u0016\u0010:\u001a\u00020\u00128V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00106R\u0016\u0010;\u001a\u00020\u00128V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u00106R\u0016\u0010<\u001a\u00020\u00128V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u00106R\u001a\u0010?\u001a\u00060=j\u0002`>8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010A¨\u0006B" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel;", "E", "", "capacity", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "onBufferOverflow", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/jvm/functions/Function1;)V", "currentSize", "element", "enqueueElement", "(ILjava/lang/Object;)V", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;", "receive", "", "enqueueReceiveInternal", "(Lkotlinx/coroutines/channels/Receive;)Z", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;", "send", "", "enqueueSend", "(Lkotlinx/coroutines/channels/Send;)Ljava/lang/Object;", "ensureCapacity", "(I)V", "offerInternal", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/selects/SelectInstance;", "select", "offerSelectInternal", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "wasClosed", "onCancelIdempotent", "(Z)V", "pollInternal", "()Ljava/lang/Object;", "pollSelectInternal", "(Lkotlinx/coroutines/selects/SelectInstance;)Ljava/lang/Object;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;", "updateBufferSize", "(I)Lkotlinx/coroutines/internal/Symbol;", "", "buffer", "[Ljava/lang/Object;", "", "getBufferDebugString", "()Ljava/lang/String;", "bufferDebugString", "I", "head", "isBufferAlwaysEmpty", "()Z", "isBufferAlwaysFull", "isBufferEmpty", "isBufferFull", "isClosedForReceive", "isEmpty", "isFull", "Ljava/util/concurrent/locks/ReentrantLock;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel;" })
public class ArrayChannel<E> extends AbstractChannel<E>
{
    private final ReentrantLock lock;
    private Object[] buffer;
    private int head;
    private volatile int size;
    private final int capacity;
    private final BufferOverflow onBufferOverflow;
    
    @Override
    protected final boolean isBufferAlwaysEmpty() {
        return false;
    }
    
    @Override
    protected final boolean isBufferEmpty() {
        return this.size == 0;
    }
    
    @Override
    protected final boolean isBufferAlwaysFull() {
        return false;
    }
    
    @Override
    protected final boolean isBufferFull() {
        return this.size == this.capacity && this.onBufferOverflow == BufferOverflow.SUSPEND;
    }
    
    @Override
    public boolean isFull() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.lock:Ljava/util/concurrent/locks/ReentrantLock;
        //     4: astore_1        /* $this$withLock$iv */
        //     5: iconst_0       
        //     6: istore_2        /* $i$f$withLock */
        //     7: aload_1         /* $this$withLock$iv */
        //     8: checkcast       Ljava/util/concurrent/locks/Lock;
        //    11: astore_3       
        //    12: iconst_0       
        //    13: istore          4
        //    15: iconst_0       
        //    16: istore          5
        //    18: aload_3        
        //    19: invokeinterface java/util/concurrent/locks/Lock.lock:()V
        //    24: nop            
        //    25: iconst_0       
        //    26: istore          $i$a$-withLock-ArrayChannel$isFull$1
        //    28: aload_0         /* this */
        //    29: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.isFullImpl:()Z
        //    32: istore          5
        //    34: aload_3        
        //    35: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    40: iload           5
        //    42: goto            56
        //    45: astore          5
        //    47: aload_3        
        //    48: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    53: aload           5
        //    55: athrow         
        //    56: nop            
        //    57: ireturn        
        //    StackMapTable: 00 02 FF 00 2D 00 05 07 00 02 07 00 6A 01 07 00 5F 01 00 01 07 00 6C FF 00 0A 00 07 07 00 02 07 00 6A 01 07 00 5F 01 01 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  24     34     45     56     Any
        //  45     47     45     56     Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:581)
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
    
    @Override
    public boolean isEmpty() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.lock:Ljava/util/concurrent/locks/ReentrantLock;
        //     4: astore_1        /* $this$withLock$iv */
        //     5: iconst_0       
        //     6: istore_2        /* $i$f$withLock */
        //     7: aload_1         /* $this$withLock$iv */
        //     8: checkcast       Ljava/util/concurrent/locks/Lock;
        //    11: astore_3       
        //    12: iconst_0       
        //    13: istore          4
        //    15: iconst_0       
        //    16: istore          5
        //    18: aload_3        
        //    19: invokeinterface java/util/concurrent/locks/Lock.lock:()V
        //    24: nop            
        //    25: iconst_0       
        //    26: istore          $i$a$-withLock-ArrayChannel$isEmpty$1
        //    28: aload_0         /* this */
        //    29: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.isEmptyImpl:()Z
        //    32: istore          5
        //    34: aload_3        
        //    35: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    40: iload           5
        //    42: goto            56
        //    45: astore          5
        //    47: aload_3        
        //    48: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    53: aload           5
        //    55: athrow         
        //    56: nop            
        //    57: ireturn        
        //    StackMapTable: 00 02 FF 00 2D 00 05 07 00 02 07 00 6A 01 07 00 5F 01 00 01 07 00 6C FF 00 0A 00 07 07 00 02 07 00 6A 01 07 00 5F 01 01 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  24     34     45     56     Any
        //  45     47     45     56     Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:581)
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
    
    @Override
    public boolean isClosedForReceive() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.lock:Ljava/util/concurrent/locks/ReentrantLock;
        //     4: astore_1        /* $this$withLock$iv */
        //     5: iconst_0       
        //     6: istore_2        /* $i$f$withLock */
        //     7: aload_1         /* $this$withLock$iv */
        //     8: checkcast       Ljava/util/concurrent/locks/Lock;
        //    11: astore_3       
        //    12: iconst_0       
        //    13: istore          4
        //    15: iconst_0       
        //    16: istore          5
        //    18: aload_3        
        //    19: invokeinterface java/util/concurrent/locks/Lock.lock:()V
        //    24: nop            
        //    25: iconst_0       
        //    26: istore          $i$a$-withLock-ArrayChannel$isClosedForReceive$1
        //    28: aload_0         /* this */
        //    29: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel.isClosedForReceive:()Z
        //    32: istore          5
        //    34: aload_3        
        //    35: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    40: iload           5
        //    42: goto            56
        //    45: astore          5
        //    47: aload_3        
        //    48: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    53: aload           5
        //    55: athrow         
        //    56: nop            
        //    57: ireturn        
        //    StackMapTable: 00 02 FF 00 2D 00 05 07 00 02 07 00 6A 01 07 00 5F 01 00 01 07 00 6C FF 00 0A 00 07 07 00 02 07 00 6A 01 07 00 5F 01 01 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  24     34     45     56     Any
        //  45     47     45     56     Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:581)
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
    
    @NotNull
    @Override
    protected Object offerInternal(final E element) {
        Object receive = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        Label_0291: {
            try {
                final int n = 0;
                final int size = this.size;
                final Closed<?> closedForSend = this.getClosedForSend();
                if (closedForSend != null) {
                    final Closed it = closedForSend;
                    final int n2 = 0;
                    return it;
                }
                final Symbol updateBufferSize = this.updateBufferSize(size);
                if (updateBufferSize != null) {
                    final Symbol it2 = updateBufferSize;
                    final int n3 = 0;
                    return it2;
                }
                if (size == 0) {
                    while (true) {
                        final ReceiveOrClosed<E> takeFirstReceiveOrPeekClosed = this.takeFirstReceiveOrPeekClosed();
                        if (takeFirstReceiveOrPeekClosed == null) {
                            break;
                        }
                        receive = takeFirstReceiveOrPeekClosed;
                        if (receive instanceof Closed) {
                            this.size = size;
                            final Object object = receive;
                            Intrinsics.checkNotNull(object);
                            return object;
                        }
                        final Object object2 = receive;
                        Intrinsics.checkNotNull(object2);
                        final Symbol token = ((ReceiveOrClosed<E>)object2).tryResumeReceive(element, null);
                        if (token != null) {
                            if (DebugKt.getASSERTIONS_ENABLED()) {
                                final int n4 = 0;
                                if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                                    throw new AssertionError();
                                }
                            }
                            this.size = size;
                            final Unit instance = Unit.INSTANCE;
                            break Label_0291;
                        }
                    }
                }
                this.enqueueElement(size, element);
                return AbstractChannelKt.OFFER_SUCCESS;
            }
            finally {
                lock.unlock();
            }
        }
        final Object object3 = receive;
        Intrinsics.checkNotNull(object3);
        ((ReceiveOrClosed<E>)object3).completeResumeReceive(element);
        final Object object4 = receive;
        Intrinsics.checkNotNull(object4);
        return ((ReceiveOrClosed)object4).getOfferResult();
    }
    
    @NotNull
    @Override
    protected Object offerSelectInternal(final E element, @NotNull final SelectInstance<?> select) {
        Object receive = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        Label_0353: {
            try {
                final int n = 0;
                final int size = this.size;
                final Closed<?> closedForSend = this.getClosedForSend();
                if (closedForSend != null) {
                    final Closed it = closedForSend;
                    final int n2 = 0;
                    return it;
                }
                final Symbol updateBufferSize = this.updateBufferSize(size);
                if (updateBufferSize != null) {
                    final Symbol it2 = updateBufferSize;
                    final int n3 = 0;
                    return it2;
                }
                if (size == 0) {
                    while (true) {
                        final TryOfferDesc offerOp = (TryOfferDesc)this.describeTryOffer(element);
                        final Object failure = select.performAtomicTrySelect(offerOp);
                        if (failure == null) {
                            this.size = size;
                            receive = ((LockFreeLinkedListNode.RemoveFirstDesc)offerOp).getResult();
                            final Unit instance = Unit.INSTANCE;
                            break Label_0353;
                        }
                        if (failure == AbstractChannelKt.OFFER_FAILED) {
                            break;
                        }
                        if (failure == AtomicKt.RETRY_ATOMIC) {
                            continue;
                        }
                        if (failure == SelectKt.getALREADY_SELECTED() || failure instanceof Closed) {
                            this.size = size;
                            return failure;
                        }
                        throw new IllegalStateException(("performAtomicTrySelect(describeTryOffer) returned " + failure).toString());
                    }
                }
                if (!select.trySelect()) {
                    this.size = size;
                    return SelectKt.getALREADY_SELECTED();
                }
                this.enqueueElement(size, element);
                return AbstractChannelKt.OFFER_SUCCESS;
            }
            finally {
                lock.unlock();
            }
        }
        final Object object = receive;
        Intrinsics.checkNotNull(object);
        ((ReceiveOrClosed<E>)object).completeResumeReceive(element);
        final Object object2 = receive;
        Intrinsics.checkNotNull(object2);
        return ((ReceiveOrClosed)object2).getOfferResult();
    }
    
    @Nullable
    @Override
    protected Object enqueueSend(@NotNull final Send send) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.lock:Ljava/util/concurrent/locks/ReentrantLock;
        //     4: astore_2        /* $this$withLock$iv */
        //     5: iconst_0       
        //     6: istore_3        /* $i$f$withLock */
        //     7: aload_2         /* $this$withLock$iv */
        //     8: checkcast       Ljava/util/concurrent/locks/Lock;
        //    11: astore          4
        //    13: iconst_0       
        //    14: istore          5
        //    16: iconst_0       
        //    17: istore          6
        //    19: aload           4
        //    21: invokeinterface java/util/concurrent/locks/Lock.lock:()V
        //    26: nop            
        //    27: iconst_0       
        //    28: istore          $i$a$-withLock-ArrayChannel$enqueueSend$1
        //    30: aload_0         /* this */
        //    31: aload_1         /* send */
        //    32: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel.enqueueSend:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Send;)Ljava/lang/Object;
        //    35: astore          6
        //    37: aload           4
        //    39: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    44: aload           6
        //    46: goto            61
        //    49: astore          6
        //    51: aload           4
        //    53: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    58: aload           6
        //    60: athrow         
        //    61: nop            
        //    62: areturn        
        //    StackMapTable: 00 02 FF 00 31 00 06 07 00 02 07 01 02 07 00 6A 01 07 00 5F 01 00 01 07 00 6C FF 00 0B 00 08 07 00 02 07 01 02 07 00 6A 01 07 00 5F 01 07 00 80 01 00 01 07 00 80
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  26     37     49     61     Any
        //  49     51     49     61     Any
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
    
    private final Symbol updateBufferSize(final int currentSize) {
        if (currentSize < this.capacity) {
            this.size = currentSize + 1;
            return null;
        }
        return switch (ArrayChannel$WhenMappings.$EnumSwitchMapping$0[this.onBufferOverflow.ordinal()]) {
            case 1 -> AbstractChannelKt.OFFER_FAILED;
            case 2 -> AbstractChannelKt.OFFER_SUCCESS;
            case 3 -> null;
            default -> throw new NoWhenBranchMatchedException();
        };
    }
    
    private final void enqueueElement(final int currentSize, final E element) {
        if (currentSize < this.capacity) {
            this.ensureCapacity(currentSize);
            this.buffer[(this.head + currentSize) % this.buffer.length] = element;
        }
        else {
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (this.onBufferOverflow != BufferOverflow.DROP_OLDEST) {
                    throw new AssertionError();
                }
            }
            this.buffer[this.head % this.buffer.length] = null;
            this.buffer[(this.head + currentSize) % this.buffer.length] = element;
            this.head = (this.head + 1) % this.buffer.length;
        }
    }
    
    private final void ensureCapacity(final int currentSize) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* this */
        //     2: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.buffer:[Ljava/lang/Object;
        //     5: arraylength    
        //     6: if_icmplt       98
        //     9: aload_0         /* this */
        //    10: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.buffer:[Ljava/lang/Object;
        //    13: arraylength    
        //    14: iconst_2       
        //    15: imul           
        //    16: istore_3       
        //    17: aload_0         /* this */
        //    18: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.capacity:I
        //    21: istore          4
        //    23: iconst_0       
        //    24: istore          5
        //    26: iload_3        
        //    27: iload           4
        //    29: invokestatic    java/lang/Math.min:(II)I
        //    32: istore_2        /* newSize */
        //    33: iload_2         /* newSize */
        //    34: anewarray       Ljava/lang/Object;
        //    37: astore_3        /* newBuffer */
        //    38: iconst_0       
        //    39: istore          4
        //    41: iload_1         /* currentSize */
        //    42: istore          5
        //    44: iload           4
        //    46: iload           5
        //    48: if_icmpge       79
        //    51: aload_3         /* newBuffer */
        //    52: iload           i
        //    54: aload_0         /* this */
        //    55: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.buffer:[Ljava/lang/Object;
        //    58: aload_0         /* this */
        //    59: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.head:I
        //    62: iload           i
        //    64: iadd           
        //    65: aload_0         /* this */
        //    66: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.buffer:[Ljava/lang/Object;
        //    69: arraylength    
        //    70: irem           
        //    71: aaload         
        //    72: aastore        
        //    73: iinc            i, 1
        //    76: goto            44
        //    79: aload_3         /* newBuffer */
        //    80: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannelKt.EMPTY:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //    83: iload_1         /* currentSize */
        //    84: iload_2         /* newSize */
        //    85: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.fill:([Ljava/lang/Object;Ljava/lang/Object;II)V
        //    88: aload_0         /* this */
        //    89: aload_3         /* newBuffer */
        //    90: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.buffer:[Ljava/lang/Object;
        //    93: aload_0         /* this */
        //    94: iconst_0       
        //    95: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.head:I
        //    98: return         
        //    StackMapTable: 00 03 FF 00 2C 00 06 07 00 02 01 01 07 01 22 01 01 00 00 22 FF 00 12 00 02 07 00 02 01 00 00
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
    
    @Nullable
    @Override
    protected Object pollInternal() {
        Object send = null;
        boolean resumed = false;
        Object result = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            final int size = this.size;
            if (size == 0) {
                Object o;
                if ((o = this.getClosedForSend()) == null) {
                    o = AbstractChannelKt.POLL_FAILED;
                }
                return o;
            }
            result = this.buffer[this.head];
            this.buffer[this.head] = null;
            this.size = size - 1;
            Object replacement = AbstractChannelKt.POLL_FAILED;
            if (size == this.capacity) {
                while (true) {
                    final Send takeFirstSendOrPeekClosed = this.takeFirstSendOrPeekClosed();
                    if (takeFirstSendOrPeekClosed == null) {
                        break;
                    }
                    final Send object;
                    send = (object = takeFirstSendOrPeekClosed);
                    Intrinsics.checkNotNull(object);
                    final Symbol token = object.tryResumeSend(null);
                    if (token != null) {
                        if (DebugKt.getASSERTIONS_ENABLED()) {
                            final int n2 = 0;
                            if (token != CancellableContinuationImplKt.RESUME_TOKEN) {
                                throw new AssertionError();
                            }
                        }
                        resumed = true;
                        final Object object2 = send;
                        Intrinsics.checkNotNull(object2);
                        replacement = ((Send)object2).getPollResult();
                        break;
                    }
                    final Object object3 = send;
                    Intrinsics.checkNotNull(object3);
                    ((Send)object3).undeliveredElement();
                }
            }
            if (replacement != AbstractChannelKt.POLL_FAILED && !(replacement instanceof Closed)) {
                this.size = size;
                this.buffer[(this.head + size) % this.buffer.length] = replacement;
            }
            this.head = (this.head + 1) % this.buffer.length;
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        if (resumed) {
            final Object object4 = send;
            Intrinsics.checkNotNull(object4);
            ((Send)object4).completeResumeSend();
        }
        return result;
    }
    
    @Nullable
    @Override
    protected Object pollSelectInternal(@NotNull final SelectInstance<?> select) {
        Object send = null;
        boolean success = false;
        Object result = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            final int size = this.size;
            if (size == 0) {
                Object o;
                if ((o = this.getClosedForSend()) == null) {
                    o = AbstractChannelKt.POLL_FAILED;
                }
                return o;
            }
            result = this.buffer[this.head];
            this.buffer[this.head] = null;
            this.size = size - 1;
            Object replacement = AbstractChannelKt.POLL_FAILED;
            if (size == this.capacity) {
                while (true) {
                    final TryPollDesc pollOp = (TryPollDesc)this.describeTryPoll();
                    final Object failure = select.performAtomicTrySelect(pollOp);
                    if (failure == null) {
                        send = ((LockFreeLinkedListNode.RemoveFirstDesc)pollOp).getResult();
                        success = true;
                        final Object object = send;
                        Intrinsics.checkNotNull(object);
                        replacement = ((Send)object).getPollResult();
                        break;
                    }
                    if (failure == AbstractChannelKt.POLL_FAILED) {
                        break;
                    }
                    if (failure == AtomicKt.RETRY_ATOMIC) {
                        continue;
                    }
                    if (failure == SelectKt.getALREADY_SELECTED()) {
                        this.size = size;
                        this.buffer[this.head] = result;
                        return failure;
                    }
                    if (failure instanceof Closed) {
                        send = failure;
                        success = true;
                        replacement = failure;
                        break;
                    }
                    throw new IllegalStateException(("performAtomicTrySelect(describeTryOffer) returned " + failure).toString());
                }
            }
            if (replacement != AbstractChannelKt.POLL_FAILED && !(replacement instanceof Closed)) {
                this.size = size;
                this.buffer[(this.head + size) % this.buffer.length] = replacement;
            }
            else if (!select.trySelect()) {
                this.size = size;
                this.buffer[this.head] = result;
                return SelectKt.getALREADY_SELECTED();
            }
            this.head = (this.head + 1) % this.buffer.length;
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        if (success) {
            final Object object2 = send;
            Intrinsics.checkNotNull(object2);
            ((Send)object2).completeResumeSend();
        }
        return result;
    }
    
    @Override
    protected boolean enqueueReceiveInternal(@NotNull final Receive<? super E> receive) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.lock:Ljava/util/concurrent/locks/ReentrantLock;
        //     4: astore_2        /* $this$withLock$iv */
        //     5: iconst_0       
        //     6: istore_3        /* $i$f$withLock */
        //     7: aload_2         /* $this$withLock$iv */
        //     8: checkcast       Ljava/util/concurrent/locks/Lock;
        //    11: astore          4
        //    13: iconst_0       
        //    14: istore          5
        //    16: iconst_0       
        //    17: istore          6
        //    19: aload           4
        //    21: invokeinterface java/util/concurrent/locks/Lock.lock:()V
        //    26: nop            
        //    27: iconst_0       
        //    28: istore          $i$a$-withLock-ArrayChannel$enqueueReceiveInternal$1
        //    30: aload_0         /* this */
        //    31: aload_1         /* receive */
        //    32: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel.enqueueReceiveInternal:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive;)Z
        //    35: istore          6
        //    37: aload           4
        //    39: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    44: iload           6
        //    46: goto            61
        //    49: astore          6
        //    51: aload           4
        //    53: invokeinterface java/util/concurrent/locks/Lock.unlock:()V
        //    58: aload           6
        //    60: athrow         
        //    61: nop            
        //    62: ireturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Receive<-TE;>;)Z
        //    StackMapTable: 00 02 FF 00 31 00 06 07 00 02 07 01 5B 07 00 6A 01 07 00 5F 01 00 01 07 00 6C FF 00 0B 00 08 07 00 02 07 01 5B 07 00 6A 01 07 00 5F 01 01 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  26     37     49     61     Any
        //  49     51     49     61     Any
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
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:581)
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
    
    @Override
    protected void onCancelIdempotent(final boolean wasClosed) {
        final Function1 onUndeliveredElement = this.onUndeliveredElement;
        Object undeliveredElementException = null;
        final ReentrantLock $this$withLock$iv = this.lock;
        final int $i$f$withLock = 0;
        final Lock lock = $this$withLock$iv;
        lock.lock();
        try {
            final int n = 0;
            for (int size = this.size, i = 0; i < size; ++i) {
                final int it = i;
                final int n2 = 0;
                final Object value = this.buffer[this.head];
                if (onUndeliveredElement != null && value != AbstractChannelKt.EMPTY) {
                    undeliveredElementException = OnUndeliveredElementKt.callUndeliveredElementCatchingException(onUndeliveredElement, value, (UndeliveredElementException)undeliveredElementException);
                }
                this.buffer[this.head] = AbstractChannelKt.EMPTY;
                this.head = (this.head + 1) % this.buffer.length;
            }
            this.size = 0;
            final Unit instance = Unit.INSTANCE;
        }
        finally {
            lock.unlock();
        }
        super.onCancelIdempotent(wasClosed);
        final Object o = undeliveredElementException;
        if (o != null) {
            final UndeliveredElementException it2 = (UndeliveredElementException)o;
            final int n3 = 0;
            throw it2;
        }
    }
    
    @NotNull
    @Override
    protected String getBufferDebugString() {
        return "(buffer:capacity=" + this.capacity + ",size=" + this.size + ')';
    }
    
    public ArrayChannel(final int capacity, @NotNull final BufferOverflow onBufferOverflow, @Nullable final Function1<? super E, Unit> onUndeliveredElement) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_3         /* onUndeliveredElement */
        //     2: invokespecial   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannel.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //     5: aload_0         /* this */
        //     6: iload_1         /* capacity */
        //     7: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.capacity:I
        //    10: aload_0         /* this */
        //    11: aload_2         /* onBufferOverflow */
        //    12: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.onBufferOverflow:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;
        //    15: nop            
        //    16: aload_0         /* this */
        //    17: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.capacity:I
        //    20: iconst_1       
        //    21: if_icmplt       28
        //    24: iconst_1       
        //    25: goto            29
        //    28: iconst_0       
        //    29: istore          4
        //    31: iconst_0       
        //    32: istore          5
        //    34: iconst_0       
        //    35: istore          6
        //    37: iload           4
        //    39: ifne            92
        //    42: iconst_0       
        //    43: istore          $i$a$-require-ArrayChannel$1
        //    45: new             Ljava/lang/StringBuilder;
        //    48: dup            
        //    49: invokespecial   java/lang/StringBuilder.<init>:()V
        //    52: ldc_w           "ArrayChannel capacity must be at least 1, but "
        //    55: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    58: aload_0         /* this */
        //    59: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.capacity:I
        //    62: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    65: ldc_w           " was specified"
        //    68: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    71: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    74: astore          6
        //    76: new             Ljava/lang/IllegalArgumentException;
        //    79: dup            
        //    80: aload           6
        //    82: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //    85: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    88: checkcast       Ljava/lang/Throwable;
        //    91: athrow         
        //    92: nop            
        //    93: aload_0         /* this */
        //    94: new             Ljava/util/concurrent/locks/ReentrantLock;
        //    97: dup            
        //    98: invokespecial   java/util/concurrent/locks/ReentrantLock.<init>:()V
        //   101: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.lock:Ljava/util/concurrent/locks/ReentrantLock;
        //   104: aload_0         /* this */
        //   105: aload_0         /* this */
        //   106: getfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.capacity:I
        //   109: istore          4
        //   111: bipush          8
        //   113: istore          5
        //   115: iconst_0       
        //   116: istore          6
        //   118: iload           4
        //   120: iload           5
        //   122: invokestatic    java/lang/Math.min:(II)I
        //   125: anewarray       Ljava/lang/Object;
        //   128: astore          4
        //   130: iconst_0       
        //   131: istore          5
        //   133: iconst_0       
        //   134: istore          6
        //   136: aload           4
        //   138: astore          7
        //   140: astore          9
        //   142: iconst_0       
        //   143: istore          $i$a$-apply-ArrayChannel$buffer$1
        //   145: aload           $this$apply
        //   147: getstatic       xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/AbstractChannelKt.EMPTY:Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/Symbol;
        //   150: iconst_0       
        //   151: iconst_0       
        //   152: bipush          6
        //   154: aconst_null    
        //   155: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/ArraysKt.fill$default:([Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;)V
        //   158: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/Unit.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;
        //   161: astore          10
        //   163: aload           9
        //   165: aload           4
        //   167: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.buffer:[Ljava/lang/Object;
        //   170: aload_0         /* this */
        //   171: iconst_0       
        //   172: putfield        xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ArrayChannel.size:I
        //   175: return         
        //    Signature:
        //  (ILxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/BufferOverflow;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-TE;Lxyz/jpenilla/announcerplus/lib/kotlin/Unit;>;)V
        //    StackMapTable: 00 03 FF 00 1C 00 04 07 00 02 01 07 00 58 07 01 63 00 00 40 01 FE 00 3E 01 01 01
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
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
