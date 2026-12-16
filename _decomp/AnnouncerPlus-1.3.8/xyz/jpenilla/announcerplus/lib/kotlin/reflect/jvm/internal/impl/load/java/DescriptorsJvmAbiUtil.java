// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMappingUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

public final class DescriptorsJvmAbiUtil
{
    public static boolean isPropertyWithBackingFieldInOuterClass(@NotNull final PropertyDescriptor propertyDescriptor) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(0);
        }
        return propertyDescriptor.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE && (isClassCompanionObjectWithBackingFieldsInOuter(propertyDescriptor.getContainingDeclaration()) || (DescriptorUtils.isCompanionObject(propertyDescriptor.getContainingDeclaration()) && hasJvmFieldAnnotation(propertyDescriptor)));
    }
    
    public static boolean isClassCompanionObjectWithBackingFieldsInOuter(@NotNull final DeclarationDescriptor companionObject) {
        if (companionObject == null) {
            $$$reportNull$$$0(1);
        }
        return DescriptorUtils.isCompanionObject(companionObject) && DescriptorUtils.isClassOrEnumClass(companionObject.getContainingDeclaration()) && !isMappedIntrinsicCompanionObject((ClassDescriptor)companionObject);
    }
    
    public static boolean isMappedIntrinsicCompanionObject(@NotNull final ClassDescriptor companionObject) {
        if (companionObject == null) {
            $$$reportNull$$$0(2);
        }
        return CompanionObjectMappingUtilsKt.isMappedIntrinsicCompanionObject(CompanionObjectMapping.INSTANCE, companionObject);
    }
    
    public static boolean hasJvmFieldAnnotation(@NotNull final CallableMemberDescriptor memberDescriptor) {
        if (memberDescriptor == null) {
            $$$reportNull$$$0(3);
        }
        if (memberDescriptor instanceof PropertyDescriptor) {
            final FieldDescriptor field = ((PropertyDescriptor)memberDescriptor).getBackingField();
            if (field != null && field.getAnnotations().hasAnnotation(JvmAbi.JVM_FIELD_ANNOTATION_FQ_NAME)) {
                return true;
            }
        }
        return memberDescriptor.getAnnotations().hasAnnotation(JvmAbi.JVM_FIELD_ANNOTATION_FQ_NAME);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] args = new Object[3];
        switch (n) {
            default: {
                args[0] = "propertyDescriptor";
                break;
            }
            case 1:
            case 2: {
                args[0] = "companionObject";
                break;
            }
            case 3: {
                args[0] = "memberDescriptor";
                break;
            }
        }
        args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        switch (n) {
            default: {
                args[2] = "isPropertyWithBackingFieldInOuterClass";
                break;
            }
            case 1: {
                args[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
                break;
            }
            case 2: {
                args[2] = "isMappedIntrinsicCompanionObject";
                break;
            }
            case 3: {
                args[2] = "hasJvmFieldAnnotation";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(format, args));
    }
}
