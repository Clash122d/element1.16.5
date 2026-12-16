// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core;

import javax.xml.namespace.QName;

public interface Element<T, C> extends TypeInfo<T, C>
{
    QName getElementName();
    
    Element<T, C> getSubstitutionHead();
    
    ClassInfo<T, C> getScope();
}
