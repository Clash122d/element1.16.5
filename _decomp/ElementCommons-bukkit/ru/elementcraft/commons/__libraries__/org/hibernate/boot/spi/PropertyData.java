// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;

public interface PropertyData
{
    AccessType getDefaultAccess();
    
    String getPropertyName() throws MappingException;
    
    XClass getClassOrElement() throws MappingException;
    
    XClass getClassOrPluralElement() throws MappingException;
    
    XClass getPropertyClass() throws MappingException;
    
    String getClassOrElementName() throws MappingException;
    
    String getTypeName() throws MappingException;
    
    XProperty getProperty();
    
    XClass getDeclaringClass();
}
