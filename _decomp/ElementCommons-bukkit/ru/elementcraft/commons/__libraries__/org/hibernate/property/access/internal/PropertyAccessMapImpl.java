// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import java.lang.reflect.Method;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;

public class PropertyAccessMapImpl implements PropertyAccess
{
    private final Getter getter;
    private final Setter setter;
    private final PropertyAccessStrategyMapImpl strategy;
    
    public PropertyAccessMapImpl(final PropertyAccessStrategyMapImpl strategy, final String propertyName) {
        this.strategy = strategy;
        this.getter = new GetterImpl(propertyName);
        this.setter = new SetterImpl(propertyName);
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
    
    public static class GetterImpl implements Getter
    {
        private final String propertyName;
        
        public GetterImpl(final String propertyName) {
            this.propertyName = propertyName;
        }
        
        @Override
        public Object get(final Object owner) {
            return ((Map)owner).get(this.propertyName);
        }
        
        @Override
        public Object getForInsert(final Object owner, final Map mergeMap, final SharedSessionContractImplementor session) {
            return this.get(owner);
        }
        
        @Override
        public Class<?> getReturnTypeClass() {
            return Object.class;
        }
        
        @Override
        public Type getReturnType() {
            return Object.class;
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
    
    public static class SetterImpl implements Setter
    {
        private final String propertyName;
        
        public SetterImpl(final String propertyName) {
            this.propertyName = propertyName;
        }
        
        @Override
        public void set(final Object target, final Object value) {
            ((Map)target).put(this.propertyName, value);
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
}
