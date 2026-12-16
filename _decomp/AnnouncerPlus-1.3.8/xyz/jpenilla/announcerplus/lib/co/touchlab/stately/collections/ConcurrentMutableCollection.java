// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.collections;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.CollectionToArray;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableCollection;
import java.util.Collection;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000F
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u001f
                                                   \u0002\b\u0004
                                                   \u0002\u0010\b
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u001e
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0010)
                                                   \u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00060\u0002j\u0002`\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B'\b\u0000\u0012\u0010\b\u0002\u0010\u0005\u001a
                                                   \u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0007J\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016J+\u0010\u0016\u001a\u0002H\u0017"\u0004\b\u0001\u0010\u00172\u0018\u0010\u0018\u001a\u0014\u0012
                                                   \u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u0002H\u00170\u0019¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0016\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0012J\u0016\u0010\u001e\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000!H\u0096\u0002J\u0015\u0010"\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0012J\u0016\u0010#\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016J\u0016\u0010$\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\b\u001a\u00020	8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b
                                                   \u0010\u000bR\u0018\u0010\f\u001a\u00060\u0002j\u0002`\u0003X\u0080\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u000e¨\u0006%""" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;", "E", "", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/Synchronizable;", "", "rootArg", "del", "(Ljava/lang/Object;Ljava/util/Collection;)V", "size", "", "getSize", "()I", "syncTarget", "getSyncTarget$stately_concurrent_collections", "()Ljava/lang/Object;", "add", "", "element", "(Ljava/lang/Object;)Z", "addAll", "elements", "", "blockCollection", "R", "f", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "clear", "", "contains", "containsAll", "isEmpty", "iterator", "", "remove", "removeAll", "retainAll", "stately-concurrent-collections" })
@SourceDebugExtension({ """
                        SMAP
                        ConcurrentMutableCollection.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ConcurrentMutableCollection.kt
                        co/touchlab/stately/collections/ConcurrentMutableCollection
                        + 2 Synchronizable.kt
                        co/touchlab/stately/concurrency/SynchronizableKt
                        *L
                        1#1,83:1
                        5#2:84
                        5#2:85
                        5#2:86
                        5#2:87
                        5#2:88
                        5#2:89
                        5#2:90
                        5#2:91
                        5#2:92
                        5#2:93
                        5#2:94
                        5#2:95
                        *S KotlinDebug
                        *F
                        + 1 ConcurrentMutableCollection.kt
                        co/touchlab/stately/collections/ConcurrentMutableCollection
                        *L
                        13#1:84
                        15#1:85
                        17#1:86
                        19#1:87
                        21#1:88
                        23#1:89
                        26#1:90
                        30#1:91
                        32#1:92
                        34#1:93
                        36#1:94
                        38#1:95
                        *E
                        """ })
public class ConcurrentMutableCollection<E> implements Collection<E>, KMutableCollection
{
    @NotNull
    private final Collection<E> del;
    @NotNull
    private final Object syncTarget;
    
    public ConcurrentMutableCollection(@Nullable final Object rootArg, @NotNull final Collection<E> del) {
        Intrinsics.checkNotNullParameter(del, "del");
        this.del = del;
        Object syncTarget = rootArg;
        if (rootArg == null) {
            syncTarget = this;
        }
        this.syncTarget = syncTarget;
    }
    
    @NotNull
    public final Object getSyncTarget$stately_concurrent_collections() {
        return this.syncTarget;
    }
    
    public int getSize() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$size$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$size$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;)V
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
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FF 00 07 00 06 07 00 02 07 00 05 07 00 6E 01 07 00 05 07 00 05 00 01 07 00 05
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
    public boolean contains(final Object element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$contains$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* element */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$contains$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;Ljava/lang/Object;)V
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
        //    39: aload           6
        //    41: goto            52
        //    44: astore          6
        //    46: aload           5
        //    48: monitorexit    
        //    49: aload           6
        //    51: athrow         
        //    52: nop            
        //    53: checkcast       Ljava/lang/Boolean;
        //    56: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    59: ireturn        
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 07 00 05 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FF 00 07 00 07 07 00 02 07 00 05 07 00 05 07 00 6E 01 07 00 05 07 00 05 00 01 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  27     36     44     52     Any
        //  44     46     44     52     Any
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
    public boolean containsAll(@NotNull final Collection<?> elements) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "elements"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //    10: astore_2       
        //    11: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$containsAll$1;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: aload_1         /* elements */
        //    17: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$containsAll$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;Ljava/util/Collection;)V
        //    20: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    23: astore_3        /* block$iv */
        //    24: iconst_0       
        //    25: istore          $i$f$synchronize
        //    27: aload_2         /* $this$synchronize$iv */
        //    28: astore          5
        //    30: aload           5
        //    32: monitorenter   
        //    33: nop            
        //    34: aload_3         /* block$iv */
        //    35: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    40: astore          6
        //    42: aload           5
        //    44: monitorexit    
        //    45: aload           6
        //    47: goto            58
        //    50: astore          6
        //    52: aload           5
        //    54: monitorexit    
        //    55: aload           6
        //    57: athrow         
        //    58: nop            
        //    59: checkcast       Ljava/lang/Boolean;
        //    62: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    65: ireturn        
        //    Signature:
        //  (Ljava/util/Collection<*>;)Z [from metadata: (Ljava/util/Collection<+Ljava/lang/Object;>;)Z]
        //  
        //    StackMapTable: 00 02 FF 00 32 00 06 07 00 02 07 00 07 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FF 00 07 00 07 07 00 02 07 00 07 07 00 05 07 00 6E 01 07 00 05 07 00 05 00 01 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  33     42     50     58     Any
        //  50     52     50     58     Any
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
    public boolean isEmpty() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$isEmpty$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$isEmpty$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;)V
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
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FF 00 07 00 06 07 00 02 07 00 05 07 00 6E 01 07 00 05 07 00 05 00 01 07 00 05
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
    public boolean add(final E element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$add$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* element */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$add$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;Ljava/lang/Object;)V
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
        //    39: aload           6
        //    41: goto            52
        //    44: astore          6
        //    46: aload           5
        //    48: monitorexit    
        //    49: aload           6
        //    51: athrow         
        //    52: nop            
        //    53: checkcast       Ljava/lang/Boolean;
        //    56: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    59: ireturn        
        //    Signature:
        //  (TE;)Z
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 07 00 05 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FF 00 07 00 07 07 00 02 07 00 05 07 00 05 07 00 6E 01 07 00 05 07 00 05 00 01 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  27     36     44     52     Any
        //  44     46     44     52     Any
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
    public boolean addAll(@NotNull final Collection<? extends E> elements) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "elements"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //    10: astore_2       
        //    11: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$addAll$1;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: aload_1         /* elements */
        //    17: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$addAll$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;Ljava/util/Collection;)V
        //    20: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    23: astore_3        /* block$iv */
        //    24: iconst_0       
        //    25: istore          $i$f$synchronize
        //    27: aload_2         /* $this$synchronize$iv */
        //    28: astore          5
        //    30: aload           5
        //    32: monitorenter   
        //    33: nop            
        //    34: aload_3         /* block$iv */
        //    35: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    40: astore          6
        //    42: aload           5
        //    44: monitorexit    
        //    45: aload           6
        //    47: goto            58
        //    50: astore          6
        //    52: aload           5
        //    54: monitorexit    
        //    55: aload           6
        //    57: athrow         
        //    58: nop            
        //    59: checkcast       Ljava/lang/Boolean;
        //    62: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    65: ireturn        
        //    Signature:
        //  (Ljava/util/Collection<+TE;>;)Z
        //    StackMapTable: 00 02 FF 00 32 00 06 07 00 02 07 00 07 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FF 00 07 00 07 07 00 02 07 00 07 07 00 05 07 00 6E 01 07 00 05 07 00 05 00 01 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  33     42     50     58     Any
        //  50     52     50     58     Any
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
    public void clear() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$clear$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$clear$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;)V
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
        //    37: goto            48
        //    40: astore          5
        //    42: aload           4
        //    44: monitorexit    
        //    45: aload           5
        //    47: athrow         
        //    48: nop            
        //    49: return         
        //    StackMapTable: 00 02 FF 00 28 00 05 07 00 02 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FC 00 07 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  25     34     40     48     Any
        //  40     42     40     48     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Iterator<E> iterator() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$iterator$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$iterator$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;)V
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
        //    51: checkcast       Ljava/util/Iterator;
        //    54: areturn        
        //    Signature:
        //  ()Ljava/util/Iterator<TE;>;
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FF 00 07 00 06 07 00 02 07 00 05 07 00 6E 01 07 00 05 07 00 05 00 01 07 00 05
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
    public boolean remove(final Object element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$remove$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* element */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$remove$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;Ljava/lang/Object;)V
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
        //    39: aload           6
        //    41: goto            52
        //    44: astore          6
        //    46: aload           5
        //    48: monitorexit    
        //    49: aload           6
        //    51: athrow         
        //    52: nop            
        //    53: checkcast       Ljava/lang/Boolean;
        //    56: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    59: ireturn        
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 07 00 05 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FF 00 07 00 07 07 00 02 07 00 05 07 00 05 07 00 6E 01 07 00 05 07 00 05 00 01 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  27     36     44     52     Any
        //  44     46     44     52     Any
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
    public boolean removeAll(@NotNull final Collection<?> elements) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "elements"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //    10: astore_2       
        //    11: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$removeAll$1;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: aload_1         /* elements */
        //    17: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$removeAll$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;Ljava/util/Collection;)V
        //    20: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    23: astore_3        /* block$iv */
        //    24: iconst_0       
        //    25: istore          $i$f$synchronize
        //    27: aload_2         /* $this$synchronize$iv */
        //    28: astore          5
        //    30: aload           5
        //    32: monitorenter   
        //    33: nop            
        //    34: aload_3         /* block$iv */
        //    35: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    40: astore          6
        //    42: aload           5
        //    44: monitorexit    
        //    45: aload           6
        //    47: goto            58
        //    50: astore          6
        //    52: aload           5
        //    54: monitorexit    
        //    55: aload           6
        //    57: athrow         
        //    58: nop            
        //    59: checkcast       Ljava/lang/Boolean;
        //    62: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    65: ireturn        
        //    Signature:
        //  (Ljava/util/Collection<*>;)Z [from metadata: (Ljava/util/Collection<+Ljava/lang/Object;>;)Z]
        //  
        //    StackMapTable: 00 02 FF 00 32 00 06 07 00 02 07 00 07 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FF 00 07 00 07 07 00 02 07 00 07 07 00 05 07 00 6E 01 07 00 05 07 00 05 00 01 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  33     42     50     58     Any
        //  50     52     50     58     Any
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
    public boolean retainAll(@NotNull final Collection<?> elements) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "elements"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //    10: astore_2       
        //    11: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$retainAll$1;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: aload_1         /* elements */
        //    17: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$retainAll$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;Ljava/util/Collection;)V
        //    20: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    23: astore_3        /* block$iv */
        //    24: iconst_0       
        //    25: istore          $i$f$synchronize
        //    27: aload_2         /* $this$synchronize$iv */
        //    28: astore          5
        //    30: aload           5
        //    32: monitorenter   
        //    33: nop            
        //    34: aload_3         /* block$iv */
        //    35: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    40: astore          6
        //    42: aload           5
        //    44: monitorexit    
        //    45: aload           6
        //    47: goto            58
        //    50: astore          6
        //    52: aload           5
        //    54: monitorexit    
        //    55: aload           6
        //    57: athrow         
        //    58: nop            
        //    59: checkcast       Ljava/lang/Boolean;
        //    62: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    65: ireturn        
        //    Signature:
        //  (Ljava/util/Collection<*>;)Z [from metadata: (Ljava/util/Collection<+Ljava/lang/Object;>;)Z]
        //  
        //    StackMapTable: 00 02 FF 00 32 00 06 07 00 02 07 00 07 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FF 00 07 00 07 07 00 02 07 00 07 07 00 05 07 00 6E 01 07 00 05 07 00 05 00 01 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  33     42     50     58     Any
        //  50     52     50     58     Any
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
    
    public final <R> R blockCollection(@NotNull final Function1<? super Collection<E>, ? extends R> f) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "f"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection.syncTarget:Ljava/lang/Object;
        //    10: astore_2       
        //    11: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$blockCollection$1;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: aload_1         /* f */
        //    17: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection$blockCollection$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //    20: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    23: astore_3        /* block$iv */
        //    24: iconst_0       
        //    25: istore          $i$f$synchronize
        //    27: aload_2         /* $this$synchronize$iv */
        //    28: astore          5
        //    30: aload           5
        //    32: monitorenter   
        //    33: nop            
        //    34: aload_3         /* block$iv */
        //    35: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    40: astore          6
        //    42: aload           5
        //    44: monitorexit    
        //    45: aload           6
        //    47: goto            58
        //    50: astore          6
        //    52: aload           5
        //    54: monitorexit    
        //    55: aload           6
        //    57: athrow         
        //    58: nop            
        //    59: areturn        
        //    Signature:
        //  <R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/util/Collection<TE;>;+TR;>;)TR;
        //    StackMapTable: 00 02 FF 00 32 00 06 07 00 02 07 00 A2 07 00 05 07 00 6E 01 07 00 05 00 01 07 00 73 FF 00 07 00 07 07 00 02 07 00 A2 07 00 05 07 00 6E 01 07 00 05 07 00 05 00 01 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  33     42     50     58     Any
        //  50     52     50     58     Any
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
    public final /* bridge */ int size() {
        return this.getSize();
    }
    
    @Override
    public <T> T[] toArray(final T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return (T[])CollectionToArray.toArray(this, array);
    }
    
    @Override
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }
}
