// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XProperty;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.PropertyData;

public class WrappedInferredData implements PropertyData
{
    private final PropertyData wrappedInferredData;
    private final String propertyName;
    
    public WrappedInferredData(final PropertyData inferredData, final String suffix) {
        this.wrappedInferredData = inferredData;
        this.propertyName = StringHelper.qualify(inferredData.getPropertyName(), suffix);
    }
    
    @Override
    public XClass getClassOrElement() throws MappingException {
        return this.wrappedInferredData.getClassOrElement();
    }
    
    @Override
    public XClass getClassOrPluralElement() throws MappingException {
        return this.wrappedInferredData.getClassOrPluralElement();
    }
    
    @Override
    public String getClassOrElementName() throws MappingException {
        return this.wrappedInferredData.getClassOrElementName();
    }
    
    @Override
    public AccessType getDefaultAccess() {
        return this.wrappedInferredData.getDefaultAccess();
    }
    
    @Override
    public XProperty getProperty() {
        return this.wrappedInferredData.getProperty();
    }
    
    @Override
    public XClass getDeclaringClass() {
        return this.wrappedInferredData.getDeclaringClass();
    }
    
    @Override
    public XClass getPropertyClass() throws MappingException {
        return this.wrappedInferredData.getPropertyClass();
    }
    
    @Override
    public String getPropertyName() throws MappingException {
        return this.propertyName;
    }
    
    @Override
    public String getTypeName() throws MappingException {
        return this.wrappedInferredData.getTypeName();
    }
}
