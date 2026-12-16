// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;

public final class JavaIncompatibilityRulesOverridabilityCondition implements ExternalOverridabilityCondition
{
    @NotNull
    public static final Companion Companion;
    
    @NotNull
    @Override
    public Result isOverridable(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor, @Nullable final ClassDescriptor subClassDescriptor) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        if (this.isIncompatibleInAccordanceWithBuiltInOverridabilityRules(superDescriptor, subDescriptor, subClassDescriptor)) {
            return Result.INCOMPATIBLE;
        }
        if (JavaIncompatibilityRulesOverridabilityCondition.Companion.doesJavaOverrideHaveIncompatibleValueParameterKinds(superDescriptor, subDescriptor)) {
            return Result.INCOMPATIBLE;
        }
        return Result.UNKNOWN;
    }
    
    private final boolean isIncompatibleInAccordanceWithBuiltInOverridabilityRules(final CallableDescriptor superDescriptor, final CallableDescriptor subDescriptor, final ClassDescriptor subClassDescriptor) {
        if (!(superDescriptor instanceof CallableMemberDescriptor) || !(subDescriptor instanceof FunctionDescriptor) || KotlinBuiltIns.isBuiltIn(subDescriptor)) {
            return false;
        }
        final BuiltinMethodsWithSpecialGenericSignature instance = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
        final Name name = subDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (!instance.getSameAsBuiltinMethodWithErasedValueParameters(name)) {
            final SpecialGenericSignatures.Companion companion = SpecialGenericSignatures.Companion;
            final Name name2 = subDescriptor.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            if (!companion.getSameAsRenamedInJvmBuiltin(name2)) {
                return false;
            }
        }
        final CallableMemberDescriptor overriddenBuiltin = SpecialBuiltinMembers.getOverriddenSpecialBuiltin(superDescriptor);
        final FunctionDescriptor functionDescriptor = (superDescriptor instanceof FunctionDescriptor) ? ((FunctionDescriptor)superDescriptor) : null;
        final boolean isOneOfDescriptorsHidden = functionDescriptor == null || ((FunctionDescriptor)subDescriptor).isHiddenToOvercomeSignatureClash() != functionDescriptor.isHiddenToOvercomeSignatureClash();
        if (isOneOfDescriptorsHidden && (overriddenBuiltin == null || !((FunctionDescriptor)subDescriptor).isHiddenToOvercomeSignatureClash())) {
            return true;
        }
        if (!(subClassDescriptor instanceof JavaClassDescriptor) || ((FunctionDescriptor)subDescriptor).getInitialSignatureDescriptor() != null) {
            return false;
        }
        if (overriddenBuiltin == null || SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(subClassDescriptor, overriddenBuiltin)) {
            return false;
        }
        if (overriddenBuiltin instanceof FunctionDescriptor && superDescriptor instanceof FunctionDescriptor && BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava((FunctionDescriptor)overriddenBuiltin) != null) {
            final String computeJvmDescriptor$default = MethodSignatureMappingKt.computeJvmDescriptor$default((FunctionDescriptor)subDescriptor, false, false, 2, null);
            final FunctionDescriptor original = ((FunctionDescriptor)superDescriptor).getOriginal();
            Intrinsics.checkNotNullExpressionValue(original, "getOriginal(...)");
            if (Intrinsics.areEqual(computeJvmDescriptor$default, MethodSignatureMappingKt.computeJvmDescriptor$default(original, false, false, 2, null))) {
                return false;
            }
        }
        return true;
    }
    
    @NotNull
    @Override
    public Contract getContract() {
        return Contract.CONFLICTS_ONLY;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        public final boolean doesJavaOverrideHaveIncompatibleValueParameterKinds(@NotNull final CallableDescriptor superDescriptor, @NotNull final CallableDescriptor subDescriptor) {
            Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
            Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
            if (!(subDescriptor instanceof JavaMethodDescriptor) || !(superDescriptor instanceof FunctionDescriptor)) {
                return false;
            }
            final boolean b = ((JavaMethodDescriptor)subDescriptor).getValueParameters().size() == superDescriptor.getValueParameters().size();
            if (_Assertions.ENABLED && !b) {
                final int n = 0;
                throw new AssertionError((Object)"External overridability condition with CONFLICTS_ONLY should not be run with different value parameters size");
            }
            final List<ValueParameterDescriptor> valueParameters = ((JavaMethodDescriptor)subDescriptor).getOriginal().getValueParameters();
            Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
            final Iterable<? extends T> $this$zip = (Iterable<? extends T>)valueParameters;
            final List<ValueParameterDescriptor> valueParameters2 = ((FunctionDescriptor)superDescriptor).getOriginal().getValueParameters();
            Intrinsics.checkNotNullExpressionValue(valueParameters2, "getValueParameters(...)");
            for (final Pair pair : CollectionsKt___CollectionsKt.zip((Iterable<?>)$this$zip, (Iterable<?>)valueParameters2)) {
                final ValueParameterDescriptor subParameter = (ValueParameterDescriptor)pair.component1();
                final ValueParameterDescriptor superParameter = (ValueParameterDescriptor)pair.component2();
                final FunctionDescriptor f = (FunctionDescriptor)subDescriptor;
                Intrinsics.checkNotNull(subParameter);
                final boolean isSubPrimitive = this.mapValueParameterType(f, subParameter) instanceof JvmType.Primitive;
                final FunctionDescriptor f2 = (FunctionDescriptor)superDescriptor;
                Intrinsics.checkNotNull(superParameter);
                final boolean isSuperPrimitive = this.mapValueParameterType(f2, superParameter) instanceof JvmType.Primitive;
                if (isSubPrimitive != isSuperPrimitive) {
                    return true;
                }
            }
            return false;
        }
        
        private final JvmType mapValueParameterType(final FunctionDescriptor f, final ValueParameterDescriptor valueParameterDescriptor) {
            JvmType jvmType;
            if (MethodSignatureMappingKt.forceSingleValueParameterBoxing(f) || this.isPrimitiveCompareTo(f)) {
                final KotlinType type = valueParameterDescriptor.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                jvmType = MethodSignatureMappingKt.mapToJvmType(TypeUtilsKt.makeNullable(type));
            }
            else {
                final KotlinType type2 = valueParameterDescriptor.getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                jvmType = MethodSignatureMappingKt.mapToJvmType(type2);
            }
            return jvmType;
        }
        
        private final boolean isPrimitiveCompareTo(final FunctionDescriptor f) {
            if (f.getValueParameters().size() != 1) {
                return false;
            }
            final DeclarationDescriptor containingDeclaration = f.getContainingDeclaration();
            final ClassDescriptor classDescriptor2 = (containingDeclaration instanceof ClassDescriptor) ? ((ClassDescriptor)containingDeclaration) : null;
            if (classDescriptor2 == null) {
                return false;
            }
            final ClassDescriptor classDescriptor = classDescriptor2;
            final List<ValueParameterDescriptor> valueParameters = f.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
            final ClassifierDescriptor declarationDescriptor = CollectionsKt___CollectionsKt.single((List<? extends ValueParameterDescriptor>)valueParameters).getType().getConstructor().getDeclarationDescriptor();
            final ClassDescriptor classDescriptor3 = (declarationDescriptor instanceof ClassDescriptor) ? ((ClassDescriptor)declarationDescriptor) : null;
            if (classDescriptor3 == null) {
                return false;
            }
            final ClassDescriptor parameterClass = classDescriptor3;
            return KotlinBuiltIns.isPrimitiveClass(classDescriptor) && Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe(classDescriptor), DescriptorUtilsKt.getFqNameSafe(parameterClass));
        }
    }
}
