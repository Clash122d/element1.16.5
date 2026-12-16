// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;

public class PropertyAccessStrategyEnhancedImpl implements PropertyAccessStrategy
{
    private final AccessType classAccessType;
    public static PropertyAccessStrategyEnhancedImpl STANDARD;
    public static PropertyAccessStrategyEnhancedImpl FIELD;
    public static PropertyAccessStrategyEnhancedImpl PROPERTY;
    
    public static PropertyAccessStrategyEnhancedImpl with(final AccessType getterAccessType) {
        if (getterAccessType == null) {
            return PropertyAccessStrategyEnhancedImpl.STANDARD;
        }
        switch (getterAccessType) {
            case FIELD: {
                return PropertyAccessStrategyEnhancedImpl.FIELD;
            }
            case PROPERTY: {
                return PropertyAccessStrategyEnhancedImpl.PROPERTY;
            }
            default: {
                return PropertyAccessStrategyEnhancedImpl.STANDARD;
            }
        }
    }
    
    public PropertyAccessStrategyEnhancedImpl(final AccessType classAccessType) {
        this.classAccessType = classAccessType;
    }
    
    @Override
    public PropertyAccess buildPropertyAccess(final Class<?> containerJavaType, final String propertyName, final boolean setterRequired) {
        return new PropertyAccessEnhancedImpl(this, containerJavaType, propertyName, this.classAccessType);
    }
    
    static {
        PropertyAccessStrategyEnhancedImpl.STANDARD = new PropertyAccessStrategyEnhancedImpl(null);
        PropertyAccessStrategyEnhancedImpl.FIELD = new PropertyAccessStrategyEnhancedImpl(AccessType.FIELD);
        PropertyAccessStrategyEnhancedImpl.PROPERTY = new PropertyAccessStrategyEnhancedImpl(AccessType.PROPERTY);
    }
}
