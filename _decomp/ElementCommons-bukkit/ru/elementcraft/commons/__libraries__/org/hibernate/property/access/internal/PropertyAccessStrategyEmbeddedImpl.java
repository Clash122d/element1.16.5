// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;

public class PropertyAccessStrategyEmbeddedImpl implements PropertyAccessStrategy
{
    public static final PropertyAccessStrategyEmbeddedImpl INSTANCE;
    
    @Override
    public PropertyAccess buildPropertyAccess(final Class<?> containerJavaType, final String propertyName, final boolean setterRequired) {
        return new PropertyAccessEmbeddedImpl(this, containerJavaType, propertyName);
    }
    
    static {
        INSTANCE = new PropertyAccessStrategyEmbeddedImpl();
    }
}
