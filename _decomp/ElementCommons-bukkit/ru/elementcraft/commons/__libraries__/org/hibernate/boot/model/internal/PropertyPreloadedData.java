// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;

public class PropertyPreloadedData implements PropertyData
{
    private final AccessType defaultAccess;
    private final String propertyName;
    private final XClass returnedClass;
    
    public PropertyPreloadedData(final AccessType defaultAccess, final String propertyName, final XClass returnedClass) {
        this.defaultAccess = defaultAccess;
        this.propertyName = propertyName;
        this.returnedClass = returnedClass;
    }
    
    PropertyPreloadedData() {
        this(null, null, null);
    }
    
    @Override
    public AccessType getDefaultAccess() throws MappingException {
        return this.defaultAccess;
    }
    
    @Override
    public String getPropertyName() throws MappingException {
        return this.propertyName;
    }
    
    @Override
    public XClass getClassOrElement() throws MappingException {
        return this.getPropertyClass();
    }
    
    @Override
    public XClass getClassOrPluralElement() throws MappingException {
        return this.getPropertyClass();
    }
    
    @Override
    public XClass getPropertyClass() throws MappingException {
        return this.returnedClass;
    }
    
    @Override
    public String getClassOrElementName() throws MappingException {
        return this.getTypeName();
    }
    
    @Override
    public String getTypeName() throws MappingException {
        return (this.returnedClass == null) ? null : this.returnedClass.getName();
    }
    
    @Override
    public XProperty getProperty() {
        return null;
    }
    
    @Override
    public XClass getDeclaringClass() {
        return null;
    }
}
