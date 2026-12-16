// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.NonElement;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeTypeInfo;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeNonElement;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.Accessor;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeMapPropertyInfo;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

class RuntimeMapPropertyInfoImpl extends MapPropertyInfoImpl<Type, Class, Field, Method> implements RuntimeMapPropertyInfo
{
    private final Accessor acc;
    
    RuntimeMapPropertyInfoImpl(final RuntimeClassInfoImpl classInfo, final PropertySeed<Type, Class, Field, Method> seed) {
        super(classInfo, seed);
        this.acc = ((RuntimeClassInfoImpl.RuntimePropertySeed)seed).getAccessor();
    }
    
    @Override
    public Accessor getAccessor() {
        return this.acc;
    }
    
    @Override
    public boolean elementOnlyContent() {
        return true;
    }
    
    @Override
    public RuntimeNonElement getKeyType() {
        return (RuntimeNonElement)super.getKeyType();
    }
    
    @Override
    public RuntimeNonElement getValueType() {
        return (RuntimeNonElement)super.getValueType();
    }
    
    @Override
    public List<? extends RuntimeTypeInfo> ref() {
        return (List)super.ref();
    }
}
