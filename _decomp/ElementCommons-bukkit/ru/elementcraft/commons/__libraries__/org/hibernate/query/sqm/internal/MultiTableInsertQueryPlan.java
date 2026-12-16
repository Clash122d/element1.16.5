// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.BulkOperationCleanupAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableInsertStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.NonSelectQueryPlan;

public class MultiTableInsertQueryPlan implements NonSelectQueryPlan
{
    private final SqmInsertStatement<?> sqmInsert;
    private final DomainParameterXref domainParameterXref;
    private final SqmMultiTableInsertStrategy mutationStrategy;
    
    public MultiTableInsertQueryPlan(final SqmInsertStatement<?> sqmInsert, final DomainParameterXref domainParameterXref, final SqmMultiTableInsertStrategy mutationStrategy) {
        this.sqmInsert = sqmInsert;
        this.domainParameterXref = domainParameterXref;
        this.mutationStrategy = mutationStrategy;
    }
    
    @Override
    public int executeUpdate(final DomainQueryExecutionContext executionContext) {
        BulkOperationCleanupAction.schedule(executionContext.getSession(), this.sqmInsert);
        return this.mutationStrategy.executeInsert(this.sqmInsert, this.domainParameterXref, executionContext);
    }
}
