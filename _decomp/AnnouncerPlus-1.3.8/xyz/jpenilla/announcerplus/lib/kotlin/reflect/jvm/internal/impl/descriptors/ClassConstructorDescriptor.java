// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;

public interface ClassConstructorDescriptor extends ConstructorDescriptor
{
    @NotNull
    ClassConstructorDescriptor getOriginal();
    
    @Nullable
    ClassConstructorDescriptor substitute(@NotNull final TypeSubstitutor p0);
}
