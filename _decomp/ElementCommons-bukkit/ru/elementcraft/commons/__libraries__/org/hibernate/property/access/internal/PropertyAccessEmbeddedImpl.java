// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal;

import java.lang.reflect.Method;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;

public class PropertyAccessEmbeddedImpl implements PropertyAccess
{
    private final PropertyAccessStrategyEmbeddedImpl strategy;
    private final GetterImpl getter;
    
    public PropertyAccessEmbeddedImpl(final PropertyAccessStrategyEmbeddedImpl strategy, final Class<?> containerType, final String propertyName) {
        this.strategy = strategy;
        this.getter = new GetterImpl(containerType);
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
        return SetterImpl.INSTANCE;
    }
    
    private static class GetterImpl implements Getter
    {
        private final Class<?> containerType;
        
        public GetterImpl(final Class<?> containerType) {
            this.containerType = containerType;
        }
        
        @Override
        public Object get(final Object owner) {
            return owner;
        }
        
        @Override
        public Object getForInsert(final Object owner, final Map mergeMap, final SharedSessionContractImplementor session) {
            return owner;
        }
        
        @Override
        public Class<?> getReturnTypeClass() {
            return this.containerType;
        }
        
        @Override
        public Type getReturnType() {
            return this.containerType;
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
    
    private static class SetterImpl implements Setter
    {
        public static final SetterImpl INSTANCE;
        
        @Override
        public void set(final Object target, final Object value) {
        }
        
        @Override
        public String getMethodName() {
            return null;
        }
        
        @Override
        public Method getMethod() {
            return null;
        }
        
        static {
            INSTANCE = new SetterImpl();
        }
    }
}
