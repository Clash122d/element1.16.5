// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class EmbeddableInstantiatorPojoStandard extends AbstractPojoInstantiator implements StandardEmbeddableInstantiator
{
    private static final CoreMessageLogger LOG;
    private final Supplier<EmbeddableMappingType> embeddableMappingAccess;
    private final Constructor<?> constructor;
    
    public EmbeddableInstantiatorPojoStandard(final Class<?> embeddableClass, final Supplier<EmbeddableMappingType> embeddableMappingAccess) {
        super(embeddableClass);
        this.embeddableMappingAccess = embeddableMappingAccess;
        this.constructor = resolveConstructor(embeddableClass);
    }
    
    protected static Constructor<?> resolveConstructor(final Class<?> mappedPojoClass) {
        try {
            return ReflectHelper.getDefaultConstructor(mappedPojoClass);
        }
        catch (final PropertyNotFoundException e) {
            EmbeddableInstantiatorPojoStandard.LOG.noDefaultConstructor(mappedPojoClass.getName());
            return null;
        }
    }
    
    @Override
    public Object instantiate(final ValueAccess valuesAccess, final SessionFactoryImplementor sessionFactory) {
        if (this.isAbstract()) {
            throw new InstantiationException("Cannot instantiate abstract class or interface", this.getMappedPojoClass());
        }
        if (this.constructor == null) {
            throw new InstantiationException("Unable to locate constructor for embeddable", this.getMappedPojoClass());
        }
        try {
            final Object[] values = (Object[])((valuesAccess == null) ? null : valuesAccess.getValues());
            final Object instance = this.constructor.newInstance(new Object[0]);
            if (values != null) {
                this.embeddableMappingAccess.get().setValues(instance, values);
            }
            return instance;
        }
        catch (final Exception e) {
            throw new InstantiationException("Could not instantiate entity", this.getMappedPojoClass(), e);
        }
    }
    
    static {
        LOG = CoreLogging.messageLogger(PojoInstantiatorImpl.class);
    }
}
