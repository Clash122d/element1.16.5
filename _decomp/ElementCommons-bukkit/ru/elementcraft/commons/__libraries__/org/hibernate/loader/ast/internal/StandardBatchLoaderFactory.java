// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.CollectionBatchLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.Mapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.EntityBatchLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.BatchLoaderFactory;

public class StandardBatchLoaderFactory implements BatchLoaderFactory
{
    public StandardBatchLoaderFactory(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
    }
    
    @Override
    public <T> EntityBatchLoader<T> createEntityBatchLoader(final int domainBatchSize, final EntityMappingType entityDescriptor, final LoadQueryInfluencers loadQueryInfluencers) {
        final SessionFactoryImplementor factory = loadQueryInfluencers.getSessionFactory();
        final Type identifierType = entityDescriptor.getEntityPersister().getIdentifierType();
        if (identifierType.getColumnSpan(factory) == 1 && MultiKeyLoadHelper.supportsSqlArrayType(factory.getJdbcServices().getDialect()) && identifierType instanceof BasicType) {
            return new EntityBatchLoaderArrayParam<T>(domainBatchSize, entityDescriptor, loadQueryInfluencers);
        }
        return new EntityBatchLoaderInPredicate<T>(domainBatchSize, entityDescriptor, loadQueryInfluencers);
    }
    
    @Override
    public CollectionBatchLoader createCollectionBatchLoader(final int domainBatchSize, final LoadQueryInfluencers influencers, final PluralAttributeMapping attributeMapping, final SessionFactoryImplementor factory) {
        if (attributeMapping.getKeyDescriptor().getJdbcTypeCount() == 1 && MultiKeyLoadHelper.supportsSqlArrayType(factory.getJdbcServices().getDialect())) {
            return new CollectionBatchLoaderArrayParam(domainBatchSize, influencers, attributeMapping, factory);
        }
        return new CollectionBatchLoaderInPredicate(domainBatchSize, influencers, attributeMapping, factory);
    }
}
