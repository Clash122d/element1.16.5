// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.Instantiator;

public abstract class AbstractPojoInstantiator implements Instantiator
{
    private final Class<?> mappedPojoClass;
    private final boolean isAbstract;
    
    public AbstractPojoInstantiator(final Class<?> mappedPojoClass) {
        this.mappedPojoClass = mappedPojoClass;
        this.isAbstract = ReflectHelper.isAbstractClass(mappedPojoClass);
    }
    
    public Class<?> getMappedPojoClass() {
        return this.mappedPojoClass;
    }
    
    public boolean isAbstract() {
        return this.isAbstract;
    }
    
    @Override
    public boolean isInstance(final Object object, final SessionFactoryImplementor sessionFactory) {
        return this.mappedPojoClass.isInstance(object);
    }
    
    @Override
    public boolean isSameClass(final Object object, final SessionFactoryImplementor sessionFactory) {
        return object.getClass() == this.mappedPojoClass;
    }
}
