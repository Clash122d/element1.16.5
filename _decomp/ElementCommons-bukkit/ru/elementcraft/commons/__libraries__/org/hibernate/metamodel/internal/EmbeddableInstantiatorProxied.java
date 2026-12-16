// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi.BasicProxyFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.function.Supplier;

public class EmbeddableInstantiatorProxied implements StandardEmbeddableInstantiator
{
    private final Supplier<EmbeddableMappingType> embeddableMappingAccess;
    private final Class<?> proxiedClass;
    private final BasicProxyFactory factory;
    
    public EmbeddableInstantiatorProxied(final Class proxiedClass, final Supplier<EmbeddableMappingType> embeddableMappingAccess, final BasicProxyFactory factory) {
        this.proxiedClass = proxiedClass;
        this.embeddableMappingAccess = embeddableMappingAccess;
        this.factory = factory;
    }
    
    @Override
    public Object instantiate(final ValueAccess valuesAccess, final SessionFactoryImplementor sessionFactory) {
        final Object proxy = this.factory.getProxy();
        final Object[] values = (Object[])((valuesAccess == null) ? null : valuesAccess.getValues());
        if (values != null) {
            final EmbeddableMappingType embeddableMapping = this.embeddableMappingAccess.get();
            embeddableMapping.setValues(proxy, values);
        }
        return proxy;
    }
    
    @Override
    public boolean isInstance(final Object object, final SessionFactoryImplementor sessionFactory) {
        return this.proxiedClass.isInstance(object);
    }
    
    @Override
    public boolean isSameClass(final Object object, final SessionFactoryImplementor sessionFactory) {
        return object.getClass() == this.proxiedClass;
    }
}
