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
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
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

public class InsertRowsCoordinatorStandard implements InsertRowsCoordinator
{
    private final CollectionMutationTarget mutationTarget;
    private final RowMutationOperations rowMutationOperations;
    private final BasicBatchKey batchKey;
    private final MutationExecutorService mutationExecutorService;
    private MutationOperationGroup operationGroup;
    
    public InsertRowsCoordinatorStandard(final CollectionMutationTarget mutationTarget, final RowMutationOperations rowMutationOperations, final ServiceRegistry serviceRegistry) {
        this.mutationTarget = mutationTarget;
        this.rowMutationOperations = rowMutationOperations;
        this.batchKey = new BasicBatchKey(mutationTarget.getRolePath() + "#INSERT");
        this.mutationExecutorService = serviceRegistry.getService(MutationExecutorService.class);
    }
    
    @Override
    public String toString() {
        return "InsertRowsCoordinator(" + this.mutationTarget.getRolePath();
    }
    
    @Override
    public CollectionMutationTarget getMutationTarget() {
        return this.mutationTarget;
    }
    
    @Override
    public void insertRows(final PersistentCollection<?> collection, final Object id, final EntryFilter entryChecker, final SharedSessionContractImplementor session) {
        if (this.operationGroup == null) {
            this.operationGroup = this.createOperationGroup();
        }
        if (ModelMutationLogging.MODEL_MUTATION_LOGGER.isDebugEnabled()) {
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Inserting collection rows - %s : %s", this.mutationTarget.getRolePath(), id);
        }
        final PluralAttributeMapping pluralAttribute = this.mutationTarget.getTargetPart();
        final CollectionPersister collectionDescriptor = pluralAttribute.getCollectionDescriptor();
        final MutationExecutor mutationExecutor = this.mutationExecutorService.createExecutor(() -> this.batchKey, this.operationGroup, session);
        final JdbcValueBindings jdbcValueBindings = mutationExecutor.getJdbcValueBindings();
        try {
            final Iterator<?> entries = collection.entries(collectionDescriptor);
            collection.preInsert(collectionDescriptor);
            if (!entries.hasNext()) {
                ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("No collection rows to insert - %s : %s", this.mutationTarget.getRolePath(), id);
                return;
            }
            int entryCount = 0;
            final RowMutationOperations.Values insertRowValues = this.rowMutationOperations.getInsertRowValues();
            while (entries.hasNext()) {
                final Object entry = entries.next();
                if (entryChecker == null || entryChecker.include(entry, entryCount, collection, pluralAttribute)) {
                    insertRowValues.applyValues(collection, id, entry, entryCount, session, jdbcValueBindings);
                    mutationExecutor.execute(entry, null, null, null, session);
                }
                ++entryCount;
            }
            ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Done inserting `%s` collection rows : %s", entryCount, this.mutationTarget.getRolePath());
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    private MutationOperationGroup createOperationGroup() {
        assert this.mutationTarget.getTargetPart() != null;
        assert this.mutationTarget.getTargetPart().getKeyDescriptor() != null;
        final JdbcMutationOperation operation = this.rowMutationOperations.getInsertRowOperation();
        return MutationOperationGroupFactory.singleOperation(MutationType.INSERT, this.mutationTarget, operation);
    }
}
