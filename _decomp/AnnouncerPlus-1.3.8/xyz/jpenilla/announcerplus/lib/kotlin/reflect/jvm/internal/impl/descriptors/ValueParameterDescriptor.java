// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

public interface ValueParameterDescriptor extends ParameterDescriptor, VariableDescriptor
{
    @NotNull
    CallableDescriptor getContainingDeclaration();
    
    int getIndex();
    
    boolean declaresDefaultValue();
    
    @Nullable
    KotlinType getVarargElementType();
    
    @NotNull
    ValueParameterDescriptor getOriginal();
    
    @NotNull
    ValueParameterDescriptor copy(@NotNull final CallableDescriptor p0, @NotNull final Name p1, final int p2);
    
    @NotNull
    Collection<ValueParameterDescriptor> getOverriddenDescriptors();
    
    boolean isCrossinline();
    
    boolean isNoinline();
    
    public static final class DefaultImpls
    {
        public static boolean isLateInit(@NotNull final ValueParameterDescriptor $this) {
            return false;
        }
    }
}
