// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface SqmMultiTableMutationStrategyProvider extends Service
{
    SqmMultiTableMutationStrategy createMutationStrategy(final EntityMappingType p0, final MappingModelCreationProcess p1);
    
    SqmMultiTableInsertStrategy createInsertStrategy(final EntityMappingType p0, final MappingModelCreationProcess p1);
}
