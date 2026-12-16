// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.net.bytebuddy.description;

import javax.annotation.Nonnull;
import com.comphenix.net.bytebuddy.utility.nullability.MaybeNull;
import com.comphenix.net.bytebuddy.description.type.TypeDefinition;

public interface DeclaredByType
{
    @MaybeNull
    TypeDefinition getDeclaringType();
    
    public interface WithMandatoryDeclaration extends DeclaredByType
    {
        @Nonnull
        TypeDefinition getDeclaringType();
    }
}
