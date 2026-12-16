// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public interface CallableDescriptor extends DeclarationDescriptorNonRoot, DeclarationDescriptorWithVisibility, Substitutable<CallableDescriptor>
{
    @NotNull
    List<ReceiverParameterDescriptor> getContextReceiverParameters();
    
    @Nullable
    ReceiverParameterDescriptor getExtensionReceiverParameter();
    
    @Nullable
    ReceiverParameterDescriptor getDispatchReceiverParameter();
    
    @NotNull
    List<TypeParameterDescriptor> getTypeParameters();
    
    @Nullable
    KotlinType getReturnType();
    
    @NotNull
    CallableDescriptor getOriginal();
    
    @NotNull
    List<ValueParameterDescriptor> getValueParameters();
    
    boolean hasSynthesizedParameterNames();
    
    @NotNull
    Collection<? extends CallableDescriptor> getOverriddenDescriptors();
    
    @Nullable
     <V> V getUserData(final UserDataKey<V> p0);
    
    public interface UserDataKey<V>
    {
    }
}
