// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public interface ClassifierDescriptor extends DeclarationDescriptorNonRoot
{
    @NotNull
    TypeConstructor getTypeConstructor();
    
    @NotNull
    SimpleType getDefaultType();
    
    @NotNull
    ClassifierDescriptor getOriginal();
}
