// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.LazyAttributeLoadingInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class EntityInstantiatorPojoStandard extends AbstractEntityInstantiatorPojo
{
    private static final CoreMessageLogger LOG;
    private final EntityMetamodel entityMetamodel;
    private final Class<?> proxyInterface;
    private final boolean applyBytecodeInterception;
    private final Constructor<?> constructor;
    
    public EntityInstantiatorPojoStandard(final EntityMetamodel entityMetamodel, final PersistentClass persistentClass, final JavaType<?> javaType) {
        super(entityMetamodel, persistentClass, javaType);
        this.entityMetamodel = entityMetamodel;
        this.proxyInterface = persistentClass.getProxyInterface();
        this.constructor = (this.isAbstract() ? null : resolveConstructor(this.getMappedPojoClass()));
        this.applyBytecodeInterception = ManagedTypeHelper.isPersistentAttributeInterceptableType(persistentClass.getMappedClass());
    }
    
    protected static Constructor<?> resolveConstructor(final Class<?> mappedPojoClass) {
        try {
            return ReflectHelper.getDefaultConstructor(mappedPojoClass);
        }
        catch (final PropertyNotFoundException e) {
            EntityInstantiatorPojoStandard.LOG.noDefaultConstructor(mappedPojoClass.getName());
            return null;
        }
    }
    
    @Override
    public boolean canBeInstantiated() {
        return this.constructor != null;
    }
    
    @Override
    protected Object applyInterception(final Object entity) {
        if (this.applyBytecodeInterception) {
            ManagedTypeHelper.asPersistentAttributeInterceptable(entity).$$_hibernate_setInterceptor(new LazyAttributeLoadingInterceptor(this.entityMetamodel.getName(), null, this.entityMetamodel.getBytecodeEnhancementMetadata().getLazyAttributesMetadata().getLazyAttributeNames(), null));
        }
        return entity;
    }
    
    @Override
    public boolean isInstance(final Object object, final SessionFactoryImplementor sessionFactory) {
        return super.isInstance(object, sessionFactory) || (this.proxyInterface != null && this.proxyInterface.isInstance(object));
    }
    
    @Override
    public Object instantiate(final SessionFactoryImplementor sessionFactory) {
        if (this.isAbstract()) {
            throw new InstantiationException("Cannot instantiate abstract class or interface", this.getMappedPojoClass());
        }
        if (this.constructor == null) {
            throw new InstantiationException("No default constructor for entity", this.getMappedPojoClass());
        }
        try {
            return this.applyInterception(this.constructor.newInstance((Object[])null));
        }
        catch (final Exception e) {
            throw new InstantiationException("Could not instantiate entity", this.getMappedPojoClass(), e);
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(EntityInstantiatorPojoStandard.class);
    }
}
