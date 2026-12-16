// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public interface AdditionalClassPartsProvider
{
    @NotNull
    Collection<KotlinType> getSupertypes(@NotNull final ClassDescriptor p0);
    
    @NotNull
    Collection<SimpleFunctionDescriptor> getFunctions(@NotNull final Name p0, @NotNull final ClassDescriptor p1);
    
    @NotNull
    Collection<ClassConstructorDescriptor> getConstructors(@NotNull final ClassDescriptor p0);
    
    @NotNull
    Collection<Name> getFunctionsNames(@NotNull final ClassDescriptor p0);
    
    public static final class None implements AdditionalClassPartsProvider
    {
        @NotNull
        public static final None INSTANCE;
        
        private None() {
        }
        
        @NotNull
        @Override
        public Collection<KotlinType> getSupertypes(@NotNull final ClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        
        @NotNull
        @Override
        public Collection<SimpleFunctionDescriptor> getFunctions(@NotNull final Name name, @NotNull final ClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        
        @NotNull
        @Override
        public Collection<Name> getFunctionsNames(@NotNull final ClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        
        @NotNull
        @Override
        public Collection<ClassConstructorDescriptor> getConstructors(@NotNull final ClassDescriptor classDescriptor) {
            Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
            return (Collection)CollectionsKt__CollectionsKt.emptyList();
        }
        
        static {
            INSTANCE = new None();
        }
    }
}
