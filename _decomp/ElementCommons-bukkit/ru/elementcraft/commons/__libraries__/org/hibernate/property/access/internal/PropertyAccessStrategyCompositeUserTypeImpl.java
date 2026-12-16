// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import java.lang.reflect.Type;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.CompositeUserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;

public class PropertyAccessStrategyCompositeUserTypeImpl implements PropertyAccessStrategy
{
    final CompositeUserType<Object> compositeUserType;
    final List<String> sortedPropertyNames;
    final List<Type> sortedPropertyTypes;
    
    public PropertyAccessStrategyCompositeUserTypeImpl(final CompositeUserType<?> compositeUserType, final List<String> sortedPropertyNames, final List<Type> sortedPropertyTypes) {
        this.compositeUserType = (CompositeUserType<Object>)compositeUserType;
        this.sortedPropertyNames = sortedPropertyNames;
        this.sortedPropertyTypes = sortedPropertyTypes;
    }
    
    @Override
    public PropertyAccess buildPropertyAccess(final Class<?> containerJavaType, final String propertyName, final boolean setterRequired) {
        return new PropertyAccessCompositeUserTypeImpl(this, propertyName);
    }
}
