// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nTypeAliasExpander.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAliasExpander.kt\norg/jetbrains/kotlin/types/TypeAliasExpander\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n1#2:279\n1628#3,3:280\n1567#3:283\n1598#3,4:284\n1567#3:288\n1598#3,4:289\n1872#3,3:293\n*S KotlinDebug\n*F\n+ 1 TypeAliasExpander.kt\norg/jetbrains/kotlin/types/TypeAliasExpander\n*L\n148#1:280,3\n197#1:283\n197#1:284,4\n232#1:288\n232#1:289,4\n249#1:293,3\n*E\n" })
public final class TypeAliasExpander
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final TypeAliasExpansionReportStrategy reportStrategy;
    private final boolean shouldCheckBounds;
    @NotNull
    private static final TypeAliasExpander NON_REPORTING;
    
    public TypeAliasExpander(@NotNull final TypeAliasExpansionReportStrategy reportStrategy, final boolean shouldCheckBounds) {
        Intrinsics.checkNotNullParameter(reportStrategy, "reportStrategy");
        this.reportStrategy = reportStrategy;
        this.shouldCheckBounds = shouldCheckBounds;
    }
    
    @NotNull
    public final SimpleType expand(@NotNull final TypeAliasExpansion typeAliasExpansion, @NotNull final TypeAttributes attributes) {
        Intrinsics.checkNotNullParameter(typeAliasExpansion, "typeAliasExpansion");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return this.expandRecursively(typeAliasExpansion, attributes, false, 0, true);
    }
    
    private final SimpleType expandRecursively(final TypeAliasExpansion typeAliasExpansion, final TypeAttributes attributes, final boolean isNullable, final int recursionDepth, final boolean withAbbreviatedType) {
        final TypeProjectionImpl underlyingProjection = new TypeProjectionImpl(Variance.INVARIANT, typeAliasExpansion.getDescriptor().getUnderlyingType());
        final TypeProjection expandedProjection = this.expandTypeProjection(underlyingProjection, typeAliasExpansion, null, recursionDepth);
        final KotlinType type = expandedProjection.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        final SimpleType expandedType = TypeSubstitutionKt.asSimpleType(type);
        if (KotlinTypeKt.isError(expandedType)) {
            return expandedType;
        }
        final boolean b = expandedProjection.getProjectionKind() == Variance.INVARIANT;
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Type alias expansion: result for " + typeAliasExpansion.getDescriptor() + " is " + expandedProjection.getProjectionKind() + ", should be invariant"));
        }
        this.checkRepeatedAnnotations(expandedType.getAnnotations(), AnnotationsTypeAttributeKt.getAnnotations(attributes));
        final SimpleType it = this.combineAttributes(expandedType, attributes);
        final int n2 = 0;
        final SimpleType nullableIfNeeded = TypeUtils.makeNullableIfNeeded(it, isNullable);
        Intrinsics.checkNotNullExpressionValue(nullableIfNeeded, "let(...)");
        final SimpleType expandedTypeWithExtraAnnotations = nullableIfNeeded;
        return withAbbreviatedType ? SpecialTypesKt.withAbbreviation(expandedTypeWithExtraAnnotations, this.createAbbreviation(typeAliasExpansion, attributes, isNullable)) : expandedTypeWithExtraAnnotations;
    }
    
    private final SimpleType createAbbreviation(final TypeAliasExpansion $this$createAbbreviation, final TypeAttributes attributes, final boolean isNullable) {
        final TypeConstructor typeConstructor = $this$createAbbreviation.getDescriptor().getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(typeConstructor, "getTypeConstructor(...)");
        return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(attributes, typeConstructor, $this$createAbbreviation.getArguments(), isNullable, MemberScope.Empty.INSTANCE);
    }
    
    private final TypeProjection expandTypeProjection(final TypeProjection underlyingProjection, final TypeAliasExpansion typeAliasExpansion, final TypeParameterDescriptor typeParameterDescriptor, final int recursionDepth) {
        TypeAliasExpander.Companion.assertRecursionDepth(recursionDepth, typeAliasExpansion.getDescriptor());
        if (underlyingProjection.isStarProjection()) {
            Intrinsics.checkNotNull(typeParameterDescriptor);
            final TypeProjection starProjection = TypeUtils.makeStarProjection(typeParameterDescriptor);
            Intrinsics.checkNotNullExpressionValue(starProjection, "makeStarProjection(...)");
            return starProjection;
        }
        final KotlinType type = underlyingProjection.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        final KotlinType underlyingType = type;
        final TypeProjection replacement = typeAliasExpansion.getReplacement(underlyingType.getConstructor());
        if (replacement == null) {
            return this.expandNonArgumentTypeProjection(underlyingProjection, typeAliasExpansion, recursionDepth);
        }
        final TypeProjection argument = replacement;
        if (argument.isStarProjection()) {
            Intrinsics.checkNotNull(typeParameterDescriptor);
            final TypeProjection starProjection2 = TypeUtils.makeStarProjection(typeParameterDescriptor);
            Intrinsics.checkNotNullExpressionValue(starProjection2, "makeStarProjection(...)");
            return starProjection2;
        }
        final UnwrappedType argumentType = argument.getType().unwrap();
        final TypeAliasExpander $this$expandTypeProjection_u24lambda_u242 = this;
        final int n = 0;
        final Variance projectionKind = argument.getProjectionKind();
        Intrinsics.checkNotNullExpressionValue(projectionKind, "getProjectionKind(...)");
        final Variance argumentVariance = projectionKind;
        final Variance projectionKind2 = underlyingProjection.getProjectionKind();
        Intrinsics.checkNotNullExpressionValue(projectionKind2, "getProjectionKind(...)");
        final Variance underlyingVariance = projectionKind2;
        Variance variance;
        if (underlyingVariance == argumentVariance) {
            variance = argumentVariance;
        }
        else if (underlyingVariance == Variance.INVARIANT) {
            variance = argumentVariance;
        }
        else if (argumentVariance == Variance.INVARIANT) {
            variance = underlyingVariance;
        }
        else {
            $this$expandTypeProjection_u24lambda_u242.reportStrategy.conflictingProjection(typeAliasExpansion.getDescriptor(), typeParameterDescriptor, argumentType);
            variance = argumentVariance;
        }
        final Variance substitutionVariance = variance;
        Variance variance2;
        if (typeParameterDescriptor == null || (variance2 = typeParameterDescriptor.getVariance()) == null) {
            variance2 = Variance.INVARIANT;
        }
        final Variance parameterVariance = variance2;
        Variance invariant;
        if (parameterVariance == substitutionVariance) {
            invariant = substitutionVariance;
        }
        else if (parameterVariance == Variance.INVARIANT) {
            invariant = substitutionVariance;
        }
        else if (substitutionVariance == Variance.INVARIANT) {
            invariant = Variance.INVARIANT;
        }
        else {
            $this$expandTypeProjection_u24lambda_u242.reportStrategy.conflictingProjection(typeAliasExpansion.getDescriptor(), typeParameterDescriptor, argumentType);
            invariant = substitutionVariance;
        }
        final Variance resultingVariance = invariant;
        this.checkRepeatedAnnotations(underlyingType.getAnnotations(), argumentType.getAnnotations());
        final UnwrappedType substitutedType = (argumentType instanceof DynamicType) ? this.combineAttributes((DynamicType)argumentType, underlyingType.getAttributes()) : this.combineNullabilityAndAnnotations(TypeSubstitutionKt.asSimpleType(argumentType), underlyingType);
        return new TypeProjectionImpl(resultingVariance, substitutedType);
    }
    
    private final DynamicType combineAttributes(final DynamicType $this$combineAttributes, final TypeAttributes newAttributes) {
        return $this$combineAttributes.replaceAttributes(this.createdCombinedAttributes($this$combineAttributes, newAttributes));
    }
    
    private final SimpleType combineAttributes(final SimpleType $this$combineAttributes, final TypeAttributes newAttributes) {
        return KotlinTypeKt.isError($this$combineAttributes) ? $this$combineAttributes : TypeSubstitutionKt.replace$default($this$combineAttributes, null, this.createdCombinedAttributes($this$combineAttributes, newAttributes), 1, null);
    }
    
    private final TypeAttributes createdCombinedAttributes(final KotlinType $this$createdCombinedAttributes, final TypeAttributes newAttributes) {
        if (KotlinTypeKt.isError($this$createdCombinedAttributes)) {
            return $this$createdCombinedAttributes.getAttributes();
        }
        return newAttributes.add($this$createdCombinedAttributes.getAttributes());
    }
    
    private final void checkRepeatedAnnotations(final Annotations existingAnnotations, final Annotations newAnnotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: astore          4
        //     6: new             Ljava/util/HashSet;
        //     9: dup            
        //    10: invokespecial   java/util/HashSet.<init>:()V
        //    13: checkcast       Ljava/util/Collection;
        //    16: astore          5
        //    18: nop            
        //    19: iconst_0       
        //    20: istore          $i$f$mapTo
        //    22: aload           $this$mapTo$iv
        //    24: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    29: astore          7
        //    31: aload           7
        //    33: invokeinterface java/util/Iterator.hasNext:()Z
        //    38: ifeq            83
        //    41: aload           7
        //    43: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    48: astore          item$iv
        //    50: aload           destination$iv
        //    52: aload           item$iv
        //    54: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //    57: astore          9
        //    59: astore          11
        //    61: iconst_0       
        //    62: istore          $i$a$-mapTo-TypeAliasExpander$checkRepeatedAnnotations$existingAnnotationFqNames$1
        //    64: aload           it
        //    66: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor.getFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    71: aload           11
        //    73: swap           
        //    74: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    79: pop            
        //    80: goto            31
        //    83: aload           destination$iv
        //    85: checkcast       Ljava/util/HashSet;
        //    88: astore_3        /* existingAnnotationFqNames */
        //    89: aload_2         /* newAnnotations */
        //    90: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotations.iterator:()Ljava/util/Iterator;
        //    95: astore          4
        //    97: aload           4
        //    99: invokeinterface java/util/Iterator.hasNext:()Z
        //   104: ifeq            147
        //   107: aload           4
        //   109: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   114: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;
        //   117: astore          annotation
        //   119: aload_3         /* existingAnnotationFqNames */
        //   120: aload           annotation
        //   122: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor.getFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   127: invokevirtual   java/util/HashSet.contains:(Ljava/lang/Object;)Z
        //   130: ifeq            97
        //   133: aload_0         /* this */
        //   134: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpander.reportStrategy:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansionReportStrategy;
        //   137: aload           annotation
        //   139: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansionReportStrategy.repeatedAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;)V
        //   144: goto            97
        //   147: return         
        //    StackMapTable: 00 04 FF 00 1F 00 08 07 00 02 00 07 01 4A 00 00 07 01 44 00 07 01 4C 00 00 F9 00 33 FF 00 0D 00 05 07 00 02 00 00 07 01 41 07 01 4C 00 00 FF 00 31 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final SimpleType combineNullability(final SimpleType $this$combineNullability, final KotlinType fromType) {
        final SimpleType nullableIfNeeded = TypeUtils.makeNullableIfNeeded($this$combineNullability, fromType.isMarkedNullable());
        Intrinsics.checkNotNullExpressionValue(nullableIfNeeded, "makeNullableIfNeeded(...)");
        return nullableIfNeeded;
    }
    
    private final SimpleType combineNullabilityAndAnnotations(final SimpleType $this$combineNullabilityAndAnnotations, final KotlinType fromType) {
        return this.combineAttributes(this.combineNullability($this$combineNullabilityAndAnnotations, fromType), fromType.getAttributes());
    }
    
    private final TypeProjection expandNonArgumentTypeProjection(final TypeProjection originalProjection, final TypeAliasExpansion typeAliasExpansion, final int recursionDepth) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //     6: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.unwrap:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/UnwrappedType;
        //     9: astore          originalType
        //    11: aload           originalType
        //    13: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    16: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/DynamicTypesKt.isDynamic:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    19: ifeq            24
        //    22: aload_1         /* originalProjection */
        //    23: areturn        
        //    24: aload           originalType
        //    26: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.asSimpleType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //    32: astore          type
        //    34: aload           type
        //    36: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    39: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinTypeKt.isError:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    42: ifne            56
        //    45: aload           type
        //    47: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //    50: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.requiresTypeAliasExpansion:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //    53: ifne            58
        //    56: aload_1         /* originalProjection */
        //    57: areturn        
        //    58: aload           type
        //    60: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //    63: astore          typeConstructor
        //    65: aload           typeConstructor
        //    67: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getDeclarationDescriptor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ClassifierDescriptor;
        //    72: astore          typeDescriptor
        //    74: aload           typeConstructor
        //    76: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    81: invokeinterface java/util/List.size:()I
        //    86: aload           type
        //    88: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //    91: invokeinterface java/util/List.size:()I
        //    96: if_icmpne       103
        //    99: iconst_1       
        //   100: goto            104
        //   103: iconst_0       
        //   104: istore          8
        //   106: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //   109: ifeq            153
        //   112: iload           8
        //   114: ifne            153
        //   117: iconst_0       
        //   118: istore          $i$a$-assert-TypeAliasExpander$expandNonArgumentTypeProjection$1
        //   120: new             Ljava/lang/StringBuilder;
        //   123: dup            
        //   124: invokespecial   java/lang/StringBuilder.<init>:()V
        //   127: ldc_w           "Unexpected malformed type: "
        //   130: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   133: aload           type
        //   135: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   138: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   141: astore          null
        //   143: new             Ljava/lang/AssertionError;
        //   146: dup            
        //   147: aload           9
        //   149: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   152: athrow         
        //   153: aload           typeDescriptor
        //   155: astore          8
        //   157: aload           8
        //   159: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   162: ifeq            169
        //   165: aload_1         /* originalProjection */
        //   166: goto            543
        //   169: aload           8
        //   171: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   174: ifeq            498
        //   177: aload_2         /* typeAliasExpansion */
        //   178: aload           typeDescriptor
        //   180: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   183: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion.isRecursion:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;)Z
        //   186: ifeq            251
        //   189: aload_0         /* this */
        //   190: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpander.reportStrategy:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansionReportStrategy;
        //   193: aload           typeDescriptor
        //   195: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   198: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansionReportStrategy.recursiveTypeAlias:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;)V
        //   203: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   206: dup            
        //   207: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   210: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind.RECURSIVE_TYPE_ALIAS:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;
        //   213: iconst_1       
        //   214: anewarray       Ljava/lang/String;
        //   217: astore          9
        //   219: aload           9
        //   221: iconst_0       
        //   222: aload           typeDescriptor
        //   224: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   227: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   232: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.toString:()Ljava/lang/String;
        //   235: aastore        
        //   236: aload           9
        //   238: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.createErrorType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;[Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorType;
        //   241: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   244: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   247: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   250: areturn        
        //   251: aload           type
        //   253: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //   256: checkcast       Ljava/lang/Iterable;
        //   259: astore          $this$mapIndexed$iv
        //   261: iconst_0       
        //   262: istore          $i$f$mapIndexed
        //   264: aload           $this$mapIndexed$iv
        //   266: astore          12
        //   268: new             Ljava/util/ArrayList;
        //   271: dup            
        //   272: aload           $this$mapIndexed$iv
        //   274: bipush          10
        //   276: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   279: invokespecial   java/util/ArrayList.<init>:(I)V
        //   282: checkcast       Ljava/util/Collection;
        //   285: astore          destination$iv$iv
        //   287: iconst_0       
        //   288: istore          $i$f$mapIndexedTo
        //   290: iconst_0       
        //   291: istore          index$iv$iv
        //   293: aload           $this$mapIndexedTo$iv$iv
        //   295: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   300: astore          16
        //   302: aload           16
        //   304: invokeinterface java/util/Iterator.hasNext:()Z
        //   309: ifeq            393
        //   312: aload           16
        //   314: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   319: astore          item$iv$iv
        //   321: aload           destination$iv$iv
        //   323: iload           index$iv$iv
        //   325: iinc            index$iv$iv, 1
        //   328: istore          18
        //   330: iload           18
        //   332: ifge            338
        //   335: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   338: iload           18
        //   340: aload           item$iv$iv
        //   342: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   345: astore          19
        //   347: istore          20
        //   349: astore          22
        //   351: iconst_0       
        //   352: istore          $i$a$-mapIndexed-TypeAliasExpander$expandNonArgumentTypeProjection$expandedArguments$1
        //   354: aload_0         /* this */
        //   355: aload           typeAliasArgument
        //   357: aload_2         /* typeAliasExpansion */
        //   358: aload           typeConstructor
        //   360: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   365: iload           i
        //   367: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   372: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   375: iload_3         /* recursionDepth */
        //   376: iconst_1       
        //   377: iadd           
        //   378: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpander.expandTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   381: aload           22
        //   383: swap           
        //   384: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   389: pop            
        //   390: goto            302
        //   393: aload           destination$iv$iv
        //   395: checkcast       Ljava/util/List;
        //   398: nop            
        //   399: astore          expandedArguments
        //   401: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion$Companion;
        //   404: aload_2         /* typeAliasExpansion */
        //   405: aload           typeDescriptor
        //   407: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;
        //   410: aload           expandedArguments
        //   412: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion$Companion.create:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeAliasDescriptor;Ljava/util/List;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion;
        //   415: astore          nestedExpansion
        //   417: aload_0         /* this */
        //   418: aload           nestedExpansion
        //   420: aload           type
        //   422: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getAttributes:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;
        //   425: aload           type
        //   427: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.isMarkedNullable:()Z
        //   430: iload_3         /* recursionDepth */
        //   431: iconst_1       
        //   432: iadd           
        //   433: iconst_0       
        //   434: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpander.expandRecursively:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;ZIZ)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   437: astore          nestedExpandedType
        //   439: aload_0         /* this */
        //   440: aload           type
        //   442: aload_2         /* typeAliasExpansion */
        //   443: iload_3         /* recursionDepth */
        //   444: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpander.substituteArguments:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   447: astore          substitutedType
        //   449: aload           nestedExpandedType
        //   451: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   454: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/DynamicTypesKt.isDynamic:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   457: ifeq            465
        //   460: aload           nestedExpandedType
        //   462: goto            472
        //   465: aload           nestedExpandedType
        //   467: aload           substitutedType
        //   469: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SpecialTypesKt.withAbbreviation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   472: astore          typeWithAbbreviation
        //   474: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   477: dup            
        //   478: aload_1         /* originalProjection */
        //   479: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   484: aload           typeWithAbbreviation
        //   486: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   489: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   492: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   495: goto            543
        //   498: aload_0         /* this */
        //   499: aload           type
        //   501: aload_2         /* typeAliasExpansion */
        //   502: iload_3         /* recursionDepth */
        //   503: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpander.substituteArguments:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   506: astore          substitutedType
        //   508: aload_0         /* this */
        //   509: aload           type
        //   511: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   514: aload           substitutedType
        //   516: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   519: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpander.checkTypeArgumentsSubstitution:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   522: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   525: dup            
        //   526: aload_1         /* originalProjection */
        //   527: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   532: aload           substitutedType
        //   534: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   537: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   540: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   543: areturn        
        //    StackMapTable: 00 0F FC 00 18 07 01 04 FF 00 1F 00 02 00 07 00 57 00 00 FF 00 01 00 06 07 00 02 07 00 57 07 00 14 01 00 07 00 74 00 00 FD 00 2C 07 01 8B 07 01 9B 40 01 30 FC 00 0F 07 01 9B FA 00 51 FF 00 32 00 11 07 00 02 07 00 57 07 00 14 01 00 07 00 74 07 01 8B 07 01 9B 00 00 00 00 00 07 01 44 00 01 07 01 4C 00 00 FF 00 23 00 13 07 00 02 07 00 57 07 00 14 01 00 07 00 74 07 01 8B 07 01 9B 00 00 00 00 00 07 01 44 00 01 07 01 4C 07 00 04 01 00 01 07 01 44 FF 00 36 00 0E 07 00 02 07 00 57 07 00 14 01 00 07 00 74 00 07 01 9B 00 00 00 00 00 07 01 44 00 00 FF 00 47 00 0D 00 07 00 57 00 00 00 00 00 00 00 00 00 07 00 74 07 00 74 00 00 FF 00 06 00 02 00 07 00 57 00 01 07 00 74 FF 00 19 00 06 07 00 02 07 00 57 07 00 14 01 00 07 00 74 00 00 FF 00 2C 00 00 00 01 07 00 57
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final SimpleType substituteArguments(final SimpleType $this$substituteArguments, final TypeAliasExpansion typeAliasExpansion, final int recursionDepth) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //     4: astore          typeConstructor
        //     6: aload_1         /* $this$substituteArguments */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType.getArguments:()Ljava/util/List;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore          $this$mapIndexed$iv
        //    15: iconst_0       
        //    16: istore          $i$f$mapIndexed
        //    18: aload           $this$mapIndexed$iv
        //    20: astore          8
        //    22: new             Ljava/util/ArrayList;
        //    25: dup            
        //    26: aload           $this$mapIndexed$iv
        //    28: bipush          10
        //    30: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    33: invokespecial   java/util/ArrayList.<init>:(I)V
        //    36: checkcast       Ljava/util/Collection;
        //    39: astore          destination$iv$iv
        //    41: iconst_0       
        //    42: istore          $i$f$mapIndexedTo
        //    44: iconst_0       
        //    45: istore          index$iv$iv
        //    47: aload           $this$mapIndexedTo$iv$iv
        //    49: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    54: astore          12
        //    56: aload           12
        //    58: invokeinterface java/util/Iterator.hasNext:()Z
        //    63: ifeq            202
        //    66: aload           12
        //    68: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    73: astore          item$iv$iv
        //    75: aload           destination$iv$iv
        //    77: iload           index$iv$iv
        //    79: iinc            index$iv$iv, 1
        //    82: istore          14
        //    84: iload           14
        //    86: ifge            92
        //    89: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //    92: iload           14
        //    94: aload           item$iv$iv
        //    96: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    99: astore          15
        //   101: istore          16
        //   103: astore          19
        //   105: iconst_0       
        //   106: istore          $i$a$-mapIndexed-TypeAliasExpander$substituteArguments$substitutedArguments$1
        //   108: aload_0         /* this */
        //   109: aload           originalArgument
        //   111: aload_2         /* typeAliasExpansion */
        //   112: aload           typeConstructor
        //   114: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   119: iload           i
        //   121: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   126: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   129: iload_3         /* recursionDepth */
        //   130: iconst_1       
        //   131: iadd           
        //   132: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpander.expandTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansion;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   135: astore          projection
        //   137: aload           projection
        //   139: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //   144: ifeq            152
        //   147: aload           projection
        //   149: goto            189
        //   152: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   155: dup            
        //   156: aload           projection
        //   158: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getProjectionKind:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;
        //   163: aload           projection
        //   165: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   170: aload           originalArgument
        //   172: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   177: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.isMarkedNullable:()Z
        //   180: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils.makeNullableIfNeeded:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   183: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/Variance;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   186: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   189: nop            
        //   190: aload           19
        //   192: swap           
        //   193: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   198: pop            
        //   199: goto            56
        //   202: aload           destination$iv$iv
        //   204: checkcast       Ljava/util/List;
        //   207: nop            
        //   208: astore          substitutedArguments
        //   210: aload_1         /* $this$substituteArguments */
        //   211: aload           substitutedArguments
        //   213: aconst_null    
        //   214: iconst_2       
        //   215: aconst_null    
        //   216: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutionKt.replace$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAttributes;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   219: areturn        
        //    StackMapTable: 00 05 FF 00 38 00 0D 07 00 02 07 00 74 07 00 14 01 07 01 8B 00 00 00 00 07 01 44 00 01 07 01 4C 00 00 FF 00 23 00 0F 07 00 02 07 00 74 07 00 14 01 07 01 8B 00 00 00 00 07 01 44 00 01 07 01 4C 07 00 04 01 00 01 07 01 44 FF 00 3B 00 14 07 00 02 07 00 74 07 00 14 01 07 01 8B 00 00 00 00 07 01 44 00 01 07 01 4C 00 00 07 00 57 00 00 07 00 57 07 01 44 00 00 FF 00 24 00 14 07 00 02 07 00 74 07 00 14 01 07 01 8B 00 00 00 00 07 01 44 00 01 07 01 4C 00 00 00 00 00 00 07 01 44 00 01 07 00 57 FF 00 0C 00 0A 00 07 00 74 00 00 00 00 00 00 00 07 01 44 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final void checkTypeArgumentsSubstitution(final KotlinType unsubstitutedType, final KotlinType substitutedType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.create:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //     4: dup            
        //     5: ldc_w           "create(...)"
        //     8: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    11: astore_3        /* typeSubstitutor */
        //    12: aload_2         /* substitutedType */
        //    13: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //    16: checkcast       Ljava/lang/Iterable;
        //    19: astore          $this$forEachIndexed$iv
        //    21: iconst_0       
        //    22: istore          $i$f$forEachIndexed
        //    24: iconst_0       
        //    25: istore          index$iv
        //    27: aload           $this$forEachIndexed$iv
        //    29: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    34: astore          7
        //    36: aload           7
        //    38: invokeinterface java/util/Iterator.hasNext:()Z
        //    43: ifeq            205
        //    46: aload           7
        //    48: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    53: astore          item$iv
        //    55: iload           index$iv
        //    57: iinc            index$iv, 1
        //    60: istore          9
        //    62: iload           9
        //    64: ifge            70
        //    67: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //    70: iload           9
        //    72: aload           item$iv
        //    74: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //    77: astore          10
        //    79: istore          i
        //    81: iconst_0       
        //    82: istore          $i$a$-forEachIndexed-TypeAliasExpander$checkTypeArgumentsSubstitution$1
        //    84: aload           substitutedArgument
        //    86: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.isStarProjection:()Z
        //    91: ifne            200
        //    94: aload           substitutedArgument
        //    96: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   101: dup            
        //   102: ldc             "getType(...)"
        //   104: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   107: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.containsTypeAliasParameters:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Z
        //   110: ifne            200
        //   113: aload_1         /* unsubstitutedType */
        //   114: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getArguments:()Ljava/util/List;
        //   117: iload           i
        //   119: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   124: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   127: astore          unsubstitutedArgument
        //   129: aload_1         /* unsubstitutedType */
        //   130: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType.getConstructor:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;
        //   133: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //   138: iload           i
        //   140: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   145: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   148: astore          typeParameter
        //   150: aload_0         /* this */
        //   151: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpander.shouldCheckBounds:Z
        //   154: ifeq            200
        //   157: aload_0         /* this */
        //   158: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpander.reportStrategy:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansionReportStrategy;
        //   161: aload_3         /* typeSubstitutor */
        //   162: aload           unsubstitutedArgument
        //   164: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   169: dup            
        //   170: ldc             "getType(...)"
        //   172: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   175: aload           substitutedArgument
        //   177: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection.getType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   182: dup            
        //   183: ldc             "getType(...)"
        //   185: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   188: aload           typeParameter
        //   190: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   193: aload           typeParameter
        //   195: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeAliasExpansionReportStrategy.boundsViolationInSubstitution:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)V
        //   200: nop            
        //   201: nop            
        //   202: goto            36
        //   205: nop            
        //   206: return         
        //    StackMapTable: 00 04 FF 00 24 00 08 07 00 02 07 00 52 00 07 01 FE 00 00 01 07 01 4C 00 00 FD 00 21 07 00 04 01 F9 00 81 FF 00 04 00 00 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        Companion = new Companion(null);
        NON_REPORTING = new TypeAliasExpander(TypeAliasExpansionReportStrategy.DO_NOTHING.INSTANCE, false);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        private final void assertRecursionDepth(final int recursionDepth, final TypeAliasDescriptor typeAliasDescriptor) {
            if (recursionDepth > 100) {
                throw new AssertionError((Object)("Too deep recursion while expanding type alias " + typeAliasDescriptor.getName()));
            }
        }
    }
}
