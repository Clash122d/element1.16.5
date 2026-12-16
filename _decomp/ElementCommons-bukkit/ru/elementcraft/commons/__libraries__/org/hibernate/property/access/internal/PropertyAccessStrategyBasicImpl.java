// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;

public class PropertyAccessStrategyBasicImpl implements PropertyAccessStrategy
{
    public static final PropertyAccessStrategyBasicImpl INSTANCE;
    
    @Override
    public PropertyAccess buildPropertyAccess(final Class<?> containerJavaType, final String propertyName, final boolean setterRequired) {
        return new PropertyAccessBasicImpl(this, containerJavaType, propertyName, setterRequired);
    }
    
    static {
        INSTANCE = new PropertyAccessStrategyBasicImpl();
    }
}
