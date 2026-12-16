// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.temptable;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.DomainQueryExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDeleteOrUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.temptable.TemporaryTable;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.internal.DeleteHandler;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.mutation.spi.AbstractMutationHandler;

public class TableBasedDeleteHandler extends AbstractMutationHandler implements DeleteHandler
{
    private static final Logger log;
    private final TemporaryTable idTable;
    private final AfterUseAction afterUseAction;
    private final Function<SharedSessionContractImplementor, String> sessionUidAccess;
    private final DomainParameterXref domainParameterXref;
    
    public TableBasedDeleteHandler(final SqmDeleteStatement<?> sqmDeleteStatement, final DomainParameterXref domainParameterXref, final TemporaryTable idTable, final AfterUseAction afterUseAction, final Function<SharedSessionContractImplementor, String> sessionUidAccess, final SessionFactoryImplementor sessionFactory) {
        super(sqmDeleteStatement, sessionFactory);
        this.idTable = idTable;
        this.domainParameterXref = domainParameterXref;
        this.afterUseAction = afterUseAction;
        this.sessionUidAccess = sessionUidAccess;
    }
    
    @Override
    public int execute(final DomainQueryExecutionContext executionContext) {
        if (TableBasedDeleteHandler.log.isTraceEnabled()) {
            TableBasedDeleteHandler.log.tracef("Starting multi-table delete execution - %s", this.getSqmDeleteOrUpdateStatement().getRoot().getModel().getName());
        }
        return this.resolveDelegate(executionContext).execute(executionContext);
    }
    
    protected ExecutionDelegate resolveDelegate(final DomainQueryExecutionContext executionContext) {
        if (this.getEntityDescriptor().getSoftDeleteMapping() != null) {
            return new SoftDeleteExecutionDelegate(this.getEntityDescriptor(), this.idTable, this.afterUseAction, this.getSqmDeleteOrUpdateStatement(), this.domainParameterXref, executionContext.getQueryOptions(), executionContext.getSession().getLoadQueryInfluencers(), executionContext.getQueryParameterBindings(), this.sessionUidAccess, this.getSessionFactory());
        }
        return new RestrictedDeleteExecutionDelegate(this.getEntityDescriptor(), this.idTable, this.afterUseAction, this.getSqmDeleteOrUpdateStatement(), this.domainParameterXref, executionContext.getQueryOptions(), executionContext.getSession().getLoadQueryInfluencers(), executionContext.getQueryParameterBindings(), this.sessionUidAccess, this.getSessionFactory());
    }
    
    protected TemporaryTable getIdTable() {
        return this.idTable;
    }
    
    protected AfterUseAction getAfterUseAction() {
        return this.afterUseAction;
    }
    
    protected Function<SharedSessionContractImplementor, String> getSessionUidAccess() {
        return this.sessionUidAccess;
    }
    
    protected DomainParameterXref getDomainParameterXref() {
        return this.domainParameterXref;
    }
    
    @Override
    public SqmDeleteStatement<?> getSqmDeleteOrUpdateStatement() {
        return (SqmDeleteStatement)super.getSqmDeleteOrUpdateStatement();
    }
    
    static {
        log = Logger.getLogger(TableBasedDeleteHandler.class);
    }
    
    public interface ExecutionDelegate
    {
        int execute(final DomainQueryExecutionContext p0);
    }
}
