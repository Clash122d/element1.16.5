// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

public interface PropertyAccessorDescriptor extends VariableAccessorDescriptor
{
    boolean isDefault();
    
    @NotNull
    PropertyDescriptor getCorrespondingProperty();
}
