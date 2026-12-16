// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface AnnotationDescriptor
{
    @NotNull
    KotlinType getType();
    
    @Nullable
    FqName getFqName();
    
    @NotNull
    Map<Name, ConstantValue<?>> getAllValueArguments();
    
    @NotNull
    SourceElement getSource();
    
    @SourceDebugExtension({ "SMAP\nAnnotationDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationDescriptor.kt\norg/jetbrains/kotlin/descriptors/annotations/AnnotationDescriptor$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n" })
    public static final class DefaultImpls
    {
        @Nullable
        public static FqName getFqName(@NotNull final AnnotationDescriptor $this) {
            final ClassDescriptor annotationClass = DescriptorUtilsKt.getAnnotationClass($this);
            if (annotationClass != null) {
                final ClassDescriptor classDescriptor = annotationClass;
                final DeclarationDescriptor p0 = classDescriptor;
                final int n = 0;
                final ClassDescriptor classDescriptor2 = ErrorUtils.isError(p0) ? null : classDescriptor;
                if (classDescriptor2 != null) {
                    return DescriptorUtilsKt.fqNameOrNull(classDescriptor2);
                }
            }
            return null;
        }
    }
}
