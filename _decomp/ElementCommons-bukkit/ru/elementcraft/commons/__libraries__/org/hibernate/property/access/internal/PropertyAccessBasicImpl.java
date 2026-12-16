// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.SetterMethodImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.GetterMethodImpl;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;

public class PropertyAccessBasicImpl implements PropertyAccess
{
    private static final Logger log;
    private final PropertyAccessStrategyBasicImpl strategy;
    private final GetterMethodImpl getter;
    private final SetterMethodImpl setter;
    
    public PropertyAccessBasicImpl(final PropertyAccessStrategyBasicImpl strategy, final Class<?> containerJavaType, final String propertyName, final boolean setterRequired) {
        this.strategy = strategy;
        final Method getterMethod = ReflectHelper.findGetterMethod(containerJavaType, propertyName);
        this.getter = new GetterMethodImpl(containerJavaType, propertyName, getterMethod);
        Method setterMethod;
        if (setterRequired) {
            setterMethod = ReflectHelper.findSetterMethod(containerJavaType, propertyName, getterMethod.getReturnType());
        }
        else {
            setterMethod = ReflectHelper.setterMethodOrNull(containerJavaType, propertyName, getterMethod.getReturnType());
        }
        this.setter = ((setterMethod != null) ? new SetterMethodImpl(containerJavaType, propertyName, setterMethod) : null);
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
    
    static {
        log = Logger.getLogger(PropertyAccessBasicImpl.class);
    }
}
