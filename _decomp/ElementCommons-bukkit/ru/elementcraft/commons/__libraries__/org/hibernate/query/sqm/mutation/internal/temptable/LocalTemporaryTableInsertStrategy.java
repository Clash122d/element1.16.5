// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;

public class LocalTemporaryTableInsertStrategy extends LocalTemporaryTableStrategy implements SqmMultiTableInsertStrategy
{
    public LocalTemporaryTableInsertStrategy(final TemporaryTable entityTable, final SessionFactoryImplementor sessionFactory) {
        super(entityTable, sessionFactory);
    }
    
    @Override
    public int executeInsert(final SqmInsertStatement<?> sqmInsertStatement, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext context) {
        return new TableBasedInsertHandler(sqmInsertStatement, domainParameterXref, this.getTemporaryTable(), this.isDropIdTables() ? AfterUseAction.DROP : this.getSessionFactory().getJdbcServices().getDialect().getTemporaryTableAfterUseAction(), session -> {
            throw new UnsupportedOperationException("Unexpected call to access Session uid");
        }, this.getSessionFactory()).execute(context);
    }
}
