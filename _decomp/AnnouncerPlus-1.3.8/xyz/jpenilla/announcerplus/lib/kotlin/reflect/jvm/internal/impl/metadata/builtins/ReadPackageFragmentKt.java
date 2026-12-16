// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import java.io.InputStream;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nreadPackageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 readPackageFragment.kt\norg/jetbrains/kotlin/metadata/builtins/ReadPackageFragmentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1#2:24\n*E\n" })
public final class ReadPackageFragmentKt
{
    @NotNull
    public static final Pair<ProtoBuf.PackageFragment, BuiltInsBinaryVersion> readBuiltinsPackageFragment(@NotNull final InputStream $this$readBuiltinsPackageFragment) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$readBuiltinsPackageFragment */
        //     7: checkcast       Ljava/io/Closeable;
        //    10: astore_1       
        //    11: aconst_null    
        //    12: astore_2       
        //    13: nop            
        //    14: aload_1        
        //    15: checkcast       Ljava/io/InputStream;
        //    18: astore_3        /* stream */
        //    19: iconst_0       
        //    20: istore          $i$a$-use-ReadPackageFragmentKt$readBuiltinsPackageFragment$1
        //    22: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion$Companion;
        //    25: aload_3         /* stream */
        //    26: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion$Companion.readFrom:(Ljava/io/InputStream;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion;
        //    29: astore          version
        //    31: aload           version
        //    33: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion.isCompatibleWithCurrentCompilerVersion:()Z
        //    36: ifeq            69
        //    39: aload_3         /* stream */
        //    40: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite.newInstance:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;
        //    43: astore          6
        //    45: aload           6
        //    47: astore          7
        //    49: astore          8
        //    51: iconst_0       
        //    52: istore          $i$a$-apply-ReadPackageFragmentKt$readBuiltinsPackageFragment$1$proto$1
        //    54: aload           p0
        //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsProtoBuf.registerAllExtensions:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)V
        //    59: aload           8
        //    61: aload           6
        //    63: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.parseFrom:(Ljava/io/InputStream;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment;
        //    66: goto            70
        //    69: aconst_null    
        //    70: astore          proto
        //    72: aload           proto
        //    74: aload           version
        //    76: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //    79: astore_3        /* stream */
        //    80: aload_1        
        //    81: aload_2        
        //    82: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //    85: aload_3        
        //    86: goto            102
        //    89: astore_3       
        //    90: aload_3        
        //    91: astore_2       
        //    92: aload_3        
        //    93: athrow         
        //    94: astore_3       
        //    95: aload_1        
        //    96: aload_2        
        //    97: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/io/CloseableKt.closeFinally:(Ljava/io/Closeable;Ljava/lang/Throwable;)V
        //   100: aload_3        
        //   101: athrow         
        //   102: areturn        
        //    Signature:
        //  (Ljava/io/InputStream;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/builtins/BuiltInsBinaryVersion;>;
        //    StackMapTable: 00 05 FF 00 45 00 06 00 07 00 22 05 00 00 07 00 11 00 00 40 07 00 0A FF 00 12 00 03 00 07 00 22 05 00 01 07 00 18 FF 00 04 00 03 00 07 00 22 07 00 18 00 01 07 00 18 FF 00 07 00 00 00 01 07 00 4D
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  13     80     89     94     Ljava/lang/Throwable;
        //  13     80     94     102    Any
        //  89     94     94     102    Any
        //  94     95     94     102    Any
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
