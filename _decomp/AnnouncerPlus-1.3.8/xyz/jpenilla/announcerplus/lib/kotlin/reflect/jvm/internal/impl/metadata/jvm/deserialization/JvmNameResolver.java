// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nJvmNameResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmNameResolver.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmNameResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n" })
public final class JvmNameResolver extends JvmNameResolverBase
{
    @NotNull
    private final JvmProtoBuf.StringTableTypes types;
    
    public JvmNameResolver(@NotNull final JvmProtoBuf.StringTableTypes types, @NotNull final String[] strings) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "types"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* strings */
        //     7: ldc             "strings"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: aload_2         /* strings */
        //    14: aload_1         /* types */
        //    15: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.getLocalNameList:()Ljava/util/List;
        //    18: astore_3       
        //    19: astore          6
        //    21: astore          5
        //    23: iconst_0       
        //    24: istore          $i$a$-run-JvmNameResolver$1
        //    26: aload_3         /* $this$_init__u24lambda_u240 */
        //    27: invokeinterface java/util/List.isEmpty:()Z
        //    32: ifeq            41
        //    35: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.emptySet:()Ljava/util/Set;
        //    38: goto            52
        //    41: aload_3         /* $this$_init__u24lambda_u240 */
        //    42: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //    45: aload_3         /* $this$_init__u24lambda_u240 */
        //    46: checkcast       Ljava/lang/Iterable;
        //    49: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toSet:(Ljava/lang/Iterable;)Ljava/util/Set;
        //    52: astore          7
        //    54: aload           5
        //    56: aload           6
        //    58: aload           7
        //    60: nop            
        //    61: aload_1         /* types */
        //    62: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes.getRecordList:()Ljava/util/List;
        //    65: dup            
        //    66: ldc             "getRecordList(...)"
        //    68: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    71: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverKt.toExpandedRecordsList:(Ljava/util/List;)Ljava/util/List;
        //    74: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolverBase.<init>:([Ljava/lang/String;Ljava/util/Set;Ljava/util/List;)V
        //    77: aload_0         /* this */
        //    78: aload_1         /* types */
        //    79: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver.types:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$StringTableTypes;
        //    82: return         
        //    StackMapTable: 00 02 FF 00 29 00 07 06 07 00 0A 00 07 00 21 00 06 07 00 2D 00 00 FF 00 0A 00 07 06 07 00 0A 00 00 00 06 07 00 2D 00 01 07 00 3B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
