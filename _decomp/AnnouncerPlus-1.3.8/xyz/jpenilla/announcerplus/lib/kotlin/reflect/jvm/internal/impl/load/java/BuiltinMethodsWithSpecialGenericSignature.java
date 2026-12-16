// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nspecialBuiltinMembers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 specialBuiltinMembers.kt\norg/jetbrains/kotlin/load/java/BuiltinMethodsWithSpecialGenericSignature\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n" })
public final class BuiltinMethodsWithSpecialGenericSignature extends SpecialGenericSignatures
{
    @NotNull
    public static final BuiltinMethodsWithSpecialGenericSignature INSTANCE;
    
    private BuiltinMethodsWithSpecialGenericSignature() {
    }
    
    private final boolean getHasErasedValueParametersInJava(final CallableMemberDescriptor $this$hasErasedValueParametersInJava) {
        return CollectionsKt___CollectionsKt.contains(SpecialGenericSignatures.Companion.getERASED_VALUE_PARAMETERS_SIGNATURES(), MethodSignatureMappingKt.computeJvmSignature($this$hasErasedValueParametersInJava));
    }
    
    @JvmStatic
    @Nullable
    public static final FunctionDescriptor getOverriddenBuiltinFunctionWithErasedValueParametersInJava(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        final BuiltinMethodsWithSpecialGenericSignature instance = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
        final Name name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (!instance.getSameAsBuiltinMethodWithErasedValueParameters(name)) {
            return null;
        }
        return (FunctionDescriptor)DescriptorUtilsKt.firstOverridden$default(functionDescriptor, false, BuiltinMethodsWithSpecialGenericSignature$$Lambda$0.INSTANCE, 1, null);
    }
    
    public final boolean getSameAsBuiltinMethodWithErasedValueParameters(@NotNull final Name $this$sameAsBuiltinMethodWithErasedValueParameters) {
        Intrinsics.checkNotNullParameter($this$sameAsBuiltinMethodWithErasedValueParameters, "<this>");
        return SpecialGenericSignatures.Companion.getERASED_VALUE_PARAMETERS_SHORT_NAMES().contains($this$sameAsBuiltinMethodWithErasedValueParameters);
    }
    
    @JvmStatic
    @Nullable
    public static final SpecialSignatureInfo getSpecialSignatureInfo(@NotNull final CallableMemberDescriptor $this$getSpecialSignatureInfo) {
        Intrinsics.checkNotNullParameter($this$getSpecialSignatureInfo, "<this>");
        if (!SpecialGenericSignatures.Companion.getERASED_VALUE_PARAMETERS_SHORT_NAMES().contains($this$getSpecialSignatureInfo.getName())) {
            return null;
        }
        final CallableMemberDescriptor firstOverridden$default = DescriptorUtilsKt.firstOverridden$default($this$getSpecialSignatureInfo, false, BuiltinMethodsWithSpecialGenericSignature$$Lambda$2.INSTANCE, 1, null);
        if (firstOverridden$default != null) {
            final String computeJvmSignature = MethodSignatureMappingKt.computeJvmSignature(firstOverridden$default);
            if (computeJvmSignature != null) {
                final String builtinSignature = computeJvmSignature;
                return SpecialGenericSignatures.Companion.getSpecialSignatureInfo(builtinSignature);
            }
        }
        return null;
    }
    
    private static final boolean getOverriddenBuiltinFunctionWithErasedValueParametersInJava$lambda$0(final CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return BuiltinMethodsWithSpecialGenericSignature.INSTANCE.getHasErasedValueParametersInJava(it);
    }
    
    private static final boolean getSpecialSignatureInfo$lambda$3(final CallableMemberDescriptor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof FunctionDescriptor && BuiltinMethodsWithSpecialGenericSignature.INSTANCE.getHasErasedValueParametersInJava(it);
    }
    
    static {
        INSTANCE = new BuiltinMethodsWithSpecialGenericSignature();
    }
}
