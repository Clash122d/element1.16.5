// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.function.Supplier;

public class EmbeddableInstantiatorDynamicMap extends AbstractDynamicMapInstantiator implements StandardEmbeddableInstantiator
{
    private final Supplier<EmbeddableMappingType> runtimeDescriptorAccess;
    
    public EmbeddableInstantiatorDynamicMap(final Component bootDescriptor, final Supplier<EmbeddableMappingType> runtimeDescriptorAccess) {
        super(bootDescriptor.getRoleName());
        this.runtimeDescriptorAccess = runtimeDescriptorAccess;
    }
    
    @Override
    public Object instantiate(final ValueAccess valuesAccess, final SessionFactoryImplementor sessionFactory) {
        final Map<?, ?> dataMap = this.generateDataMap();
        final Object[] values = (Object[])((valuesAccess == null) ? null : valuesAccess.getValues());
        if (values != null) {
            final EmbeddableMappingType mappingType = this.runtimeDescriptorAccess.get();
            mappingType.setValues(dataMap, values);
        }
        return dataMap;
    }
}
