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
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.OneToManyPersister;

public class UpdateRowsCoordinatorTablePerSubclass extends AbstractUpdateRowsCoordinator
{
    private final RowMutationOperations rowMutationOperations;
    private final SubclassEntry[] deleteSubclassEntries;
    private final SubclassEntry[] insertSubclassEntries;
    
    public UpdateRowsCoordinatorTablePerSubclass(final OneToManyPersister mutationTarget, final RowMutationOperations rowMutationOperations, final SessionFactoryImplementor sessionFactory) {
        super(mutationTarget, sessionFactory);
        this.rowMutationOperations = rowMutationOperations;
        this.deleteSubclassEntries = new SubclassEntry[mutationTarget.getElementPersister().getRootEntityDescriptor().getSubclassEntityNames().size()];
        this.insertSubclassEntries = new SubclassEntry[mutationTarget.getElementPersister().getRootEntityDescriptor().getSubclassEntityNames().size()];
    }
    
    @Override
    protected int doUpdate(final Object key, final PersistentCollection<?> collection, final SharedSessionContractImplementor session) {
        if (this.rowMutationOperations.hasDeleteRow()) {
            this.deleteRows(key, collection, session);
        }
        if (this.rowMutationOperations.hasInsertRow()) {
            return this.insertRows(key, collection, session);
        }
        return 0;
    }
    
    private void deleteRows(final Object key, final PersistentCollection<?> collection, final SharedSessionContractImplementor session) {
        final PluralAttributeMapping attributeMapping = this.getMutationTarget().getTargetPart();
        final CollectionPersister collectionDescriptor = attributeMapping.getCollectionDescriptor();
        final Iterator<?> entries = collection.entries(collectionDescriptor);
        if (!entries.hasNext()) {
            return;
        }
        final MutationExecutor[] executors = new MutationExecutor[this.deleteSubclassEntries.length];
        try {
            int entryPosition = -1;
            while (entries.hasNext()) {
                final Object entry = entries.next();
                ++entryPosition;
                if (!collection.needsUpdating(entry, entryPosition, attributeMapping)) {
                    continue;
                }
                final Object entryToUpdate = collection.getSnapshotElement(entry, entryPosition);
                final EntityEntry entityEntry = session.getPersistenceContextInternal().getEntry(entryToUpdate);
                final int subclassId = entityEntry.getPersister().getSubclassId();
                MutationExecutor mutationExecutor;
                if (executors[subclassId] == null) {
                    final SubclassEntry subclassEntry = this.getDeleteSubclassEntry(entityEntry.getPersister());
                    final MutationExecutor[] array = executors;
                    final int n = subclassId;
                    final MutationExecutor executor2 = this.mutationExecutorService.createExecutor(subclassEntry.batchKeySupplier, subclassEntry.operationGroup, session);
                    array[n] = executor2;
                    mutationExecutor = executor2;
                }
                else {
                    mutationExecutor = executors[subclassId];
                }
                this.rowMutationOperations.getDeleteRowRestrictions().applyRestrictions(collection, key, entryToUpdate, entryPosition, session, mutationExecutor.getJdbcValueBindings());
                mutationExecutor.execute(entryToUpdate, null, null, null, session);
            }
        }
        finally {
            for (final MutationExecutor executor : executors) {
                if (executor != null) {
                    executor.release();
                }
            }
        }
    }
    
    private SubclassEntry getDeleteSubclassEntry(final EntityPersister elementPersister) {
        final int subclassId = elementPersister.getSubclassId();
        final SubclassEntry subclassEntry = this.deleteSubclassEntries[subclassId];
        if (subclassEntry != null) {
            return subclassEntry;
        }
        final BasicBatchKey basicBatchKey = new BasicBatchKey(this.getMutationTarget().getRolePath() + "#UPDATE-DELETE#" + subclassId);
        return this.deleteSubclassEntries[subclassId] = new SubclassEntry(() -> basicBatchKey, this.resolveDeleteGroup(elementPersister));
    }
    
    private MutationOperationGroup resolveDeleteGroup(final EntityPersister elementPersister) {
        final CollectionTableMapping collectionTableMapping = this.getMutationTarget().getCollectionTableMapping();
        final JdbcMutationOperation operation = this.rowMutationOperations.getDeleteRowOperation(new CollectionTableMapping(elementPersister.getMappedTableDetails().getTableName(), collectionTableMapping.getSpaces(), collectionTableMapping.isJoinTable(), collectionTableMapping.isInverse(), collectionTableMapping.getInsertDetails(), collectionTableMapping.getUpdateDetails(), collectionTableMapping.isCascadeDeleteEnabled(), collectionTableMapping.getDeleteDetails(), collectionTableMapping.getDeleteRowDetails()));
        return MutationOperationGroupFactory.singleOperation(MutationType.DELETE, this.getMutationTarget(), operation);
    }
    
    private int insertRows(final Object key, final PersistentCollection<?> collection, final SharedSessionContractImplementor session) {
        final PluralAttributeMapping attributeMapping = this.getMutationTarget().getTargetPart();
        final CollectionPersister collectionDescriptor = attributeMapping.getCollectionDescriptor();
        final Iterator<?> entries = collection.entries(collectionDescriptor);
        if (!entries.hasNext()) {
            return -1;
        }
        final MutationExecutor[] executors = new MutationExecutor[this.insertSubclassEntries.length];
        try {
            int entryPosition = -1;
            while (entries.hasNext()) {
                final Object entry = entries.next();
                ++entryPosition;
                if (!collection.needsUpdating(entry, entryPosition, attributeMapping)) {
                    continue;
                }
                final EntityEntry entityEntry = session.getPersistenceContextInternal().getEntry(entry);
                final int subclassId = entityEntry.getPersister().getSubclassId();
                MutationExecutor mutationExecutor;
                if (executors[subclassId] == null) {
                    final SubclassEntry subclassEntry = this.getInsertSubclassEntry(entityEntry.getPersister());
                    final MutationExecutor[] array = executors;
                    final int n = subclassId;
                    final MutationExecutor executor2 = this.mutationExecutorService.createExecutor(subclassEntry.batchKeySupplier, subclassEntry.operationGroup, session);
                    array[n] = executor2;
                    mutationExecutor = executor2;
                }
                else {
                    mutationExecutor = executors[subclassId];
                }
                this.rowMutationOperations.getInsertRowValues().applyValues(collection, key, entry, entryPosition, session, mutationExecutor.getJdbcValueBindings());
                mutationExecutor.execute(entry, null, null, null, session);
            }
            return entryPosition;
        }
        finally {
            for (final MutationExecutor executor : executors) {
                if (executor != null) {
                    executor.release();
                }
            }
        }
    }
    
    private SubclassEntry getInsertSubclassEntry(final EntityPersister elementPersister) {
        final int subclassId = elementPersister.getSubclassId();
        final SubclassEntry subclassEntry = this.insertSubclassEntries[subclassId];
        if (subclassEntry != null) {
            return subclassEntry;
        }
        final BasicBatchKey basicBatchKey = new BasicBatchKey(this.getMutationTarget().getRolePath() + "#UPDATE-INSERT#" + subclassId);
        return this.insertSubclassEntries[subclassId] = new SubclassEntry(() -> basicBatchKey, this.resolveInsertGroup(elementPersister));
    }
    
    private MutationOperationGroup resolveInsertGroup(final EntityPersister elementPersister) {
        final CollectionTableMapping collectionTableMapping = this.getMutationTarget().getCollectionTableMapping();
        final JdbcMutationOperation operation = this.rowMutationOperations.getInsertRowOperation(new CollectionTableMapping(elementPersister.getMappedTableDetails().getTableName(), collectionTableMapping.getSpaces(), collectionTableMapping.isJoinTable(), collectionTableMapping.isInverse(), collectionTableMapping.getInsertDetails(), collectionTableMapping.getUpdateDetails(), collectionTableMapping.isCascadeDeleteEnabled(), collectionTableMapping.getDeleteDetails(), collectionTableMapping.getDeleteRowDetails()));
        return MutationOperationGroupFactory.singleOperation(MutationType.INSERT, this.getMutationTarget(), operation);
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
