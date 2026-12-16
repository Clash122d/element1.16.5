// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy.pojo.bytebuddy;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.BytecodeProviderInitiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BytecodeProvider;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.SessionFactoryRegistry;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.AbstractLazyInitializer;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.internal.bytebuddy.BytecodeProviderImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.AbstractSerializableProxy;

public final class SerializableProxy extends AbstractSerializableProxy
{
    private final Class<?> persistentClass;
    private final Class<?>[] interfaces;
    private final String identifierGetterMethodName;
    private final Class<?> identifierGetterMethodClass;
    private final String identifierSetterMethodName;
    private final Class<?> identifierSetterMethodClass;
    private final Class<?>[] identifierSetterMethodParams;
    private final CompositeType componentIdType;
    private static volatile BytecodeProviderImpl fallbackBytecodeProvider;
    
    public SerializableProxy(final String entityName, final Class<?> persistentClass, final Class<?>[] interfaces, final Object id, final Boolean readOnly, final String sessionFactoryUuid, final String sessionFactoryName, final boolean allowLoadOutsideTransaction, final Method getIdentifierMethod, final Method setIdentifierMethod, final CompositeType componentIdType) {
        super(entityName, id, readOnly, sessionFactoryUuid, sessionFactoryName, allowLoadOutsideTransaction);
        this.persistentClass = persistentClass;
        this.interfaces = interfaces;
        if (getIdentifierMethod != null) {
            this.identifierGetterMethodName = getIdentifierMethod.getName();
            this.identifierGetterMethodClass = getIdentifierMethod.getDeclaringClass();
        }
        else {
            this.identifierGetterMethodName = null;
            this.identifierGetterMethodClass = null;
        }
        if (setIdentifierMethod != null) {
            this.identifierSetterMethodName = setIdentifierMethod.getName();
            this.identifierSetterMethodClass = setIdentifierMethod.getDeclaringClass();
            this.identifierSetterMethodParams = setIdentifierMethod.getParameterTypes();
        }
        else {
            this.identifierSetterMethodName = null;
            this.identifierSetterMethodClass = null;
            this.identifierSetterMethodParams = null;
        }
        this.componentIdType = componentIdType;
    }
    
    @Override
    protected String getEntityName() {
        return super.getEntityName();
    }
    
    @Override
    protected Object getId() {
        return super.getId();
    }
    
    Class<?> getPersistentClass() {
        return this.persistentClass;
    }
    
    Class<?>[] getInterfaces() {
        return this.interfaces;
    }
    
    String getIdentifierGetterMethodName() {
        return this.identifierGetterMethodName;
    }
    
    Class<?> getIdentifierGetterMethodClass() {
        return this.identifierGetterMethodClass;
    }
    
    String getIdentifierSetterMethodName() {
        return this.identifierSetterMethodName;
    }
    
    Class<?> getIdentifierSetterMethodClass() {
        return this.identifierSetterMethodClass;
    }
    
    Class<?>[] getIdentifierSetterMethodParams() {
        return this.identifierSetterMethodParams;
    }
    
    CompositeType getComponentIdType() {
        return this.componentIdType;
    }
    
    private Object readResolve() {
        final SessionFactoryImplementor sessionFactory = retrieveMatchingSessionFactory(this.sessionFactoryUuid, this.sessionFactoryName);
        final BytecodeProviderImpl byteBuddyBytecodeProvider = retrieveByteBuddyBytecodeProvider(sessionFactory);
        final HibernateProxy proxy = byteBuddyBytecodeProvider.getByteBuddyProxyHelper().deserializeProxy(this);
        this.afterDeserialization((AbstractLazyInitializer)proxy.getHibernateLazyInitializer());
        return proxy;
    }
    
    private static SessionFactoryImplementor retrieveMatchingSessionFactory(final String sessionFactoryUuid, final String sessionFactoryName) {
        Objects.requireNonNull(sessionFactoryUuid);
        return SessionFactoryRegistry.INSTANCE.findSessionFactory(sessionFactoryUuid, sessionFactoryName);
    }
    
    private static BytecodeProviderImpl retrieveByteBuddyBytecodeProvider(final SessionFactoryImplementor sessionFactory) {
        if (sessionFactory == null) {
            return getFallbackBytecodeProvider();
        }
        return castBytecodeProvider(sessionFactory.getServiceRegistry().getService(BytecodeProvider.class));
    }
    
    private static BytecodeProviderImpl getFallbackBytecodeProvider() {
        BytecodeProviderImpl provider = SerializableProxy.fallbackBytecodeProvider;
        if (provider == null) {
            provider = (SerializableProxy.fallbackBytecodeProvider = castBytecodeProvider(BytecodeProviderInitiator.buildDefaultBytecodeProvider()));
        }
        return provider;
    }
    
    private static BytecodeProviderImpl castBytecodeProvider(final BytecodeProvider bytecodeProvider) {
        if (bytecodeProvider instanceof BytecodeProviderImpl) {
            return (BytecodeProviderImpl)bytecodeProvider;
        }
        throw new IllegalStateException("Unable to deserialize a SerializableProxy proxy: the bytecode provider is not ByteBuddy.");
    }
}
