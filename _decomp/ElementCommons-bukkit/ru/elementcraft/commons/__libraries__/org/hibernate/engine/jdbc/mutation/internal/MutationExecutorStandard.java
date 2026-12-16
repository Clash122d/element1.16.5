// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.EntityMutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.OperationResultChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.TableInclusionChecker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcValueDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.PreparableMutationOperation;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.BatchKeyAccess;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.SelfExecutingUpdateOperation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.GeneratedValuesMutationDelegate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.group.PreparedStatementGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.Batch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;

public class MutationExecutorStandard extends AbstractMutationExecutor implements JdbcValueBindingsImpl.JdbcValueDescriptorAccess
{
    private final MutationOperationGroup mutationOperationGroup;
    private final Batch batch;
    private final PreparedStatementGroup nonBatchedStatementGroup;
    private final GeneratedValuesMutationDelegate generatedValuesDelegate;
    private final List<SelfExecutingUpdateOperation> selfExecutingMutations;
    private final JdbcValueBindingsImpl valueBindings;
    private final Map<String, StatementLocation> statementLocationMap;
    
    public MutationExecutorStandard(final MutationOperationGroup mutationOperationGroup, final BatchKeyAccess batchKeySupplier, final int batchSize, final SharedSessionContractImplementor session) {
        this.statementLocationMap = new HashMap<String, StatementLocation>();
        this.mutationOperationGroup = mutationOperationGroup;
        this.generatedValuesDelegate = ((mutationOperationGroup.asEntityMutationOperationGroup() != null) ? mutationOperationGroup.asEntityMutationOperationGroup().getMutationDelegate() : null);
        final BatchKey batchKey = batchKeySupplier.getBatchKey();
        List<PreparableMutationOperation> batchedJdbcMutations = null;
        List<PreparableMutationOperation> nonBatchedJdbcMutations = null;
        List<SelfExecutingUpdateOperation> selfExecutingMutations = null;
        boolean hasAnyNonBatchedJdbcOperations = false;
        for (int i = mutationOperationGroup.getNumberOfOperations() - 1; i >= 0; --i) {
            final MutationOperation operation = mutationOperationGroup.getOperation(i);
            if (operation instanceof SelfExecutingUpdateOperation) {
                if (selfExecutingMutations == null) {
                    selfExecutingMutations = new ArrayList<SelfExecutingUpdateOperation>();
                }
                selfExecutingMutations.add(0, (SelfExecutingUpdateOperation)operation);
            }
            else {
                final PreparableMutationOperation preparableMutationOperation = (PreparableMutationOperation)operation;
                final TableMapping tableDetails = operation.getTableDetails();
                final boolean canBeBatched = (!tableDetails.isIdentifierTable() || !hasAnyNonBatchedJdbcOperations) && preparableMutationOperation.canBeBatched(batchKey, batchSize);
                if (canBeBatched) {
                    if (batchedJdbcMutations == null) {
                        batchedJdbcMutations = new ArrayList<PreparableMutationOperation>();
                    }
                    batchedJdbcMutations.add(0, preparableMutationOperation);
                    this.statementLocationMap.put(tableDetails.getTableName(), StatementLocation.BATCHED);
                }
                else {
                    hasAnyNonBatchedJdbcOperations = true;
                    if (nonBatchedJdbcMutations == null) {
                        nonBatchedJdbcMutations = new ArrayList<PreparableMutationOperation>();
                    }
                    nonBatchedJdbcMutations.add(0, preparableMutationOperation);
                    this.statementLocationMap.put(tableDetails.getTableName(), StatementLocation.NON_BATCHED);
                }
            }
        }
        if (batchedJdbcMutations == null || batchedJdbcMutations.isEmpty()) {
            this.batch = null;
        }
        else {
            assert this.generatedValuesDelegate == null : "Unsupported batched mutation for entity target with generated values delegate";
            final List<PreparableMutationOperation> batchedMutationsRef = batchedJdbcMutations;
            this.batch = session.getJdbcCoordinator().getBatch(batchKey, batchSize, () -> ModelMutationHelper.toPreparedStatementGroup(mutationOperationGroup.getMutationType(), mutationOperationGroup.getMutationTarget(), null, batchedMutationsRef, session));
            assert this.batch != null;
        }
        this.nonBatchedStatementGroup = ModelMutationHelper.toPreparedStatementGroup(mutationOperationGroup.getMutationType(), mutationOperationGroup.getMutationTarget(), this.generatedValuesDelegate, nonBatchedJdbcMutations, session);
        this.selfExecutingMutations = selfExecutingMutations;
        this.valueBindings = new JdbcValueBindingsImpl(mutationOperationGroup.getMutationType(), mutationOperationGroup.getMutationTarget(), this, session);
        if (CollectionHelper.isNotEmpty(nonBatchedJdbcMutations) || CollectionHelper.isNotEmpty(selfExecutingMutations)) {
            this.prepareForNonBatchedWork(batchKey, session);
        }
    }
    
    protected PreparedStatementGroup getNonBatchedStatementGroup() {
        return this.nonBatchedStatementGroup;
    }
    
    @Override
    public JdbcValueBindings getJdbcValueBindings() {
        return this.valueBindings;
    }
    
    @Override
    public JdbcValueDescriptor resolveValueDescriptor(final String tableName, final String columnName, final ParameterUsage usage) {
        return this.mutationOperationGroup.getOperation(tableName).findValueDescriptor(columnName, usage);
    }
    
    @Override
    public PreparedStatementDetails getPreparedStatementDetails(final String tableName) {
        final StatementLocation statementLocation = this.statementLocationMap.get(tableName);
        if (statementLocation == null) {
            return null;
        }
        if (statementLocation == StatementLocation.BATCHED) {
            assert this.batch != null;
            return this.batch.getStatementGroup().getPreparedStatementDetails(tableName);
        }
        else {
            if (statementLocation != StatementLocation.NON_BATCHED) {
                return null;
            }
            assert this.nonBatchedStatementGroup != null;
            return this.nonBatchedStatementGroup.getPreparedStatementDetails(tableName);
        }
    }
    
    @Override
    public void release() {
        this.nonBatchedStatementGroup.release();
    }
    
    @Override
    protected GeneratedValues performNonBatchedOperations(final Object modelReference, final ValuesAnalysis valuesAnalysis, final TableInclusionChecker inclusionChecker, final OperationResultChecker resultChecker, final SharedSessionContractImplementor session) {
        if (this.nonBatchedStatementGroup == null || this.nonBatchedStatementGroup.getNumberOfStatements() <= 0) {
            return null;
        }
        GeneratedValues generatedValues;
        if (this.generatedValuesDelegate != null) {
            final EntityMutationOperationGroup entityGroup = this.mutationOperationGroup.asEntityMutationOperationGroup();
            final EntityMutationTarget entityTarget = entityGroup.getMutationTarget();
            final PreparedStatementDetails details = this.nonBatchedStatementGroup.getPreparedStatementDetails(entityTarget.getIdentifierTableName());
            generatedValues = this.generatedValuesDelegate.performMutation(details, this.valueBindings, modelReference, session);
            final Object id = (entityGroup.getMutationType() == MutationType.INSERT && details.getMutatingTableDetails().isIdentifierTable()) ? generatedValues.getGeneratedValue(entityTarget.getTargetPart().getIdentifierMapping()) : null;
            this.nonBatchedStatementGroup.forEachStatement((tableName, statementDetails) -> {
                if (!statementDetails.getMutatingTableDetails().isIdentifierTable()) {
                    this.performNonBatchedMutation(statementDetails, id, this.valueBindings, inclusionChecker, resultChecker, session);
                }
                return;
            });
        }
        else {
            generatedValues = null;
            this.nonBatchedStatementGroup.forEachStatement((tableName, statementDetails) -> this.performNonBatchedMutation(statementDetails, null, this.valueBindings, inclusionChecker, resultChecker, session));
        }
        return generatedValues;
    }
    
    @Override
    protected void performSelfExecutingOperations(final ValuesAnalysis valuesAnalysis, final TableInclusionChecker inclusionChecker, final SharedSessionContractImplementor session) {
        if (this.selfExecutingMutations == null || this.selfExecutingMutations.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.selfExecutingMutations.size(); ++i) {
            final SelfExecutingUpdateOperation operation = this.selfExecutingMutations.get(i);
            if (inclusionChecker.include(operation.getTableDetails())) {
                operation.performMutation(this.valueBindings, valuesAnalysis, session);
            }
        }
    }
    
    @Override
    protected void performBatchedOperations(final ValuesAnalysis valuesAnalysis, final TableInclusionChecker inclusionChecker) {
        if (this.batch == null) {
            return;
        }
        this.batch.addToBatch(this.valueBindings, inclusionChecker);
    }
    
    @Override
    public String toString() {
        return String.format(Locale.ROOT, "MutationExecutorStandard(`%s:%s`)", this.mutationOperationGroup.getMutationType().name(), this.mutationOperationGroup.getMutationTarget().getRolePath());
    }
    
    private enum StatementLocation
    {
        BATCHED, 
        NON_BATCHED;
    }
}
