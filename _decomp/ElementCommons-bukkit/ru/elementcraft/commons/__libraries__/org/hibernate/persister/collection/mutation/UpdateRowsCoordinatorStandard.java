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
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.OperationResultChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal.BasicBatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;

public class UpdateRowsCoordinatorStandard extends AbstractUpdateRowsCoordinator implements UpdateRowsCoordinator
{
    private final RowMutationOperations rowMutationOperations;
    private MutationOperationGroup operationGroup;
    
    public UpdateRowsCoordinatorStandard(final CollectionMutationTarget mutationTarget, final RowMutationOperations rowMutationOperations, final SessionFactoryImplementor sessionFactory) {
        super(mutationTarget, sessionFactory);
        this.rowMutationOperations = rowMutationOperations;
    }
    
    @Override
    protected int doUpdate(final Object key, final PersistentCollection<?> collection, final SharedSessionContractImplementor session) {
        final MutationOperationGroup operationGroup = this.getOperationGroup();
        final MutationExecutor mutationExecutor = this.mutationExecutorService.createExecutor(() -> new BasicBatchKey(this.getMutationTarget().getRolePath() + "#UPDATE"), operationGroup, session);
        try {
            final Iterator<?> entries = collection.entries(this.getMutationTarget().getTargetPart().getCollectionDescriptor());
            int count = 0;
            if (collection.isElementRemoved()) {
                final List<Object> elements = new ArrayList<Object>();
                while (entries.hasNext()) {
                    elements.add(entries.next());
                }
                for (int i = elements.size() - 1; i >= 0; --i) {
                    final Object entry = elements.get(i);
                    final boolean updated = this.processRow(key, collection, entry, i, mutationExecutor, session);
                    if (updated) {
                        ++count;
                    }
                }
            }
            else {
                int position = 0;
                while (entries.hasNext()) {
                    final Object entry2 = entries.next();
                    final boolean updated2 = this.processRow(key, collection, entry2, position++, mutationExecutor, session);
                    if (updated2) {
                        ++count;
                    }
                }
            }
            return count;
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    private boolean processRow(final Object key, final PersistentCollection<?> collection, final Object entry, final int entryPosition, final MutationExecutor mutationExecutor, final SharedSessionContractImplementor session) {
        if (this.rowMutationOperations.getUpdateRowOperation() == null) {
            return false;
        }
        final PluralAttributeMapping attribute = this.getMutationTarget().getTargetPart();
        if (!collection.needsUpdating(entry, entryPosition, attribute)) {
            return false;
        }
        this.rowMutationOperations.getUpdateRowValues().applyValues(collection, key, entry, entryPosition, session, mutationExecutor.getJdbcValueBindings());
        this.rowMutationOperations.getUpdateRowRestrictions().applyRestrictions(collection, key, entry, entryPosition, session, mutationExecutor.getJdbcValueBindings());
        mutationExecutor.execute(collection, null, null, null, session);
        return true;
    }
    
    protected MutationOperationGroup getOperationGroup() {
        if (this.operationGroup == null) {
            final JdbcMutationOperation updateRowOperation = this.rowMutationOperations.getUpdateRowOperation();
            if (updateRowOperation == null) {
                this.operationGroup = MutationOperationGroupFactory.noOperations(MutationType.UPDATE, this.getMutationTarget());
            }
            else {
                this.operationGroup = MutationOperationGroupFactory.singleOperation(MutationType.UPDATE, this.getMutationTarget(), updateRowOperation);
            }
        }
        return this.operationGroup;
    }
}
