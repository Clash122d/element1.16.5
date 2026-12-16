// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.OperationResultChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;

public class MutationExecutorSingleNonBatched extends AbstractSingleMutationExecutor
{
    private final PreparedStatementGroupSingleTable statementGroup;
    private final GeneratedValuesMutationDelegate generatedValuesDelegate;
    
    public MutationExecutorSingleNonBatched(final PreparableMutationOperation mutationOperation, final GeneratedValuesMutationDelegate generatedValuesDelegate, final SharedSessionContractImplementor session) {
        super(mutationOperation, session);
        this.generatedValuesDelegate = generatedValuesDelegate;
        this.statementGroup = new PreparedStatementGroupSingleTable(mutationOperation, generatedValuesDelegate, session);
        this.prepareForNonBatchedWork(null, session);
    }
    
    @Override
    protected PreparedStatementGroupSingleTable getStatementGroup() {
        return this.statementGroup;
    }
    
    @Override
    protected GeneratedValues performNonBatchedOperations(final Object modelReference, final ValuesAnalysis valuesAnalysis, final TableInclusionChecker inclusionChecker, final OperationResultChecker resultChecker, final SharedSessionContractImplementor session) {
        if (this.generatedValuesDelegate != null) {
            return this.generatedValuesDelegate.performMutation(this.statementGroup.getSingleStatementDetails(), this.getJdbcValueBindings(), modelReference, session);
        }
        this.performNonBatchedMutation(this.statementGroup.getSingleStatementDetails(), null, this.getJdbcValueBindings(), inclusionChecker, resultChecker, session);
        return null;
    }
    
    @Override
    public void release() {
        assert this.statementGroup.getSingleStatementDetails().getStatement() == null;
    }
}
