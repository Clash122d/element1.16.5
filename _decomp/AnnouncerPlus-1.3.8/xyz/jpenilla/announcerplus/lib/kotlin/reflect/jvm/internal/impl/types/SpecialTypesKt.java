// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nSpecialTypes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialTypes.kt\norg/jetbrains/kotlin/types/SpecialTypesKt\n+ 2 IntersectionTypeConstructor.kt\norg/jetbrains/kotlin/types/IntersectionTypeConstructorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,216:1\n102#2,2:217\n104#2,6:222\n112#2,7:229\n1557#3:219\n1628#3,2:220\n1630#3:228\n*S KotlinDebug\n*F\n+ 1 SpecialTypes.kt\norg/jetbrains/kotlin/types/SpecialTypesKt\n*L\n214#1:217,2\n214#1:222,6\n214#1:229,7\n214#1:219\n214#1:220,2\n214#1:228\n*E\n" })
public final class SpecialTypesKt
{
    @Nullable
    public static final AbbreviatedType getAbbreviatedType(@NotNull final KotlinType $this$getAbbreviatedType) {
        Intrinsics.checkNotNullParameter($this$getAbbreviatedType, "<this>");
        final UnwrappedType unwrap = $this$getAbbreviatedType.unwrap();
        return (unwrap instanceof AbbreviatedType) ? ((AbbreviatedType)unwrap) : null;
    }
    
    @Nullable
    public static final SimpleType getAbbreviation(@NotNull final KotlinType $this$getAbbreviation) {
        Intrinsics.checkNotNullParameter($this$getAbbreviation, "<this>");
        final AbbreviatedType abbreviatedType = getAbbreviatedType($this$getAbbreviation);
        return (abbreviatedType != null) ? abbreviatedType.getAbbreviation() : null;
    }
    
    @NotNull
    public static final SimpleType withAbbreviation(@NotNull final SimpleType $this$withAbbreviation, @NotNull final SimpleType abbreviatedType) {
        Intrinsics.checkNotNullParameter($this$withAbbreviation, "<this>");
        Intrinsics.checkNotNullParameter(abbreviatedType, "abbreviatedType");
        if (KotlinTypeKt.isError($this$withAbbreviation)) {
            return $this$withAbbreviation;
        }
        return new AbbreviatedType($this$withAbbreviation, abbreviatedType);
    }
    
    public static final boolean isDefinitelyNotNullType(@NotNull final KotlinType $this$isDefinitelyNotNullType) {
        Intrinsics.checkNotNullParameter($this$isDefinitelyNotNullType, "<this>");
        return $this$isDefinitelyNotNullType.unwrap() instanceof DefinitelyNotNullType;
    }
    
    @NotNull
    public static final SimpleType makeSimpleTypeDefinitelyNotNullOrNotNull(@NotNull final SimpleType $this$makeSimpleTypeDefinitelyNotNullOrNotNull, final boolean useCorrectedNullabilityForTypeParameters) {
        Intrinsics.checkNotNullParameter($this$makeSimpleTypeDefinitelyNotNullOrNotNull, "<this>");
        final DefinitelyNotNullType definitelyNotNull$default = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$default(DefinitelyNotNullType.Companion, $this$makeSimpleTypeDefinitelyNotNullOrNotNull, useCorrectedNullabilityForTypeParameters, false, 4, null);
        SimpleType simpleType;
        if (definitelyNotNull$default != null) {
            simpleType = definitelyNotNull$default;
        }
        else if ((simpleType = makeIntersectionTypeDefinitelyNotNullOrNotNull($this$makeSimpleTypeDefinitelyNotNullOrNotNull)) == null) {
            simpleType = $this$makeSimpleTypeDefinitelyNotNullOrNotNull.makeNullableAsSpecified(false);
        }
        return simpleType;
    }
    
    @NotNull
    public static final NewCapturedType withNotNullProjection(@NotNull final NewCapturedType $this$withNotNullProjection) {
        Intrinsics.checkNotNullParameter($this$withNotNullProjection, "<this>");
        return new NewCapturedType($this$withNotNullProjection.getCaptureStatus(), $this$withNotNullProjection.getConstructor(), $this$withNotNullProjection.getLowerType(), $this$withNotNullProjection.getAttributes(), $this$withNotNullProjection.isMarkedNullable(), true);
    }
    
    @NotNull
    public static final UnwrappedType makeDefinitelyNotNullOrNotNull(@NotNull final UnwrappedType $this$makeDefinitelyNotNullOrNotNull, final boolean useCorrectedNullabilityForTypeParameters) {
        Intrinsics.checkNotNullParameter($this$makeDefinitelyNotNullOrNotNull, "<this>");
        final DefinitelyNotNullType definitelyNotNull$default = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$default(DefinitelyNotNullType.Companion, $this$makeDefinitelyNotNullOrNotNull, useCorrectedNullabilityForTypeParameters, false, 4, null);
        UnwrappedType unwrappedType;
        if (definitelyNotNull$default != null) {
            unwrappedType = definitelyNotNull$default;
        }
        else {
            final SimpleType intersectionTypeDefinitelyNotNullOrNotNull = makeIntersectionTypeDefinitelyNotNullOrNotNull($this$makeDefinitelyNotNullOrNotNull);
            unwrappedType = ((intersectionTypeDefinitelyNotNullOrNotNull != null) ? intersectionTypeDefinitelyNotNullOrNotNull : $this$makeDefinitelyNotNullOrNotNull.makeNullableAsSpecified(false));
        }
        return unwrappedType;
    }
    
    private static final SimpleType makeIntersectionTypeDefinitelyNotNullOrNotNull(final KotlinType $this$makeIntersectionTypeDefinitelyNotNullOrNotNull) {
        final TypeConstructor constructor = $this$makeIntersectionTypeDefinitelyNotNullOrNotNull.getConstructor();
        final IntersectionTypeConstructor intersectionTypeConstructor = (constructor instanceof IntersectionTypeConstructor) ? ((IntersectionTypeConstructor)constructor) : null;
        if (intersectionTypeConstructor == null) {
            return null;
        }
        final IntersectionTypeConstructor typeConstructor = intersectionTypeConstructor;
        final IntersectionTypeConstructor definitelyNotNullOrNotNull = makeDefinitelyNotNullOrNotNull(typeConstructor);
        if (definitelyNotNullOrNotNull == null) {
            return null;
        }
        final IntersectionTypeConstructor definitelyNotNullConstructor = definitelyNotNullOrNotNull;
        return definitelyNotNullConstructor.createType();
    }
    
    private static final IntersectionTypeConstructor makeDefinitelyNotNullOrNotNull(final IntersectionTypeConstructor $this$makeDefinitelyNotNullOrNotNull) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* $this$transformComponents$iv */
        //     2: iconst_0       
        //     3: istore_2        /* $i$f$transformComponents */
        //     4: iconst_0       
        //     5: istore_3        /* changed$iv */
        //     6: aload_1         /* $this$transformComponents$iv */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.getSupertypes:()Ljava/util/Collection;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore          $this$map$iv$iv
        //    15: iconst_0       
        //    16: istore          $i$f$map
        //    18: aload           $this$map$iv$iv
        //    20: astore          6
        //    22: new             Ljava/util/ArrayList;
        //    25: dup            
        //    26: aload           $this$map$iv$iv
        //    28: bipush          10
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    33: invokespecial   java/util/ArrayList.<init>:(I)V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapTo
        //    44: aload           $this$mapTo$iv$iv$iv
        //    46: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    51: astore          9
        //    53: aload           9
        //    55: invokeinterface java/util/Iterator.hasNext:()Z
        //    60: ifeq            142
        //    63: aload           9
        //    65: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    70: astore          item$iv$iv$iv
        //    72: aload           destination$iv$iv$iv
        //    74: aload           item$iv$iv$iv
        //    76: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    79: astore          11
        //    81: astore          12
        //    83: iconst_0       
        //    84: istore          $i$a$-map-IntersectionTypeConstructorKt$transformComponents$newSupertypes$1$iv
        //    86: aload           it$iv
        //    88: astore          it
        //    90: iconst_0       
        //    91: istore          $i$a$-transformComponents-SpecialTypesKt$makeDefinitelyNotNullOrNotNull$1
        //    93: aload           it
        //    95: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils.isNullableType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    98: ifeq            127
        //   101: iconst_1       
        //   102: istore_3        /* changed$iv */
        //   103: aload           it$iv
        //   105: astore          it
        //   107: iconst_0       
        //   108: istore          $i$a$-transformComponents-SpecialTypesKt$makeDefinitelyNotNullOrNotNull$2
        //   110: aload           it
        //   112: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   115: iconst_0       
        //   116: iconst_1       
        //   117: aconst_null    
        //   118: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SpecialTypesKt.makeDefinitelyNotNullOrNotNull$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;ZILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   121: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   124: goto            129
        //   127: aload           it$iv
        //   129: nop            
        //   130: aload           12
        //   132: swap           
        //   133: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   138: pop            
        //   139: goto            53
        //   142: aload           destination$iv$iv$iv
        //   144: checkcast       Ljava/util/List;
        //   147: nop            
        //   148: astore          newSupertypes$iv
        //   150: iload_3         /* changed$iv */
        //   151: ifne            158
        //   154: aconst_null    
        //   155: goto            236
        //   158: aload_1         /* $this$transformComponents$iv */
        //   159: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.getAlternativeType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   162: dup            
        //   163: ifnull          215
        //   166: astore          alternative$iv
        //   168: iconst_0       
        //   169: istore          $i$a$-let-IntersectionTypeConstructorKt$transformComponents$updatedAlternative$1$iv
        //   171: aload           alternative$iv
        //   173: astore          it
        //   175: iconst_0       
        //   176: istore          $i$a$-transformComponents-SpecialTypesKt$makeDefinitelyNotNullOrNotNull$1
        //   178: aload           it
        //   180: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils.isNullableType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   183: ifeq            210
        //   186: aload           alternative$iv
        //   188: astore          it
        //   190: iconst_0       
        //   191: istore          $i$a$-transformComponents-SpecialTypesKt$makeDefinitelyNotNullOrNotNull$2
        //   193: aload           it
        //   195: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   198: iconst_0       
        //   199: iconst_1       
        //   200: aconst_null    
        //   201: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SpecialTypesKt.makeDefinitelyNotNullOrNotNull$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;ZILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   204: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   207: goto            212
        //   210: aload           alternative$iv
        //   212: goto            217
        //   215: pop            
        //   216: aconst_null    
        //   217: astore          updatedAlternative$iv
        //   219: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   222: dup            
        //   223: aload           newSupertypes$iv
        //   225: checkcast       Ljava/util/Collection;
        //   228: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.<init>:(Ljava/util/Collection;)V
        //   231: aload           updatedAlternative$iv
        //   233: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor.setAlternative:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/IntersectionTypeConstructor;
        //   236: areturn        
        //    StackMapTable: 00 0A FF 00 35 00 0A 00 07 00 84 00 01 00 00 00 07 00 A1 00 07 00 A7 00 00 FE 00 49 00 07 00 1B 07 00 A1 FF 00 01 00 0D 00 07 00 84 00 01 00 00 00 07 00 A1 00 07 00 A7 00 00 07 00 A1 00 01 07 00 1B FF 00 0C 00 08 00 07 00 84 00 01 00 00 00 07 00 A1 00 00 FF 00 0F 00 11 00 07 00 84 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 BB 00 00 FF 00 33 00 11 00 00 00 00 00 00 00 07 00 1B 00 00 00 00 00 00 00 00 07 00 BB 00 00 FF 00 01 00 11 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 07 00 BB 00 01 07 00 1B 42 07 00 1B 41 07 00 1B FF 00 12 00 00 00 01 07 00 84
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
