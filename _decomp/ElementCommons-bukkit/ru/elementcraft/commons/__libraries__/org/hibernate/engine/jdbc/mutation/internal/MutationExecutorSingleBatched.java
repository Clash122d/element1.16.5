// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.Batch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public class MutationExecutorSingleBatched extends AbstractSingleMutationExecutor
{
    private final int batchSize;
    private final SharedSessionContractImplementor session;
    private final BatchKey batchKey;
    private Batch batch;
    
    public MutationExecutorSingleBatched(final PreparableMutationOperation mutationOperation, final BatchKey batchKey, final int batchSize, final SharedSessionContractImplementor session) {
        super(mutationOperation, session);
        this.batchSize = batchSize;
        this.session = session;
        this.batchKey = batchKey;
    }
    
    @Override
    protected PreparedStatementGroupSingleTable getStatementGroup() {
        return (PreparedStatementGroupSingleTable)this.resolveBatch().getStatementGroup();
    }
    
    private Batch resolveBatch() {
        if (this.batch == null) {
            this.batch = this.session.getJdbcCoordinator().getBatch(this.batchKey, Integer.valueOf(this.batchSize), () -> new PreparedStatementGroupSingleTable(this.getMutationOperation(), this.session));
            assert this.batch != null;
        }
        return this.batch;
    }
    
    @Override
    protected void performBatchedOperations(final ValuesAnalysis valuesAnalysis, final TableInclusionChecker inclusionChecker) {
        this.resolveBatch().addToBatch(this.getJdbcValueBindings(), inclusionChecker);
    }
    
    @Override
    public void release() {
    }
}
