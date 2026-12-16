// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.BatchKeyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationOperationGroupFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal.BasicBatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.OperationResultChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.OneToManyPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.MutationExecutorService;

public class DeleteRowsCoordinatorTablePerSubclass implements DeleteRowsCoordinator
{
    private final CollectionMutationTarget mutationTarget;
    private final RowMutationOperations rowMutationOperations;
    private final boolean deleteByIndex;
    private final SubclassEntry[] subclassEntries;
    private final MutationExecutorService mutationExecutorService;
    
    public DeleteRowsCoordinatorTablePerSubclass(final OneToManyPersister mutationTarget, final RowMutationOperations rowMutationOperations, final boolean deleteByIndex, final ServiceRegistry serviceRegistry) {
        this.mutationTarget = mutationTarget;
        this.rowMutationOperations = rowMutationOperations;
        this.deleteByIndex = deleteByIndex;
        this.subclassEntries = new SubclassEntry[mutationTarget.getElementPersister().getRootEntityDescriptor().getSubclassEntityNames().size()];
        this.mutationExecutorService = serviceRegistry.getService(MutationExecutorService.class);
    }
    
    @Override
    public CollectionMutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public void deleteRows(final PersistentCollection<?> collection, final Object key, final SharedSessionContractImplementor session) {
        if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Deleting removed collection rows - %s : %s", this.mutationTarget.getRolePath(), key);
        }
        final PluralAttributeMapping pluralAttribute = this.mutationTarget.getTargetPart();
        final CollectionPersister collectionDescriptor = pluralAttribute.getCollectionDescriptor();
        final Iterator<?> deletes = collection.getDeletes(collectionDescriptor, !this.deleteByIndex);
        if (!deletes.hasNext()) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debug("No rows to delete");
            return;
        }
        final MutationExecutor[] executors = new MutationExecutor[this.subclassEntries.length];
        try {
            int deletionCount = 0;
            final RowMutationOperations.Restrictions restrictions = this.rowMutationOperations.getDeleteRowRestrictions();
            while (deletes.hasNext()) {
                final Object removal = deletes.next();
                final EntityEntry entityEntry = session.getPersistenceContextInternal().getEntry(removal);
                final int subclassId = entityEntry.getPersister().getSubclassId();
                MutationExecutor mutationExecutor;
                if (executors[subclassId] == null) {
                    final SubclassEntry subclassEntry = this.getSubclassEntry(entityEntry.getPersister());
                    final MutationExecutor[] array = executors;
                    final int n = subclassId;
                    final MutationExecutor executor2 = this.mutationExecutorService.createExecutor(subclassEntry.batchKeySupplier, subclassEntry.operationGroup, session);
                    array[n] = executor2;
                    mutationExecutor = executor2;
                }
                else {
                    mutationExecutor = executors[subclassId];
                }
                restrictions.applyRestrictions(collection, key, removal, deletionCount, session, mutationExecutor.getJdbcValueBindings());
                mutationExecutor.execute(removal, null, null, null, session);
                ++deletionCount;
            }
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Done deleting `%s` collection rows : %s", deletionCount, this.mutationTarget.getRolePath());
        }
        finally {
            for (final MutationExecutor executor : executors) {
                if (executor != null) {
                    executor.release();
                }
            }
        }
    }
    
    private SubclassEntry getSubclassEntry(final EntityPersister elementPersister) {
        final int subclassId = elementPersister.getSubclassId();
        final SubclassEntry subclassEntry = this.subclassEntries[subclassId];
        if (subclassEntry != null) {
            return subclassEntry;
        }
        final BasicBatchKey basicBatchKey = new BasicBatchKey(this.mutationTarget.getRolePath() + "#DELETE#" + subclassId);
        return this.subclassEntries[subclassId] = new SubclassEntry(() -> basicBatchKey, this.createOperationGroup(elementPersister));
    }
    
    private MutationOperationGroup createOperationGroup(final EntityPersister elementPersister) {
        assert this.mutationTarget.getTargetPart() != null;
        assert this.mutationTarget.getTargetPart().getKeyDescriptor() != null;
        final CollectionTableMapping collectionTableMapping = this.mutationTarget.getCollectionTableMapping();
        final JdbcMutationOperation operation = this.rowMutationOperations.getDeleteRowOperation(new CollectionTableMapping(elementPersister.getMappedTableDetails().getTableName(), collectionTableMapping.getSpaces(), collectionTableMapping.isJoinTable(), collectionTableMapping.isInverse(), collectionTableMapping.getInsertDetails(), collectionTableMapping.getUpdateDetails(), collectionTableMapping.isCascadeDeleteEnabled(), collectionTableMapping.getDeleteDetails(), collectionTableMapping.getDeleteRowDetails()));
        return MutationOperationGroupFactory.singleOperation(MutationType.DELETE, this.mutationTarget, operation);
    }
    
    private static class SubclassEntry
    {
        private final BatchKeyAccess batchKeySupplier;
        private final MutationOperationGroup operationGroup;
        
        public SubclassEntry(final BatchKeyAccess batchKeySupplier, final MutationOperationGroup operationGroup) {
            this.batchKeySupplier = batchKeySupplier;
            this.operationGroup = operationGroup;
        }
    }
}
