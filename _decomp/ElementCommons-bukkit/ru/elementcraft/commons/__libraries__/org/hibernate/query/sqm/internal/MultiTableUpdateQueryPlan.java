// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.BulkOperationCleanupAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.NonSelectQueryPlan;

public class MultiTableUpdateQueryPlan implements NonSelectQueryPlan
{
    private final SqmUpdateStatement sqmUpdate;
    private final DomainParameterXref domainParameterXref;
    private final SqmMultiTableMutationStrategy mutationStrategy;
    
    public MultiTableUpdateQueryPlan(final SqmUpdateStatement sqmUpdate, final DomainParameterXref domainParameterXref, final SqmMultiTableMutationStrategy mutationStrategy) {
        this.sqmUpdate = sqmUpdate;
        this.domainParameterXref = domainParameterXref;
        this.mutationStrategy = mutationStrategy;
    }
    
    @Override
    public int executeUpdate(final DomainQueryExecutionContext executionContext) {
        BulkOperationCleanupAction.schedule(executionContext.getSession(), this.sqmUpdate);
        return this.mutationStrategy.executeUpdate(this.sqmUpdate, this.domainParameterXref, executionContext);
    }
}
