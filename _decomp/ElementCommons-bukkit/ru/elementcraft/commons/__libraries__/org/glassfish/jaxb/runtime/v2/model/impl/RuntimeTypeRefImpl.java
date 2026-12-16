// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.NonElement;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.PropertyInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimePropertyInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeNonElementRef;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.Transducer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeNonElement;
import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeTypeRef;
import java.lang.reflect.Type;

final class RuntimeTypeRefImpl extends TypeRefImpl<Type, Class> implements RuntimeTypeRef
{
    public RuntimeTypeRefImpl(final RuntimeElementPropertyInfoImpl elementPropertyInfo, final QName elementName, final Type type, final boolean isNillable, final String defaultValue) {
        super((ElementPropertyInfoImpl<Type, Object, ?, ?>)elementPropertyInfo, elementName, type, isNillable, defaultValue);
    }
    
    @Override
    public RuntimeNonElement getTarget() {
        return (RuntimeNonElement)super.getTarget();
    }
    
    @Override
    public Transducer getTransducer() {
        return RuntimeModelBuilder.createTransducer(this);
    }
    
    @Override
    public RuntimePropertyInfo getSource() {
        return (RuntimePropertyInfo)this.owner;
    }
}
