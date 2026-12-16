// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.leangen.geantyref;

import java.lang.reflect.TypeVariable;

class UnresolvedTypeVariableException extends RuntimeException
{
    private static final long serialVersionUID = -1337450928967900324L;
    private final TypeVariable<?> tv;
    
    UnresolvedTypeVariableException(final TypeVariable<?> tv) {
        super("An exact type is requested, but the type contains a type variable that cannot be resolved.\n   Variable: " + tv.getName() + " from " + tv.getGenericDeclaration() + "\n   Hint: This is usually caused by trying to get an exact type when a generic method with no given type parameters is involved.");
        this.tv = tv;
    }
    
    TypeVariable<?> getTypeVariable() {
        return this.tv;
    }
}
