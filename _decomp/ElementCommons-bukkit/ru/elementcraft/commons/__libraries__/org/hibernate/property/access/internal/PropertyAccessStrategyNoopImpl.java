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
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;

public class PropertyAccessStrategyNoopImpl implements PropertyAccessStrategy
{
    public static final PropertyAccessStrategyNoopImpl INSTANCE;
    
    @Override
    public PropertyAccess buildPropertyAccess(final Class<?> containerJavaType, final String propertyName, final boolean setterRequired) {
        return PropertyAccessNoopImpl.INSTANCE;
    }
    
    static {
        INSTANCE = new PropertyAccessStrategyNoopImpl();
    }
    
    private static class PropertyAccessNoopImpl implements PropertyAccess
    {
        public static final PropertyAccessNoopImpl INSTANCE;
        
        @Override
        public PropertyAccessStrategy getPropertyAccessStrategy() {
            return PropertyAccessStrategyNoopImpl.INSTANCE;
        }
        
        @Override
        public Getter getGetter() {
            return GetterImpl.INSTANCE;
        }
        
        @Override
        public Setter getSetter() {
            return SetterImpl.INSTANCE;
        }
        
        static {
            INSTANCE = new PropertyAccessNoopImpl();
        }
    }
    
    private static class GetterImpl implements Getter
    {
        public static final GetterImpl INSTANCE;
        
        @Override
        public Object get(final Object owner) {
            return null;
        }
        
        @Override
        public Object getForInsert(final Object owner, final Map mergeMap, final SharedSessionContractImplementor session) {
            return null;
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
        
        static {
            INSTANCE = new GetterImpl();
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
