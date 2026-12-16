// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nTypeTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeTable.kt\norg/jetbrains/kotlin/metadata/deserialization/TypeTable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1567#2:37\n1598#2,4:38\n*S KotlinDebug\n*F\n+ 1 TypeTable.kt\norg/jetbrains/kotlin/metadata/deserialization/TypeTable\n*L\n26#1:37\n26#1:38,4\n*E\n" })
public final class TypeTable
{
    @NotNull
    private final List<ProtoBuf.Type> types;
    
    public TypeTable(@NotNull final ProtoBuf.TypeTable typeTable) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "typeTable"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: aload_0         /* this */
        //    11: aload_0         /* this */
        //    12: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;
        //    15: astore_2       
        //    16: astore          19
        //    18: iconst_0       
        //    19: istore_3        /* $i$a$-run-TypeTable$types$1 */
        //    20: aload_1         /* typeTable */
        //    21: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.getTypeList:()Ljava/util/List;
        //    24: astore          originalTypes
        //    26: aload_1         /* typeTable */
        //    27: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.hasFirstNullable:()Z
        //    30: ifeq            192
        //    33: aload_1         /* typeTable */
        //    34: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.getFirstNullable:()I
        //    37: istore          firstNullable
        //    39: aload_1         /* typeTable */
        //    40: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeTable.getTypeList:()Ljava/util/List;
        //    43: dup            
        //    44: ldc             "getTypeList(...)"
        //    46: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    49: checkcast       Ljava/lang/Iterable;
        //    52: astore          $this$mapIndexed$iv
        //    54: iconst_0       
        //    55: istore          $i$f$mapIndexed
        //    57: aload           $this$mapIndexed$iv
        //    59: astore          8
        //    61: new             Ljava/util/ArrayList;
        //    64: dup            
        //    65: aload           $this$mapIndexed$iv
        //    67: bipush          10
        //    69: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    72: invokespecial   java/util/ArrayList.<init>:(I)V
        //    75: checkcast       Ljava/util/Collection;
        //    78: astore          destination$iv$iv
        //    80: iconst_0       
        //    81: istore          $i$f$mapIndexedTo
        //    83: iconst_0       
        //    84: istore          index$iv$iv
        //    86: aload           $this$mapIndexedTo$iv$iv
        //    88: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    93: astore          12
        //    95: aload           12
        //    97: invokeinterface java/util/Iterator.hasNext:()Z
        //   102: ifeq            183
        //   105: aload           12
        //   107: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   112: astore          item$iv$iv
        //   114: aload           destination$iv$iv
        //   116: iload           index$iv$iv
        //   118: iinc            index$iv$iv, 1
        //   121: istore          14
        //   123: iload           14
        //   125: ifge            131
        //   128: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   131: iload           14
        //   133: aload           item$iv$iv
        //   135: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   138: astore          15
        //   140: istore          16
        //   142: astore          17
        //   144: iconst_0       
        //   145: istore          $i$a$-mapIndexed-TypeTable$types$1$1
        //   147: iload           i
        //   149: iload           firstNullable
        //   151: if_icmplt       169
        //   154: aload           type
        //   156: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.toBuilder:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
        //   159: iconst_1       
        //   160: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.setNullable:(Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder;
        //   163: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type$Builder.build:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   166: goto            171
        //   169: aload           type
        //   171: aload           17
        //   173: swap           
        //   174: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   179: pop            
        //   180: goto            95
        //   183: aload           destination$iv$iv
        //   185: checkcast       Ljava/util/List;
        //   188: nop            
        //   189: goto            194
        //   192: aload           originalTypes
        //   194: aload           19
        //   196: swap           
        //   197: nop            
        //   198: dup            
        //   199: ldc             "run(...)"
        //   201: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   204: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable.types:Ljava/util/List;
        //   207: return         
        //    StackMapTable: 00 07 FF 00 5F 00 14 00 00 00 00 00 01 00 00 00 07 00 44 00 01 07 00 4A 00 00 00 00 00 00 07 00 02 00 00 FF 00 23 00 14 00 00 00 00 00 01 00 00 00 07 00 44 00 01 07 00 4A 07 00 04 01 00 00 00 00 07 00 02 00 01 07 00 44 FF 00 25 00 14 00 00 00 00 00 01 00 00 00 07 00 44 00 01 07 00 4A 00 00 07 00 0A 00 07 00 44 00 07 00 02 00 00 FF 00 01 00 14 00 00 00 00 00 01 00 00 00 07 00 44 00 01 07 00 4A 00 00 00 00 07 00 44 00 07 00 02 00 01 07 00 0A FF 00 0B 00 14 00 00 00 00 00 00 00 00 00 07 00 44 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 08 00 14 00 00 00 00 07 00 66 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 01 00 14 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 02 00 01 07 00 66
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final ProtoBuf.Type get(final int index) {
        return this.types.get(index);
    }
}
