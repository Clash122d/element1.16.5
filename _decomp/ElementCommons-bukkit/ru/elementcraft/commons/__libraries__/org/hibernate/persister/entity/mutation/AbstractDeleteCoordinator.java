// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityRowIdMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.MutationExecutor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.ModelMutationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityEntry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.internal.BasicBatchKey;

public abstract class AbstractDeleteCoordinator extends AbstractMutationCoordinator implements DeleteCoordinator
{
    private final BasicBatchKey batchKey;
    private final MutationOperationGroup staticOperationGroup;
    private MutationOperationGroup noVersionDeleteGroup;
    
    public AbstractDeleteCoordinator(final AbstractEntityPersister entityPersister, final SessionFactoryImplementor factory) {
        super(entityPersister, factory);
        this.batchKey = new BasicBatchKey(entityPersister.getEntityName() + "#DELETE");
        this.staticOperationGroup = this.generateOperationGroup("", null, true, null);
        if (!entityPersister.isVersioned()) {
            this.noVersionDeleteGroup = this.staticOperationGroup;
        }
    }
    
    @Override
    public MutationOperationGroup getStaticMutationOperationGroup() {
        return this.staticOperationGroup;
    }
    
    public BasicBatchKey getBatchKey() {
        return this.batchKey;
    }
    
    protected abstract MutationOperationGroup generateOperationGroup(final Object p0, final Object[] p1, final boolean p2, final SharedSessionContractImplementor p3);
    
    @Override
    public void delete(final Object entity, final Object id, final Object version, final SharedSessionContractImplementor session) {
        final boolean isImpliedOptimisticLocking = this.entityPersister().optimisticLockStyle().isAllOrDirty();
        final PersistenceContext persistenceContext = session.getPersistenceContextInternal();
        final EntityEntry entry = persistenceContext.getEntry(entity);
        final Object[] loadedState = (Object[])((entry != null && isImpliedOptimisticLocking) ? entry.getLoadedState() : null);
        final Object rowId = (entry != null) ? entry.getRowId() : null;
        if ((isImpliedOptimisticLocking && loadedState != null) || (rowId == null && this.entityPersister().hasRowId())) {
            this.doDynamicDelete(entity, id, rowId, loadedState, session);
        }
        else {
            this.doStaticDelete(entity, id, rowId, (Object[])((entry == null) ? null : entry.getLoadedState()), version, session);
        }
    }
    
    protected void doDynamicDelete(final Object entity, final Object id, final Object rowId, final Object[] loadedState, final SharedSessionContractImplementor session) {
        final MutationOperationGroup operationGroup = this.generateOperationGroup(null, loadedState, true, session);
        final MutationExecutor mutationExecutor = this.executor(session, operationGroup);
        for (int i = 0; i < operationGroup.getNumberOfOperations(); ++i) {
            final MutationOperation mutation = operationGroup.getOperation(i);
            if (mutation != null) {
                final String tableName = mutation.getTableDetails().getTableName();
                mutationExecutor.getPreparedStatementDetails(tableName);
            }
        }
        this.applyDynamicDeleteTableDetails(id, rowId, loadedState, mutationExecutor, operationGroup, session);
        try {
            mutationExecutor.execute(entity, null, null, (statementDetails, affectedRowCount, batchPosition) -> ModelMutationHelper.identifiedResultsCheck(statementDetails, affectedRowCount, batchPosition, this.entityPersister(), id, this.factory()), session);
        }
        finally {
            mutationExecutor.release();
        }
    }
    
    protected void applyDynamicDeleteTableDetails(final Object id, final Object rowId, final Object[] loadedState, final MutationExecutor mutationExecutor, final MutationOperationGroup operationGroup, final SharedSessionContractImplementor session) {
        this.applyLocking(null, loadedState, mutationExecutor, session);
        this.applyId(id, null, mutationExecutor, operationGroup, session);
    }
    
    protected void applyLocking(final Object version, final Object[] loadedState, final MutationExecutor mutationExecutor, final SharedSessionContractImplementor session) {
        final JdbcValueBindings jdbcValueBindings = mutationExecutor.getJdbcValueBindings();
        final OptimisticLockStyle optimisticLockStyle = this.entityPersister().optimisticLockStyle();
        switch (optimisticLockStyle) {
            case VERSION: {
                this.applyVersionLocking(version, jdbcValueBindings);
                break;
            }
            case ALL:
            case DIRTY: {
                this.applyAllOrDirtyLocking(loadedState, session, jdbcValueBindings);
                break;
            }
        }
    }
    
    private void applyAllOrDirtyLocking(final Object[] loadedState, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings) {
        if (loadedState != null) {
            final AbstractEntityPersister persister = this.entityPersister();
            final boolean[] versionability = persister.getPropertyVersionability();
            for (int attributeIndex = 0; attributeIndex < versionability.length; ++attributeIndex) {
                final AttributeMapping attribute;
                if (versionability[attributeIndex] && !(attribute = persister.getAttributeMapping(attributeIndex)).isPluralAttributeMapping()) {
                    final Object loadedValue = loadedState[attributeIndex];
                    if (loadedValue != null) {
                        final String mutationTableName = persister.getAttributeMutationTableName(attributeIndex);
                        attribute.breakDownJdbcValues(loadedValue, 0, jdbcValueBindings, mutationTableName, (valueIndex, bindings, tableName, jdbcValue, jdbcValueMapping) -> {
                            if (jdbcValue == null) {
                                return;
                            }
                            else {
                                bindings.bindValue(jdbcValue, tableName, jdbcValueMapping.getSelectionExpression(), ParameterUsage.RESTRICT);
                                return;
                            }
                        }, session);
                    }
                }
            }
        }
    }
    
    private void applyVersionLocking(final Object version, final JdbcValueBindings jdbcValueBindings) {
        final AbstractEntityPersister persister = this.entityPersister();
        final EntityVersionMapping versionMapping = persister.getVersionMapping();
        if (version != null && versionMapping != null) {
            jdbcValueBindings.bindValue(version, persister.physicalTableNameForMutation(versionMapping), versionMapping.getSelectionExpression(), ParameterUsage.RESTRICT);
        }
    }
    
    protected void applyId(final Object id, final Object rowId, final MutationExecutor mutationExecutor, final MutationOperationGroup operationGroup, final SharedSessionContractImplementor session) {
        final JdbcValueBindings jdbcValueBindings = mutationExecutor.getJdbcValueBindings();
        final EntityRowIdMapping rowIdMapping = this.entityPersister().getRowIdMapping();
        for (int position = 0; position < operationGroup.getNumberOfOperations(); ++position) {
            final MutationOperation jdbcMutation = operationGroup.getOperation(position);
            final EntityTableMapping tableDetails = (EntityTableMapping)jdbcMutation.getTableDetails();
            this.breakDownKeyJdbcValues(id, rowId, session, jdbcValueBindings, tableDetails);
            final PreparedStatementDetails statementDetails = mutationExecutor.getPreparedStatementDetails(tableDetails.getTableName());
            if (statementDetails != null) {
                statementDetails.resolveStatement();
            }
        }
    }
    
    protected void doStaticDelete(final Object entity, final Object id, final Object rowId, final Object[] loadedState, final Object version, final SharedSessionContractImplementor session) {
        boolean applyVersion;
        MutationOperationGroup operationGroupToUse;
        if (entity == null) {
            applyVersion = false;
            operationGroupToUse = this.resolveNoVersionDeleteGroup(session);
        }
        else {
            applyVersion = true;
            operationGroupToUse = this.staticOperationGroup;
        }
        final MutationExecutor mutationExecutor = this.executor(session, operationGroupToUse);
        for (int position = 0; position < this.staticOperationGroup.getNumberOfOperations(); ++position) {
            final MutationOperation mutation = this.staticOperationGroup.getOperation(position);
            if (mutation != null) {
                mutationExecutor.getPreparedStatementDetails(mutation.getTableDetails().getTableName());
            }
        }
        this.applyStaticDeleteTableDetails(id, rowId, loadedState, version, applyVersion, mutationExecutor, session);
        mutationExecutor.execute(entity, null, null, (statementDetails, affectedRowCount, batchPosition) -> ModelMutationHelper.identifiedResultsCheck(statementDetails, affectedRowCount, batchPosition, this.entityPersister(), id, this.factory()), session);
        mutationExecutor.release();
    }
    
    protected void applyStaticDeleteTableDetails(final Object id, final Object rowId, final Object[] loadedState, final Object version, final boolean applyVersion, final MutationExecutor mutationExecutor, final SharedSessionContractImplementor session) {
        if (applyVersion) {
            this.applyLocking(version, null, mutationExecutor, session);
        }
        final JdbcValueBindings jdbcValueBindings = mutationExecutor.getJdbcValueBindings();
        this.bindPartitionColumnValueBindings(loadedState, session, jdbcValueBindings);
        this.applyId(id, rowId, mutationExecutor, this.staticOperationGroup, session);
    }
    
    private MutationExecutor executor(final SharedSessionContractImplementor session, final MutationOperationGroup group) {
        return this.mutationExecutorService.createExecutor(this.resolveBatchKeyAccess(false, session), group, session);
    }
    
    protected MutationOperationGroup resolveNoVersionDeleteGroup(final SharedSessionContractImplementor session) {
        if (this.noVersionDeleteGroup == null) {
            this.noVersionDeleteGroup = this.generateOperationGroup("", null, false, session);
        }
        return this.noVersionDeleteGroup;
    }
}
