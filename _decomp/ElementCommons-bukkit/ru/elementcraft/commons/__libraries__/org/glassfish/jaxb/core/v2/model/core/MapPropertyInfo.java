// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core;

import javax.xml.namespace.QName;

public interface MapPropertyInfo<T, C> extends PropertyInfo<T, C>
{
    QName getXmlName();
    
    boolean isCollectionNillable();
    
    NonElement<T, C> getKeyType();
    
    NonElement<T, C> getValueType();
}
