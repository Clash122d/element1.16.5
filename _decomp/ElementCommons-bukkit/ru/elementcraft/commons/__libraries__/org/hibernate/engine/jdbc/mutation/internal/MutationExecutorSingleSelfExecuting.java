// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcValueDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.SelfExecutingUpdateOperation;

public class MutationExecutorSingleSelfExecuting extends AbstractMutationExecutor implements JdbcValueBindingsImpl.JdbcValueDescriptorAccess
{
    private final SelfExecutingUpdateOperation operation;
    private final JdbcValueBindingsImpl valueBindings;
    
    public MutationExecutorSingleSelfExecuting(final SelfExecutingUpdateOperation operation, final SharedSessionContractImplementor session) {
        this.operation = operation;
        this.valueBindings = new JdbcValueBindingsImpl(operation.getMutationType(), operation.getMutationTarget(), this, session);
        this.prepareForNonBatchedWork(null, session);
    }
    
    @Override
    public JdbcValueDescriptor resolveValueDescriptor(final String tableName, final String columnName, final ParameterUsage usage) {
        return this.operation.findValueDescriptor(columnName, usage);
    }
    
    @Override
    public JdbcValueBindings getJdbcValueBindings() {
        return this.valueBindings;
    }
    
    @Override
    public PreparedStatementDetails getPreparedStatementDetails(final String tableName) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    protected void performSelfExecutingOperations(final ValuesAnalysis valuesAnalysis, final TableInclusionChecker inclusionChecker, final SharedSessionContractImplementor session) {
        if (inclusionChecker.include(this.operation.getTableDetails())) {
            this.operation.performMutation(this.valueBindings, valuesAnalysis, session);
        }
    }
    
    @Override
    public void release() {
    }
}
