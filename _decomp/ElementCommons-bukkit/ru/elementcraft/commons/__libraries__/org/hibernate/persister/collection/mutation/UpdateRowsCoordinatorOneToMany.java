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
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.OperationResultChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal.BasicBatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;

public class UpdateRowsCoordinatorOneToMany extends AbstractUpdateRowsCoordinator
{
    private final RowMutationOperations rowMutationOperations;
    private MutationOperationGroup deleteOperationGroup;
    private MutationOperationGroup insertOperationGroup;
    
    public UpdateRowsCoordinatorOneToMany(final CollectionMutationTarget mutationTarget, final RowMutationOperations rowMutationOperations, final SessionFactoryImplementor sessionFactory) {
        super(mutationTarget, sessionFactory);
        this.rowMutationOperations = rowMutationOperations;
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
        final MutationOperationGroup operationGroup = this.resolveDeleteGroup();
        final MutationExecutor mutationExecutor = this.mutationExecutorService.createExecutor(() -> new BasicBatchKey(this.getMutationTarget().getRolePath() + "#UPDATE-DELETE"), operationGroup, session);
        try {
            final JdbcValueBindings jdbcValueBindings = mutationExecutor.getJdbcValueBindings();
            int entryPosition = -1;
            while (entries.hasNext()) {
                final Object entry = entries.next();
                ++entryPosition;
                if (!collection.needsUpdating(entry, entryPosition, attributeMapping)) {
                    continue;
                }
                final Object entryToUpdate = collection.getSnapshotElement(entry, entryPosition);
                this.rowMutationOperations.getDeleteRowRestrictions().applyRestrictions(collection, key, entryToUpdate, entryPosition, session, jdbcValueBindings);
                mutationExecutor.execute(entryToUpdate, null, null, null, session);
            }
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    private MutationOperationGroup resolveDeleteGroup() {
        if (this.deleteOperationGroup == null) {
            final JdbcMutationOperation operation = this.rowMutationOperations.getDeleteRowOperation();
            assert operation != null;
            this.deleteOperationGroup = MutationOperationGroupFactory.singleOperation(MutationType.DELETE, this.getMutationTarget(), operation);
        }
        return this.deleteOperationGroup;
    }
    
    private int insertRows(final Object key, final PersistentCollection<?> collection, final SharedSessionContractImplementor session) {
        final PluralAttributeMapping attributeMapping = this.getMutationTarget().getTargetPart();
        final CollectionPersister collectionDescriptor = attributeMapping.getCollectionDescriptor();
        final Iterator<?> entries = collection.entries(collectionDescriptor);
        if (!entries.hasNext()) {
            return -1;
        }
        final MutationOperationGroup operationGroup = this.resolveInsertGroup();
        final MutationExecutor mutationExecutor = this.mutationExecutorService.createExecutor(() -> new BasicBatchKey(this.getMutationTarget().getRolePath() + "#UPDATE-INSERT"), operationGroup, session);
        try {
            final JdbcValueBindings jdbcValueBindings = mutationExecutor.getJdbcValueBindings();
            int entryPosition = -1;
            while (entries.hasNext()) {
                final Object entry = entries.next();
                ++entryPosition;
                if (!collection.needsUpdating(entry, entryPosition, attributeMapping)) {
                    continue;
                }
                this.rowMutationOperations.getInsertRowValues().applyValues(collection, key, entry, entryPosition, session, jdbcValueBindings);
                mutationExecutor.execute(entry, null, null, null, session);
            }
            return entryPosition;
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    private MutationOperationGroup resolveInsertGroup() {
        if (this.insertOperationGroup == null) {
            final JdbcMutationOperation operation = this.rowMutationOperations.getInsertRowOperation();
            assert operation != null;
            this.insertOperationGroup = MutationOperationGroupFactory.singleOperation(MutationType.INSERT, this.getMutationTarget(), operation);
        }
        return this.insertOperationGroup;
    }
}
