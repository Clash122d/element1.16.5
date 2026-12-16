// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;

public interface TypeMappingConfiguration<T>
{
    @NotNull
    KotlinType commonSupertype(@NotNull final Collection<KotlinType> p0);
    
    @Nullable
    T getPredefinedTypeForClass(@NotNull final ClassDescriptor p0);
    
    @Nullable
    String getPredefinedInternalNameForClass(@NotNull final ClassDescriptor p0);
    
    @Nullable
    String getPredefinedFullInternalNameForClass(@NotNull final ClassDescriptor p0);
    
    void processErrorType(@NotNull final KotlinType p0, @NotNull final ClassDescriptor p1);
    
    @Nullable
    KotlinType preprocessType(@NotNull final KotlinType p0);
}
