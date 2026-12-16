// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0004R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lkotlinx/serialization/json/internal/CharArrayPoolBase;", "", "<init>", "()V", "arrays", "Lkotlin/collections/ArrayDeque;", "", "charsTotal", "", "take", "size", "releaseImpl", "", "array", "kotlinx-serialization-json" })
@SourceDebugExtension({ "SMAP\nArrayPools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrayPools.kt\nkotlinx/serialization/json/internal/CharArrayPoolBase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n" })
public class CharArrayPoolBase
{
    @NotNull
    private final ArrayDeque<char[]> arrays;
    private int charsTotal;
    
    public CharArrayPoolBase() {
        this.arrays = new ArrayDeque<char[]>();
    }
    
    @NotNull
    protected final char[] take(final int size) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3       
        //     2: aload_3        
        //     3: monitorenter   
        //     4: nop            
        //     5: iconst_0       
        //     6: istore          $i$a$-synchronized-CharArrayPoolBase$take$candidate$1
        //     8: aload_0         /* this */
        //     9: getfield        kotlinx/serialization/json/internal/CharArrayPoolBase.arrays:Lkotlin/collections/ArrayDeque;
        //    12: invokevirtual   kotlin/collections/ArrayDeque.removeLastOrNull:()Ljava/lang/Object;
        //    15: checkcast       [C
        //    18: dup            
        //    19: ifnull          48
        //    22: astore          5
        //    24: aload           5
        //    26: astore          it
        //    28: iconst_0       
        //    29: istore          $i$a$-also-CharArrayPoolBase$take$candidate$1$1
        //    31: aload_0         /* this */
        //    32: aload_0         /* this */
        //    33: getfield        kotlinx/serialization/json/internal/CharArrayPoolBase.charsTotal:I
        //    36: aload           it
        //    38: arraylength    
        //    39: isub           
        //    40: putfield        kotlinx/serialization/json/internal/CharArrayPoolBase.charsTotal:I
        //    43: aload           5
        //    45: goto            50
        //    48: pop            
        //    49: aconst_null    
        //    50: astore          null
        //    52: aload_3        
        //    53: monitorexit    
        //    54: aload           4
        //    56: goto            66
        //    59: astore          4
        //    61: aload_3        
        //    62: monitorexit    
        //    63: aload           4
        //    65: athrow         
        //    66: astore_2        /* candidate */
        //    67: aload_2         /* candidate */
        //    68: dup            
        //    69: ifnonnull       76
        //    72: pop            
        //    73: iload_1         /* size */
        //    74: newarray        C
        //    76: areturn        
        //    StackMapTable: 00 05 FF 00 30 00 05 07 00 02 01 00 07 00 02 01 00 01 07 00 31 41 07 00 31 FF 00 08 00 04 07 00 02 01 00 07 00 02 00 01 07 00 35 FF 00 06 00 05 07 00 02 01 00 07 00 02 07 00 31 00 01 07 00 31 FF 00 09 00 05 07 00 02 01 07 00 31 07 00 02 07 00 31 00 01 07 00 31
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  4      52     59     66     Any
        //  59     61     59     66     Any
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
    
    protected final void releaseImpl(@NotNull final char[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        synchronized (this) {
            final int n = 0;
            if (this.charsTotal + array.length < ArrayPoolsKt.access$getMAX_CHARS_IN_POOL$p()) {
                this.charsTotal += array.length;
                this.arrays.addLast(array);
            }
            final Unit instance = Unit.INSTANCE;
        }
    }
}
