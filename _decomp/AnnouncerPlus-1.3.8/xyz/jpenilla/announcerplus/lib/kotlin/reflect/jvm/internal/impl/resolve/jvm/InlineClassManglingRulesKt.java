// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Iterator;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\ninlineClassManglingRules.kt\nKotlin\n*S Kotlin\n*F\n+ 1 inlineClassManglingRules.kt\norg/jetbrains/kotlin/resolve/jvm/InlineClassManglingRulesKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1755#2,3:54\n1755#2,3:57\n1#3:60\n*S KotlinDebug\n*F\n+ 1 inlineClassManglingRules.kt\norg/jetbrains/kotlin/resolve/jvm/InlineClassManglingRulesKt\n*L\n21#1:54,3\n27#1:57,3\n*E\n" })
public final class InlineClassManglingRulesKt
{
    public static final boolean shouldHideConstructorDueToValueClassTypeValueParameters(@NotNull final CallableMemberDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final ClassConstructorDescriptor classConstructorDescriptor = (descriptor instanceof ClassConstructorDescriptor) ? ((ClassConstructorDescriptor)descriptor) : null;
        if (classConstructorDescriptor == null) {
            return false;
        }
        final ClassConstructorDescriptor constructorDescriptor = classConstructorDescriptor;
        if (DescriptorVisibilities.isPrivate(constructorDescriptor.getVisibility())) {
            return false;
        }
        final ClassDescriptor constructedClass = constructorDescriptor.getConstructedClass();
        Intrinsics.checkNotNullExpressionValue(constructedClass, "getConstructedClass(...)");
        if (InlineClassesUtilsKt.isValueClass(constructedClass)) {
            return false;
        }
        if (DescriptorUtils.isSealedClass(constructorDescriptor.getConstructedClass())) {
            return false;
        }
        final List<ValueParameterDescriptor> valueParameters = constructorDescriptor.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "getValueParameters(...)");
        final Iterable $this$any$iv = valueParameters;
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final ValueParameterDescriptor it = (ValueParameterDescriptor)element$iv;
                final int n = 0;
                final KotlinType type = it.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                if (requiresFunctionNameManglingInParameterTypes(type)) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    public static final boolean isValueClassThatRequiresMangling(@NotNull final DeclarationDescriptor $this$isValueClassThatRequiresMangling) {
        Intrinsics.checkNotNullParameter($this$isValueClassThatRequiresMangling, "<this>");
        return InlineClassesUtilsKt.isValueClass($this$isValueClassThatRequiresMangling) && !isDontMangleClass((ClassDescriptor)$this$isValueClassThatRequiresMangling);
    }
    
    public static final boolean isValueClassThatRequiresMangling(@NotNull final KotlinType $this$isValueClassThatRequiresMangling) {
        Intrinsics.checkNotNullParameter($this$isValueClassThatRequiresMangling, "<this>");
        final ClassifierDescriptor declarationDescriptor = $this$isValueClassThatRequiresMangling.getConstructor().getDeclarationDescriptor();
        boolean b;
        if (declarationDescriptor != null) {
            final ClassifierDescriptor it = declarationDescriptor;
            final int n = 0;
            b = ((InlineClassesUtilsKt.isInlineClass(it) && isValueClassThatRequiresMangling(it)) || InlineClassesUtilsKt.needsMfvcFlattening($this$isValueClassThatRequiresMangling));
        }
        else {
            b = false;
        }
        return b;
    }
    
    private static final boolean requiresFunctionNameManglingInParameterTypes(final KotlinType $this$requiresFunctionNameManglingInParameterTypes) {
        return isValueClassThatRequiresMangling($this$requiresFunctionNameManglingInParameterTypes) || isTypeParameterWithUpperBoundThatRequiresMangling($this$requiresFunctionNameManglingInParameterTypes, true);
    }
    
    private static final boolean isDontMangleClass(final ClassDescriptor classDescriptor) {
        return Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe(classDescriptor), StandardNames.RESULT_FQ_NAME);
    }
    
    private static final boolean isTypeParameterWithUpperBoundThatRequiresMangling(final KotlinType $this$isTypeParameterWithUpperBoundThatRequiresMangling, final boolean includeMfvc) {
        final ClassifierDescriptor declarationDescriptor = $this$isTypeParameterWithUpperBoundThatRequiresMangling.getConstructor().getDeclarationDescriptor();
        final TypeParameterDescriptor typeParameterDescriptor = (declarationDescriptor instanceof TypeParameterDescriptor) ? ((TypeParameterDescriptor)declarationDescriptor) : null;
        if (typeParameterDescriptor == null) {
            return false;
        }
        final TypeParameterDescriptor descriptor = typeParameterDescriptor;
        return (includeMfvc || !InlineClassesUtilsKt.isMultiFieldValueClass(descriptor)) && requiresFunctionNameManglingInParameterTypes(TypeUtilsKt.getRepresentativeUpperBound(descriptor));
    }
}
