// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core;

import javax.xml.namespace.QName;

public interface AttributePropertyInfo<T, C> extends PropertyInfo<T, C>, NonElementRef<T, C>
{
    NonElement<T, C> getTarget();
    
    boolean isRequired();
    
    QName getXmlName();
    
    Adapter<T, C> getAdapter();
}
