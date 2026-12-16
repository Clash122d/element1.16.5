// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.List;
import java.util.function.Function;

public interface GenericSignature
{
    public static final Function<String, Type> NO_SUBSTITUTION = ignored -> null;
    
    boolean requiresGenericSignature();
    
    default String genericSignature() {
        return this.genericSignature(GenericSignature.NO_SUBSTITUTION);
    }
    
    String genericSignature(final Function<String, Type> p0);
    
    default String genericSignatureIfRequired() {
        return this.genericSignatureIfRequired(GenericSignature.NO_SUBSTITUTION);
    }
    
    default String genericSignatureIfRequired(final Function<String, Type> typeVariableSubstitution) {
        return this.requiresGenericSignature() ? this.genericSignature(typeVariableSubstitution) : null;
    }
    
    default void forTypeParameters(final List<TypeVariable> typeParameters, final Function<String, Type> typeVariableSubstitution, final StringBuilder result) {
        GenericSignatureReconstruction.typeParametersSignature(typeParameters, typeVariableSubstitution, result);
    }
    
    default void forType(final Type type, final Function<String, Type> typeVariableSubstitution, final StringBuilder result) {
        GenericSignatureReconstruction.typeSignature(type, typeVariableSubstitution, result);
    }
}
