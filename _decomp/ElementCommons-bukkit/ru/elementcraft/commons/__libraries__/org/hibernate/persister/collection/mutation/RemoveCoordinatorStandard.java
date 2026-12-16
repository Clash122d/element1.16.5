// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationOperationGroupFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.OperationResultChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.MutationExecutorService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal.BasicBatchKey;

public class RemoveCoordinatorStandard implements RemoveCoordinator
{
    private final CollectionMutationTarget mutationTarget;
    private final OperationProducer operationProducer;
    private final BasicBatchKey batchKey;
    private final MutationExecutorService mutationExecutorService;
    private MutationOperationGroup operationGroup;
    
    public RemoveCoordinatorStandard(final CollectionMutationTarget mutationTarget, final OperationProducer operationProducer, final ServiceRegistry serviceRegistry) {
        this.mutationTarget = mutationTarget;
        this.operationProducer = operationProducer;
        this.batchKey = new BasicBatchKey(mutationTarget.getRolePath() + "#REMOVE");
        this.mutationExecutorService = serviceRegistry.getService(MutationExecutorService.class);
    }
    
    @Override
    public String toString() {
        return "RemoveCoordinator(" + this.mutationTarget.getRolePath();
    }
    
    @Override
    public CollectionMutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public String getSqlString() {
        if (this.operationGroup == null) {
            this.operationGroup = this.buildOperationGroup();
        }
        final JdbcMutationOperation operation = (JdbcMutationOperation)this.operationGroup.getSingleOperation();
        return operation.getSqlString();
    }
    
    @Override
    public void deleteAllRows(final Object key, final SharedSessionContractImplementor session) {
        if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Deleting collection - %s : %s", this.mutationTarget.getRolePath(), key);
        }
        if (this.operationGroup == null) {
            this.operationGroup = this.buildOperationGroup();
        }
        final MutationExecutor mutationExecutor = this.mutationExecutorService.createExecutor(() -> this.batchKey, this.operationGroup, session);
        try {
            final JdbcValueBindings jdbcValueBindings = mutationExecutor.getJdbcValueBindings();
            final ForeignKeyDescriptor fkDescriptor = this.mutationTarget.getTargetPart().getKeyDescriptor();
            fkDescriptor.getKeyPart().decompose(key, 0, jdbcValueBindings, null, RowMutationOperations.DEFAULT_RESTRICTOR, session);
            mutationExecutor.execute(key, null, null, null, session);
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    private MutationOperationGroup buildOperationGroup() {
        assert this.mutationTarget.getTargetPart() != null;
        assert this.mutationTarget.getTargetPart().getKeyDescriptor() != null;
        if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isTraceEnabled()) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.tracef("Starting RemoveCoordinator#buildOperationGroup - %s", this.mutationTarget.getRolePath());
        }
        final CollectionTableMapping tableMapping = this.mutationTarget.getCollectionTableMapping();
        final MutatingTableReference tableReference = new MutatingTableReference(tableMapping);
        return MutationOperationGroupFactory.singleOperation(MutationType.DELETE, this.mutationTarget, this.operationProducer.createOperation(tableReference));
    }
}
