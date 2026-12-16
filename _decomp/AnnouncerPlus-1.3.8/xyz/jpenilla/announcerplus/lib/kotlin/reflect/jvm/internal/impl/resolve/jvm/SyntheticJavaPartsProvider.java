// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;

public interface SyntheticJavaPartsProvider
{
    @NotNull
    public static final Companion Companion = SyntheticJavaPartsProvider.Companion.$$INSTANCE;
    
    @NotNull
    List<Name> getMethodNames(@NotNull final ClassDescriptor p0, @NotNull final LazyJavaResolverContext p1);
    
    void generateMethods(@NotNull final ClassDescriptor p0, @NotNull final Name p1, @NotNull final Collection<SimpleFunctionDescriptor> p2, @NotNull final LazyJavaResolverContext p3);
    
    @NotNull
    List<Name> getStaticFunctionNames(@NotNull final ClassDescriptor p0, @NotNull final LazyJavaResolverContext p1);
    
    void generateStaticFunctions(@NotNull final ClassDescriptor p0, @NotNull final Name p1, @NotNull final Collection<SimpleFunctionDescriptor> p2, @NotNull final LazyJavaResolverContext p3);
    
    void generateConstructors(@NotNull final ClassDescriptor p0, @NotNull final List<ClassConstructorDescriptor> p1, @NotNull final LazyJavaResolverContext p2);
    
    @NotNull
    List<Name> getNestedClassNames(@NotNull final ClassDescriptor p0, @NotNull final LazyJavaResolverContext p1);
    
    void generateNestedClass(@NotNull final ClassDescriptor p0, @NotNull final Name p1, @NotNull final List<ClassDescriptor> p2, @NotNull final LazyJavaResolverContext p3);
    
    @NotNull
    PropertyDescriptorImpl modifyField(@NotNull final ClassDescriptor p0, @NotNull final PropertyDescriptorImpl p1, @NotNull final LazyJavaResolverContext p2);
    
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        private static final CompositeSyntheticJavaPartsProvider EMPTY;
        
        private Companion() {
        }
        
        @NotNull
        public final CompositeSyntheticJavaPartsProvider getEMPTY() {
            return Companion.EMPTY;
        }
        
        static {
            $$INSTANCE = new Companion();
            EMPTY = new CompositeSyntheticJavaPartsProvider(CollectionsKt__CollectionsKt.emptyList());
        }
    }
}
