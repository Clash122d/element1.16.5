// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationOperationGroupFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.OperationResultChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.MutationExecutorService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal.BasicBatchKey;

public class DeleteRowsCoordinatorStandard implements DeleteRowsCoordinator
{
    private final CollectionMutationTarget mutationTarget;
    private final RowMutationOperations rowMutationOperations;
    private final boolean deleteByIndex;
    private final BasicBatchKey batchKey;
    private final MutationExecutorService mutationExecutorService;
    private MutationOperationGroup operationGroup;
    
    public DeleteRowsCoordinatorStandard(final CollectionMutationTarget mutationTarget, final RowMutationOperations rowMutationOperations, final boolean deleteByIndex, final ServiceRegistry serviceRegistry) {
        this.mutationTarget = mutationTarget;
        this.rowMutationOperations = rowMutationOperations;
        this.deleteByIndex = deleteByIndex;
        this.batchKey = new BasicBatchKey(mutationTarget.getRolePath() + "#DELETE");
        this.mutationExecutorService = serviceRegistry.getService(MutationExecutorService.class);
    }
    
    @Override
    public CollectionMutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public void deleteRows(final PersistentCollection<?> collection, final Object key, final SharedSessionContractImplementor session) {
        if (this.operationGroup == null) {
            this.operationGroup = this.createOperationGroup();
        }
        if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Deleting removed collection rows - %s : %s", this.mutationTarget.getRolePath(), key);
        }
        final MutationExecutor mutationExecutor = this.mutationExecutorService.createExecutor(() -> this.batchKey, this.operationGroup, session);
        final JdbcValueBindings jdbcValueBindings = mutationExecutor.getJdbcValueBindings();
        try {
            final PluralAttributeMapping pluralAttribute = this.mutationTarget.getTargetPart();
            final CollectionPersister collectionDescriptor = pluralAttribute.getCollectionDescriptor();
            final Iterator<?> deletes = collection.getDeletes(collectionDescriptor, !this.deleteByIndex);
            if (!deletes.hasNext()) {
                ModelMutationLogging.MODEL_MUTATION_LOGGER.debug("No rows to delete");
                return;
            }
            int deletionCount = 0;
            final RowMutationOperations.Restrictions restrictions = this.rowMutationOperations.getDeleteRowRestrictions();
            while (deletes.hasNext()) {
                final Object removal = deletes.next();
                restrictions.applyRestrictions(collection, key, removal, deletionCount, session, jdbcValueBindings);
                mutationExecutor.execute(removal, null, null, null, session);
                ++deletionCount;
            }
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Done deleting `%s` collection rows : %s", deletionCount, this.mutationTarget.getRolePath());
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    private MutationOperationGroup createOperationGroup() {
        assert this.mutationTarget.getTargetPart() != null;
        assert this.mutationTarget.getTargetPart().getKeyDescriptor() != null;
        final JdbcMutationOperation operation = this.rowMutationOperations.getDeleteRowOperation();
        return MutationOperationGroupFactory.singleOperation(MutationType.DELETE, this.mutationTarget, operation);
    }
}
