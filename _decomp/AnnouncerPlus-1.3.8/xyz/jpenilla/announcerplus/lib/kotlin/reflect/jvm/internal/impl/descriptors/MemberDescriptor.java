// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

public interface MemberDescriptor extends DeclarationDescriptorNonRoot, DeclarationDescriptorWithVisibility
{
    @NotNull
    Modality getModality();
    
    @NotNull
    DescriptorVisibility getVisibility();
    
    boolean isExpect();
    
    boolean isActual();
    
    boolean isExternal();
}
