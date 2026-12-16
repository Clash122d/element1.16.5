// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.collections;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableListIterator;
import java.util.ListIterator;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010+
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001f\u0012
                                                   \u0010\u0004\u001a\u00060\u0005j\u0002`\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\u0010\bJ\u0015\u0010	\u001a\u00020
                                                   2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\r\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\u0015\u0010\u0014\u001a\u00020
                                                   2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\fR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0012\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0015""" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator;", "E", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableIterator;", "", "root", "", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/Synchronizable;", "del", "(Ljava/lang/Object;Ljava/util/ListIterator;)V", "add", "", "element", "(Ljava/lang/Object;)V", "hasPrevious", "", "nextIndex", "", "previous", "()Ljava/lang/Object;", "previousIndex", "set", "stately-concurrent-collections" })
@SourceDebugExtension({ """
                        SMAP
                        ConcurrentMutableMap.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ConcurrentMutableMap.kt
                        co/touchlab/stately/collections/ConcurrentMutableListIterator
                        + 2 Synchronizable.kt
                        co/touchlab/stately/concurrency/SynchronizableKt
                        *L
                        1#1,119:1
                        5#2:120
                        5#2:121
                        5#2:122
                        5#2:123
                        5#2:124
                        5#2:125
                        *S KotlinDebug
                        *F
                        + 1 ConcurrentMutableMap.kt
                        co/touchlab/stately/collections/ConcurrentMutableListIterator
                        *L
                        72#1:120
                        74#1:121
                        76#1:122
                        78#1:123
                        81#1:124
                        85#1:125
                        *E
                        """ })
public final class ConcurrentMutableListIterator<E> extends ConcurrentMutableIterator<E> implements ListIterator<E>, KMutableListIterator
{
    @NotNull
    private final Object root;
    @NotNull
    private final ListIterator<E> del;
    
    public ConcurrentMutableListIterator(@NotNull final Object root, @NotNull final ListIterator<E> del) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(del, "del");
        super(root, del);
        this.root = root;
        this.del = del;
    }
    
    @Override
    public boolean hasPrevious() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator.root:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$hasPrevious$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$hasPrevious$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator;)V
        //    13: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    16: astore_2        /* block$iv */
        //    17: iconst_0       
        //    18: istore_3        /* $i$f$synchronize */
        //    19: aload_1         /* $this$synchronize$iv */
        //    20: astore          4
        //    22: aload           4
        //    24: monitorenter   
        //    25: nop            
        //    26: aload_2         /* block$iv */
        //    27: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    32: astore          5
        //    34: aload           4
        //    36: monitorexit    
        //    37: aload           5
        //    39: goto            50
        //    42: astore          5
        //    44: aload           4
        //    46: monitorexit    
        //    47: aload           5
        //    49: athrow         
        //    50: nop            
        //    51: checkcast       Ljava/lang/Boolean;
        //    54: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    57: ireturn        
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 59 07 00 54 01 07 00 59 00 01 07 00 5B FF 00 07 00 06 07 00 02 07 00 59 07 00 54 01 07 00 59 07 00 59 00 01 07 00 59
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  25     34     42     50     Any
        //  42     44     42     50     Any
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
    
    @Override
    public int nextIndex() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator.root:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$nextIndex$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$nextIndex$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator;)V
        //    13: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    16: astore_2        /* block$iv */
        //    17: iconst_0       
        //    18: istore_3        /* $i$f$synchronize */
        //    19: aload_1         /* $this$synchronize$iv */
        //    20: astore          4
        //    22: aload           4
        //    24: monitorenter   
        //    25: nop            
        //    26: aload_2         /* block$iv */
        //    27: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    32: astore          5
        //    34: aload           4
        //    36: monitorexit    
        //    37: aload           5
        //    39: goto            50
        //    42: astore          5
        //    44: aload           4
        //    46: monitorexit    
        //    47: aload           5
        //    49: athrow         
        //    50: nop            
        //    51: checkcast       Ljava/lang/Number;
        //    54: invokevirtual   java/lang/Number.intValue:()I
        //    57: ireturn        
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 59 07 00 54 01 07 00 59 00 01 07 00 5B FF 00 07 00 06 07 00 02 07 00 59 07 00 54 01 07 00 59 07 00 59 00 01 07 00 59
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  25     34     42     50     Any
        //  42     44     42     50     Any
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
    
    @Override
    public E previous() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator.root:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$previous$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$previous$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator;)V
        //    13: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    16: astore_2        /* block$iv */
        //    17: iconst_0       
        //    18: istore_3        /* $i$f$synchronize */
        //    19: aload_1         /* $this$synchronize$iv */
        //    20: astore          4
        //    22: aload           4
        //    24: monitorenter   
        //    25: nop            
        //    26: aload_2         /* block$iv */
        //    27: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    32: astore          5
        //    34: aload           4
        //    36: monitorexit    
        //    37: aload           5
        //    39: goto            50
        //    42: astore          5
        //    44: aload           4
        //    46: monitorexit    
        //    47: aload           5
        //    49: athrow         
        //    50: nop            
        //    51: areturn        
        //    Signature:
        //  ()TE;
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 59 07 00 54 01 07 00 59 00 01 07 00 5B FF 00 07 00 06 07 00 02 07 00 59 07 00 54 01 07 00 59 07 00 59 00 01 07 00 59
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  25     34     42     50     Any
        //  42     44     42     50     Any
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
    
    @Override
    public int previousIndex() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator.root:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$previousIndex$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$previousIndex$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator;)V
        //    13: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    16: astore_2        /* block$iv */
        //    17: iconst_0       
        //    18: istore_3        /* $i$f$synchronize */
        //    19: aload_1         /* $this$synchronize$iv */
        //    20: astore          4
        //    22: aload           4
        //    24: monitorenter   
        //    25: nop            
        //    26: aload_2         /* block$iv */
        //    27: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    32: astore          5
        //    34: aload           4
        //    36: monitorexit    
        //    37: aload           5
        //    39: goto            50
        //    42: astore          5
        //    44: aload           4
        //    46: monitorexit    
        //    47: aload           5
        //    49: athrow         
        //    50: nop            
        //    51: checkcast       Ljava/lang/Number;
        //    54: invokevirtual   java/lang/Number.intValue:()I
        //    57: ireturn        
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 59 07 00 54 01 07 00 59 00 01 07 00 5B FF 00 07 00 06 07 00 02 07 00 59 07 00 54 01 07 00 59 07 00 59 00 01 07 00 59
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  25     34     42     50     Any
        //  42     44     42     50     Any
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
    
    @Override
    public void add(final E element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator.root:Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$add$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* element */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$add$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator;Ljava/lang/Object;)V
        //    14: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    17: astore_3        /* block$iv */
        //    18: iconst_0       
        //    19: istore          $i$f$synchronize
        //    21: aload_2         /* $this$synchronize$iv */
        //    22: astore          5
        //    24: aload           5
        //    26: monitorenter   
        //    27: nop            
        //    28: aload_3         /* block$iv */
        //    29: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    34: astore          6
        //    36: aload           5
        //    38: monitorexit    
        //    39: goto            50
        //    42: astore          6
        //    44: aload           5
        //    46: monitorexit    
        //    47: aload           6
        //    49: athrow         
        //    50: nop            
        //    51: return         
        //    Signature:
        //  (TE;)V
        //    StackMapTable: 00 02 FF 00 2A 00 06 07 00 02 07 00 59 07 00 59 07 00 54 01 07 00 59 00 01 07 00 5B FC 00 07 07 00 59
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  27     36     42     50     Any
        //  42     44     42     50     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void set(final E element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator.root:Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$set$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* element */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator$set$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableListIterator;Ljava/lang/Object;)V
        //    14: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    17: astore_3        /* block$iv */
        //    18: iconst_0       
        //    19: istore          $i$f$synchronize
        //    21: aload_2         /* $this$synchronize$iv */
        //    22: astore          5
        //    24: aload           5
        //    26: monitorenter   
        //    27: nop            
        //    28: aload_3         /* block$iv */
        //    29: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    34: astore          6
        //    36: aload           5
        //    38: monitorexit    
        //    39: goto            50
        //    42: astore          6
        //    44: aload           5
        //    46: monitorexit    
        //    47: aload           6
        //    49: athrow         
        //    50: nop            
        //    51: return         
        //    Signature:
        //  (TE;)V
        //    StackMapTable: 00 02 FF 00 2A 00 06 07 00 02 07 00 59 07 00 59 07 00 54 01 07 00 59 00 01 07 00 5B FC 00 07 07 00 59
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  27     36     42     50     Any
        //  42     44     42     50     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
