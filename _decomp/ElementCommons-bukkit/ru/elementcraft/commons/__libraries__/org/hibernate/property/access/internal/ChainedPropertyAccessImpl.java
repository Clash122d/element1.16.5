// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import java.lang.reflect.Method;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;

public class ChainedPropertyAccessImpl implements PropertyAccess, Getter, Setter
{
    private final PropertyAccess[] propertyAccesses;
    
    public ChainedPropertyAccessImpl(final PropertyAccess... propertyAccesses) {
        this.propertyAccesses = propertyAccesses;
    }
    
    @Override
    public PropertyAccessStrategy getPropertyAccessStrategy() {
        return this.propertyAccesses[0].getPropertyAccessStrategy();
    }
    
    @Override
    public Getter getGetter() {
        return this;
    }
    
    @Override
    public Setter getSetter() {
        return this;
    }
    
    @Override
    public Object get(final Object owner) {
        Object result = owner;
        for (int i = 0; i < this.propertyAccesses.length; ++i) {
            result = this.propertyAccesses[i].getGetter().get(NullnessUtil.castNonNull(result));
        }
        return result;
    }
    
    @Override
    public Object getForInsert(final Object owner, final Map mergeMap, final SharedSessionContractImplementor session) {
        Object result = owner;
        for (int i = 0; i < this.propertyAccesses.length; ++i) {
            result = this.propertyAccesses[i].getGetter().getForInsert(NullnessUtil.castNonNull(result), mergeMap, session);
        }
        return result;
    }
    
    @Override
    public void set(final Object target, final Object value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Class<?> getReturnTypeClass() {
        return this.propertyAccesses[this.propertyAccesses.length - 1].getGetter().getReturnTypeClass();
    }
    
    @Override
    public Type getReturnType() {
        return this.propertyAccesses[this.propertyAccesses.length - 1].getGetter().getReturnType();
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
