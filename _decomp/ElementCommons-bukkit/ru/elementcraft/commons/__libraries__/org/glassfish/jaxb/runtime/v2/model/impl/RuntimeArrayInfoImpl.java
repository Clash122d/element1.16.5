// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.NonElement;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.Transducer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeNonElement;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeArrayInfo;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

final class RuntimeArrayInfoImpl extends ArrayInfoImpl<Type, Class, Field, Method> implements RuntimeArrayInfo
{
    RuntimeArrayInfoImpl(final RuntimeModelBuilder builder, final Locatable upstream, final Class arrayType) {
        super((ModelBuilder<Class, Object, Object, Object>)builder, upstream, arrayType);
    }
    
    @Override
    public Class getType() {
        return super.getType();
    }
    
    @Override
    public RuntimeNonElement getItemType() {
        return (RuntimeNonElement)super.getItemType();
    }
    
    @Override
    public <V> Transducer<V> getTransducer() {
        return null;
    }
}
