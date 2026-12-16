// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nCompanionObjectMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompanionObjectMapping.kt\norg/jetbrains/kotlin/builtins/CompanionObjectMapping\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,20:1\n1557#2:21\n1628#2,3:22\n1628#2,3:25\n*S KotlinDebug\n*F\n+ 1 CompanionObjectMapping.kt\norg/jetbrains/kotlin/builtins/CompanionObjectMapping\n*L\n12#1:21\n12#1:22,3\n16#1:25,3\n*E\n" })
public final class CompanionObjectMapping
{
    @NotNull
    public static final CompanionObjectMapping INSTANCE;
    @NotNull
    private static final Set<ClassId> classIds;
    
    private CompanionObjectMapping() {
    }
    
    @NotNull
    public final Set<ClassId> getClassIds() {
        return CompanionObjectMapping.classIds;
    }
    
    @NotNull
    public final Set<ClassId> allClassesWithIntrinsicCompanions() {
        return CompanionObjectMapping.classIds;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.<init>:()V
        //     7: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping;
        //    10: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.NUMBER_TYPES:Ljava/util/Set;
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_0        /* $this$map$iv */
        //    17: iconst_0       
        //    18: istore_1        /* $i$f$map */
        //    19: aload_0         /* $this$map$iv */
        //    20: astore_2       
        //    21: new             Ljava/util/ArrayList;
        //    24: dup            
        //    25: aload_0         /* $this$map$iv */
        //    26: bipush          10
        //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    31: invokespecial   java/util/ArrayList.<init>:(I)V
        //    34: checkcast       Ljava/util/Collection;
        //    37: astore_3        /* destination$iv$iv */
        //    38: iconst_0       
        //    39: istore          $i$f$mapTo
        //    41: aload_2         /* $this$mapTo$iv$iv */
        //    42: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    47: astore          5
        //    49: aload           5
        //    51: invokeinterface java/util/Iterator.hasNext:()Z
        //    56: ifeq            98
        //    59: aload           5
        //    61: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    66: astore          item$iv$iv
        //    68: aload_3         /* destination$iv$iv */
        //    69: aload           item$iv$iv
        //    71: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
        //    74: astore          7
        //    76: astore          9
        //    78: iconst_0       
        //    79: istore          $i$a$-map-CompanionObjectMapping$classIds$1
        //    81: aload           p0
        //    83: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames.getPrimitiveFqName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    86: aload           9
        //    88: swap           
        //    89: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    94: pop            
        //    95: goto            49
        //    98: aload_3         /* destination$iv$iv */
        //    99: checkcast       Ljava/util/List;
        //   102: nop            
        //   103: checkcast       Ljava/util/Collection;
        //   106: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.string:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   109: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe.toSafe:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   112: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   115: checkcast       Ljava/util/Collection;
        //   118: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._boolean:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   121: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe.toSafe:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   124: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   127: checkcast       Ljava/util/Collection;
        //   130: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._enum:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   133: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe.toSafe:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   136: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;
        //   139: checkcast       Ljava/lang/Iterable;
        //   142: astore_0       
        //   143: new             Ljava/util/LinkedHashSet;
        //   146: dup            
        //   147: invokespecial   java/util/LinkedHashSet.<init>:()V
        //   150: checkcast       Ljava/util/Collection;
        //   153: astore_1       
        //   154: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   157: astore_2       
        //   158: iconst_0       
        //   159: istore_3        /* $i$f$mapTo */
        //   160: aload_0         /* $this$mapTo$iv */
        //   161: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   166: astore          4
        //   168: aload           4
        //   170: invokeinterface java/util/Iterator.hasNext:()Z
        //   175: ifeq            218
        //   178: aload           4
        //   180: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   185: astore          item$iv
        //   187: aload_1         /* destination$iv */
        //   188: aload           item$iv
        //   190: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   193: astore          6
        //   195: astore          9
        //   197: iconst_0       
        //   198: istore          $i$a$-mapTo-CompanionObjectMapping$classIds$2
        //   200: aload_2        
        //   201: aload           p0
        //   203: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   206: aload           9
        //   208: swap           
        //   209: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   214: pop            
        //   215: goto            168
        //   218: aload_1         /* destination$iv */
        //   219: checkcast       Ljava/util/Set;
        //   222: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.classIds:Ljava/util/Set;
        //   225: return         
        //    StackMapTable: 00 04 FF 00 31 00 06 00 00 00 07 00 3B 00 07 00 41 00 00 F9 00 30 FF 00 45 00 05 00 07 00 3B 07 00 0F 00 07 00 41 00 00 F8 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
