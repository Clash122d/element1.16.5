// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.PropertyKind;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ValuePropertyInfo;

class ValuePropertyInfoImpl<TypeT, ClassDeclT, FieldT, MethodT> extends SingleTypePropertyInfoImpl<TypeT, ClassDeclT, FieldT, MethodT> implements ValuePropertyInfo<TypeT, ClassDeclT>
{
    ValuePropertyInfoImpl(final ClassInfoImpl<TypeT, ClassDeclT, FieldT, MethodT> parent, final PropertySeed<TypeT, ClassDeclT, FieldT, MethodT> seed) {
        super(parent, seed);
    }
    
    @Override
    public PropertyKind kind() {
        return PropertyKind.VALUE;
    }
}
