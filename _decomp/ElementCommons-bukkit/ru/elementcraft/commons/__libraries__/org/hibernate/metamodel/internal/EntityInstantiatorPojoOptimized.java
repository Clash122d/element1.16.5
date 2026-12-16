// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.tuple.entity.EntityMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;

public class EntityInstantiatorPojoOptimized extends AbstractEntityInstantiatorPojo
{
    private final ReflectionOptimizer.InstantiationOptimizer instantiationOptimizer;
    
    public EntityInstantiatorPojoOptimized(final EntityMetamodel entityMetamodel, final PersistentClass persistentClass, final JavaType<?> javaType, final ReflectionOptimizer.InstantiationOptimizer instantiationOptimizer) {
        super(entityMetamodel, persistentClass, javaType);
        this.instantiationOptimizer = instantiationOptimizer;
    }
    
    @Override
    public Object instantiate(final SessionFactoryImplementor sessionFactory) {
        return this.applyInterception(this.instantiationOptimizer.newInstance());
    }
}
