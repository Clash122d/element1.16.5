// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;

abstract class IdentityEqualityType extends TypeBase
{
    private static final long serialVersionUID = 1L;
    
    protected IdentityEqualityType(final Class<?> raw, final TypeBindings bindings, final JavaType superClass, final JavaType[] superInts, final int hash, final Object valueHandler, final Object typeHandler, final boolean asStatic) {
        super(raw, bindings, superClass, superInts, hash, valueHandler, typeHandler, asStatic);
    }
    
    @Override
    public final boolean equals(final Object o) {
        return o == this;
    }
    
    @Override
    public final int hashCode() {
        return System.identityHashCode(this);
    }
}
