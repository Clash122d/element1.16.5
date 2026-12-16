// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.co.touchlab.stately.collections;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.LinkedHashSet;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMutableSet;
import java.util.Set;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010#
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0007\b\u0016¢\u0006\u0002\u0010\u0004B%\b\u0000\u0012\u000e\u0010\u0005\u001a
                                                   \u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\u0010	J+\u0010
                                                   \u001a\u0002H\u000b"\u0004\b\u0001\u0010\u000b2\u0018\u0010\f\u001a\u0014\u0012
                                                   \u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0004\u0012\u0002H\u000b0\r¢\u0006\u0002\u0010\u000eR\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u000f""" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableSet;", "E", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableCollection;", "", "()V", "rootArg", "", "Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/concurrency/Synchronizable;", "del", "(Ljava/lang/Object;Ljava/util/Set;)V", "block", "R", "f", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "stately-concurrent-collections" })
@SourceDebugExtension({ """
                        SMAP
                        ConcurrentMutableSet.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ConcurrentMutableSet.kt
                        co/touchlab/stately/collections/ConcurrentMutableSet
                        + 2 Synchronizable.kt
                        co/touchlab/stately/concurrency/SynchronizableKt
                        *L
                        1#1,19:1
                        5#2:20
                        *S KotlinDebug
                        *F
                        + 1 ConcurrentMutableSet.kt
                        co/touchlab/stately/collections/ConcurrentMutableSet
                        *L
                        11#1:20
                        *E
                        """ })
public final class ConcurrentMutableSet<E> extends ConcurrentMutableCollection<E> implements Set<E>, KMutableSet
{
    @NotNull
    private final Set<E> del;
    
    public ConcurrentMutableSet(@Nullable final Object rootArg, @NotNull final Set<E> del) {
        Intrinsics.checkNotNullParameter(del, "del");
        super(rootArg, del);
        this.del = del;
    }
    
    public ConcurrentMutableSet() {
        this(null, (Set)new LinkedHashSet());
    }
    
    public final <R> R block(@NotNull final Function1<? super Set<E>, ? extends R> f) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "f"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableSet.getSyncTarget$stately_concurrent_collections:()Ljava/lang/Object;
        //    10: astore_2       
        //    11: new             Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableSet$block$1;
        //    14: dup            
        //    15: aload_0         /* this */
        //    16: aload_1         /* f */
        //    17: invokespecial   xyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableSet$block$1.<init>:(Lxyz/jpenilla/announcerplus/lib/co/touchlab/stately/collections/ConcurrentMutableSet;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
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
        //  <R:Ljava/lang/Object;>(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/util/Set<TE;>;+TR;>;)TR;
        //    StackMapTable: 00 02 FF 00 32 00 06 07 00 02 07 00 56 07 00 58 07 00 51 01 07 00 58 00 01 07 00 5A FF 00 07 00 07 07 00 02 07 00 56 07 00 58 07 00 51 01 07 00 58 07 00 58 00 01 07 00 58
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
}
