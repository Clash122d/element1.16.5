// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public abstract class TypeConstructorSubstitution extends TypeSubstitution
{
    @NotNull
    public static final Companion Companion;
    
    @Nullable
    @Override
    public TypeProjection get(@NotNull final KotlinType key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.get(key.getConstructor());
    }
    
    @Nullable
    public abstract TypeProjection get(@NotNull final TypeConstructor p0);
    
    @JvmStatic
    @NotNull
    public static final TypeSubstitution create(@NotNull final TypeConstructor typeConstructor, @NotNull final List<? extends TypeProjection> arguments) {
        return TypeConstructorSubstitution.Companion.create(typeConstructor, arguments);
    }
    
    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final TypeConstructorSubstitution createByConstructorsMap(@NotNull final Map<TypeConstructor, ? extends TypeProjection> map) {
        return TypeConstructorSubstitution.Companion.createByConstructorsMap(map);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @SourceDebugExtension({ "SMAP\nTypeSubstitution.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/TypeConstructorSubstitution$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n1557#2:208\n1628#2,3:209\n*S KotlinDebug\n*F\n+ 1 TypeSubstitution.kt\norg/jetbrains/kotlin/types/TypeConstructorSubstitution$Companion\n*L\n96#1:208\n96#1:209,3\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @JvmOverloads
        @NotNull
        public final TypeConstructorSubstitution createByConstructorsMap(@NotNull final Map<TypeConstructor, ? extends TypeProjection> map, final boolean approximateCapturedTypes) {
            Intrinsics.checkNotNullParameter(map, "map");
            return (TypeConstructorSubstitution)new TypeConstructorSubstitution$Companion$createByConstructorsMap.TypeConstructorSubstitution$Companion$createByConstructorsMap$1((Map)map, approximateCapturedTypes);
        }
        
        public static /* synthetic */ TypeConstructorSubstitution createByConstructorsMap$default(final Companion companion, final Map map, boolean approximateCapturedTypes, final int n, final Object o) {
            if ((n & 0x2) != 0x0) {
                approximateCapturedTypes = false;
            }
            return companion.createByConstructorsMap(map, approximateCapturedTypes);
        }
        
        @JvmStatic
        @NotNull
        public final TypeSubstitution create(@NotNull final KotlinType kotlinType) {
            Intrinsics.checkNotNullParameter(kotlinType, "xyz.jpenilla.announcerplus.lib.kotlinType");
            return this.create(kotlinType.getConstructor(), kotlinType.getArguments());
        }
        
        @JvmStatic
        @NotNull
        public final TypeSubstitution create(@NotNull final TypeConstructor typeConstructor, @NotNull final List<? extends TypeProjection> arguments) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "typeConstructor"
            //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* arguments */
            //     7: ldc             "arguments"
            //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_1         /* typeConstructor */
            //    13: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //    18: dup            
            //    19: ldc             "getParameters(...)"
            //    21: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    24: astore_3        /* parameters */
            //    25: aload_3         /* parameters */
            //    26: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.lastOrNull:(Ljava/util/List;)Ljava/lang/Object;
            //    29: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //    32: dup            
            //    33: ifnull          53
            //    36: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.isCapturedFromOuterDeclaration:()Z
            //    41: iconst_1       
            //    42: if_icmpne       49
            //    45: iconst_1       
            //    46: goto            55
            //    49: iconst_0       
            //    50: goto            55
            //    53: pop            
            //    54: iconst_0       
            //    55: ifeq            203
            //    58: aload_0         /* this */
            //    59: aload_1         /* typeConstructor */
            //    60: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
            //    65: dup            
            //    66: ldc             "getParameters(...)"
            //    68: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //    71: checkcast       Ljava/lang/Iterable;
            //    74: astore          4
            //    76: astore          13
            //    78: iconst_0       
            //    79: istore          $i$f$map
            //    81: aload           $this$map$iv
            //    83: astore          6
            //    85: new             Ljava/util/ArrayList;
            //    88: dup            
            //    89: aload           $this$map$iv
            //    91: bipush          10
            //    93: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
            //    96: invokespecial   java/util/ArrayList.<init>:(I)V
            //    99: checkcast       Ljava/util/Collection;
            //   102: astore          destination$iv$iv
            //   104: iconst_0       
            //   105: istore          $i$f$mapTo
            //   107: aload           $this$mapTo$iv$iv
            //   109: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //   114: astore          9
            //   116: aload           9
            //   118: invokeinterface java/util/Iterator.hasNext:()Z
            //   123: ifeq            168
            //   126: aload           9
            //   128: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //   133: astore          item$iv$iv
            //   135: aload           destination$iv$iv
            //   137: aload           item$iv$iv
            //   139: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
            //   142: astore          11
            //   144: astore          14
            //   146: iconst_0       
            //   147: istore          $i$a$-map-TypeConstructorSubstitution$Companion$create$1
            //   149: aload           it
            //   151: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getTypeConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
            //   156: aload           14
            //   158: swap           
            //   159: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   164: pop            
            //   165: goto            116
            //   168: aload           destination$iv$iv
            //   170: checkcast       Ljava/util/List;
            //   173: nop            
            //   174: aload           13
            //   176: swap           
            //   177: checkcast       Ljava/lang/Iterable;
            //   180: aload_2         /* arguments */
            //   181: checkcast       Ljava/lang/Iterable;
            //   184: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.zip:(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;
            //   187: checkcast       Ljava/lang/Iterable;
            //   190: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
            //   193: iconst_0       
            //   194: iconst_2       
            //   195: aconst_null    
            //   196: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion.createByConstructorsMap$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution$Companion;Ljava/util/Map;ZILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructorSubstitution;
            //   199: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
            //   202: areturn        
            //   203: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution;
            //   206: dup            
            //   207: aload_3         /* parameters */
            //   208: aload_2         /* arguments */
            //   209: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IndexedParametersSubstitution.<init>:(Ljava/util/List;Ljava/util/List;)V
            //   212: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
            //   215: areturn        
            //    Signature:
            //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitution;
            //    StackMapTable: 00 06 FC 00 31 07 00 5B 43 07 00 55 41 01 FF 00 3C 00 0E 00 00 07 00 5B 00 00 00 00 07 00 68 00 07 00 6E 00 00 00 07 00 02 00 00 FF 00 33 00 0E 00 00 07 00 5B 00 00 00 00 07 00 68 00 00 00 00 00 07 00 02 00 00 FF 00 22 00 04 00 00 07 00 5B 07 00 5B 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @JvmStatic
        @JvmOverloads
        @NotNull
        public final TypeConstructorSubstitution createByConstructorsMap(@NotNull final Map<TypeConstructor, ? extends TypeProjection> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            return createByConstructorsMap$default(this, map, false, 2, null);
        }
    }
}
