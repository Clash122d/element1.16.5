// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.ExpandedTypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.Variance;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\ndescriptorBasedTypeSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 descriptorBasedTypeSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/DescriptorBasedTypeSignatureMappingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1#2:199\n*E\n" })
public final class DescriptorBasedTypeSignatureMappingKt
{
    @NotNull
    public static final <T> T mapType(@NotNull final KotlinType kotlinType, @NotNull final JvmTypeFactory<T> factory, @NotNull final TypeMappingMode mode, @NotNull final TypeMappingConfiguration<? extends T> typeMappingConfiguration, @Nullable final JvmDescriptorTypeWriter<T> descriptorTypeWriter, @NotNull final Function3<? super KotlinType, ? super T, ? super TypeMappingMode, Unit> writeGenericType) {
        Intrinsics.checkNotNullParameter(kotlinType, "xyz.jpenilla.announcerplus.lib.kotlinType");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        Intrinsics.checkNotNullParameter(writeGenericType, "writeGenericType");
        final KotlinType preprocessType = typeMappingConfiguration.preprocessType(kotlinType);
        if (preprocessType != null) {
            final KotlinType newType = preprocessType;
            final int n = 0;
            return (T)mapType(newType, (JvmTypeFactory<Object>)factory, mode, typeMappingConfiguration, descriptorTypeWriter, (Function3<? super KotlinType, ? super Object, ? super TypeMappingMode, Unit>)writeGenericType);
        }
        if (FunctionTypesKt.isSuspendFunctionType(kotlinType)) {
            return (T)mapType(SuspendFunctionTypesKt.transformSuspendFunctionToRuntimeFunctionType(kotlinType), (JvmTypeFactory<Object>)factory, mode, typeMappingConfiguration, descriptorTypeWriter, (Function3<? super KotlinType, ? super Object, ? super TypeMappingMode, Unit>)writeGenericType);
        }
        final SimpleClassicTypeSystemContext $this$mapType_u24lambda_u241 = SimpleClassicTypeSystemContext.INSTANCE;
        final int n2 = 0;
        final Object mapBuiltInType = TypeSignatureMappingKt.mapBuiltInType($this$mapType_u24lambda_u241, kotlinType, factory, mode);
        if (mapBuiltInType != null) {
            final Object builtInType = mapBuiltInType;
            final int n3 = 0;
            final Object jvmType = TypeSignatureMappingKt.boxTypeIfNeeded((JvmTypeFactory<Object>)factory, builtInType, mode.getNeedPrimitiveBoxing());
            writeGenericType.invoke(kotlinType, jvmType, mode);
            return (T)jvmType;
        }
        final TypeConstructor constructor = kotlinType.getConstructor();
        if (constructor instanceof IntersectionTypeConstructor) {
            KotlinType kotlinType2;
            if ((kotlinType2 = ((IntersectionTypeConstructor)constructor).getAlternativeType()) == null) {
                kotlinType2 = typeMappingConfiguration.commonSupertype(((IntersectionTypeConstructor)constructor).getSupertypes());
            }
            final KotlinType intersectionType = kotlinType2;
            return (T)mapType(TypeUtilsKt.replaceArgumentsWithStarProjections(intersectionType), (JvmTypeFactory<Object>)factory, mode, typeMappingConfiguration, descriptorTypeWriter, (Function3<? super KotlinType, ? super Object, ? super TypeMappingMode, Unit>)writeGenericType);
        }
        final ClassifierDescriptor declarationDescriptor = constructor.getDeclarationDescriptor();
        if (declarationDescriptor == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        final ClassifierDescriptor descriptor = declarationDescriptor;
        if (ErrorUtils.isError(descriptor)) {
            final Object jvmType2 = factory.createObjectType("error/NonExistentClass");
            typeMappingConfiguration.processErrorType(kotlinType, (ClassDescriptor)descriptor);
            if (descriptorTypeWriter != null) {
                descriptorTypeWriter.writeClass(jvmType2);
            }
            return (T)jvmType2;
        }
        if (descriptor instanceof ClassDescriptor && KotlinBuiltIns.isArray(kotlinType)) {
            if (kotlinType.getArguments().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            final TypeProjection memberProjection = kotlinType.getArguments().get(0);
            final KotlinType type2 = memberProjection.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            final KotlinType memberType = type2;
            Object arrayElementType = null;
            if (memberProjection.getProjectionKind() == Variance.IN_VARIANCE) {
                arrayElementType = factory.createObjectType("java/lang/Object");
                if (descriptorTypeWriter != null) {
                    final JvmDescriptorTypeWriter $this$mapType_u24lambda_u242 = descriptorTypeWriter;
                    final int n4 = 0;
                    $this$mapType_u24lambda_u242.writeArrayType();
                    $this$mapType_u24lambda_u242.writeClass(arrayElementType);
                    $this$mapType_u24lambda_u242.writeArrayEnd();
                }
            }
            else {
                if (descriptorTypeWriter != null) {
                    descriptorTypeWriter.writeArrayType();
                }
                final KotlinType kotlinType3 = memberType;
                final Variance projectionKind = memberProjection.getProjectionKind();
                Intrinsics.checkNotNullExpressionValue(projectionKind, "getProjectionKind(...)");
                arrayElementType = mapType(kotlinType3, (JvmTypeFactory<Object>)factory, mode.toGenericArgumentMode(projectionKind, true), typeMappingConfiguration, descriptorTypeWriter, (Function3<? super KotlinType, ? super Object, ? super TypeMappingMode, Unit>)writeGenericType);
                if (descriptorTypeWriter != null) {
                    descriptorTypeWriter.writeArrayEnd();
                }
            }
            return factory.createFromString('[' + factory.toString(arrayElementType));
        }
        else {
            if (descriptor instanceof ClassDescriptor) {
                if (InlineClassesUtilsKt.isInlineClass(descriptor) && !mode.getNeedInlineClassWrapping()) {
                    final KotlinType expandedType = (KotlinType)ExpandedTypeUtilsKt.computeExpandedTypeForInlineClass(SimpleClassicTypeSystemContext.INSTANCE, kotlinType);
                    if (expandedType != null) {
                        return (T)mapType(expandedType, (JvmTypeFactory<Object>)factory, mode.wrapInlineClassesMode(), typeMappingConfiguration, descriptorTypeWriter, (Function3<? super KotlinType, ? super Object, ? super TypeMappingMode, Unit>)writeGenericType);
                    }
                }
                Object o;
                if (mode.isForAnnotationParameter() && KotlinBuiltIns.isKClass((ClassDescriptor)descriptor)) {
                    o = factory.getJavaLangClassType();
                }
                else {
                    final ClassDescriptor original = ((ClassDescriptor)descriptor).getOriginal();
                    Intrinsics.checkNotNullExpressionValue(original, "getOriginal(...)");
                    if ((o = typeMappingConfiguration.getPredefinedTypeForClass(original)) == null) {
                        final int n5 = 0;
                        ClassDescriptor classDescriptor;
                        if (((ClassDescriptor)descriptor).getKind() == ClassKind.ENUM_ENTRY) {
                            final DeclarationDescriptor containingDeclaration = ((ClassDescriptor)descriptor).getContainingDeclaration();
                            Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                            classDescriptor = (ClassDescriptor)containingDeclaration;
                        }
                        else {
                            classDescriptor = (ClassDescriptor)descriptor;
                        }
                        final ClassDescriptor enumClassIfEnumEntry = classDescriptor;
                        final ClassDescriptor original2 = enumClassIfEnumEntry.getOriginal();
                        Intrinsics.checkNotNullExpressionValue(original2, "getOriginal(...)");
                        o = factory.createObjectType(computeInternalName(original2, typeMappingConfiguration));
                    }
                }
                final Object jvmType2 = o;
                writeGenericType.invoke(kotlinType, jvmType2, mode);
                return (T)jvmType2;
            }
            if (descriptor instanceof TypeParameterDescriptor) {
                final KotlinType upperBound = TypeUtilsKt.getRepresentativeUpperBound((TypeParameterDescriptor)descriptor);
                final Object type = mapType(kotlinType.isMarkedNullable() ? TypeUtilsKt.makeNullable(upperBound) : upperBound, (JvmTypeFactory<Object>)factory, mode, typeMappingConfiguration, null, FunctionsKt.getDO_NOTHING_3());
                if (descriptorTypeWriter != null) {
                    final Name name = descriptor.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    descriptorTypeWriter.writeTypeVariable(name, type);
                }
                return (T)type;
            }
            if (descriptor instanceof TypeAliasDescriptor && mode.getMapTypeAliases()) {
                return (T)mapType(((TypeAliasDescriptor)descriptor).getExpandedType(), (JvmTypeFactory<Object>)factory, mode, typeMappingConfiguration, descriptorTypeWriter, (Function3<? super KotlinType, ? super Object, ? super TypeMappingMode, Unit>)writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
    }
    
    public static final boolean hasVoidReturnType(@NotNull final CallableDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor instanceof ConstructorDescriptor) {
            return true;
        }
        final KotlinType returnType = descriptor.getReturnType();
        Intrinsics.checkNotNull(returnType);
        if (KotlinBuiltIns.isUnit(returnType)) {
            final KotlinType returnType2 = descriptor.getReturnType();
            Intrinsics.checkNotNull(returnType2);
            if (!TypeUtils.isNullableType(returnType2) && !(descriptor instanceof PropertyGetterDescriptor)) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    public static final String computeInternalName(@NotNull final ClassDescriptor klass, @NotNull final TypeMappingConfiguration<?> typeMappingConfiguration) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        final String predefinedFullInternalNameForClass = typeMappingConfiguration.getPredefinedFullInternalNameForClass(klass);
        if (predefinedFullInternalNameForClass != null) {
            final String it = predefinedFullInternalNameForClass;
            final int n = 0;
            return it;
        }
        final DeclarationDescriptor containingDeclaration = klass.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
        final DeclarationDescriptor container = containingDeclaration;
        final String identifier = SpecialNames.safeIdentifier(klass.getName()).getIdentifier();
        Intrinsics.checkNotNullExpressionValue(identifier, "getIdentifier(...)");
        final String name = identifier;
        if (container instanceof PackageFragmentDescriptor) {
            final FqName fqName = ((PackageFragmentDescriptor)container).getFqName();
            String string;
            if (fqName.isRoot()) {
                string = name;
            }
            else {
                final StringBuilder sb = new StringBuilder();
                final String string2 = fqName.asString();
                Intrinsics.checkNotNullExpressionValue(string2, "asString(...)");
                string = sb.append(StringsKt__StringsJVMKt.replace$default(string2, '.', '/', false, 4, null)).append('/').append(name).toString();
            }
            return string;
        }
        final ClassDescriptor classDescriptor = (container instanceof ClassDescriptor) ? ((ClassDescriptor)container) : null;
        if (classDescriptor == null) {
            throw new IllegalArgumentException("Unexpected container: " + container + " for " + klass);
        }
        final ClassDescriptor containerClass = classDescriptor;
        String s;
        if ((s = typeMappingConfiguration.getPredefinedInternalNameForClass(containerClass)) == null) {
            s = computeInternalName(containerClass, typeMappingConfiguration);
        }
        final String containerInternalName = s;
        return containerInternalName + '$' + name;
    }
}
