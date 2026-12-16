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
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;

public class PropertyAccessStrategyBackRefImpl implements PropertyAccessStrategy
{
    public static final Serializable UNKNOWN;
    private final String entityName;
    private final String propertyName;
    
    public PropertyAccessStrategyBackRefImpl(final String collectionRole, final String entityName) {
        this.entityName = entityName;
        this.propertyName = collectionRole.substring(entityName.length() + 1);
    }
    
    @Override
    public PropertyAccess buildPropertyAccess(final Class<?> containerJavaType, final String propertyName, final boolean setterRequired) {
        return new PropertyAccessBackRefImpl(this);
    }
    
    static {
        UNKNOWN = new Serializable() {
            @Override
            public String toString() {
                return "<unknown>";
            }
            
            public Object readResolve() {
                return PropertyAccessStrategyBackRefImpl.UNKNOWN;
            }
        };
    }
    
    private static class PropertyAccessBackRefImpl implements PropertyAccess
    {
        private final PropertyAccessStrategyBackRefImpl strategy;
        private final GetterImpl getter;
        
        public PropertyAccessBackRefImpl(final PropertyAccessStrategyBackRefImpl strategy) {
            this.strategy = strategy;
            this.getter = new GetterImpl(strategy.entityName, strategy.propertyName);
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
    }
    
    private static class GetterImpl implements Getter
    {
        private final String entityName;
        private final String propertyName;
        
        public GetterImpl(final String entityName, final String propertyName) {
            this.entityName = entityName;
            this.propertyName = propertyName;
        }
        
        @Override
        public Object get(final Object owner) {
            return PropertyAccessStrategyBackRefImpl.UNKNOWN;
        }
        
        @Override
        public Object getForInsert(final Object owner, final Map mergeMap, final SharedSessionContractImplementor session) {
            return session.getPersistenceContextInternal().getOwnerId(this.entityName, this.propertyName, owner, mergeMap);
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
