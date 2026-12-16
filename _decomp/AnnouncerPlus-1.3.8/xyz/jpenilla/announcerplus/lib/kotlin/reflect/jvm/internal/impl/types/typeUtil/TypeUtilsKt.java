// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.AbstractStubType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.collections.IndexedValue;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nTypeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,406:1\n261#1,14:433\n276#1:451\n265#1,12:452\n261#1,14:464\n276#1:482\n265#1,12:483\n272#1,3:501\n276#1:508\n272#1,3:509\n276#1:516\n272#1,3:517\n276#1:524\n397#1:550\n397#1:551\n397#1:552\n1755#2,3:407\n1557#2:410\n1628#2,3:411\n1863#2,2:414\n1611#2,9:417\n1863#2:426\n1864#2:428\n1620#2:429\n774#2:430\n865#2,2:431\n1557#2:447\n1628#2,3:448\n1557#2:478\n1628#2,3:479\n1755#2,3:495\n1755#2,3:498\n1557#2:504\n1628#2,3:505\n1557#2:512\n1628#2,3:513\n1557#2:520\n1628#2,3:521\n1557#2:525\n1628#2,3:526\n1557#2:529\n1628#2,3:530\n1755#2,3:533\n295#2,2:536\n1557#2:538\n1628#2,3:539\n1557#2:542\n1628#2,3:543\n1557#2:546\n1628#2,3:547\n1#3:416\n1#3:427\n*S KotlinDebug\n*F\n+ 1 TypeUtils.kt\norg/jetbrains/kotlin/types/typeUtil/TypeUtilsKt\n*L\n200#1:433,14\n200#1:451\n200#1:452,12\n201#1:464,14\n201#1:482\n201#1:483,12\n264#1:501,3\n264#1:508\n265#1:509,3\n265#1:516\n267#1:517,3\n267#1:524\n389#1:550\n392#1:551\n395#1:552\n90#1:407,3\n141#1:410\n141#1:411,3\n157#1:414,2\n183#1:417,9\n183#1:426\n183#1:428\n183#1:429\n189#1:430\n189#1:431,2\n200#1:447\n200#1:448,3\n201#1:478\n201#1:479,3\n239#1:495,3\n251#1:498,3\n264#1:504\n264#1:505,3\n265#1:512\n265#1:513,3\n267#1:520\n267#1:521,3\n274#1:525\n274#1:526,3\n281#1:529\n281#1:530,3\n307#1:533,3\n314#1:536,2\n324#1:538\n324#1:539,3\n343#1:542\n343#1:543,3\n351#1:546\n351#1:547,3\n183#1:427\n*E\n" })
public final class TypeUtilsKt
{
    @NotNull
    public static final KotlinBuiltIns getBuiltIns(@NotNull final KotlinType $this$builtIns) {
        Intrinsics.checkNotNullParameter($this$builtIns, "<this>");
        final KotlinBuiltIns builtIns = $this$builtIns.getConstructor().getBuiltIns();
        Intrinsics.checkNotNullExpressionValue(builtIns, "getBuiltIns(...)");
        return builtIns;
    }
    
    @NotNull
    public static final KotlinType makeNullable(@NotNull final KotlinType $this$makeNullable) {
        Intrinsics.checkNotNullParameter($this$makeNullable, "<this>");
        final KotlinType nullable = TypeUtils.makeNullable($this$makeNullable);
        Intrinsics.checkNotNullExpressionValue(nullable, "makeNullable(...)");
        return nullable;
    }
    
    @NotNull
    public static final KotlinType makeNotNullable(@NotNull final KotlinType $this$makeNotNullable) {
        Intrinsics.checkNotNullParameter($this$makeNotNullable, "<this>");
        final KotlinType notNullable = TypeUtils.makeNotNullable($this$makeNotNullable);
        Intrinsics.checkNotNullExpressionValue(notNullable, "makeNotNullable(...)");
        return notNullable;
    }
    
    public static final boolean isNothing(@NotNull final KotlinType $this$isNothing) {
        Intrinsics.checkNotNullParameter($this$isNothing, "<this>");
        return KotlinBuiltIns.isNothing($this$isNothing);
    }
    
    public static final boolean isBoolean(@NotNull final KotlinType $this$isBoolean) {
        Intrinsics.checkNotNullParameter($this$isBoolean, "<this>");
        return KotlinBuiltIns.isBoolean($this$isBoolean);
    }
    
    public static final boolean isTypeParameter(@NotNull final KotlinType $this$isTypeParameter) {
        Intrinsics.checkNotNullParameter($this$isTypeParameter, "<this>");
        return TypeUtils.isTypeParameter($this$isTypeParameter);
    }
    
    public static final boolean containsTypeParameter(@NotNull final KotlinType $this$containsTypeParameter) {
        Intrinsics.checkNotNullParameter($this$containsTypeParameter, "<this>");
        return TypeUtils.contains($this$containsTypeParameter, TypeUtilsKt$$Lambda$0.INSTANCE);
    }
    
    public static final boolean isSubtypeOf(@NotNull final KotlinType $this$isSubtypeOf, @NotNull final KotlinType superType) {
        Intrinsics.checkNotNullParameter($this$isSubtypeOf, "<this>");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return KotlinTypeChecker.DEFAULT.isSubtypeOf($this$isSubtypeOf, superType);
    }
    
    @NotNull
    public static final KotlinType replaceAnnotations(@NotNull final KotlinType $this$replaceAnnotations, @NotNull final Annotations newAnnotations) {
        Intrinsics.checkNotNullParameter($this$replaceAnnotations, "<this>");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        if ($this$replaceAnnotations.getAnnotations().isEmpty() && newAnnotations.isEmpty()) {
            return $this$replaceAnnotations;
        }
        return $this$replaceAnnotations.unwrap().replaceAttributes(TypeAttributesKt.replaceAnnotations($this$replaceAnnotations.getAttributes(), newAnnotations));
    }
    
    @NotNull
    public static final TypeProjection createProjection(@NotNull final KotlinType type, @NotNull final Variance projectionKind, @Nullable final TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(projectionKind, "projectionKind");
        return new TypeProjectionImpl((((typeParameterDescriptor != null) ? typeParameterDescriptor.getVariance() : null) == projectionKind) ? Variance.INVARIANT : projectionKind, type);
    }
    
    @NotNull
    public static final TypeProjection asTypeProjection(@NotNull final KotlinType $this$asTypeProjection) {
        Intrinsics.checkNotNullParameter($this$asTypeProjection, "<this>");
        return new TypeProjectionImpl($this$asTypeProjection);
    }
    
    public static final boolean contains(@NotNull final KotlinType $this$contains, @NotNull final Function1<? super UnwrappedType, Boolean> predicate) {
        Intrinsics.checkNotNullParameter($this$contains, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return TypeUtils.contains($this$contains, (Function1<UnwrappedType, Boolean>)predicate);
    }
    
    @NotNull
    public static final KotlinType replaceArgumentsWithStarProjections(@NotNull final KotlinType $this$replaceArgumentsWithStarProjections) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$replaceArgumentsWithStarProjections */
        //     7: astore_1        /* $this$replaceArgumentsByParametersWith$iv */
        //     8: iconst_0       
        //     9: istore_2        /* $i$f$replaceArgumentsByParametersWith */
        //    10: aload_1         /* $this$replaceArgumentsByParametersWith$iv */
        //    11: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //    14: astore_3        /* unwrapped$iv */
        //    15: aload_3         /* unwrapped$iv */
        //    16: astore          4
        //    18: aload           4
        //    20: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //    23: ifeq            395
        //    26: aload_3         /* unwrapped$iv */
        //    27: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //    30: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType.getLowerBound:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    33: astore          $this$replaceArgumentsByParametersWith$iv$iv
        //    35: iconst_0       
        //    36: istore          $i$f$replaceArgumentsByParametersWith
        //    38: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //    40: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    43: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    48: invokeinterface java/util/List.isEmpty:()Z
        //    53: ifne            69
        //    56: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //    58: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    61: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    66: ifnonnull       74
        //    69: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //    71: goto            205
        //    74: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //    76: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    79: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    84: dup            
        //    85: ldc             "getParameters(...)"
        //    87: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    90: checkcast       Ljava/lang/Iterable;
        //    93: astore          $this$map$iv$iv$iv
        //    95: iconst_0       
        //    96: istore          $i$f$map
        //    98: aload           $this$map$iv$iv$iv
        //   100: astore          9
        //   102: new             Ljava/util/ArrayList;
        //   105: dup            
        //   106: aload           $this$map$iv$iv$iv
        //   108: bipush          10
        //   110: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   113: invokespecial   java/util/ArrayList.<init>:(I)V
        //   116: checkcast       Ljava/util/Collection;
        //   119: astore          destination$iv$iv$iv$iv
        //   121: iconst_0       
        //   122: istore          $i$f$mapTo
        //   124: aload           $this$mapTo$iv$iv$iv$iv
        //   126: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   131: astore          12
        //   133: aload           12
        //   135: invokeinterface java/util/Iterator.hasNext:()Z
        //   140: ifeq            187
        //   143: aload           12
        //   145: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   150: astore          item$iv$iv$iv$iv
        //   152: aload           destination$iv$iv$iv$iv
        //   154: aload           item$iv$iv$iv$iv
        //   156: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   159: astore          14
        //   161: astore          18
        //   163: iconst_0       
        //   164: istore          $i$a$-replaceArgumentsByParametersWith-TypeUtilsKt$replaceArgumentsWithStarProjections$1
        //   166: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl;
        //   169: dup            
        //   170: aload           p0
        //   172: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
        //   175: aload           18
        //   177: swap           
        //   178: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   183: pop            
        //   184: goto            133
        //   187: aload           destination$iv$iv$iv$iv
        //   189: checkcast       Ljava/util/List;
        //   192: nop            
        //   193: astore          newArguments$iv$iv
        //   195: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //   197: aload           newArguments$iv$iv
        //   199: aconst_null    
        //   200: iconst_2       
        //   201: aconst_null    
        //   202: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   205: aload_3         /* unwrapped$iv */
        //   206: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType;
        //   209: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/FlexibleType.getUpperBound:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   212: astore          5
        //   214: astore          15
        //   216: iconst_0       
        //   217: istore          $i$f$replaceArgumentsByParametersWith
        //   219: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //   221: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   224: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   229: invokeinterface java/util/List.isEmpty:()Z
        //   234: ifne            250
        //   237: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //   239: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   242: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   247: ifnonnull       255
        //   250: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //   252: goto            386
        //   255: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //   257: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   260: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   265: dup            
        //   266: ldc             "getParameters(...)"
        //   268: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   271: checkcast       Ljava/lang/Iterable;
        //   274: astore          $this$map$iv$iv$iv
        //   276: iconst_0       
        //   277: istore          $i$f$map
        //   279: aload           $this$map$iv$iv$iv
        //   281: astore          9
        //   283: new             Ljava/util/ArrayList;
        //   286: dup            
        //   287: aload           $this$map$iv$iv$iv
        //   289: bipush          10
        //   291: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   294: invokespecial   java/util/ArrayList.<init>:(I)V
        //   297: checkcast       Ljava/util/Collection;
        //   300: astore          destination$iv$iv$iv$iv
        //   302: iconst_0       
        //   303: istore          $i$f$mapTo
        //   305: aload           $this$mapTo$iv$iv$iv$iv
        //   307: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   312: astore          12
        //   314: aload           12
        //   316: invokeinterface java/util/Iterator.hasNext:()Z
        //   321: ifeq            368
        //   324: aload           12
        //   326: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   331: astore          item$iv$iv$iv$iv
        //   333: aload           destination$iv$iv$iv$iv
        //   335: aload           item$iv$iv$iv$iv
        //   337: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   340: astore          16
        //   342: astore          18
        //   344: iconst_0       
        //   345: istore          $i$a$-replaceArgumentsByParametersWith-TypeUtilsKt$replaceArgumentsWithStarProjections$1
        //   347: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl;
        //   350: dup            
        //   351: aload           p0
        //   353: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
        //   356: aload           18
        //   358: swap           
        //   359: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   364: pop            
        //   365: goto            314
        //   368: aload           destination$iv$iv$iv$iv
        //   370: checkcast       Ljava/util/List;
        //   373: nop            
        //   374: astore          newArguments$iv$iv
        //   376: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //   378: aload           newArguments$iv$iv
        //   380: aconst_null    
        //   381: iconst_2       
        //   382: aconst_null    
        //   383: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   386: aload           15
        //   388: swap           
        //   389: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeFactory.flexibleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   392: goto            593
        //   395: aload           4
        //   397: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   400: ifeq            585
        //   403: aload_3         /* unwrapped$iv */
        //   404: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   407: astore          $this$replaceArgumentsByParametersWith$iv$iv
        //   409: iconst_0       
        //   410: istore          $i$f$replaceArgumentsByParametersWith
        //   412: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //   414: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   417: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   422: invokeinterface java/util/List.isEmpty:()Z
        //   427: ifne            443
        //   430: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //   432: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   435: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //   440: ifnonnull       448
        //   443: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //   445: goto            579
        //   448: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //   450: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   453: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   458: dup            
        //   459: ldc             "getParameters(...)"
        //   461: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   464: checkcast       Ljava/lang/Iterable;
        //   467: astore          $this$map$iv$iv$iv
        //   469: iconst_0       
        //   470: istore          $i$f$map
        //   472: aload           $this$map$iv$iv$iv
        //   474: astore          9
        //   476: new             Ljava/util/ArrayList;
        //   479: dup            
        //   480: aload           $this$map$iv$iv$iv
        //   482: bipush          10
        //   484: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   487: invokespecial   java/util/ArrayList.<init>:(I)V
        //   490: checkcast       Ljava/util/Collection;
        //   493: astore          destination$iv$iv$iv$iv
        //   495: iconst_0       
        //   496: istore          $i$f$mapTo
        //   498: aload           $this$mapTo$iv$iv$iv$iv
        //   500: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   505: astore          12
        //   507: aload           12
        //   509: invokeinterface java/util/Iterator.hasNext:()Z
        //   514: ifeq            561
        //   517: aload           12
        //   519: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   524: astore          item$iv$iv$iv$iv
        //   526: aload           destination$iv$iv$iv$iv
        //   528: aload           item$iv$iv$iv$iv
        //   530: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   533: astore          16
        //   535: astore          18
        //   537: iconst_0       
        //   538: istore          $i$a$-replaceArgumentsByParametersWith-TypeUtilsKt$replaceArgumentsWithStarProjections$1
        //   540: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl;
        //   543: dup            
        //   544: aload           p0
        //   546: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/StarProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
        //   549: aload           18
        //   551: swap           
        //   552: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   557: pop            
        //   558: goto            507
        //   561: aload           destination$iv$iv$iv$iv
        //   563: checkcast       Ljava/util/List;
        //   566: nop            
        //   567: astore          newArguments$iv$iv
        //   569: aload           $this$replaceArgumentsByParametersWith$iv$iv
        //   571: aload           newArguments$iv$iv
        //   573: aconst_null    
        //   574: iconst_2       
        //   575: aconst_null    
        //   576: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   579: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   582: goto            593
        //   585: new             Lxyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException;
        //   588: dup            
        //   589: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/NoWhenBranchMatchedException.<init>:()V
        //   592: athrow         
        //   593: aload_3         /* unwrapped$iv */
        //   594: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   597: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeWithEnhancementKt.inheritEnhancement:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //   600: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   603: nop            
        //   604: areturn        
        //    StackMapTable: 00 12 FF 00 45 00 06 00 00 00 07 00 79 00 07 00 B0 00 00 04 FF 00 3A 00 0D 00 00 00 07 00 79 00 07 00 B0 00 00 00 00 07 00 CD 00 07 00 D3 00 00 F9 00 35 FF 00 11 00 04 00 00 00 07 00 79 00 01 07 00 B0 FF 00 2C 00 10 00 00 00 07 00 79 00 07 00 B0 00 00 00 00 00 00 00 00 00 07 00 B0 00 00 04 FF 00 3A 00 10 00 00 00 07 00 79 00 07 00 B0 00 00 00 00 07 00 CD 00 07 00 D3 00 00 07 00 B0 00 00 FF 00 35 00 10 00 00 00 07 00 79 00 07 00 B0 00 00 00 00 07 00 CD 00 00 00 00 07 00 B0 00 00 FF 00 11 00 10 00 00 00 07 00 79 00 00 00 00 00 00 00 00 00 00 00 07 00 B0 00 01 07 00 B0 FF 00 08 00 05 00 00 00 07 00 79 07 00 79 00 00 FF 00 2F 00 06 00 00 00 07 00 79 00 07 00 B0 00 00 04 FF 00 3A 00 0D 00 00 00 07 00 79 00 07 00 B0 00 00 00 00 07 00 CD 00 07 00 D3 00 00 F9 00 35 FF 00 11 00 04 00 00 00 07 00 79 00 01 07 00 B0 FF 00 05 00 00 00 00 FF 00 07 00 04 00 00 00 07 00 79 00 01 07 00 79
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Set<TypeParameterDescriptor> extractTypeParametersFromUpperBounds(@NotNull final KotlinType $this$extractTypeParametersFromUpperBounds, @Nullable final Set<? extends TypeParameterDescriptor> visitedTypeParameters) {
        Intrinsics.checkNotNullParameter($this$extractTypeParametersFromUpperBounds, "<this>");
        final Set it = new LinkedHashSet();
        final int n = 0;
        extractTypeParametersFromUpperBounds($this$extractTypeParametersFromUpperBounds, $this$extractTypeParametersFromUpperBounds, it, visitedTypeParameters);
        return it;
    }
    
    private static final void extractTypeParametersFromUpperBounds(final KotlinType $this$extractTypeParametersFromUpperBounds, final KotlinType baseType, final Set<TypeParameterDescriptor> to, final Set<? extends TypeParameterDescriptor> visitedTypeParameters) {
        final ClassifierDescriptor declarationDescriptor = $this$extractTypeParametersFromUpperBounds.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor instanceof TypeParameterDescriptor) {
            if (!Intrinsics.areEqual($this$extractTypeParametersFromUpperBounds.getConstructor(), baseType.getConstructor())) {
                ((Collection<ClassifierDescriptor>)to).add(declarationDescriptor);
            }
            else {
                for (final KotlinType upperBound : ((TypeParameterDescriptor)declarationDescriptor).getUpperBounds()) {
                    Intrinsics.checkNotNull(upperBound);
                    extractTypeParametersFromUpperBounds(upperBound, baseType, to, visitedTypeParameters);
                }
            }
        }
        else {
            final ClassifierDescriptor declarationDescriptor2 = $this$extractTypeParametersFromUpperBounds.getConstructor().getDeclarationDescriptor();
            final ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = (declarationDescriptor2 instanceof ClassifierDescriptorWithTypeParameters) ? ((ClassifierDescriptorWithTypeParameters)declarationDescriptor2) : null;
            final List typeParameters = (classifierDescriptorWithTypeParameters != null) ? classifierDescriptorWithTypeParameters.getDeclaredTypeParameters() : null;
            final Iterator iterator2 = $this$extractTypeParametersFromUpperBounds.getArguments().iterator();
            int n = 0;
            while (iterator2.hasNext()) {
                final int i = n;
                ++n;
                final TypeProjection argument = (TypeProjection)iterator2.next();
                final List $this$getOrNull = typeParameters;
                final TypeParameterDescriptor typeParameter = ($this$getOrNull != null) ? ((TypeParameterDescriptor)CollectionsKt___CollectionsKt.getOrNull((List<?>)$this$getOrNull, i)) : null;
                final boolean isTypeParameterVisited = typeParameter != null && visitedTypeParameters != null && visitedTypeParameters.contains(typeParameter);
                if (!isTypeParameterVisited) {
                    if (argument.isStarProjection()) {
                        continue;
                    }
                    if (CollectionsKt___CollectionsKt.contains(to, argument.getType().getConstructor().getDeclarationDescriptor())) {
                        continue;
                    }
                    if (Intrinsics.areEqual(argument.getType().getConstructor(), baseType.getConstructor())) {
                        continue;
                    }
                    final KotlinType type = argument.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    extractTypeParametersFromUpperBounds(type, baseType, to, visitedTypeParameters);
                }
            }
        }
    }
    
    @JvmOverloads
    public static final boolean hasTypeParameterRecursiveBounds(@NotNull final TypeParameterDescriptor typeParameter, @Nullable final TypeConstructor selfConstructor, @Nullable final Set<? extends TypeParameterDescriptor> visitedTypeParameters) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        final List<KotlinType> upperBounds = typeParameter.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        final Iterable $this$any$iv = upperBounds;
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final KotlinType upperBound = (KotlinType)element$iv;
                final int n = 0;
                Intrinsics.checkNotNull(upperBound);
                if (containsSelfTypeParameter(upperBound, typeParameter.getDefaultType().getConstructor(), visitedTypeParameters) && (selfConstructor == null || Intrinsics.areEqual(upperBound.getConstructor(), selfConstructor))) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    public static /* synthetic */ boolean hasTypeParameterRecursiveBounds$default(final TypeParameterDescriptor typeParameter, TypeConstructor selfConstructor, Set visitedTypeParameters, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            selfConstructor = null;
        }
        if ((n & 0x4) != 0x0) {
            visitedTypeParameters = null;
        }
        return hasTypeParameterRecursiveBounds(typeParameter, selfConstructor, visitedTypeParameters);
    }
    
    private static final boolean containsSelfTypeParameter(final KotlinType $this$containsSelfTypeParameter, final TypeConstructor baseConstructor, final Set<? extends TypeParameterDescriptor> visitedTypeParameters) {
        if (Intrinsics.areEqual($this$containsSelfTypeParameter.getConstructor(), baseConstructor)) {
            return true;
        }
        final ClassifierDescriptor declarationDescriptor = $this$containsSelfTypeParameter.getConstructor().getDeclarationDescriptor();
        final ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = (declarationDescriptor instanceof ClassifierDescriptorWithTypeParameters) ? ((ClassifierDescriptorWithTypeParameters)declarationDescriptor) : null;
        final List typeParameters = (classifierDescriptorWithTypeParameters != null) ? classifierDescriptorWithTypeParameters.getDeclaredTypeParameters() : null;
        final Iterable $this$any$iv = CollectionsKt___CollectionsKt.withIndex((Iterable<?>)$this$containsSelfTypeParameter.getArguments());
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final IndexedValue indexedValue = (IndexedValue)element$iv;
                final int n = 0;
                final int i = indexedValue.component1();
                final TypeProjection argument = (TypeProjection)indexedValue.component2();
                final List $this$getOrNull = typeParameters;
                final TypeParameterDescriptor typeParameter = ($this$getOrNull != null) ? ((TypeParameterDescriptor)CollectionsKt___CollectionsKt.getOrNull((List<?>)$this$getOrNull, i)) : null;
                final boolean isTypeParameterVisited = typeParameter != null && visitedTypeParameters != null && visitedTypeParameters.contains(typeParameter);
                boolean containsSelfTypeParameter;
                if (isTypeParameterVisited || argument.isStarProjection()) {
                    containsSelfTypeParameter = false;
                }
                else {
                    final KotlinType type = argument.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    containsSelfTypeParameter = containsSelfTypeParameter(type, baseConstructor, visitedTypeParameters);
                }
                if (containsSelfTypeParameter) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    public static final boolean containsTypeAliasParameters(@NotNull final KotlinType $this$containsTypeAliasParameters) {
        Intrinsics.checkNotNullParameter($this$containsTypeAliasParameters, "<this>");
        return contains($this$containsTypeAliasParameters, TypeUtilsKt$$Lambda$2.INSTANCE);
    }
    
    public static final boolean isTypeAliasParameter(@NotNull final ClassifierDescriptor $this$isTypeAliasParameter) {
        Intrinsics.checkNotNullParameter($this$isTypeAliasParameter, "<this>");
        return $this$isTypeAliasParameter instanceof TypeParameterDescriptor && $this$isTypeAliasParameter.getContainingDeclaration() instanceof TypeAliasDescriptor;
    }
    
    public static final boolean requiresTypeAliasExpansion(@NotNull final KotlinType $this$requiresTypeAliasExpansion) {
        Intrinsics.checkNotNullParameter($this$requiresTypeAliasExpansion, "<this>");
        return contains($this$requiresTypeAliasExpansion, TypeUtilsKt$$Lambda$4.INSTANCE);
    }
    
    @NotNull
    public static final KotlinType getRepresentativeUpperBound(@NotNull final TypeParameterDescriptor $this$representativeUpperBound) {
        Intrinsics.checkNotNullParameter($this$representativeUpperBound, "<this>");
        final List<KotlinType> upperBounds = $this$representativeUpperBound.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        final boolean b = !upperBounds.isEmpty();
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Upper bounds should not be empty: " + $this$representativeUpperBound));
        }
        final List<KotlinType> upperBounds2 = $this$representativeUpperBound.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds2, "getUpperBounds(...)");
        final Iterable $this$firstOrNull$iv = upperBounds2;
        final int $i$f$firstOrNull = 0;
        while (true) {
            for (final Object element$iv : $this$firstOrNull$iv) {
                final KotlinType it = (KotlinType)element$iv;
                final int n2 = 0;
                final ClassifierDescriptor declarationDescriptor = it.getConstructor().getDeclarationDescriptor();
                final ClassDescriptor classDescriptor2 = (declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null;
                boolean b2;
                if (classDescriptor2 == null) {
                    b2 = false;
                }
                else {
                    final ClassDescriptor classDescriptor = classDescriptor2;
                    b2 = (classDescriptor.getKind() != ClassKind.INTERFACE && classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS);
                }
                if (b2) {
                    final Object o = element$iv;
                    KotlinType kotlinType;
                    if ((kotlinType = (KotlinType)o) == null) {
                        final List<KotlinType> upperBounds3 = $this$representativeUpperBound.getUpperBounds();
                        Intrinsics.checkNotNullExpressionValue(upperBounds3, "getUpperBounds(...)");
                        final Object first = CollectionsKt___CollectionsKt.first((List<?>)upperBounds3);
                        Intrinsics.checkNotNullExpressionValue(first, "first(...)");
                        kotlinType = (KotlinType)first;
                    }
                    return kotlinType;
                }
            }
            final Object o = null;
            continue;
        }
    }
    
    public static final boolean shouldBeUpdated(@Nullable final KotlinType $this$shouldBeUpdated) {
        return $this$shouldBeUpdated == null || contains($this$shouldBeUpdated, TypeUtilsKt$$Lambda$5.INSTANCE);
    }
    
    public static final boolean isStubType(@NotNull final KotlinType $this$isStubType) {
        Intrinsics.checkNotNullParameter($this$isStubType, "<this>");
        if (!($this$isStubType instanceof AbstractStubType)) {
            final KotlinType $this$isDefNotNullStubType$iv = $this$isStubType;
            final int $i$f$isDefNotNullStubType = 0;
            if (!($this$isDefNotNullStubType$iv instanceof DefinitelyNotNullType) || !(((DefinitelyNotNullType)$this$isDefNotNullStubType$iv).getOriginal() instanceof AbstractStubType)) {
                return false;
            }
        }
        return true;
    }
    
    public static final boolean isStubTypeForBuilderInference(@NotNull final KotlinType $this$isStubTypeForBuilderInference) {
        Intrinsics.checkNotNullParameter($this$isStubTypeForBuilderInference, "<this>");
        if (!($this$isStubTypeForBuilderInference instanceof StubTypeForBuilderInference)) {
            final KotlinType $this$isDefNotNullStubType$iv = $this$isStubTypeForBuilderInference;
            final int $i$f$isDefNotNullStubType = 0;
            if (!($this$isDefNotNullStubType$iv instanceof DefinitelyNotNullType) || !(((DefinitelyNotNullType)$this$isDefNotNullStubType$iv).getOriginal() instanceof StubTypeForBuilderInference)) {
                return false;
            }
        }
        return true;
    }
    
    public static final boolean isUnresolvedType(@NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return type instanceof ErrorType && ((ErrorType)type).getKind().isUnresolved();
    }
    
    @JvmOverloads
    public static final boolean hasTypeParameterRecursiveBounds(@NotNull final TypeParameterDescriptor typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        return hasTypeParameterRecursiveBounds$default(typeParameter, null, null, 6, null);
    }
    
    private static final Boolean containsTypeParameter$lambda$0(final UnwrappedType t) {
        return TypeUtils.isTypeParameter(t);
    }
    
    private static final boolean containsTypeAliasParameters$lambda$14(final UnwrappedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final ClassifierDescriptor declarationDescriptor = it.getConstructor().getDeclarationDescriptor();
        return declarationDescriptor != null && isTypeAliasParameter(declarationDescriptor);
    }
    
    private static final boolean requiresTypeAliasExpansion$lambda$17(final UnwrappedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        final ClassifierDescriptor declarationDescriptor = it.getConstructor().getDeclarationDescriptor();
        boolean b;
        if (declarationDescriptor != null) {
            final ClassifierDescriptor it2 = declarationDescriptor;
            final int n = 0;
            b = (it2 instanceof TypeAliasDescriptor || it2 instanceof TypeParameterDescriptor);
        }
        else {
            b = false;
        }
        return b;
    }
    
    private static final boolean shouldBeUpdated$lambda$24(final UnwrappedType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof StubTypeForBuilderInference || it.getConstructor() instanceof TypeVariableTypeConstructorMarker || KotlinTypeKt.isError(it);
    }
}
