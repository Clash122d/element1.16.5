// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.SessionFactoryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategyProvider;

public class SqmMultiTableMutationStrategyProviderStandard implements SqmMultiTableMutationStrategyProvider
{
    @Override
    public SqmMultiTableMutationStrategy createMutationStrategy(final EntityMappingType rootEntityDescriptor, final MappingModelCreationProcess creationProcess) {
        final RuntimeModelCreationContext creationContext = creationProcess.getCreationContext();
        final SessionFactoryOptions options = creationContext.getSessionFactoryOptions();
        final SqmMultiTableMutationStrategy specifiedStrategy = options.getCustomSqmMultiTableMutationStrategy();
        if (specifiedStrategy != null) {
            return specifiedStrategy;
        }
        return creationContext.getDialect().getFallbackSqmMutationStrategy(rootEntityDescriptor, creationContext);
    }
    
    @Override
    public SqmMultiTableInsertStrategy createInsertStrategy(final EntityMappingType rootEntityDescriptor, final MappingModelCreationProcess creationProcess) {
        final RuntimeModelCreationContext creationContext = creationProcess.getCreationContext();
        final SessionFactoryOptions options = creationContext.getSessionFactoryOptions();
        final SqmMultiTableInsertStrategy specifiedStrategy = options.getCustomSqmMultiTableInsertStrategy();
        if (specifiedStrategy != null) {
            return specifiedStrategy;
        }
        return creationContext.getDialect().getFallbackSqmInsertStrategy(rootEntityDescriptor, creationContext);
    }
}
