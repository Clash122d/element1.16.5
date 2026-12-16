// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.collections;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableList;
import java.util.List;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010!
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0010+
                                                   \u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0007\b\u0016¢\u0006\u0002\u0010\u0004B%\b\u0000\u0012\u000e\u0010\u0005\u001a
                                                   \u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\u0010	J\u001d\u0010
                                                   \u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016J+\u0010\u0014\u001a\u0002H\u0015"\u0004\b\u0001\u0010\u00152\u0018\u0010\u0016\u001a\u0014\u0012
                                                   \u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u0002H\u00150\u0017¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\rH\u0096\u0002¢\u0006\u0002\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0015\u0010 \u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u001aJ\u001e\u0010!\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010"J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0016R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006&""" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;", "E", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;", "", "()V", "rootArg", "", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/Synchronizable;", "del", "(Ljava/lang/Object;Ljava/util/List;)V", "add", "", "index", "", "element", "(ILjava/lang/Object;)V", "addAll", "", "elements", "", "block", "R", "f", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "listIterator", "", "removeAt", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "stately-concurrent-collections" })
@SourceDebugExtension({ """
                        SMAP
                        ConcurrentMutableList.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ConcurrentMutableList.kt
                        co/touchlab/stately/collections/ConcurrentMutableList
                        + 2 Synchronizable.kt
                        co/touchlab/stately/concurrency/SynchronizableKt
                        *L
                        1#1,65:1
                        5#2:66
                        5#2:67
                        5#2:68
                        5#2:69
                        5#2:70
                        5#2:71
                        5#2:72
                        5#2:73
                        5#2:74
                        5#2:75
                        5#2:76
                        *S KotlinDebug
                        *F
                        + 1 ConcurrentMutableList.kt
                        co/touchlab/stately/collections/ConcurrentMutableList
                        *L
                        10#1:66
                        12#1:67
                        14#1:68
                        17#1:69
                        21#1:70
                        24#1:71
                        27#1:72
                        29#1:73
                        31#1:74
                        34#1:75
                        36#1:76
                        *E
                        """ })
public final class ConcurrentMutableList<E> extends ConcurrentMutableCollection<E> implements List<E>, KMutableList
{
    @NotNull
    private final List<E> del;
    
    public ConcurrentMutableList(@Nullable final Object rootArg, @NotNull final List<E> del) {
        Intrinsics.checkNotNullParameter(del, "del");
        super(rootArg, del);
        this.del = del;
    }
    
    public ConcurrentMutableList() {
        this(null, (List)new ArrayList());
    }
    
    @Override
    public E get(final int index) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$get$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: iload_1         /* index */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$get$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;I)V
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
        //    53: areturn        
        //    Signature:
        //  (I)TE;
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 01 07 00 7A 07 00 75 01 07 00 7A 00 01 07 00 7C FF 00 07 00 07 07 00 02 01 07 00 7A 07 00 75 01 07 00 7A 07 00 7A 00 01 07 00 7A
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
    public int indexOf(final Object element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$indexOf$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* element */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$indexOf$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;Ljava/lang/Object;)V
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
        //    53: checkcast       Ljava/lang/Number;
        //    56: invokevirtual   java/lang/Number.intValue:()I
        //    59: ireturn        
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 07 00 7A 07 00 7A 07 00 75 01 07 00 7A 00 01 07 00 7C FF 00 07 00 07 07 00 02 07 00 7A 07 00 7A 07 00 75 01 07 00 7A 07 00 7A 00 01 07 00 7A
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
    public int lastIndexOf(final Object element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$lastIndexOf$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* element */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$lastIndexOf$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;Ljava/lang/Object;)V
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
        //    53: checkcast       Ljava/lang/Number;
        //    56: invokevirtual   java/lang/Number.intValue:()I
        //    59: ireturn        
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 07 00 7A 07 00 7A 07 00 75 01 07 00 7A 00 01 07 00 7C FF 00 07 00 07 07 00 02 07 00 7A 07 00 7A 07 00 75 01 07 00 7A 07 00 7A 00 01 07 00 7A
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
    public void add(final int index, final E element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //     4: astore_3       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$add$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: iload_1         /* index */
        //    11: aload_2         /* element */
        //    12: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$add$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;ILjava/lang/Object;)V
        //    15: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    18: astore          block$iv
        //    20: iconst_0       
        //    21: istore          $i$f$synchronize
        //    23: aload_3         /* $this$synchronize$iv */
        //    24: astore          6
        //    26: aload           6
        //    28: monitorenter   
        //    29: nop            
        //    30: aload           block$iv
        //    32: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    37: astore          7
        //    39: aload           6
        //    41: monitorexit    
        //    42: goto            53
        //    45: astore          7
        //    47: aload           6
        //    49: monitorexit    
        //    50: aload           7
        //    52: athrow         
        //    53: nop            
        //    54: return         
        //    Signature:
        //  (ITE;)V
        //    StackMapTable: 00 02 FF 00 2D 00 07 07 00 02 01 07 00 7A 07 00 7A 07 00 75 01 07 00 7A 00 01 07 00 7C FC 00 07 07 00 7A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  29     39     45     53     Any
        //  45     47     45     53     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean addAll(final int index, @NotNull final Collection<? extends E> elements) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "elements"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //    10: astore_3       
        //    11: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$addAll$1;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: iload_1         /* index */
        //    17: aload_2         /* elements */
        //    18: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$addAll$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;ILjava/util/Collection;)V
        //    21: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    24: astore          block$iv
        //    26: iconst_0       
        //    27: istore          $i$f$synchronize
        //    29: aload_3         /* $this$synchronize$iv */
        //    30: astore          6
        //    32: aload           6
        //    34: monitorenter   
        //    35: nop            
        //    36: aload           block$iv
        //    38: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    43: astore          7
        //    45: aload           6
        //    47: monitorexit    
        //    48: aload           7
        //    50: goto            61
        //    53: astore          7
        //    55: aload           6
        //    57: monitorexit    
        //    58: aload           7
        //    60: athrow         
        //    61: nop            
        //    62: checkcast       Ljava/lang/Boolean;
        //    65: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    68: ireturn        
        //    Signature:
        //  (ILjava/util/Collection<+TE;>;)Z
        //    StackMapTable: 00 02 FF 00 35 00 07 07 00 02 01 07 00 5E 07 00 7A 07 00 75 01 07 00 7A 00 01 07 00 7C FF 00 07 00 08 07 00 02 01 07 00 5E 07 00 7A 07 00 75 01 07 00 7A 07 00 7A 00 01 07 00 7A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  35     45     53     61     Any
        //  53     55     53     61     Any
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
    
    @NotNull
    @Override
    public ListIterator<E> listIterator() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$listIterator$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$listIterator$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;)V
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
        //    51: checkcast       Ljava/util/ListIterator;
        //    54: areturn        
        //    Signature:
        //  ()Ljava/util/ListIterator<TE;>;
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 7A 07 00 75 01 07 00 7A 00 01 07 00 7C FF 00 07 00 06 07 00 02 07 00 7A 07 00 75 01 07 00 7A 07 00 7A 00 01 07 00 7A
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
    
    @NotNull
    @Override
    public ListIterator<E> listIterator(final int index) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$listIterator$2;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: iload_1         /* index */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$listIterator$2.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;I)V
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
        //    53: checkcast       Ljava/util/ListIterator;
        //    56: areturn        
        //    Signature:
        //  (I)Ljava/util/ListIterator<TE;>;
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 01 07 00 7A 07 00 75 01 07 00 7A 00 01 07 00 7C FF 00 07 00 07 07 00 02 01 07 00 7A 07 00 75 01 07 00 7A 07 00 7A 00 01 07 00 7A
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
    
    public E removeAt(final int index) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$removeAt$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: iload_1         /* index */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$removeAt$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;I)V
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
        //    53: areturn        
        //    Signature:
        //  (I)TE;
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 01 07 00 7A 07 00 75 01 07 00 7A 00 01 07 00 7C FF 00 07 00 07 07 00 02 01 07 00 7A 07 00 75 01 07 00 7A 07 00 7A 00 01 07 00 7A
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
    public E set(final int index, final E element) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //     4: astore_3       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$set$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: iload_1         /* index */
        //    11: aload_2         /* element */
        //    12: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$set$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;ILjava/lang/Object;)V
        //    15: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    18: astore          block$iv
        //    20: iconst_0       
        //    21: istore          $i$f$synchronize
        //    23: aload_3         /* $this$synchronize$iv */
        //    24: astore          6
        //    26: aload           6
        //    28: monitorenter   
        //    29: nop            
        //    30: aload           block$iv
        //    32: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    37: astore          7
        //    39: aload           6
        //    41: monitorexit    
        //    42: aload           7
        //    44: goto            55
        //    47: astore          7
        //    49: aload           6
        //    51: monitorexit    
        //    52: aload           7
        //    54: athrow         
        //    55: nop            
        //    56: areturn        
        //    Signature:
        //  (ITE;)TE;
        //    StackMapTable: 00 02 FF 00 2F 00 07 07 00 02 01 07 00 7A 07 00 7A 07 00 75 01 07 00 7A 00 01 07 00 7C FF 00 07 00 08 07 00 02 01 07 00 7A 07 00 7A 07 00 75 01 07 00 7A 07 00 7A 00 01 07 00 7A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  29     39     47     55     Any
        //  47     49     47     55     Any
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
    
    @NotNull
    @Override
    public List<E> subList(final int fromIndex, final int toIndex) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //     4: astore_3       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$subList$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: iload_1         /* fromIndex */
        //    11: iload_2         /* toIndex */
        //    12: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$subList$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;II)V
        //    15: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;
        //    18: astore          block$iv
        //    20: iconst_0       
        //    21: istore          $i$f$synchronize
        //    23: aload_3         /* $this$synchronize$iv */
        //    24: astore          6
        //    26: aload           6
        //    28: monitorenter   
        //    29: nop            
        //    30: aload           block$iv
        //    32: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0.invoke:()Ljava/lang/Object;
        //    37: astore          7
        //    39: aload           6
        //    41: monitorexit    
        //    42: aload           7
        //    44: goto            55
        //    47: astore          7
        //    49: aload           6
        //    51: monitorexit    
        //    52: aload           7
        //    54: athrow         
        //    55: nop            
        //    56: checkcast       Ljava/util/List;
        //    59: areturn        
        //    Signature:
        //  (II)Ljava/util/List<TE;>;
        //    StackMapTable: 00 02 FF 00 2F 00 07 07 00 02 01 01 07 00 7A 07 00 75 01 07 00 7A 00 01 07 00 7C FF 00 07 00 08 07 00 02 01 01 07 00 7A 07 00 75 01 07 00 7A 07 00 7A 00 01 07 00 7A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  29     39     47     55     Any
        //  47     49     47     55     Any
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
    
    public final <R> R block(@NotNull final Function1<? super List<E>, ? extends R> f) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "f"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //    10: astore_2       
        //    11: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$block$1;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: aload_1         /* f */
        //    17: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList$block$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableList;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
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
        //  <R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/util/List<TE;>;+TR;>;)TR;
        //    StackMapTable: 00 02 FF 00 32 00 06 07 00 02 07 00 B6 07 00 7A 07 00 75 01 07 00 7A 00 01 07 00 7C FF 00 07 00 07 07 00 02 07 00 B6 07 00 7A 07 00 75 01 07 00 7A 07 00 7A 00 01 07 00 7A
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
    public final /* bridge */ E remove(final int index) {
        return this.removeAt(index);
    }
}
