// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description;

import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDefinition;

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
