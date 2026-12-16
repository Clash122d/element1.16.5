// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.concurrent.ConcurrentHashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.TypeRegistry;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.markers.KMappedMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.AttributeArrayOwner;

@SourceDebugExtension({ "SMAP\nTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n105#1,9:134\n105#1,9:143\n105#1,9:152\n774#2:161\n865#2,2:162\n*S KotlinDebug\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes\n*L\n74#1:134,9\n78#1:143,9\n82#1:152,9\n99#1:161\n99#1:162,2\n*E\n" })
public final class TypeAttributes extends AttributeArrayOwner<TypeAttribute<?>, TypeAttribute<?>> implements Iterable<TypeAttribute<?>>, KMappedMarker
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final TypeAttributes Empty;
    
    private TypeAttributes(final List<? extends TypeAttribute<?>> attributes) {
        for (final TypeAttribute attribute : attributes) {
            ((AbstractArrayMapOwner<Object, TypeAttribute>)this).registerComponent(attribute.getKey(), attribute);
        }
    }
    
    private TypeAttributes(final TypeAttribute<?> attribute) {
        this(CollectionsKt__CollectionsJVMKt.listOf(attribute));
    }
    
    @NotNull
    public final TypeAttributes intersect(@NotNull final TypeAttributes other) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "other"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: astore_2        /* this_$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$perform */
        //    10: aload_2         /* this_$iv */
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.isEmpty:()Z
        //    14: ifeq            28
        //    17: aload_1         /* other */
        //    18: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.isEmpty:()Z
        //    21: ifeq            28
        //    24: aload_2         /* this_$iv */
        //    25: goto            182
        //    28: new             Ljava/util/ArrayList;
        //    31: dup            
        //    32: invokespecial   java/util/ArrayList.<init>:()V
        //    35: checkcast       Ljava/util/List;
        //    38: astore          attributes$iv
        //    40: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;
        //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion.access$getIndices:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;)Ljava/util/Collection;
        //    46: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //    51: astore          5
        //    53: aload           5
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            174
        //    63: aload           5
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: checkcast       Ljava/lang/Number;
        //    73: invokevirtual   java/lang/Number.intValue:()I
        //    76: istore          index$iv
        //    78: aload_2         /* this_$iv */
        //    79: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.getArrayMap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/ArrayMap;
        //    82: iload           index$iv
        //    84: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/ArrayMap.get:(I)Ljava/lang/Object;
        //    87: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;
        //    90: astore          a$iv
        //    92: aload_1         /* other */
        //    93: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.getArrayMap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/ArrayMap;
        //    96: iload           index$iv
        //    98: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/ArrayMap.get:(I)Ljava/lang/Object;
        //   101: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;
        //   104: astore          b$iv
        //   106: aload           a$iv
        //   108: dup            
        //   109: ifnonnull       143
        //   112: pop            
        //   113: aload           b$iv
        //   115: dup            
        //   116: ifnull          138
        //   119: aload           a$iv
        //   121: astore          9
        //   123: astore          $this$intersect_u24lambda_u241
        //   125: iconst_0       
        //   126: istore          $i$a$-perform-TypeAttributes$intersect$1
        //   128: aload           $this$intersect_u24lambda_u241
        //   130: aload           it
        //   132: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute.intersect:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;
        //   135: goto            159
        //   138: pop            
        //   139: aconst_null    
        //   140: goto            159
        //   143: aload           b$iv
        //   145: astore          9
        //   147: astore          $this$intersect_u24lambda_u241
        //   149: iconst_0       
        //   150: istore          $i$a$-perform-TypeAttributes$intersect$1
        //   152: aload           $this$intersect_u24lambda_u241
        //   154: aload           it
        //   156: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute.intersect:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;
        //   159: astore          res$iv
        //   161: aload           attributes$iv
        //   163: checkcast       Ljava/util/Collection;
        //   166: aload           res$iv
        //   168: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.addIfNotNull:(Ljava/util/Collection;Ljava/lang/Object;)V
        //   171: goto            53
        //   174: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;
        //   177: aload           attributes$iv
        //   179: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion.create:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   182: areturn        
        //    StackMapTable: 00 07 FF 00 1C 00 03 00 07 00 02 07 00 02 00 00 FE 00 18 00 07 00 1C 07 00 22 F7 00 54 07 00 2C FF 00 04 00 09 00 07 00 02 07 00 02 00 07 00 1C 07 00 22 00 00 07 00 2C 00 01 07 00 2C FF 00 0F 00 06 00 07 00 02 07 00 02 00 07 00 1C 07 00 22 00 01 07 00 2C FF 00 0E 00 05 00 00 00 00 07 00 1C 00 00 FF 00 07 00 00 00 01 07 00 02
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final TypeAttributes add(@NotNull final TypeAttributes other) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "other"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: astore_2        /* this_$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$perform */
        //    10: aload_2         /* this_$iv */
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.isEmpty:()Z
        //    14: ifeq            28
        //    17: aload_1         /* other */
        //    18: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.isEmpty:()Z
        //    21: ifeq            28
        //    24: aload_2         /* this_$iv */
        //    25: goto            182
        //    28: new             Ljava/util/ArrayList;
        //    31: dup            
        //    32: invokespecial   java/util/ArrayList.<init>:()V
        //    35: checkcast       Ljava/util/List;
        //    38: astore          attributes$iv
        //    40: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;
        //    43: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion.access$getIndices:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;)Ljava/util/Collection;
        //    46: invokeinterface java/util/Collection.iterator:()Ljava/util/Iterator;
        //    51: astore          5
        //    53: aload           5
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            174
        //    63: aload           5
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: checkcast       Ljava/lang/Number;
        //    73: invokevirtual   java/lang/Number.intValue:()I
        //    76: istore          index$iv
        //    78: aload_2         /* this_$iv */
        //    79: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.getArrayMap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/ArrayMap;
        //    82: iload           index$iv
        //    84: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/ArrayMap.get:(I)Ljava/lang/Object;
        //    87: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;
        //    90: astore          a$iv
        //    92: aload_1         /* other */
        //    93: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.getArrayMap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/ArrayMap;
        //    96: iload           index$iv
        //    98: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/ArrayMap.get:(I)Ljava/lang/Object;
        //   101: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;
        //   104: astore          b$iv
        //   106: aload           a$iv
        //   108: dup            
        //   109: ifnonnull       143
        //   112: pop            
        //   113: aload           b$iv
        //   115: dup            
        //   116: ifnull          138
        //   119: aload           a$iv
        //   121: astore          9
        //   123: astore          $this$add_u24lambda_u242
        //   125: iconst_0       
        //   126: istore          $i$a$-perform-TypeAttributes$add$1
        //   128: aload           $this$add_u24lambda_u242
        //   130: aload           it
        //   132: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute.add:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;
        //   135: goto            159
        //   138: pop            
        //   139: aconst_null    
        //   140: goto            159
        //   143: aload           b$iv
        //   145: astore          9
        //   147: astore          $this$add_u24lambda_u242
        //   149: iconst_0       
        //   150: istore          $i$a$-perform-TypeAttributes$add$1
        //   152: aload           $this$add_u24lambda_u242
        //   154: aload           it
        //   156: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute.add:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;
        //   159: astore          res$iv
        //   161: aload           attributes$iv
        //   163: checkcast       Ljava/util/Collection;
        //   166: aload           res$iv
        //   168: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.addIfNotNull:(Ljava/util/Collection;Ljava/lang/Object;)V
        //   171: goto            53
        //   174: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;
        //   177: aload           attributes$iv
        //   179: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion.create:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   182: areturn        
        //    StackMapTable: 00 07 FF 00 1C 00 03 00 07 00 02 07 00 02 00 00 FE 00 18 00 07 00 1C 07 00 22 F7 00 54 07 00 2C FF 00 04 00 09 00 07 00 02 07 00 02 00 07 00 1C 07 00 22 00 00 07 00 2C 00 01 07 00 2C FF 00 0F 00 06 00 07 00 02 07 00 02 00 07 00 1C 07 00 22 00 01 07 00 2C FF 00 0E 00 05 00 00 00 00 07 00 1C 00 00 FF 00 07 00 00 00 01 07 00 02
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public final boolean contains(@NotNull final TypeAttribute<?> attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        final int index = TypeAttributes.Companion.getId(attribute.getKey());
        return ((AttributeArrayOwner<K, TypeAttribute<?>>)this).getArrayMap().get(index) != null;
    }
    
    @NotNull
    public final TypeAttributes plus(@NotNull final TypeAttribute<?> attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (this.contains(attribute)) {
            return this;
        }
        if (this.isEmpty()) {
            return new TypeAttributes(attribute);
        }
        final List newAttributes = CollectionsKt___CollectionsKt.plus((Collection<? extends TypeAttribute<?>>)CollectionsKt___CollectionsKt.toList((Iterable<?>)this), attribute);
        return TypeAttributes.Companion.create(newAttributes);
    }
    
    @NotNull
    public final TypeAttributes remove(@NotNull final TypeAttribute<?> attribute) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "attribute"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.isEmpty:()Z
        //    10: ifeq            15
        //    13: aload_0         /* this */
        //    14: areturn        
        //    15: aload_0         /* this */
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.getArrayMap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/ArrayMap;
        //    19: checkcast       Ljava/lang/Iterable;
        //    22: astore_3        /* $this$filter$iv */
        //    23: iconst_0       
        //    24: istore          $i$f$filter
        //    26: aload_3         /* $this$filter$iv */
        //    27: astore          5
        //    29: new             Ljava/util/ArrayList;
        //    32: dup            
        //    33: invokespecial   java/util/ArrayList.<init>:()V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$filterTo
        //    44: aload           $this$filterTo$iv$iv
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          8
        //    53: aload           8
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            112
        //    63: aload           8
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          element$iv$iv
        //    72: aload           element$iv$iv
        //    74: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute;
        //    77: astore          it
        //    79: iconst_0       
        //    80: istore          $i$a$-filter-TypeAttributes$remove$attributes$1
        //    82: aload           it
        //    84: aload_1         /* attribute */
        //    85: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    88: ifne            95
        //    91: iconst_1       
        //    92: goto            96
        //    95: iconst_0       
        //    96: ifeq            53
        //    99: aload           destination$iv$iv
        //   101: aload           element$iv$iv
        //   103: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   108: pop            
        //   109: goto            53
        //   112: aload           destination$iv$iv
        //   114: checkcast       Ljava/util/List;
        //   117: nop            
        //   118: astore_2        /* attributes */
        //   119: aload_2         /* attributes */
        //   120: invokeinterface java/util/List.size:()I
        //   125: aload_0         /* this */
        //   126: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.getArrayMap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/ArrayMap;
        //   129: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/util/ArrayMap.getSize:()I
        //   132: if_icmpne       137
        //   135: aload_0         /* this */
        //   136: areturn        
        //   137: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion;
        //   140: aload_2         /* attributes */
        //   141: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes$Companion.create:(Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   144: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttribute<*>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //    StackMapTable: 00 06 0F FF 00 25 00 09 07 00 02 07 00 2C 00 00 00 00 07 00 5B 00 07 00 22 00 00 FC 00 29 07 00 A9 40 01 FF 00 0F 00 07 07 00 02 00 00 00 00 00 07 00 5B 00 00 FF 00 18 00 03 00 00 07 00 1C 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    protected TypeRegistry<TypeAttribute<?>, TypeAttribute<?>> getTypeRegistry() {
        return TypeAttributes.Companion;
    }
    
    public static final /* synthetic */ TypeAttributes access$getEmpty$cp() {
        return TypeAttributes.Empty;
    }
    
    static {
        Companion = new Companion(null);
        Empty = new TypeAttributes(CollectionsKt__CollectionsKt.emptyList());
    }
    
    @SourceDebugExtension({ "SMAP\nTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n" })
    public static final class Companion extends TypeRegistry<TypeAttribute<?>, TypeAttribute<?>>
    {
        private Companion() {
        }
        
        @Override
        public int customComputeIfAbsent(@NotNull final ConcurrentHashMap<String, Integer> $this$customComputeIfAbsent, @NotNull final String key, @NotNull final Function1<? super String, Integer> compute) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "<this>"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* key */
            //     7: ldc             "key"
            //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_3         /* compute */
            //    13: ldc             "compute"
            //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    18: aload_1         /* $this$customComputeIfAbsent */
            //    19: aload_2         /* key */
            //    20: invokevirtual   java/util/concurrent/ConcurrentHashMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
            //    23: checkcast       Ljava/lang/Integer;
            //    26: dup            
            //    27: ifnull          36
            //    30: invokevirtual   java/lang/Integer.intValue:()I
            //    33: goto            126
            //    36: pop            
            //    37: aload_1         /* $this$customComputeIfAbsent */
            //    38: astore          4
            //    40: aload           4
            //    42: monitorenter   
            //    43: nop            
            //    44: iconst_0       
            //    45: istore          $i$a$-synchronized-TypeAttributes$Companion$customComputeIfAbsent$1
            //    47: aload_1         /* $this$customComputeIfAbsent */
            //    48: aload_2         /* key */
            //    49: invokevirtual   java/util/concurrent/ConcurrentHashMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
            //    52: checkcast       Ljava/lang/Integer;
            //    55: dup            
            //    56: ifnull          65
            //    59: invokevirtual   java/lang/Integer.intValue:()I
            //    62: goto            107
            //    65: pop            
            //    66: aload_3         /* compute */
            //    67: aload_2         /* key */
            //    68: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
            //    73: astore          6
            //    75: aload           6
            //    77: checkcast       Ljava/lang/Number;
            //    80: invokevirtual   java/lang/Number.intValue:()I
            //    83: istore          it
            //    85: iconst_0       
            //    86: istore          $i$a$-also-TypeAttributes$Companion$customComputeIfAbsent$1$1
            //    88: aload_1         /* $this$customComputeIfAbsent */
            //    89: aload_2         /* key */
            //    90: iload           it
            //    92: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
            //    95: invokevirtual   java/util/concurrent/ConcurrentHashMap.putIfAbsent:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //    98: pop            
            //    99: aload           6
            //   101: checkcast       Ljava/lang/Number;
            //   104: invokevirtual   java/lang/Number.intValue:()I
            //   107: nop            
            //   108: istore          null
            //   110: aload           4
            //   112: monitorexit    
            //   113: iload           5
            //   115: goto            126
            //   118: astore          5
            //   120: aload           4
            //   122: monitorexit    
            //   123: aload           5
            //   125: athrow         
            //   126: ireturn        
            //    Signature:
            //  (Ljava/util/concurrent/ConcurrentHashMap<Ljava/lang/String;Ljava/lang/Integer;>;Ljava/lang/String;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Ljava/lang/String;Ljava/lang/Integer;>;)I
            //    StackMapTable: 00 05 FF 00 24 00 04 00 07 00 24 07 00 30 07 00 32 00 01 07 00 2A FF 00 1C 00 05 00 07 00 24 07 00 30 07 00 32 07 00 24 00 01 07 00 2A FF 00 29 00 05 00 00 00 00 07 00 24 00 01 01 4A 07 00 42 FF 00 07 00 00 00 01 01
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type
            //  -----  -----  -----  -----  ----
            //  43     110    118    126    Any
            //  118    120    118    126    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.IllegalStateException: Inconsistent stack size at #0126 (coming from #0125).
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2239)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        public final TypeAttributes getEmpty() {
            return TypeAttributes.access$getEmpty$cp();
        }
        
        @NotNull
        public final TypeAttributes create(@NotNull final List<? extends TypeAttribute<?>> attributes) {
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            return attributes.isEmpty() ? this.getEmpty() : new TypeAttributes(attributes, null);
        }
    }
}
