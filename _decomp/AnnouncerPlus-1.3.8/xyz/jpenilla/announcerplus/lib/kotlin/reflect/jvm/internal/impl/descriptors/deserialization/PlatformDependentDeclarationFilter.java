// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public interface PlatformDependentDeclarationFilter
{
    boolean isFunctionAvailable(@NotNull final ClassDescriptor p0, @NotNull final SimpleFunctionDescriptor p1);
    
    public static final class All implements PlatformDependentDeclarationFilter
    {
        @NotNull
        public static final All INSTANCE;
        
        private All() {
        }
        
        @Override
        public boolean isFunctionAvailable(@NotNull final ClassDescriptor classDescriptor, @NotNull final SimpleFunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return true;
        }
        
        static {
            INSTANCE = new All();
        }
    }
    
    public static final class NoPlatformDependent implements PlatformDependentDeclarationFilter
    {
        @NotNull
        public static final NoPlatformDependent INSTANCE;
        
        private NoPlatformDependent() {
        }
        
        @Override
        public boolean isFunctionAvailable(@NotNull final ClassDescriptor classDescriptor, @NotNull final SimpleFunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return !functionDescriptor.getAnnotations().hasAnnotation(PlatformDependentDeclarationFilterKt.getPLATFORM_DEPENDENT_ANNOTATION_FQ_NAME());
        }
        
        static {
            INSTANCE = new NoPlatformDependent();
        }
    }
}
