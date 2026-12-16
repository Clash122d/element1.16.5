// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function3;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nmethodSignatureMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/MethodSignatureMappingKt\n+ 2 SignatureBuildingComponents.kt\norg/jetbrains/kotlin/load/kotlin/SignatureBuildingComponentsKt\n*L\n1#1,200:1\n13#2:201\n*S KotlinDebug\n*F\n+ 1 methodSignatureMapping.kt\norg/jetbrains/kotlin/load/kotlin/MethodSignatureMappingKt\n*L\n81#1:201\n*E\n" })
public final class MethodSignatureMappingKt
{
    @NotNull
    public static final String computeJvmDescriptor(@NotNull final FunctionDescriptor $this$computeJvmDescriptor, final boolean withReturnType, final boolean withName) {
        Intrinsics.checkNotNullParameter($this$computeJvmDescriptor, "<this>");
        final StringBuilder $this$computeJvmDescriptor_u24lambda_u241;
        final StringBuilder sb = $this$computeJvmDescriptor_u24lambda_u241 = new StringBuilder();
        final int n = 0;
        if (withName) {
            final StringBuilder sb2 = $this$computeJvmDescriptor_u24lambda_u241;
            String string;
            if ($this$computeJvmDescriptor instanceof ConstructorDescriptor) {
                string = "<init>";
            }
            else {
                Intrinsics.checkNotNullExpressionValue(string = $this$computeJvmDescriptor.getName().asString(), "asString(...)");
            }
            sb2.append(string);
        }
        $this$computeJvmDescriptor_u24lambda_u241.append("(");
        final ReceiverParameterDescriptor extensionReceiverParameter = $this$computeJvmDescriptor.getExtensionReceiverParameter();
        if (extensionReceiverParameter != null) {
            final ReceiverParameterDescriptor it = extensionReceiverParameter;
            final int n2 = 0;
            final StringBuilder $this$appendErasedType = $this$computeJvmDescriptor_u24lambda_u241;
            final KotlinType type = it.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            appendErasedType($this$appendErasedType, type);
        }
        for (final ValueParameterDescriptor parameter : $this$computeJvmDescriptor.getValueParameters()) {
            final StringBuilder $this$appendErasedType2 = $this$computeJvmDescriptor_u24lambda_u241;
            final KotlinType type2 = parameter.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            appendErasedType($this$appendErasedType2, type2);
        }
        $this$computeJvmDescriptor_u24lambda_u241.append(")");
        if (withReturnType) {
            if (DescriptorBasedTypeSignatureMappingKt.hasVoidReturnType($this$computeJvmDescriptor)) {
                $this$computeJvmDescriptor_u24lambda_u241.append("V");
            }
            else {
                final StringBuilder $this$appendErasedType3 = $this$computeJvmDescriptor_u24lambda_u241;
                final KotlinType returnType = $this$computeJvmDescriptor.getReturnType();
                Intrinsics.checkNotNull(returnType);
                appendErasedType($this$appendErasedType3, returnType);
            }
        }
        final String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
    
    public static /* synthetic */ String computeJvmDescriptor$default(final FunctionDescriptor $this$computeJvmDescriptor, boolean withReturnType, boolean withName, final int n, final Object o) {
        if ((n & 0x1) != 0x0) {
            withReturnType = true;
        }
        if ((n & 0x2) != 0x0) {
            withName = true;
        }
        return computeJvmDescriptor($this$computeJvmDescriptor, withReturnType, withName);
    }
    
    public static final boolean forceSingleValueParameterBoxing(@NotNull final CallableDescriptor f) {
        Intrinsics.checkNotNullParameter(f, "f");
        if (!(f instanceof FunctionDescriptor)) {
            return false;
        }
        if (!Intrinsics.areEqual(f.getName().asString(), "remove") || f.getValueParameters().size() != 1 || SpecialBuiltinMembers.isFromJavaOrBuiltins((CallableMemberDescriptor)f)) {
            return false;
        }
        final List<ValueParameterDescriptor> valueParameters = ((FunctionDescriptor)f).getOriginal().getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        final KotlinType type = CollectionsKt___CollectionsKt.single((List<? extends ValueParameterDescriptor>)valueParameters).getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        final JvmType mapToJvmType = mapToJvmType(type);
        final JvmType.Primitive primitive = (mapToJvmType instanceof JvmType.Primitive) ? ((JvmType.Primitive)mapToJvmType) : null;
        if (((primitive != null) ? primitive.getJvmPrimitiveType() : null) != JvmPrimitiveType.INT) {
            return false;
        }
        final FunctionDescriptor overriddenBuiltinFunctionWithErasedValueParametersInJava = BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava((FunctionDescriptor)f);
        if (overriddenBuiltinFunctionWithErasedValueParametersInJava == null) {
            return false;
        }
        final FunctionDescriptor overridden = overriddenBuiltinFunctionWithErasedValueParametersInJava;
        final List<ValueParameterDescriptor> valueParameters2 = overridden.getOriginal().getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters2, "getValueParameters(...)");
        final KotlinType type2 = CollectionsKt___CollectionsKt.single((List<? extends ValueParameterDescriptor>)valueParameters2).getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        final JvmType overriddenParameterType = mapToJvmType(type2);
        final DeclarationDescriptor containingDeclaration = overridden.getContainingDeclaration();
        Intrinsics.checkNotNullExpressionValue(containingDeclaration, "getContainingDeclaration(...)");
        return Intrinsics.areEqual(DescriptorUtilsKt.getFqNameUnsafe(containingDeclaration), StandardNames.FqNames.mutableCollection.toUnsafe()) && overriddenParameterType instanceof JvmType.Object && Intrinsics.areEqual(((JvmType.Object)overriddenParameterType).getInternalName(), "java/lang/Object");
    }
    
    @Nullable
    public static final String computeJvmSignature(@NotNull final CallableDescriptor $this$computeJvmSignature) {
        Intrinsics.checkNotNullParameter($this$computeJvmSignature, "<this>");
        final int $i$f$signatures = 0;
        final SignatureBuildingComponents $this$computeJvmSignature_u24lambda_u244 = SignatureBuildingComponents.INSTANCE;
        final int n = 0;
        if (DescriptorUtils.isLocal($this$computeJvmSignature)) {
            return null;
        }
        final DeclarationDescriptor containingDeclaration = $this$computeJvmSignature.getContainingDeclaration();
        final ClassDescriptor classDescriptor2 = (containingDeclaration instanceof ClassDescriptor) ? ((ClassDescriptor)containingDeclaration) : null;
        if (classDescriptor2 == null) {
            return null;
        }
        final ClassDescriptor classDescriptor = classDescriptor2;
        if (classDescriptor.getName().isSpecial()) {
            return null;
        }
        final SignatureBuildingComponents $this$signature = $this$computeJvmSignature_u24lambda_u244;
        final ClassDescriptor classDescriptor3 = classDescriptor;
        final CallableDescriptor original = $this$computeJvmSignature.getOriginal();
        final SimpleFunctionDescriptor simpleFunctionDescriptor = (original instanceof SimpleFunctionDescriptor) ? ((SimpleFunctionDescriptor)original) : null;
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        return MethodSignatureBuildingUtilsKt.signature($this$signature, classDescriptor3, computeJvmDescriptor$default(simpleFunctionDescriptor, false, false, 3, null));
    }
    
    @NotNull
    public static final String getInternalName(@NotNull final ClassDescriptor $this$internalName) {
        Intrinsics.checkNotNullParameter($this$internalName, "<this>");
        final JavaToKotlinClassMap instance = JavaToKotlinClassMap.INSTANCE;
        final FqNameUnsafe unsafe = DescriptorUtilsKt.getFqNameSafe($this$internalName).toUnsafe();
        Intrinsics.checkNotNullExpressionValue(unsafe, "toUnsafe(...)");
        final ClassId mapKotlinToJava = instance.mapKotlinToJava(unsafe);
        if (mapKotlinToJava != null) {
            final ClassId it = mapKotlinToJava;
            final int n = 0;
            final String internalNameByClassId = JvmClassName.internalNameByClassId(it);
            Intrinsics.checkNotNullExpressionValue(internalNameByClassId, "internalNameByClassId(...)");
            return internalNameByClassId;
        }
        return DescriptorBasedTypeSignatureMappingKt.computeInternalName$default($this$internalName, null, 2, null);
    }
    
    private static final void appendErasedType(final StringBuilder $this$appendErasedType, final KotlinType type) {
        $this$appendErasedType.append(mapToJvmType(type));
    }
    
    @NotNull
    public static final JvmType mapToJvmType(@NotNull final KotlinType $this$mapToJvmType) {
        Intrinsics.checkNotNullParameter($this$mapToJvmType, "<this>");
        return (JvmType)DescriptorBasedTypeSignatureMappingKt.mapType$default($this$mapToJvmType, JvmTypeFactoryImpl.INSTANCE, TypeMappingMode.DEFAULT, TypeMappingConfigurationImpl.INSTANCE, null, null, 32, null);
    }
}
