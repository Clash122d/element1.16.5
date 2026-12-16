// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.function.Function;

public interface Descriptor
{
    public static final Function<String, Type> NO_SUBSTITUTION = ignored -> null;
    
    default String descriptor() {
        return this.descriptor(Descriptor.NO_SUBSTITUTION);
    }
    
    String descriptor(final Function<String, Type> p0);
    
    default void forType(final Type type, final Function<String, Type> typeVariableSubstitution, final StringBuilder result) {
        DescriptorReconstruction.typeDescriptor(type, typeVariableSubstitution, result);
    }
}
