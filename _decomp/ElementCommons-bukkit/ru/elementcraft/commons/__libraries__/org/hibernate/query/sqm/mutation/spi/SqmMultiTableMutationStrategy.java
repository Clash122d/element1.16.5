// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;

public interface SqmMultiTableMutationStrategy
{
    default void prepare(final MappingModelCreationProcess mappingModelCreationProcess, final JdbcConnectionAccess connectionAccess) {
    }
    
    default void release(final SessionFactoryImplementor sessionFactory, final JdbcConnectionAccess connectionAccess) {
    }
    
    int executeUpdate(final SqmUpdateStatement<?> p0, final DomainParameterXref p1, final DomainQueryExecutionContext p2);
    
    int executeDelete(final SqmDeleteStatement<?> p0, final DomainParameterXref p1, final DomainQueryExecutionContext p2);
}
