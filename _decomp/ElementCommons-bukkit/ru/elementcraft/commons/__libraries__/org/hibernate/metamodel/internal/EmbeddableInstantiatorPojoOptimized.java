// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.ReflectionOptimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.function.Supplier;

public class EmbeddableInstantiatorPojoOptimized extends AbstractPojoInstantiator implements StandardEmbeddableInstantiator
{
    private final Supplier<EmbeddableMappingType> embeddableMappingAccess;
    private final ReflectionOptimizer.InstantiationOptimizer instantiationOptimizer;
    
    public EmbeddableInstantiatorPojoOptimized(final Class<?> embeddableClass, final Supplier<EmbeddableMappingType> embeddableMappingAccess, final ReflectionOptimizer.InstantiationOptimizer instantiationOptimizer) {
        super(embeddableClass);
        this.embeddableMappingAccess = embeddableMappingAccess;
        this.instantiationOptimizer = instantiationOptimizer;
    }
    
    @Override
    public Object instantiate(final ValueAccess valuesAccess, final SessionFactoryImplementor sessionFactory) {
        final Object embeddable = this.instantiationOptimizer.newInstance();
        final EmbeddableMappingType embeddableMapping = this.embeddableMappingAccess.get();
        final Object[] values = valuesAccess.getValues();
        if (values != null) {
            embeddableMapping.setValues(embeddable, values);
        }
        return embeddable;
    }
}
