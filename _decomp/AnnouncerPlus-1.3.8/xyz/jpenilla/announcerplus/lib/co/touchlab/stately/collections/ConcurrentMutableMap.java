// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.collections;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Collection;
import java.util.Set;
import java.util.LinkedHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableMap;
import java.util.Map;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000T
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010%
                                                   \u0002\b\u0005
                                                   \u0002\u0010#
                                                   \u0002\u0010'
                                                   \u0002\b\u0005
                                                   \u0002\u0010\b
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u001f
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u000b
                                                   \u0002\b
                                                   
                                                   \u0002\u0010$
                                                   \u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00060\u0003j\u0002`\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0005B\u0007\b\u0016¢\u0006\u0002\u0010\u0006B-\b\u0000\u0012\u0010\b\u0002\u0010\u0007\u001a
                                                   \u0018\u00010\u0003j\u0004\u0018\u0001`\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\u0010	J1\u0010\u001a\u001a\u0002H\u001b"\u0004\b\u0002\u0010\u001b2\u001e\u0010\u001c\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0004\u0012\u0002H\u001b0\u001d¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020 H\u0016J+\u0010!\u001a\u00028\u00012\u0006\u0010"\u001a\u00028\u00002\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001dH\u0007¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020'2\u0006\u0010"\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010(J\u0015\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010(J\u0018\u0010+\u001a\u0004\u0018\u00018\u00012\u0006\u0010"\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020'H\u0016J\u001f\u0010.\u001a\u0004\u0018\u00018\u00012\u0006\u0010"\u001a\u00028\u00002\u0006\u0010*\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010/J\u001e\u00100\u001a\u00020 2\u0014\u00101\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000102H\u0016J\u0017\u00103\u001a\u0004\u0018\u00018\u00012\u0006\u0010"\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010,R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R&\u0010
                                                   \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f0\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00060\u0003j\u0002`\u0004X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u00064""" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;", "K", "V", "", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/Synchronizable;", "", "()V", "rootArg", "del", "(Ljava/lang/Object;Ljava/util/Map;)V", "entries", "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "size", "", "getSize", "()I", "syncTarget", "values", "", "getValues", "()Ljava/util/Collection;", "block", "R", "f", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "clear", "", "computeIfAbsent", "key", "defaultValue", "safeComputeIfAbsent", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "containsKey", "", "(Ljava/lang/Object;)Z", "containsValue", "value", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "isEmpty", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "from", "", "remove", "stately-concurrent-collections" })
@SourceDebugExtension({ """
                        SMAP
                        ConcurrentMutableMap.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ConcurrentMutableMap.kt
                        co/touchlab/stately/collections/ConcurrentMutableMap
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
                        5#2:126
                        5#2:127
                        5#2:128
                        5#2:129
                        5#2:130
                        5#2:131
                        5#2:132
                        5#2:133
                        *S KotlinDebug
                        *F
                        + 1 ConcurrentMutableMap.kt
                        co/touchlab/stately/collections/ConcurrentMutableMap
                        *L
                        17#1:120
                        19#1:121
                        21#1:122
                        23#1:123
                        25#1:124
                        26#1:125
                        27#1:126
                        28#1:127
                        30#1:128
                        39#1:129
                        51#1:130
                        53#1:131
                        56#1:132
                        58#1:133
                        *E
                        """ })
public final class ConcurrentMutableMap<K, V> implements Map<K, V>, KMutableMap
{
    @NotNull
    private final Map<K, V> del;
    @NotNull
    private final Object syncTarget;
    
    public ConcurrentMutableMap(@Nullable final Object rootArg, @NotNull final Map<K, V> del) {
        Intrinsics.checkNotNullParameter(del, "del");
        this.del = del;
        Object syncTarget = rootArg;
        if (rootArg == null) {
            syncTarget = this;
        }
        this.syncTarget = syncTarget;
    }
    
    public ConcurrentMutableMap() {
        this(null, (Map)new LinkedHashMap());
    }
    
    public int getSize() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$size$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$size$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;)V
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
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 06 07 00 02 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    public Set<Map.Entry<K, V>> getEntries() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$entries$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$entries$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;)V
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
        //    51: checkcast       Ljava/util/Set;
        //    54: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Ljava/util/Map$Entry<TK;TV;>;>;
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 06 07 00 02 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    public Set<K> getKeys() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$keys$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$keys$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;)V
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
        //    51: checkcast       Ljava/util/Set;
        //    54: areturn        
        //    Signature:
        //  ()Ljava/util/Set<TK;>;
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 06 07 00 02 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    public Collection<V> getValues() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$values$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$values$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;)V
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
        //    51: checkcast       Ljava/util/Collection;
        //    54: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<TV;>;
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 06 07 00 02 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    public boolean containsKey(final Object key) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$containsKey$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* key */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$containsKey$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;Ljava/lang/Object;)V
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
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 07 00 05 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 07 07 00 02 07 00 05 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    public boolean containsValue(final Object value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$containsValue$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* value */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$containsValue$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;Ljava/lang/Object;)V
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
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 07 00 05 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 07 07 00 02 07 00 05 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    
    @Nullable
    @Override
    public V get(final Object key) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$get$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* key */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$get$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;Ljava/lang/Object;)V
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
        //  (Ljava/lang/Object;)TV;
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 07 00 05 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 07 07 00 02 07 00 05 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    public boolean isEmpty() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$isEmpty$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$isEmpty$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;)V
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
        //    StackMapTable: 00 02 FF 00 2A 00 05 07 00 02 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 06 07 00 02 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    public void clear() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //     4: astore_1       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$clear$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$clear$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;)V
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
        //    StackMapTable: 00 02 FF 00 28 00 05 07 00 02 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FC 00 07 07 00 05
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
    
    @JvmName(name = "safeComputeIfAbsent")
    public final V safeComputeIfAbsent(final K key, @NotNull final Function1<? super K, ? extends V> defaultValue) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "defaultValue"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //    10: astore_3       
        //    11: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$computeIfAbsent$1;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: aload_1         /* key */
        //    17: aload_2         /* defaultValue */
        //    18: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$computeIfAbsent$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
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
        //    62: areturn        
        //    Signature:
        //  (TK;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-TK;+TV;>;)TV;
        //    StackMapTable: 00 02 FF 00 35 00 07 07 00 02 07 00 05 07 00 B5 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 08 07 00 02 07 00 05 07 00 B5 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    
    @Nullable
    @Override
    public V put(final K key, final V value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //     4: astore_3       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$put$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* key */
        //    11: aload_2         /* value */
        //    12: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$put$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;Ljava/lang/Object;Ljava/lang/Object;)V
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
        //  (TK;TV;)TV;
        //    StackMapTable: 00 02 FF 00 2F 00 07 07 00 02 07 00 05 07 00 05 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 08 07 00 02 07 00 05 07 00 05 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    
    @Override
    public void putAll(@NotNull final Map<? extends K, ? extends V> from) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "from"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //    10: astore_2       
        //    11: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$putAll$1;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: aload_1         /* from */
        //    17: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$putAll$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;Ljava/util/Map;)V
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
        //    45: goto            56
        //    48: astore          6
        //    50: aload           5
        //    52: monitorexit    
        //    53: aload           6
        //    55: athrow         
        //    56: nop            
        //    57: return         
        //    Signature:
        //  (Ljava/util/Map<+TK;+TV;>;)V
        //    StackMapTable: 00 02 FF 00 30 00 06 07 00 02 07 00 07 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FC 00 07 07 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  33     42     48     56     Any
        //  48     50     48     56     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    public V remove(final Object key) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //     4: astore_2       
        //     5: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$remove$1;
        //     8: dup            
        //     9: aload_0         /* this */
        //    10: aload_1         /* key */
        //    11: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$remove$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;Ljava/lang/Object;)V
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
        //  (Ljava/lang/Object;)TV;
        //    StackMapTable: 00 02 FF 00 2C 00 06 07 00 02 07 00 05 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 07 07 00 02 07 00 05 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    
    public final <R> R block(@NotNull final Function1<? super Map<K, V>, ? extends R> f) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "f"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getfield        xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap.syncTarget:Ljava/lang/Object;
        //    10: astore_2       
        //    11: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$block$1;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: aload_1         /* f */
        //    17: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap$block$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableMap;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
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
        //  <R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/util/Map<TK;TV;>;+TR;>;)TR;
        //    StackMapTable: 00 02 FF 00 32 00 06 07 00 02 07 00 B5 07 00 05 07 00 83 01 07 00 05 00 01 07 00 89 FF 00 07 00 07 07 00 02 07 00 B5 07 00 05 07 00 83 01 07 00 05 07 00 05 00 01 07 00 05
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
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return this.getEntries();
    }
    
    @Override
    public final /* bridge */ Set<K> keySet() {
        return this.getKeys();
    }
    
    @Override
    public final /* bridge */ Collection<V> values() {
        return this.getValues();
    }
}
