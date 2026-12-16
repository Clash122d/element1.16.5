// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.MappingModelCreationProcess;

public interface SqmMultiTableInsertStrategy
{
    default void prepare(final MappingModelCreationProcess mappingModelCreationProcess, final JdbcConnectionAccess connectionAccess) {
    }
    
    default void release(final SessionFactoryImplementor sessionFactory, final JdbcConnectionAccess connectionAccess) {
    }
    
    int executeInsert(final SqmInsertStatement<?> p0, final DomainParameterXref p1, final DomainQueryExecutionContext p2);
}
