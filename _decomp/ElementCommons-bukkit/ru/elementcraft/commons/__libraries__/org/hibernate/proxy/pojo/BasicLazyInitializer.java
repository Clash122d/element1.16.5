// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy.pojo;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MarkerObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LazyInitializationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CompositeType;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.AbstractLazyInitializer;

public abstract class BasicLazyInitializer extends AbstractLazyInitializer
{
    protected static final Object INVOKE_IMPLEMENTATION;
    protected final Class<?> persistentClass;
    protected final Method getIdentifierMethod;
    protected final Method setIdentifierMethod;
    protected final boolean overridesEquals;
    protected final CompositeType componentIdType;
    private Object replacement;
    
    protected BasicLazyInitializer(final String entityName, final Class<?> persistentClass, final Object id, final Method getIdentifierMethod, final Method setIdentifierMethod, final CompositeType componentIdType, final SharedSessionContractImplementor session, final boolean overridesEquals) {
        super(entityName, id, session);
        this.persistentClass = persistentClass;
        this.getIdentifierMethod = getIdentifierMethod;
        this.setIdentifierMethod = setIdentifierMethod;
        this.componentIdType = componentIdType;
        this.overridesEquals = overridesEquals;
    }
    
    protected abstract Object serializableProxy();
    
    protected final Object invoke(final Method method, final Object[] args, final Object proxy) throws Throwable {
        final String methodName = method.getName();
        final int params = args.length;
        if (params == 0) {
            if ("writeReplace".equals(methodName)) {
                return this.getReplacement();
            }
            if (!this.overridesEquals && "hashCode".equals(methodName)) {
                return System.identityHashCode(proxy);
            }
            if (this.isUninitialized() && method.equals(this.getIdentifierMethod)) {
                return this.getIdentifier();
            }
            if ("getHibernateLazyInitializer".equals(methodName)) {
                return this;
            }
        }
        else if (params == 1) {
            if (!this.overridesEquals && "equals".equals(methodName)) {
                return args[0] == proxy;
            }
            if (method.equals(this.setIdentifierMethod)) {
                this.initialize();
                this.setIdentifier(args[0]);
                return BasicLazyInitializer.INVOKE_IMPLEMENTATION;
            }
        }
        if (this.componentIdType != null && this.componentIdType.isMethodOf(method)) {
            return method.invoke(this.getIdentifier(), args);
        }
        return BasicLazyInitializer.INVOKE_IMPLEMENTATION;
    }
    
    private Object getReplacement() {
        this.initializeWithoutLoadIfPossible();
        if (this.isUninitialized()) {
            if (this.replacement == null) {
                this.prepareForPossibleLoadingOutsideTransaction();
                this.replacement = this.serializableProxy();
            }
            return this.replacement;
        }
        return this.getTarget();
    }
    
    @Override
    public final Class<?> getPersistentClass() {
        return this.persistentClass;
    }
    
    @Override
    public Class<?> getImplementationClass() {
        if (!this.isUninitialized()) {
            return this.getImplementation().getClass();
        }
        final SharedSessionContractImplementor session = this.getSession();
        if (session == null) {
            throw new LazyInitializationException("could not retrieve real entity class [" + this.getEntityName() + "#" + this.getIdentifier() + "] - no Session");
        }
        final SessionFactoryImplementor factory = session.getFactory();
        final EntityPersister entityDescriptor = factory.getMappingMetamodel().getEntityDescriptor(this.getEntityName());
        if (entityDescriptor.getEntityMetamodel().hasSubclasses()) {
            return this.getImplementation().getClass();
        }
        return this.persistentClass;
    }
    
    static {
        INVOKE_IMPLEMENTATION = new MarkerObject("INVOKE_IMPLEMENTATION");
    }
}
