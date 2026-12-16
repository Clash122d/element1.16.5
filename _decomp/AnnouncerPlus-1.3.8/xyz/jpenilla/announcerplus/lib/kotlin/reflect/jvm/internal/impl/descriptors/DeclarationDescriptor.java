// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;

public interface DeclarationDescriptor extends Named, Annotated
{
    @NotNull
    DeclarationDescriptor getOriginal();
    
    @Nullable
    DeclarationDescriptor getContainingDeclaration();
    
     <R, D> R accept(final DeclarationDescriptorVisitor<R, D> p0, final D p1);
}
