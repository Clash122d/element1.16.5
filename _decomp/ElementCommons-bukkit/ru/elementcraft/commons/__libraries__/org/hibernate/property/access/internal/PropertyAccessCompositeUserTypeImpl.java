// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import java.lang.reflect.Method;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;

public class PropertyAccessCompositeUserTypeImpl implements PropertyAccess, Getter
{
    private final PropertyAccessStrategyCompositeUserTypeImpl strategy;
    private final int propertyIndex;
    
    public PropertyAccessCompositeUserTypeImpl(final PropertyAccessStrategyCompositeUserTypeImpl strategy, final String property) {
        this.strategy = strategy;
        this.propertyIndex = strategy.sortedPropertyNames.indexOf(property);
    }
    
    @Override
    public PropertyAccessStrategy getPropertyAccessStrategy() {
        return this.strategy;
    }
    
    @Override
    public Getter getGetter() {
        return this;
    }
    
    @Override
    public Setter getSetter() {
        return null;
    }
    
    @Override
    public Object get(final Object owner) {
        return this.strategy.compositeUserType.getPropertyValue(owner, this.propertyIndex);
    }
    
    @Override
    public Object getForInsert(final Object owner, final Map mergeMap, final SharedSessionContractImplementor session) {
        return this.get(owner);
    }
    
    @Override
    public Class<?> getReturnTypeClass() {
        return ReflectHelper.getClass(this.strategy.sortedPropertyTypes.get(this.propertyIndex));
    }
    
    @Override
    public Type getReturnType() {
        return this.strategy.sortedPropertyTypes.get(this.propertyIndex);
    }
    
    @Override
    public Member getMember() {
        return null;
    }
    
    @Override
    public String getMethodName() {
        return null;
    }
    
    @Override
    public Method getMethod() {
        return null;
    }
}
