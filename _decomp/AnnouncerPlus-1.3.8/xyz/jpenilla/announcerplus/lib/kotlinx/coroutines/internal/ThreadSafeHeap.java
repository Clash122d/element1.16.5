// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal;

import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.DebugKt;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.InternalCoroutinesApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\u0018\u0002\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u000602j\u0002`3B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\tJ.\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u00002\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\f0\u000bH\u0086\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0005J\u0011\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ&\u0010\u001e\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u000bH\u0086\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b \u0010\u0012J\u0018\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0019H\u0082\u0010¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0019H\u0082\u0010¢\u0006\u0004\b$\u0010#J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'R \u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0013\u0010*\u001a\u00020\f8F@\u0006¢\u0006\u0006\u001a\u0004\b*\u0010+R$\u00100\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u00198F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u0010#¨\u00061" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;", "", "T", "<init>", "()V", "node", "", "addImpl", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V", "addLast", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "", "cond", "addLastIf", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;Lkotlin/jvm/functions/Function1;)Z", "clear", "firstImpl", "()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "peek", "", "realloc", "()[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "remove", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)Z", "", "index", "removeAtImpl", "(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "predicate", "removeFirstIf", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "removeFirstOrNull", "i", "siftDownFrom", "(I)V", "siftUpFrom", "j", "swap", "(II)V", "a", "[Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;", "isEmpty", "()Z", "value", "getSize", "()I", "setSize", "size", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core", "", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/SynchronizedObject;" })
@InternalCoroutinesApi
public class ThreadSafeHeap<T extends ThreadSafeHeapNode & Comparable<? super T>>
{
    private T[] a;
    private volatile int _size;
    
    public final int getSize() {
        return this._size;
    }
    
    private final void setSize(final int value) {
        this._size = value;
    }
    
    public final boolean isEmpty() {
        return this.getSize() == 0;
    }
    
    public final void clear() {
        final Object lock$iv = this;
        final int $i$f$synchronized = 0;
        synchronized (lock$iv) {
            final int n = 0;
            final T[] a = this.a;
            if (a != null) {
                ArraysKt___ArraysJvmKt.fill$default(a, null, 0, 0, 6, null);
            }
            this._size = 0;
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    @Nullable
    public final T peek() {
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
        //    13: istore          $i$a$-synchronized-ThreadSafeHeap$peek$1
        //    15: aload_0         /* this */
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    19: astore          4
        //    21: aload_1         /* lock$iv */
        //    22: monitorexit    
        //    23: aload           4
        //    25: goto            35
        //    28: astore          4
        //    30: aload_1         /* lock$iv */
        //    31: monitorexit    
        //    32: aload           4
        //    34: athrow         
        //    35: nop            
        //    36: areturn        
        //    Signature:
        //  ()TT;
        //    StackMapTable: 00 02 FF 00 1C 00 04 07 00 02 07 00 02 01 01 00 01 07 00 5A FF 00 06 00 06 07 00 02 07 00 02 01 01 07 00 65 01 00 01 07 00 65
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  11     21     28     35     Any
        //  28     30     28     35     Any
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
    public final T removeFirstOrNull() {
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
        //    13: istore          $i$a$-synchronized-ThreadSafeHeap$removeFirstOrNull$1
        //    15: aload_0         /* this */
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.getSize:()I
        //    19: ifle            30
        //    22: aload_0         /* this */
        //    23: iconst_0       
        //    24: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.removeAtImpl:(I)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    27: goto            31
        //    30: aconst_null    
        //    31: astore          4
        //    33: aload_1         /* lock$iv */
        //    34: monitorexit    
        //    35: aload           4
        //    37: goto            47
        //    40: astore          4
        //    42: aload_1         /* lock$iv */
        //    43: monitorexit    
        //    44: aload           4
        //    46: athrow         
        //    47: nop            
        //    48: areturn        
        //    Signature:
        //  ()TT;
        //    StackMapTable: 00 04 FF 00 1E 00 06 07 00 02 07 00 02 01 01 01 01 00 00 40 07 00 65 FF 00 08 00 04 07 00 02 07 00 02 01 01 00 01 07 00 5A FF 00 06 00 06 07 00 02 07 00 02 01 01 07 00 65 01 00 01 07 00 65
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  11     33     40     47     Any
        //  40     42     40     47     Any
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
    public final T removeFirstIf(@NotNull final Function1<? super T, Boolean> predicate) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$removeFirstIf */
        //     3: aload_0         /* this */
        //     4: astore_3        /* lock$iv */
        //     5: iconst_0       
        //     6: istore          $i$f$synchronized
        //     8: iconst_0       
        //     9: istore          5
        //    11: iconst_0       
        //    12: istore          6
        //    14: aload_3         /* lock$iv */
        //    15: monitorenter   
        //    16: nop            
        //    17: iconst_0       
        //    18: istore          $i$a$-synchronized-ThreadSafeHeap$removeFirstIf$1
        //    20: aload_0         /* this */
        //    21: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    24: dup            
        //    25: ifnull          31
        //    28: goto            48
        //    31: pop            
        //    32: aconst_null    
        //    33: astore          9
        //    35: iconst_2       
        //    36: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    39: aload_3        
        //    40: monitorexit    
        //    41: iconst_2       
        //    42: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    45: aload           9
        //    47: areturn        
        //    48: astore          first
        //    50: aload_1         /* predicate */
        //    51: aload           first
        //    53: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    58: checkcast       Ljava/lang/Boolean;
        //    61: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    64: ifeq            75
        //    67: aload_0         /* this */
        //    68: iconst_0       
        //    69: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.removeAtImpl:(I)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    72: goto            77
        //    75: aconst_null    
        //    76: nop            
        //    77: astore          6
        //    79: iconst_1       
        //    80: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    83: aload_3         /* lock$iv */
        //    84: monitorexit    
        //    85: iconst_1       
        //    86: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    89: aload           6
        //    91: goto            109
        //    94: astore          6
        //    96: iconst_1       
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   100: aload_3         /* lock$iv */
        //   101: monitorexit    
        //   102: iconst_1       
        //   103: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   106: aload           6
        //   108: athrow         
        //   109: nop            
        //   110: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-TT;Ljava/lang/Boolean;>;)TT;
        //    StackMapTable: 00 06 FF 00 1F 00 08 07 00 02 07 00 6F 01 07 00 02 01 01 01 01 00 01 07 00 65 50 07 00 65 FC 00 1A 07 00 65 41 07 00 65 FF 00 10 00 06 07 00 02 07 00 6F 01 07 00 02 01 01 00 01 07 00 5A FF 00 0E 00 09 07 00 02 07 00 6F 01 07 00 02 01 01 07 00 65 01 07 00 65 00 01 07 00 65
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  16     35     94     109    Any
        //  48     79     94     109    Any
        //  94     96     94     109    Any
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
    
    public final void addLast(@NotNull final T node) {
        final Object lock$iv = this;
        final int $i$f$synchronized = 0;
        synchronized (lock$iv) {
            final int n = 0;
            this.addImpl(node);
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final boolean addLastIf(@NotNull final T node, @NotNull final Function1<? super T, Boolean> cond) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_3        /* $i$f$addLastIf */
        //     3: aload_0         /* this */
        //     4: astore          lock$iv
        //     6: iconst_0       
        //     7: istore          $i$f$synchronized
        //     9: iconst_0       
        //    10: istore          6
        //    12: iconst_0       
        //    13: istore          7
        //    15: aload           lock$iv
        //    17: monitorenter   
        //    18: nop            
        //    19: iconst_0       
        //    20: istore          $i$a$-synchronized-ThreadSafeHeap$addLastIf$1
        //    22: aload_2         /* cond */
        //    23: aload_0         /* this */
        //    24: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    27: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    32: checkcast       Ljava/lang/Boolean;
        //    35: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    38: ifeq            50
        //    41: aload_0         /* this */
        //    42: aload_1         /* node */
        //    43: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.addImpl:(Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;)V
        //    46: iconst_1       
        //    47: goto            51
        //    50: iconst_0       
        //    51: istore          7
        //    53: iconst_1       
        //    54: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    57: aload           lock$iv
        //    59: monitorexit    
        //    60: iconst_1       
        //    61: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    64: iload           7
        //    66: goto            85
        //    69: astore          7
        //    71: iconst_1       
        //    72: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    75: aload           lock$iv
        //    77: monitorexit    
        //    78: iconst_1       
        //    79: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    82: aload           7
        //    84: athrow         
        //    85: nop            
        //    86: ireturn        
        //    Signature:
        //  (TT;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-TT;Ljava/lang/Boolean;>;)Z
        //    StackMapTable: 00 04 FF 00 32 00 09 07 00 02 07 00 65 07 00 6F 01 07 00 02 01 01 01 01 00 00 40 01 FF 00 11 00 07 07 00 02 07 00 65 07 00 6F 01 07 00 02 01 01 00 01 07 00 5A FF 00 0F 00 09 07 00 02 07 00 65 07 00 6F 01 07 00 02 01 01 01 01 00 01 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  18     53     69     85     Any
        //  69     71     69     85     Any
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
    
    public final boolean remove(@NotNull final T node) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* lock$iv */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$synchronized */
        //     4: iconst_0       
        //     5: istore          4
        //     7: iconst_0       
        //     8: istore          5
        //    10: aload_2         /* lock$iv */
        //    11: monitorenter   
        //    12: nop            
        //    13: iconst_0       
        //    14: istore          $i$a$-synchronized-ThreadSafeHeap$remove$1
        //    16: aload_1         /* node */
        //    17: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode.getHeap:()Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap;
        //    22: ifnonnull       29
        //    25: iconst_0       
        //    26: goto            81
        //    29: aload_1         /* node */
        //    30: invokeinterface xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode.getIndex:()I
        //    35: istore          index
        //    37: iconst_0       
        //    38: istore          8
        //    40: invokestatic    xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    43: ifeq            73
        //    46: iconst_0       
        //    47: istore          $i$a$-assert-ThreadSafeHeap$remove$1$1
        //    49: iload           index
        //    51: iflt            58
        //    54: iconst_1       
        //    55: goto            59
        //    58: iconst_0       
        //    59: ifne            73
        //    62: new             Ljava/lang/AssertionError;
        //    65: dup            
        //    66: invokespecial   java/lang/AssertionError.<init>:()V
        //    69: checkcast       Ljava/lang/Throwable;
        //    72: athrow         
        //    73: aload_0         /* this */
        //    74: iload           index
        //    76: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeap.removeAtImpl:(I)Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    79: pop            
        //    80: iconst_1       
        //    81: istore          10
        //    83: aload_2        
        //    84: monitorexit    
        //    85: iload           10
        //    87: ireturn        
        //    88: astore          5
        //    90: aload_2         /* lock$iv */
        //    91: monitorexit    
        //    92: aload           5
        //    94: athrow         
        //    Signature:
        //  (TT;)Z
        //    StackMapTable: 00 06 FF 00 1D 00 07 07 00 02 07 00 65 07 00 02 01 01 01 01 00 00 FE 00 1C 01 01 01 40 01 FA 00 0D FF 00 07 00 07 07 00 02 07 00 65 07 00 02 01 01 01 01 00 01 01 FF 00 06 00 05 07 00 02 07 00 65 07 00 02 01 01 00 01 07 00 5A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  12     83     88     95     Any
        //  88     90     88     95     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @PublishedApi
    @Nullable
    public final T firstImpl() {
        final T[] a = this.a;
        return (T)((a != null) ? a[0] : null);
    }
    
    @PublishedApi
    @NotNull
    public final T removeAtImpl(final int index) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (this.getSize() <= 0) {
                throw new AssertionError();
            }
        }
        final T[] a2 = this.a;
        Intrinsics.checkNotNull(a2);
        final ThreadSafeHeapNode[] a = a2;
        this.setSize(this.getSize() - 1);
        Label_0128: {
            if (index < this.getSize()) {
                this.swap(index, this.getSize());
                final int j = (index - 1) / 2;
                if (index > 0) {
                    final ThreadSafeHeapNode object = a[index];
                    Intrinsics.checkNotNull(object);
                    final Comparable<ThreadSafeHeapNode> comparable = (Comparable<ThreadSafeHeapNode>)object;
                    final ThreadSafeHeapNode object2 = a[j];
                    Intrinsics.checkNotNull(object2);
                    if (comparable.compareTo(object2) < 0) {
                        this.swap(index, j);
                        this.siftUpFrom(j);
                        break Label_0128;
                    }
                }
                this.siftDownFrom(index);
            }
        }
        final ThreadSafeHeapNode object3 = a[this.getSize()];
        Intrinsics.checkNotNull(object3);
        final ThreadSafeHeapNode result = object3;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (result.getHeap() != this) {
                throw new AssertionError();
            }
        }
        result.setHeap(null);
        result.setIndex(-1);
        a[this.getSize()] = null;
        return (T)result;
    }
    
    @PublishedApi
    public final void addImpl(@NotNull final T node) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (node.getHeap() != null) {
                throw new AssertionError();
            }
        }
        node.setHeap(this);
        final ThreadSafeHeapNode[] a = this.realloc();
        final int size;
        this.setSize((size = this.getSize()) + 1);
        final int i = size;
        (a[i] = node).setIndex(i);
        this.siftUpFrom(i);
    }
    
    private final void siftUpFrom(int i) {
        while (i > 0) {
            final T[] a2 = this.a;
            Intrinsics.checkNotNull(a2);
            final ThreadSafeHeapNode[] a = a2;
            final int j = (i - 1) / 2;
            final ThreadSafeHeapNode object = a[j];
            Intrinsics.checkNotNull(object);
            final Comparable<ThreadSafeHeapNode> comparable = (Comparable<ThreadSafeHeapNode>)object;
            final ThreadSafeHeapNode object2 = a[i];
            Intrinsics.checkNotNull(object2);
            if (comparable.compareTo(object2) <= 0) {
                return;
            }
            this.swap(i, j);
            i = j;
        }
    }
    
    private final void siftDownFrom(int i) {
        while (true) {
            int j = 2 * i + 1;
            if (j >= this.getSize()) {
                return;
            }
            final T[] a2 = this.a;
            Intrinsics.checkNotNull(a2);
            final ThreadSafeHeapNode[] a = a2;
            if (j + 1 < this.getSize()) {
                final ThreadSafeHeapNode object = a[j + 1];
                Intrinsics.checkNotNull(object);
                final Comparable<ThreadSafeHeapNode> comparable = (Comparable<ThreadSafeHeapNode>)object;
                final ThreadSafeHeapNode object2 = a[j];
                Intrinsics.checkNotNull(object2);
                if (comparable.compareTo(object2) < 0) {
                    ++j;
                }
            }
            final ThreadSafeHeapNode object3 = a[i];
            Intrinsics.checkNotNull(object3);
            final Comparable<ThreadSafeHeapNode> comparable2 = (Comparable<ThreadSafeHeapNode>)object3;
            final ThreadSafeHeapNode object4 = a[j];
            Intrinsics.checkNotNull(object4);
            if (comparable2.compareTo(object4) <= 0) {
                return;
            }
            this.swap(i, j);
            i = j;
        }
    }
    
    private final T[] realloc() {
        final ThreadSafeHeapNode[] a = this.a;
        ThreadSafeHeapNode[] array;
        if (a == null) {
            final ThreadSafeHeapNode[] it = new ThreadSafeHeapNode[4];
            final int n = 0;
            this.a = (T[])it;
            array = it;
        }
        else if (this.getSize() >= a.length) {
            final T[] copy = Arrays.copyOf(a, this.getSize() * 2);
            Intrinsics.checkNotNullExpressionValue(copy, "java.util.Arrays.copyOf(this, newSize)");
            final T[] array2 = copy;
            final ThreadSafeHeapNode[] it = array2;
            final int n2 = 0;
            this.a = (T[])it;
            array = array2;
        }
        else {
            array = a;
        }
        return (T[])array;
    }
    
    private final void swap(final int i, final int j) {
        final T[] a2 = this.a;
        Intrinsics.checkNotNull(a2);
        final ThreadSafeHeapNode[] a = a2;
        final ThreadSafeHeapNode object = a[j];
        Intrinsics.checkNotNull(object);
        final ThreadSafeHeapNode ni = object;
        final ThreadSafeHeapNode object2 = a[i];
        Intrinsics.checkNotNull(object2);
        final ThreadSafeHeapNode nj = object2;
        a[i] = ni;
        a[j] = nj;
        ni.setIndex(i);
        nj.setIndex(j);
    }
    
    public ThreadSafeHeap() {
        this._size = 0;
    }
}
