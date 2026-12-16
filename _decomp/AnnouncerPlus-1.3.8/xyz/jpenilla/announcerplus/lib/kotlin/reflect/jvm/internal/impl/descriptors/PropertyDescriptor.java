// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public interface PropertyDescriptor extends CallableMemberDescriptor, VariableDescriptorWithAccessors
{
    @Nullable
    PropertyGetterDescriptor getGetter();
    
    @Nullable
    PropertySetterDescriptor getSetter();
    
    @NotNull
    List<PropertyAccessorDescriptor> getAccessors();
    
    @NotNull
    PropertyDescriptor getOriginal();
    
    @NotNull
    Collection<? extends PropertyDescriptor> getOverriddenDescriptors();
    
    @Nullable
    FieldDescriptor getBackingField();
    
    @Nullable
    FieldDescriptor getDelegateField();
    
    PropertyDescriptor substitute(@NotNull final TypeSubstitutor p0);
}
