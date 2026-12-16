// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.LoadingLogger;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoadOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.SqlInPredicateMultiKeyLoader;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.MultiNaturalIdLoader;

public class MultiNaturalIdLoaderInPredicate<E> implements MultiNaturalIdLoader<E>, SqlInPredicateMultiKeyLoader
{
    private final EntityMappingType entityDescriptor;
    
    public MultiNaturalIdLoaderInPredicate(final EntityMappingType entityDescriptor) {
        this.entityDescriptor = entityDescriptor;
    }
    
    @Override
    public <K> List<E> multiLoad(final K[] naturalIds, final MultiNaturalIdLoadOptions options, final SharedSessionContractImplementor session) {
        if (naturalIds == null) {
            throw new IllegalArgumentException("`naturalIds` is null");
        }
        if (naturalIds.length == 0) {
            return Collections.emptyList();
        }
        if (LoadingLogger.LOGGER.isTraceEnabled()) {
            LoadingLogger.LOGGER.tracef("Starting multi natural-id loading for `%s`", this.entityDescriptor.getEntityName());
        }
        final SessionFactoryImplementor sessionFactory = session.getFactory();
        int maxBatchSize;
        if (options.getBatchSize() != null && options.getBatchSize() > 0) {
            maxBatchSize = options.getBatchSize();
        }
        else {
            maxBatchSize = session.getJdbcServices().getJdbcEnvironment().getDialect().getMultiKeyLoadSizingStrategy().determineOptimalBatchLoadSize(this.entityDescriptor.getNaturalIdMapping().getJdbcTypeCount(), naturalIds.length, sessionFactory.getSessionFactoryOptions().inClauseParameterPaddingEnabled());
        }
        final int batchSize = Math.min(maxBatchSize, naturalIds.length);
        final LockOptions lockOptions = (options.getLockOptions() == null) ? new LockOptions(LockMode.NONE) : options.getLockOptions();
        final MultiNaturalIdLoadingBatcher batcher = new MultiNaturalIdLoadingBatcher(this.entityDescriptor, this.entityDescriptor.getNaturalIdMapping(), batchSize, (naturalId, session1) -> this.entityDescriptor.getNaturalIdMapping().normalizeInput(naturalId), session.getLoadQueryInfluencers(), lockOptions, sessionFactory);
        final List<E> results = batcher.multiLoad(naturalIds, options, session);
        if (results.size() == 1) {
            return results;
        }
        if (options.isOrderReturnEnabled()) {
            throw new UnsupportedOperationException("Support for ordered loading by multiple natural-id values is not supported");
        }
        return results;
    }
    
    @Override
    public EntityMappingType getLoadable() {
        return this.entityDescriptor;
    }
}
