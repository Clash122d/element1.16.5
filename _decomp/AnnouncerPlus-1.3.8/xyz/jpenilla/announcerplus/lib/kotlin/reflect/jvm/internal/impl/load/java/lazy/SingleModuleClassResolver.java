// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JavaDescriptorResolver;

public final class SingleModuleClassResolver implements ModuleClassResolver
{
    public JavaDescriptorResolver resolver;
    
    @Nullable
    @Override
    public ClassDescriptor resolveClass(@NotNull final JavaClass javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        return this.getResolver().resolveClass(javaClass);
    }
    
    @NotNull
    public final JavaDescriptorResolver getResolver() {
        final JavaDescriptorResolver resolver = this.resolver;
        if (resolver != null) {
            return resolver;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resolver");
        return null;
    }
    
    public final void setResolver(@NotNull final JavaDescriptorResolver <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.resolver = <set-?>;
    }
}
