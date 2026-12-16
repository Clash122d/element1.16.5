// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name;

import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nStandardClassIds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIdsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,279:1\n1187#2,2:280\n1261#2,4:282\n*S KotlinDebug\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIdsKt\n*L\n278#1:280,2\n278#1:282,4\n*E\n" })
public final class StandardClassIdsKt
{
    private static final ClassId baseId(final String $this$baseId) {
        final FqName base_KOTLIN_PACKAGE = StandardClassIds.INSTANCE.getBASE_KOTLIN_PACKAGE();
        final Name identifier = Name.identifier($this$baseId);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return new ClassId(base_KOTLIN_PACKAGE, identifier);
    }
    
    private static final ClassId unsignedId(final ClassId $this$unsignedId) {
        final FqName base_KOTLIN_PACKAGE = StandardClassIds.INSTANCE.getBASE_KOTLIN_PACKAGE();
        final Name identifier = Name.identifier('U' + $this$unsignedId.getShortClassName().getIdentifier());
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return new ClassId(base_KOTLIN_PACKAGE, identifier);
    }
    
    private static final ClassId reflectId(final String $this$reflectId) {
        final FqName base_REFLECT_PACKAGE = StandardClassIds.INSTANCE.getBASE_REFLECT_PACKAGE();
        final Name identifier = Name.identifier($this$reflectId);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return new ClassId(base_REFLECT_PACKAGE, identifier);
    }
    
    private static final ClassId primitiveArrayId(final Name $this$primitiveArrayId) {
        final FqName packageFqName = StandardClassIds.INSTANCE.getArray().getPackageFqName();
        final Name identifier = Name.identifier($this$primitiveArrayId.getIdentifier() + StandardClassIds.INSTANCE.getArray().getShortClassName().getIdentifier());
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return new ClassId(packageFqName, identifier);
    }
    
    private static final ClassId collectionsId(final String $this$collectionsId) {
        final FqName base_COLLECTIONS_PACKAGE = StandardClassIds.INSTANCE.getBASE_COLLECTIONS_PACKAGE();
        final Name identifier = Name.identifier($this$collectionsId);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return new ClassId(base_COLLECTIONS_PACKAGE, identifier);
    }
    
    private static final ClassId rangesId(final String $this$rangesId) {
        final FqName base_RANGES_PACKAGE = StandardClassIds.INSTANCE.getBASE_RANGES_PACKAGE();
        final Name identifier = Name.identifier($this$rangesId);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return new ClassId(base_RANGES_PACKAGE, identifier);
    }
    
    private static final ClassId annotationId(final String $this$annotationId) {
        final FqName base_ANNOTATION_PACKAGE = StandardClassIds.INSTANCE.getBASE_ANNOTATION_PACKAGE();
        final Name identifier = Name.identifier($this$annotationId);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return new ClassId(base_ANNOTATION_PACKAGE, identifier);
    }
    
    private static final ClassId coroutinesId(final String $this$coroutinesId) {
        final FqName base_COROUTINES_PACKAGE = StandardClassIds.INSTANCE.getBASE_COROUTINES_PACKAGE();
        final Name identifier = Name.identifier($this$coroutinesId);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return new ClassId(base_COROUTINES_PACKAGE, identifier);
    }
    
    private static final ClassId enumsId(final String $this$enumsId) {
        final FqName base_ENUMS_PACKAGE = StandardClassIds.INSTANCE.getBASE_ENUMS_PACKAGE();
        final Name identifier = Name.identifier($this$enumsId);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return new ClassId(base_ENUMS_PACKAGE, identifier);
    }
    
    private static final <K, V> Map<V, K> inverseMap(final Map<K, ? extends V> $this$inverseMap) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //     6: checkcast       Ljava/lang/Iterable;
        //     9: astore_1        /* $this$associate$iv */
        //    10: iconst_0       
        //    11: istore_2        /* $i$f$associate */
        //    12: aload_1         /* $this$associate$iv */
        //    13: bipush          10
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    18: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //    21: bipush          16
        //    23: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    26: istore_3        /* capacity$iv */
        //    27: aload_1         /* $this$associate$iv */
        //    28: astore          4
        //    30: new             Ljava/util/LinkedHashMap;
        //    33: dup            
        //    34: iload_3         /* capacity$iv */
        //    35: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    38: checkcast       Ljava/util/Map;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$associateTo
        //    46: aload           $this$associateTo$iv$iv
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          7
        //    55: aload           7
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            136
        //    65: aload           7
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           destination$iv$iv
        //    76: astore          9
        //    78: aload           element$iv$iv
        //    80: checkcast       Ljava/util/Map$Entry;
        //    83: astore          10
        //    85: iconst_0       
        //    86: istore          $i$a$-associate-StandardClassIdsKt$inverseMap$1
        //    88: aload           10
        //    90: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    95: astore          k
        //    97: aload           10
        //    99: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   104: astore          v
        //   106: aload           v
        //   108: aload           k
        //   110: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   113: astore          10
        //   115: aload           9
        //   117: aload           10
        //   119: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   122: aload           10
        //   124: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   127: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   132: pop            
        //   133: goto            55
        //   136: aload           destination$iv$iv
        //   138: nop            
        //   139: areturn        
        //    Signature:
        //  <K:Ljava/lang/Object;V:Ljava/lang/Object;>(Ljava/util/Map<TK;+TV;>;)Ljava/util/Map<TV;TK;>;
        //    StackMapTable: 00 02 FF 00 37 00 08 00 00 00 00 00 07 00 0C 00 07 00 99 00 00 F9 00 50
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
