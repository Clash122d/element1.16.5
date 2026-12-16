// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.TypeCheckingProcedure;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Named;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmName;

@JvmName(name = "SpecialBuiltinMembers")
@SourceDebugExtension({ "SMAP\nspecialBuiltinMembers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 specialBuiltinMembers.kt\norg/jetbrains/kotlin/load/java/SpecialBuiltinMembers\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n" })
public final class SpecialBuiltinMembers
{
    @Nullable
    public static final <T extends CallableMemberDescriptor> T getOverriddenBuiltinWithDifferentJvmName(@NotNull final T $this$getOverriddenBuiltinWithDifferentJvmName) {
        Intrinsics.checkNotNullParameter($this$getOverriddenBuiltinWithDifferentJvmName, "<this>");
        if (!SpecialGenericSignatures.Companion.getORIGINAL_SHORT_NAMES().contains($this$getOverriddenBuiltinWithDifferentJvmName.getName()) && !BuiltinSpecialProperties.INSTANCE.getSPECIAL_SHORT_NAMES().contains(DescriptorUtilsKt.getPropertyIfAccessor($this$getOverriddenBuiltinWithDifferentJvmName).getName())) {
            return null;
        }
        return ($this$getOverriddenBuiltinWithDifferentJvmName instanceof PropertyDescriptor || $this$getOverriddenBuiltinWithDifferentJvmName instanceof PropertyAccessorDescriptor) ? DescriptorUtilsKt.firstOverridden$default($this$getOverriddenBuiltinWithDifferentJvmName, false, SpecialBuiltinMembers$$Lambda$0.INSTANCE, 1, null) : (($this$getOverriddenBuiltinWithDifferentJvmName instanceof SimpleFunctionDescriptor) ? DescriptorUtilsKt.firstOverridden$default($this$getOverriddenBuiltinWithDifferentJvmName, false, SpecialBuiltinMembers$$Lambda$1.INSTANCE, 1, null) : null);
    }
    
    public static final boolean doesOverrideBuiltinWithDifferentJvmName(@NotNull final CallableMemberDescriptor $this$doesOverrideBuiltinWithDifferentJvmName) {
        Intrinsics.checkNotNullParameter($this$doesOverrideBuiltinWithDifferentJvmName, "<this>");
        return getOverriddenBuiltinWithDifferentJvmName($this$doesOverrideBuiltinWithDifferentJvmName) != null;
    }
    
    @Nullable
    public static final <T extends CallableMemberDescriptor> T getOverriddenSpecialBuiltin(@NotNull final T $this$getOverriddenSpecialBuiltin) {
        Intrinsics.checkNotNullParameter($this$getOverriddenSpecialBuiltin, "<this>");
        final CallableMemberDescriptor overriddenBuiltinWithDifferentJvmName = getOverriddenBuiltinWithDifferentJvmName((CallableMemberDescriptor)$this$getOverriddenSpecialBuiltin);
        if (overriddenBuiltinWithDifferentJvmName != null) {
            final CallableMemberDescriptor it = overriddenBuiltinWithDifferentJvmName;
            final int n = 0;
            return (T)it;
        }
        final BuiltinMethodsWithSpecialGenericSignature instance = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
        final Name name = $this$getOverriddenSpecialBuiltin.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (!instance.getSameAsBuiltinMethodWithErasedValueParameters(name)) {
            return null;
        }
        return (T)DescriptorUtilsKt.firstOverridden$default($this$getOverriddenSpecialBuiltin, false, SpecialBuiltinMembers$$Lambda$2.INSTANCE, 1, null);
    }
    
    @Nullable
    public static final String getJvmMethodNameIfSpecial(@NotNull final CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "callableMemberDescriptor");
        final CallableMemberDescriptor overriddenBuiltinThatAffectsJvmName = getOverriddenBuiltinThatAffectsJvmName(callableMemberDescriptor);
        if (overriddenBuiltinThatAffectsJvmName != null) {
            final CallableMemberDescriptor propertyIfAccessor = DescriptorUtilsKt.getPropertyIfAccessor(overriddenBuiltinThatAffectsJvmName);
            if (propertyIfAccessor != null) {
                final CallableMemberDescriptor callableMemberDescriptor2;
                final CallableMemberDescriptor overriddenBuiltin = callableMemberDescriptor2 = propertyIfAccessor;
                String builtinSpecialPropertyGetterName;
                if (callableMemberDescriptor2 instanceof PropertyDescriptor) {
                    builtinSpecialPropertyGetterName = ClassicBuiltinSpecialProperties.INSTANCE.getBuiltinSpecialPropertyGetterName(overriddenBuiltin);
                }
                else if (callableMemberDescriptor2 instanceof SimpleFunctionDescriptor) {
                    final Name jvmName = BuiltinMethodsWithDifferentJvmName.INSTANCE.getJvmName((SimpleFunctionDescriptor)overriddenBuiltin);
                    builtinSpecialPropertyGetterName = ((jvmName != null) ? jvmName.asString() : null);
                }
                else {
                    builtinSpecialPropertyGetterName = null;
                }
                return builtinSpecialPropertyGetterName;
            }
        }
        return null;
    }
    
    private static final CallableMemberDescriptor getOverriddenBuiltinThatAffectsJvmName(final CallableMemberDescriptor callableMemberDescriptor) {
        return KotlinBuiltIns.isBuiltIn(callableMemberDescriptor) ? getOverriddenBuiltinWithDifferentJvmName(callableMemberDescriptor) : null;
    }
    
    public static final boolean hasRealKotlinSuperClassWithOverrideOf(@NotNull final ClassDescriptor $this$hasRealKotlinSuperClassWithOverrideOf, @NotNull final CallableDescriptor specialCallableDescriptor) {
        Intrinsics.checkNotNullParameter($this$hasRealKotlinSuperClassWithOverrideOf, "<this>");
        Intrinsics.checkNotNullParameter(specialCallableDescriptor, "specialCallableDescriptor");
        final DeclarationDescriptor containingDeclaration = specialCallableDescriptor.getContainingDeclaration();
        Intrinsics.checkNotNull(containingDeclaration, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        final SimpleType defaultType = ((ClassDescriptor)containingDeclaration).getDefaultType();
        Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
        final SimpleType builtinContainerDefaultType = defaultType;
        for (ClassDescriptor superClassDescriptor = DescriptorUtils.getSuperClassDescriptor($this$hasRealKotlinSuperClassWithOverrideOf); superClassDescriptor != null; superClassDescriptor = DescriptorUtils.getSuperClassDescriptor(superClassDescriptor)) {
            if (!(superClassDescriptor instanceof JavaClassDescriptor)) {
                final boolean doesOverrideBuiltinDeclaration = TypeCheckingProcedure.findCorrespondingSupertype(superClassDescriptor.getDefaultType(), builtinContainerDefaultType) != null;
                if (doesOverrideBuiltinDeclaration) {
                    return !KotlinBuiltIns.isBuiltIn(superClassDescriptor);
                }
            }
        }
        return false;
    }
    
    public static final boolean isFromJava(@NotNull final CallableMemberDescriptor $this$isFromJava) {
        Intrinsics.checkNotNullParameter($this$isFromJava, "<this>");
        final CallableMemberDescriptor descriptor = DescriptorUtilsKt.getPropertyIfAccessor($this$isFromJava);
        return descriptor.getContainingDeclaration() instanceof JavaClassDescriptor;
    }
    
    public static final boolean isFromJavaOrBuiltins(@NotNull final CallableMemberDescriptor $this$isFromJavaOrBuiltins) {
        Intrinsics.checkNotNullParameter($this$isFromJavaOrBuiltins, "<this>");
        return isFromJava($this$isFromJavaOrBuiltins) || KotlinBuiltIns.isBuiltIn($this$isFromJavaOrBuiltins);
    }
    
    private static final boolean getOverriddenBuiltinWithDifferentJvmName$lambda$0(final CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ClassicBuiltinSpecialProperties.INSTANCE.hasBuiltinSpecialPropertyFqName(DescriptorUtilsKt.getPropertyIfAccessor(it));
    }
    
    private static final boolean getOverriddenBuiltinWithDifferentJvmName$lambda$1(final CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return BuiltinMethodsWithDifferentJvmName.INSTANCE.isBuiltinFunctionWithDifferentNameInJvm((SimpleFunctionDescriptor)it);
    }
    
    private static final boolean getOverriddenSpecialBuiltin$lambda$3(final CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return KotlinBuiltIns.isBuiltIn(it) && BuiltinMethodsWithSpecialGenericSignature.getSpecialSignatureInfo(it) != null;
    }
}
