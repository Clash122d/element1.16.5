// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.SetterFieldImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.GetterFieldImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;

public class PropertyAccessFieldImpl implements PropertyAccess
{
    private final PropertyAccessStrategyFieldImpl strategy;
    private final Getter getter;
    private final Setter setter;
    
    public PropertyAccessFieldImpl(final PropertyAccessStrategyFieldImpl strategy, final Class<?> containerJavaType, final String propertyName) {
        this.strategy = strategy;
        final Field field = ReflectHelper.findField(containerJavaType, propertyName);
        this.getter = new GetterFieldImpl(containerJavaType, propertyName, field);
        this.setter = new SetterFieldImpl(containerJavaType, propertyName, field);
    }
    
    @Override
    public PropertyAccessStrategy getPropertyAccessStrategy() {
        return this.strategy;
    }
    
    @Override
    public Getter getGetter() {
        return this.getter;
    }
    
    @Override
    public Setter getSetter() {
        return this.setter;
    }
}
