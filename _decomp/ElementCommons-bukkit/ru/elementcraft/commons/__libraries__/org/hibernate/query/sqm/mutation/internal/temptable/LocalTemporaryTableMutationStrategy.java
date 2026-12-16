// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;

public class LocalTemporaryTableMutationStrategy extends LocalTemporaryTableStrategy implements SqmMultiTableMutationStrategy
{
    public LocalTemporaryTableMutationStrategy(final TemporaryTable idTable, final SessionFactoryImplementor sessionFactory) {
        super(idTable, sessionFactory);
    }
    
    @Override
    public int executeUpdate(final SqmUpdateStatement<?> sqmUpdate, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext context) {
        return new TableBasedUpdateHandler(sqmUpdate, domainParameterXref, this.getTemporaryTable(), this.isDropIdTables() ? AfterUseAction.DROP : this.getSessionFactory().getJdbcServices().getDialect().getTemporaryTableAfterUseAction(), session -> {
            throw new UnsupportedOperationException("Unexpected call to access Session uid");
        }, this.getSessionFactory()).execute(context);
    }
    
    @Override
    public int executeDelete(final SqmDeleteStatement<?> sqmDelete, final DomainParameterXref domainParameterXref, final DomainQueryExecutionContext context) {
        final TableBasedDeleteHandler deleteHandler = new TableBasedDeleteHandler(sqmDelete, domainParameterXref, this.getTemporaryTable(), this.isDropIdTables() ? AfterUseAction.DROP : this.getSessionFactory().getJdbcServices().getDialect().getTemporaryTableAfterUseAction(), session -> {
            throw new UnsupportedOperationException("Unexpected call to access Session uid");
        }, this.getSessionFactory());
        return deleteHandler.execute(context);
    }
}
