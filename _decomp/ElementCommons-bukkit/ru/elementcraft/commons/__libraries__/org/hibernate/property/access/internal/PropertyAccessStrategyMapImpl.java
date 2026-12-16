// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;

public class PropertyAccessStrategyMapImpl implements PropertyAccessStrategy
{
    public static final PropertyAccessStrategyMapImpl INSTANCE;
    
    @Override
    public PropertyAccess buildPropertyAccess(final Class<?> containerJavaType, final String propertyName, final boolean setterRequired) {
        if (containerJavaType != null && !Map.class.isAssignableFrom(containerJavaType)) {
            throw new IllegalArgumentException(String.format("Expecting class: [%1$s], but containerJavaType is of type: [%2$s] for propertyName: [%3$s]", Map.class.getName(), containerJavaType.getName(), propertyName));
        }
        return new PropertyAccessMapImpl(this, propertyName);
    }
    
    static {
        INSTANCE = new PropertyAccessStrategyMapImpl();
    }
}
