// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;

public class EmbeddableInstantiatorRecordStandard extends AbstractPojoInstantiator implements EmbeddableInstantiator
{
    protected final Constructor<?> constructor;
    
    public EmbeddableInstantiatorRecordStandard(final Class<?> javaType) {
        super(javaType);
        final Class<?>[] componentTypes = ReflectHelper.getRecordComponentTypes(javaType);
        this.constructor = ReflectHelper.getConstructorOrNull(javaType, componentTypes);
    }
    
    @Override
    public Object instantiate(final ValueAccess valuesAccess, final SessionFactoryImplementor sessionFactory) {
        if (this.constructor == null) {
            throw new InstantiationException("Unable to locate constructor for embeddable", this.getMappedPojoClass());
        }
        try {
            return this.constructor.newInstance(valuesAccess.getValues());
        }
        catch (final Exception e) {
            throw new InstantiationException("Could not instantiate entity", this.getMappedPojoClass(), e);
        }
    }
}
