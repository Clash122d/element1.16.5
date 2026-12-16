// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.action.internal.BulkOperationCleanupAction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.SqmMultiTableMutationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.NonSelectQueryPlan;

public class MultiTableDeleteQueryPlan implements NonSelectQueryPlan
{
    private final SqmDeleteStatement sqmDelete;
    private final DomainParameterXref domainParameterXref;
    private final SqmMultiTableMutationStrategy deleteStrategy;
    
    public MultiTableDeleteQueryPlan(final SqmDeleteStatement sqmDelete, final DomainParameterXref domainParameterXref, final SqmMultiTableMutationStrategy deleteStrategy) {
        this.sqmDelete = sqmDelete;
        this.domainParameterXref = domainParameterXref;
        this.deleteStrategy = deleteStrategy;
    }
    
    @Override
    public int executeUpdate(final DomainQueryExecutionContext executionContext) {
        BulkOperationCleanupAction.schedule(executionContext.getSession(), this.sqmDelete);
        return this.deleteStrategy.executeDelete(this.sqmDelete, this.domainParameterXref, executionContext);
    }
}
