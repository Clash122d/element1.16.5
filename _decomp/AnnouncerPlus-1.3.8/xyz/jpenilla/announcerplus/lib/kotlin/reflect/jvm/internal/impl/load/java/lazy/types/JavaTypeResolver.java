// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeParameterErasureOptions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.ErasureProjectionComputer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nJavaTypeResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaTypeResolver.kt\norg/jetbrains/kotlin/load/java/lazy/types/JavaTypeResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 coreLib.kt\norg/jetbrains/kotlin/utils/CoreLibKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,321:1\n1#2:322\n19#3:323\n1557#4:324\n1628#4,3:325\n1557#4:328\n1628#4,3:329\n1557#4:332\n1628#4,3:333\n*S KotlinDebug\n*F\n+ 1 JavaTypeResolver.kt\norg/jetbrains/kotlin/load/java/lazy/types/JavaTypeResolver\n*L\n144#1:323\n205#1:324\n205#1:325,3\n263#1:328\n263#1:329,3\n267#1:332\n267#1:333,3\n*E\n" })
public final class JavaTypeResolver
{
    @NotNull
    private final LazyJavaResolverContext c;
    @NotNull
    private final TypeParameterResolver typeParameterResolver;
    @NotNull
    private final RawProjectionComputer projectionComputer;
    @NotNull
    private final TypeParameterUpperBoundEraser typeParameterUpperBoundEraser;
    
    public JavaTypeResolver(@NotNull final LazyJavaResolverContext c, @NotNull final TypeParameterResolver typeParameterResolver) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        this.c = c;
        this.typeParameterResolver = typeParameterResolver;
        this.projectionComputer = new RawProjectionComputer();
        this.typeParameterUpperBoundEraser = new TypeParameterUpperBoundEraser(this.projectionComputer, null, 2, null);
    }
    
    @NotNull
    public final KotlinType transformJavaType(@Nullable final JavaType javaType, @NotNull final JavaTypeAttributes attr) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        KotlinType kotlinType;
        if (javaType instanceof JavaPrimitiveType) {
            final PrimitiveType primitiveType = ((JavaPrimitiveType)javaType).getType();
            final SimpleType object = (primitiveType != null) ? this.c.getModule().getBuiltIns().getPrimitiveKotlinType(primitiveType) : this.c.getModule().getBuiltIns().getUnitType();
            Intrinsics.checkNotNull(object);
            kotlinType = object;
        }
        else if (javaType instanceof JavaClassifierType) {
            kotlinType = this.transformJavaClassifierType((JavaClassifierType)javaType, attr);
        }
        else if (javaType instanceof JavaArrayType) {
            kotlinType = transformArrayType$default(this, (JavaArrayType)javaType, attr, false, 4, null);
        }
        else if (javaType instanceof JavaWildcardType) {
            final JavaType bound = ((JavaWildcardType)javaType).getBound();
            if (bound != null) {
                final JavaType it = bound;
                final int n = 0;
                if ((kotlinType = this.transformJavaType(it, attr)) != null) {
                    return kotlinType;
                }
            }
            final SimpleType defaultBound = this.c.getModule().getBuiltIns().getDefaultBound();
            Intrinsics.checkNotNullExpressionValue(defaultBound, "getDefaultBound(...)");
            kotlinType = defaultBound;
        }
        else {
            if (javaType != null) {
                throw new UnsupportedOperationException("Unsupported type: " + javaType);
            }
            final SimpleType defaultBound2 = this.c.getModule().getBuiltIns().getDefaultBound();
            Intrinsics.checkNotNullExpressionValue(defaultBound2, "getDefaultBound(...)");
            kotlinType = defaultBound2;
        }
        return kotlinType;
    }
    
    @NotNull
    public final KotlinType transformArrayType(@NotNull final JavaArrayType arrayType, @NotNull final JavaTypeAttributes attr, final boolean isVararg) {
        Intrinsics.checkNotNullParameter(arrayType, "arrayType");
        Intrinsics.checkNotNullParameter(attr, "attr");
        final JavaType javaComponentType = arrayType.getComponentType();
        final JavaPrimitiveType javaPrimitiveType = (javaComponentType instanceof JavaPrimitiveType) ? ((JavaPrimitiveType)javaComponentType) : null;
        final PrimitiveType primitiveType = (javaPrimitiveType != null) ? javaPrimitiveType.getType() : null;
        final LazyJavaAnnotations annotations = new LazyJavaAnnotations(this.c, arrayType, true);
        if (primitiveType != null) {
            final SimpleType it = this.c.getModule().getBuiltIns().getPrimitiveArrayKotlinType(primitiveType);
            final int n = 0;
            Intrinsics.checkNotNull(it);
            final KotlinType replaceAnnotations = TypeUtilsKt.replaceAnnotations(it, new CompositeAnnotations(new Annotations[] { it.getAnnotations(), annotations }));
            Intrinsics.checkNotNull(replaceAnnotations, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            final SimpleType kotlinType = (SimpleType)replaceAnnotations;
            return attr.isForAnnotationParameter() ? kotlinType : ((KotlinType)KotlinTypeFactory.flexibleType(kotlinType, kotlinType.makeNullableAsSpecified(true)));
        }
        final KotlinType componentType = this.transformJavaType(javaComponentType, JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, attr.isForAnnotationParameter(), false, null, 6, null));
        if (attr.isForAnnotationParameter()) {
            final Variance projectionKind = isVararg ? Variance.OUT_VARIANCE : Variance.INVARIANT;
            final SimpleType arrayType2 = this.c.getModule().getBuiltIns().getArrayType(projectionKind, componentType, annotations);
            Intrinsics.checkNotNullExpressionValue(arrayType2, "getArrayType(...)");
            return arrayType2;
        }
        final SimpleType arrayType3 = this.c.getModule().getBuiltIns().getArrayType(Variance.INVARIANT, componentType, annotations);
        Intrinsics.checkNotNullExpressionValue(arrayType3, "getArrayType(...)");
        return KotlinTypeFactory.flexibleType(arrayType3, this.c.getModule().getBuiltIns().getArrayType(Variance.OUT_VARIANCE, componentType, annotations).makeNullableAsSpecified(true));
    }
    
    public static /* synthetic */ KotlinType transformArrayType$default(final JavaTypeResolver javaTypeResolver, final JavaArrayType arrayType, final JavaTypeAttributes attr, boolean isVararg, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            isVararg = false;
        }
        return javaTypeResolver.transformArrayType(arrayType, attr, isVararg);
    }
    
    private final KotlinType transformJavaClassifierType(final JavaClassifierType javaType, final JavaTypeAttributes attr) {
        final boolean useFlexible = !attr.isForAnnotationParameter() && attr.getHowThisTypeIsUsed() != TypeUsage.SUPERTYPE;
        final boolean isRaw = javaType.isRaw();
        if (!isRaw && !useFlexible) {
            final SimpleType computeSimpleJavaClassifierType = this.computeSimpleJavaClassifierType(javaType, attr, null);
            return (computeSimpleJavaClassifierType != null) ? computeSimpleJavaClassifierType : ((KotlinType)transformJavaClassifierType$errorType(javaType));
        }
        final SimpleType computeSimpleJavaClassifierType2 = this.computeSimpleJavaClassifierType(javaType, attr.withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
        if (computeSimpleJavaClassifierType2 == null) {
            return transformJavaClassifierType$errorType(javaType);
        }
        final SimpleType lower = computeSimpleJavaClassifierType2;
        final SimpleType computeSimpleJavaClassifierType3 = this.computeSimpleJavaClassifierType(javaType, attr.withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), lower);
        if (computeSimpleJavaClassifierType3 == null) {
            return transformJavaClassifierType$errorType(javaType);
        }
        final SimpleType upper = computeSimpleJavaClassifierType3;
        return isRaw ? new RawTypeImpl(lower, upper) : ((KotlinType)KotlinTypeFactory.flexibleType(lower, upper));
    }
    
    private final SimpleType computeSimpleJavaClassifierType(final JavaClassifierType javaType, final JavaTypeAttributes attr, final SimpleType lowerResult) {
        TypeAttributes typeAttributes;
        if (lowerResult == null || (typeAttributes = lowerResult.getAttributes()) == null) {
            typeAttributes = TypeAttributesKt.toDefaultAttributes(new LazyJavaAnnotations(this.c, javaType, false, 4, null));
        }
        final TypeAttributes attributes = typeAttributes;
        final TypeConstructor computeTypeConstructor = this.computeTypeConstructor(javaType, attr);
        if (computeTypeConstructor == null) {
            return null;
        }
        final TypeConstructor constructor = computeTypeConstructor;
        final boolean isNullable = this.isNullable(attr);
        if (Intrinsics.areEqual((lowerResult != null) ? lowerResult.getConstructor() : null, constructor) && !javaType.isRaw() && isNullable) {
            return lowerResult.makeNullableAsSpecified(true);
        }
        final List arguments = this.computeArguments(javaType, attr, constructor);
        return KotlinTypeFactory.simpleType$default(attributes, constructor, arguments, isNullable, null, 16, null);
    }
    
    private final TypeConstructor computeTypeConstructor(final JavaClassifierType javaType, final JavaTypeAttributes attr) {
        final JavaClassifier classifier2 = javaType.getClassifier();
        if (classifier2 == null) {
            return this.createNotFoundClass(javaType);
        }
        final JavaClassifier javaClassifier;
        final JavaClassifier classifier = javaClassifier = classifier2;
        TypeConstructor typeConstructor;
        if (javaClassifier instanceof JavaClass) {
            final Object $this$sure$iv = ((JavaClass)classifier).getFqName();
            final int $i$f$sure = 0;
            final Object o = $this$sure$iv;
            if (o == null) {
                final int n = 0;
                throw new AssertionError((Object)("Class type should have a FQ name: " + classifier));
            }
            final FqName fqName = (FqName)o;
            ClassDescriptor classDescriptor;
            if ((classDescriptor = this.mapKotlinClass(javaType, attr, fqName)) == null) {
                classDescriptor = this.c.getComponents().getModuleClassResolver().resolveClass((JavaClass)classifier);
            }
            final ClassDescriptor classDescriptor2;
            final ClassDescriptor classData = classDescriptor2 = classDescriptor;
            if (classDescriptor2 == null || (typeConstructor = classDescriptor2.getTypeConstructor()) == null) {
                typeConstructor = this.createNotFoundClass(javaType);
            }
        }
        else {
            if (!(javaClassifier instanceof JavaTypeParameter)) {
                throw new IllegalStateException("Unknown classifier kind: " + classifier);
            }
            final TypeParameterDescriptor resolveTypeParameter = this.typeParameterResolver.resolveTypeParameter((JavaTypeParameter)classifier);
            typeConstructor = ((resolveTypeParameter != null) ? resolveTypeParameter.getTypeConstructor() : null);
        }
        return typeConstructor;
    }
    
    private final TypeConstructor createNotFoundClass(final JavaClassifierType javaType) {
        final ClassId classId = ClassId.Companion.topLevel(new FqName(javaType.getClassifierQualifiedName()));
        final TypeConstructor typeConstructor = this.c.getComponents().getDeserializedDescriptorResolver().getComponents().getNotFoundClasses().getClass(classId, CollectionsKt__CollectionsJVMKt.listOf(0)).getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(typeConstructor, "getTypeConstructor(...)");
        return typeConstructor;
    }
    
    private final ClassDescriptor mapKotlinClass(final JavaClassifierType javaType, final JavaTypeAttributes attr, final FqName fqName) {
        if (attr.isForAnnotationParameter() && Intrinsics.areEqual(fqName, JavaTypeResolverKt.access$getJAVA_LANG_CLASS_FQ_NAME$p())) {
            return this.c.getComponents().getReflectionTypes().getKClass();
        }
        final JavaToKotlinClassMapper javaToKotlin = JavaToKotlinClassMapper.INSTANCE;
        final ClassDescriptor mapJavaToKotlin$default = JavaToKotlinClassMapper.mapJavaToKotlin$default(javaToKotlin, fqName, this.c.getModule().getBuiltIns(), null, 4, null);
        if (mapJavaToKotlin$default == null) {
            return null;
        }
        final ClassDescriptor kotlinDescriptor = mapJavaToKotlin$default;
        if (javaToKotlin.isReadOnly(kotlinDescriptor) && (attr.getFlexibility() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || attr.getHowThisTypeIsUsed() == TypeUsage.SUPERTYPE || this.argumentsMakeSenseOnlyForMutableContainer(javaType, kotlinDescriptor))) {
            return javaToKotlin.convertReadOnlyToMutable(kotlinDescriptor);
        }
        return kotlinDescriptor;
    }
    
    private final boolean argumentsMakeSenseOnlyForMutableContainer(final JavaClassifierType $this$argumentsMakeSenseOnlyForMutableContainer, final ClassDescriptor readOnlyContainer) {
        if (!JavaTypesKt.isSuperWildcard(CollectionsKt___CollectionsKt.lastOrNull((List<? extends JavaType>)$this$argumentsMakeSenseOnlyForMutableContainer.getTypeArguments()))) {
            return false;
        }
        final List<TypeParameterDescriptor> parameters = JavaToKotlinClassMapper.INSTANCE.convertReadOnlyToMutable(readOnlyContainer).getTypeConstructor().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        final TypeParameterDescriptor typeParameterDescriptor = CollectionsKt___CollectionsKt.lastOrNull((List<? extends TypeParameterDescriptor>)parameters);
        if (typeParameterDescriptor != null) {
            final Variance variance = typeParameterDescriptor.getVariance();
            if (variance != null) {
                final Variance mutableLastParameterVariance = variance;
                return mutableLastParameterVariance != Variance.OUT_VARIANCE;
            }
        }
        return false;
    }
    
    private final List<TypeProjection> computeRawTypeArguments(final JavaClassifierType javaType, final List<? extends TypeParameterDescriptor> typeParameters, final TypeConstructor constructor, final JavaTypeAttributes attr) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: astore          $this$map$iv
        //     6: iconst_0       
        //     7: istore          $i$f$map
        //     9: aload           $this$map$iv
        //    11: astore          7
        //    13: new             Ljava/util/ArrayList;
        //    16: dup            
        //    17: aload           $this$map$iv
        //    19: bipush          10
        //    21: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    24: invokespecial   java/util/ArrayList.<init>:(I)V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapTo
        //    35: aload           $this$mapTo$iv$iv
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          10
        //    44: aload           10
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            199
        //    54: aload           10
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          item$iv$iv
        //    63: aload           destination$iv$iv
        //    65: aload           item$iv$iv
        //    67: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //    70: astore          12
        //    72: astore          15
        //    74: iconst_0       
        //    75: istore          $i$a$-map-JavaTypeResolver$computeRawTypeArguments$1
        //    77: aload           parameter
        //    79: aconst_null    
        //    80: aload           attr
        //    82: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes.getVisitedTypeParameters:()Ljava/util/Set;
        //    85: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/typeUtil/TypeUtilsKt.hasTypeParameterRecursiveBounds:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Ljava/util/Set;)Z
        //    88: ifeq            104
        //    91: aload           parameter
        //    93: aload           attr
        //    95: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;
        //    98: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUtils.makeStarProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   101: goto            187
        //   104: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/LazyWrappedType;
        //   107: dup            
        //   108: aload_0         /* this */
        //   109: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.c:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext;
        //   112: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/LazyJavaResolverContext.getStorageManager:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;
        //   115: aload_0         /* this */
        //   116: aload           parameter
        //   118: aload           attr
        //   120: aload_3         /* constructor */
        //   121: aload_1         /* javaType */
        //   122: astore          16
        //   124: astore          17
        //   126: astore          18
        //   128: astore          19
        //   130: astore          20
        //   132: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver$$Lambda$0;
        //   135: dup            
        //   136: aload           20
        //   138: aload           19
        //   140: aload           18
        //   142: aload           17
        //   144: aload           16
        //   146: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver$$Lambda$0.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;)V
        //   149: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/LazyWrappedType.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/storage/StorageManager;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;)V
        //   152: astore          erasedUpperBound
        //   154: aload_0         /* this */
        //   155: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.projectionComputer:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawProjectionComputer;
        //   158: aload           parameter
        //   160: aload           attr
        //   162: aload_1         /* javaType */
        //   163: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType.isRaw:()Z
        //   168: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes.markIsRaw:(Z)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //   171: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;
        //   174: aload_0         /* this */
        //   175: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.typeParameterUpperBoundEraser:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterUpperBoundEraser;
        //   178: aload           erasedUpperBound
        //   180: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   183: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/RawProjectionComputer.computeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/ErasureTypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeParameterUpperBoundEraser;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   186: nop            
        //   187: aload           15
        //   189: swap           
        //   190: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   195: pop            
        //   196: goto            44
        //   199: aload           destination$iv$iv
        //   201: checkcast       Ljava/util/List;
        //   204: nop            
        //   205: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;>;
        //    StackMapTable: 00 04 FF 00 2C 00 0B 07 00 02 07 00 6A 00 07 01 3B 07 00 68 00 00 00 07 02 26 00 07 02 2C 00 00 FF 00 3B 00 10 07 00 02 07 00 6A 00 07 01 3B 07 00 68 00 00 00 07 02 26 00 07 02 2C 00 07 01 91 00 00 07 02 26 00 00 FF 00 52 00 10 07 00 02 07 00 6A 00 07 01 3B 07 00 68 00 00 00 07 02 26 00 07 02 2C 00 00 00 00 07 02 26 00 01 07 02 5B FF 00 0B 00 09 00 00 00 00 00 00 00 00 07 02 26 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final List<TypeProjection> computeArguments(final JavaClassifierType javaType, final JavaTypeAttributes attr, final TypeConstructor constructor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType.isRaw:()Z
        //     6: istore          isRaw
        //     8: iload           isRaw
        //    10: ifne            59
        //    13: aload_1         /* javaType */
        //    14: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType.getTypeArguments:()Ljava/util/List;
        //    19: invokeinterface java/util/List.isEmpty:()Z
        //    24: ifeq            63
        //    27: aload_3         /* constructor */
        //    28: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    33: dup            
        //    34: ldc_w           "getParameters(...)"
        //    37: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    40: checkcast       Ljava/util/Collection;
        //    43: invokeinterface java/util/Collection.isEmpty:()Z
        //    48: ifne            55
        //    51: iconst_1       
        //    52: goto            56
        //    55: iconst_0       
        //    56: ifeq            63
        //    59: iconst_1       
        //    60: goto            64
        //    63: iconst_0       
        //    64: istore          eraseTypeParameters
        //    66: aload_3         /* constructor */
        //    67: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor.getParameters:()Ljava/util/List;
        //    72: dup            
        //    73: ldc_w           "getParameters(...)"
        //    76: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    79: astore          typeParameters
        //    81: iload           eraseTypeParameters
        //    83: ifeq            96
        //    86: aload_0         /* this */
        //    87: aload_1         /* javaType */
        //    88: aload           typeParameters
        //    90: aload_3         /* constructor */
        //    91: aload_2         /* attr */
        //    92: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.computeRawTypeArguments:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;)Ljava/util/List;
        //    95: areturn        
        //    96: aload           typeParameters
        //    98: invokeinterface java/util/List.size:()I
        //   103: aload_1         /* javaType */
        //   104: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType.getTypeArguments:()Ljava/util/List;
        //   109: invokeinterface java/util/List.size:()I
        //   114: if_icmpeq       258
        //   117: aload           typeParameters
        //   119: checkcast       Ljava/lang/Iterable;
        //   122: astore          $this$map$iv
        //   124: iconst_0       
        //   125: istore          $i$f$map
        //   127: aload           $this$map$iv
        //   129: astore          9
        //   131: new             Ljava/util/ArrayList;
        //   134: dup            
        //   135: aload           $this$map$iv
        //   137: bipush          10
        //   139: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   142: invokespecial   java/util/ArrayList.<init>:(I)V
        //   145: checkcast       Ljava/util/Collection;
        //   148: astore          destination$iv$iv
        //   150: iconst_0       
        //   151: istore          $i$f$mapTo
        //   153: aload           $this$mapTo$iv$iv
        //   155: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   160: astore          12
        //   162: aload           12
        //   164: invokeinterface java/util/Iterator.hasNext:()Z
        //   169: ifeq            245
        //   172: aload           12
        //   174: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   179: astore          item$iv$iv
        //   181: aload           destination$iv$iv
        //   183: aload           item$iv$iv
        //   185: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   188: astore          14
        //   190: astore          20
        //   192: iconst_0       
        //   193: istore          $i$a$-map-JavaTypeResolver$computeArguments$1
        //   195: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl;
        //   198: dup            
        //   199: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;
        //   202: iconst_1       
        //   203: anewarray       Ljava/lang/String;
        //   206: astore          16
        //   208: aload           16
        //   210: iconst_0       
        //   211: aload           p
        //   213: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   218: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   221: aastore        
        //   222: aload           16
        //   224: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorUtils.createErrorType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorTypeKind;[Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/error/ErrorType;
        //   227: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   230: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   233: aload           20
        //   235: swap           
        //   236: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   241: pop            
        //   242: goto            162
        //   245: aload           destination$iv$iv
        //   247: checkcast       Ljava/util/List;
        //   250: nop            
        //   251: checkcast       Ljava/lang/Iterable;
        //   254: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   257: areturn        
        //   258: aload_1         /* javaType */
        //   259: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType.getTypeArguments:()Ljava/util/List;
        //   264: checkcast       Ljava/lang/Iterable;
        //   267: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.withIndex:(Ljava/lang/Iterable;)Ljava/lang/Iterable;
        //   270: astore          $this$map$iv
        //   272: iconst_0       
        //   273: istore          $i$f$map
        //   275: aload           $this$map$iv
        //   277: astore          9
        //   279: new             Ljava/util/ArrayList;
        //   282: dup            
        //   283: aload           $this$map$iv
        //   285: bipush          10
        //   287: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   290: invokespecial   java/util/ArrayList.<init>:(I)V
        //   293: checkcast       Ljava/util/Collection;
        //   296: astore          destination$iv$iv
        //   298: iconst_0       
        //   299: istore          $i$f$mapTo
        //   301: aload           $this$mapTo$iv$iv
        //   303: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   308: astore          12
        //   310: aload           12
        //   312: invokeinterface java/util/Iterator.hasNext:()Z
        //   317: ifeq            493
        //   320: aload           12
        //   322: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   327: astore          item$iv$iv
        //   329: aload           destination$iv$iv
        //   331: aload           item$iv$iv
        //   333: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue;
        //   336: astore          14
        //   338: astore          20
        //   340: iconst_0       
        //   341: istore          $i$a$-map-JavaTypeResolver$computeArguments$2
        //   343: aload           indexedArgument
        //   345: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue.component1:()I
        //   348: istore          i
        //   350: aload           indexedArgument
        //   352: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/collections/IndexedValue.component2:()Ljava/lang/Object;
        //   355: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;
        //   358: astore          javaTypeArgument
        //   360: iload           i
        //   362: aload           typeParameters
        //   364: invokeinterface java/util/List.size:()I
        //   369: if_icmpge       376
        //   372: iconst_1       
        //   373: goto            377
        //   376: iconst_0       
        //   377: istore          18
        //   379: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/_Assertions.ENABLED:Z
        //   382: ifeq            442
        //   385: iload           18
        //   387: ifne            442
        //   390: iconst_0       
        //   391: istore          $i$a$-assert-JavaTypeResolver$computeArguments$2$1
        //   393: new             Ljava/lang/StringBuilder;
        //   396: dup            
        //   397: invokespecial   java/lang/StringBuilder.<init>:()V
        //   400: ldc_w           "Argument index should be less then type parameters count, but "
        //   403: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   406: iload           i
        //   408: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   411: ldc_w           " > "
        //   414: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   417: aload           typeParameters
        //   419: invokeinterface java/util/List.size:()I
        //   424: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   427: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   430: astore          null
        //   432: new             Ljava/lang/AssertionError;
        //   435: dup            
        //   436: aload           19
        //   438: invokespecial   java/lang/AssertionError.<init>:(Ljava/lang/Object;)V
        //   441: athrow         
        //   442: aload           typeParameters
        //   444: iload           i
        //   446: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   451: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;
        //   454: astore          parameter
        //   456: aload_0         /* this */
        //   457: aload           javaTypeArgument
        //   459: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage.COMMON:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage;
        //   462: iconst_0       
        //   463: iconst_0       
        //   464: aconst_null    
        //   465: bipush          7
        //   467: aconst_null    
        //   468: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributesKt.toAttributes$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeUsage;ZZLxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;
        //   471: aload           parameter
        //   473: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   476: aload           parameter
        //   478: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeResolver.transformToTypeProjection:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/TypeParameterDescriptor;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;
        //   481: aload           20
        //   483: swap           
        //   484: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   489: pop            
        //   490: goto            310
        //   493: aload           destination$iv$iv
        //   495: checkcast       Ljava/util/List;
        //   498: nop            
        //   499: checkcast       Ljava/lang/Iterable;
        //   502: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   505: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/types/JavaTypeAttributes;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeConstructor;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/TypeProjection;>;
        //    StackMapTable: 00 0E 37 40 01 02 03 40 01 FF 00 1F 00 07 07 00 02 07 00 6A 00 00 00 00 07 02 61 00 00 FF 00 41 00 0D 00 00 00 00 00 00 00 00 00 00 07 02 26 00 07 02 2C 00 00 F9 00 52 FF 00 0C 00 07 07 00 02 07 00 6A 00 00 00 00 07 02 61 00 00 FF 00 33 00 0D 07 00 02 00 00 00 00 00 07 02 61 00 00 00 07 02 26 00 07 02 2C 00 00 FF 00 41 00 15 07 00 02 00 00 00 00 00 07 02 61 00 00 00 07 02 26 00 07 02 2C 00 00 00 01 07 00 66 00 00 07 02 26 00 00 40 01 FB 00 40 FF 00 32 00 0B 00 00 00 00 00 00 00 00 00 00 07 02 26 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final TypeProjection transformToTypeProjection(final JavaType javaType, final JavaTypeAttributes attr, final TypeParameterDescriptor typeParameter) {
        TypeProjection typeProjection;
        if (javaType instanceof JavaWildcardType) {
            final JavaType bound = ((JavaWildcardType)javaType).getBound();
            final Variance projectionKind = ((JavaWildcardType)javaType).isExtends() ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
            if (bound == null || this.isConflictingArgumentFor(projectionKind, typeParameter)) {
                Intrinsics.checkNotNullExpressionValue(typeProjection = TypeUtils.makeStarProjection(typeParameter, attr), "makeStarProjection(...)");
            }
            else {
                final AnnotationDescriptor nullabilityAnnotationOnWildcard = UtilsKt.extractNullabilityAnnotationOnBoundedWildcard(this.c, (JavaWildcardType)javaType);
                final KotlinType it = this.transformJavaType(bound, JavaTypeAttributesKt.toAttributes$default(TypeUsage.COMMON, false, false, null, 7, null));
                final int n = 0;
                final KotlinType transformedJavaType = (nullabilityAnnotationOnWildcard != null) ? TypeUtilsKt.replaceAnnotations(it, Annotations.Companion.create(CollectionsKt___CollectionsKt.plus(it.getAnnotations(), nullabilityAnnotationOnWildcard))) : it;
                typeProjection = TypeUtilsKt.createProjection(transformedJavaType, projectionKind, typeParameter);
            }
        }
        else {
            typeProjection = new TypeProjectionImpl(Variance.INVARIANT, this.transformJavaType(javaType, attr));
        }
        return typeProjection;
    }
    
    private final boolean isConflictingArgumentFor(final Variance $this$isConflictingArgumentFor, final TypeParameterDescriptor typeParameter) {
        return typeParameter.getVariance() != Variance.INVARIANT && $this$isConflictingArgumentFor != typeParameter.getVariance();
    }
    
    private final boolean isNullable(final JavaTypeAttributes $this$isNullable) {
        return $this$isNullable.getFlexibility() != JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND && !$this$isNullable.isForAnnotationParameter() && $this$isNullable.getHowThisTypeIsUsed() != TypeUsage.SUPERTYPE;
    }
    
    private static final ErrorType transformJavaClassifierType$errorType(final JavaClassifierType $javaType) {
        return ErrorUtils.createErrorType(ErrorTypeKind.UNRESOLVED_JAVA_CLASS, $javaType.getPresentableText());
    }
    
    private static final KotlinType computeRawTypeArguments$lambda$4$lambda$3(final JavaTypeResolver this$0, final TypeParameterDescriptor $parameter, final JavaTypeAttributes $attr, final TypeConstructor $constructor, final JavaClassifierType $javaType) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($parameter, "$parameter");
        Intrinsics.checkNotNullParameter($attr, "$attr");
        Intrinsics.checkNotNullParameter($constructor, "$constructor");
        Intrinsics.checkNotNullParameter($javaType, "$javaType");
        final TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = this$0.typeParameterUpperBoundEraser;
        final ClassifierDescriptor declarationDescriptor = $constructor.getDeclarationDescriptor();
        return typeParameterUpperBoundEraser.getErasedUpperBound($parameter, $attr.withDefaultType((declarationDescriptor != null) ? declarationDescriptor.getDefaultType() : null).markIsRaw($javaType.isRaw()));
    }
}
