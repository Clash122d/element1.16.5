// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface BatchLoaderFactory extends Service
{
    @Deprecated(forRemoval = true)
    default <T> EntityBatchLoader<T> createEntityBatchLoader(final int domainBatchSize, final EntityMappingType entityDescriptor, final SessionFactoryImplementor factory) {
        return this.createEntityBatchLoader(domainBatchSize, entityDescriptor, new LoadQueryInfluencers(factory));
    }
    
     <T> EntityBatchLoader<T> createEntityBatchLoader(final int p0, final EntityMappingType p1, final LoadQueryInfluencers p2);
    
    CollectionBatchLoader createCollectionBatchLoader(final int p0, final LoadQueryInfluencers p1, final PluralAttributeMapping p2, final SessionFactoryImplementor p3);
}
