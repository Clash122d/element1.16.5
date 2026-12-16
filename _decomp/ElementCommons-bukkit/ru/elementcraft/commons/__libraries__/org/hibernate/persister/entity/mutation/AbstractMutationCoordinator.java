// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.RestrictedTableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.ParameterUsage;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.JdbcValueBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.ColumnValuesTableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.MutationGroupBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ModelMutationLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationOperationGroupFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.batch.spi.BatchKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.internal.NoBatchKeyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.BatchKeyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.mutation.spi.MutationExecutorService;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public abstract class AbstractMutationCoordinator
{
    protected final AbstractEntityPersister entityPersister;
    protected final SessionFactoryImplementor factory;
    protected final MutationExecutorService mutationExecutorService;
    protected final Dialect dialect;
    
    public AbstractMutationCoordinator(final AbstractEntityPersister entityPersister, final SessionFactoryImplementor factory) {
        this.entityPersister = entityPersister;
        this.factory = factory;
        this.dialect = factory.getJdbcServices().getDialect();
        this.mutationExecutorService = factory.getServiceRegistry().getService(MutationExecutorService.class);
    }
    
    protected AbstractEntityPersister entityPersister() {
        return this.entityPersister;
    }
    
    protected SessionFactoryImplementor factory() {
        return this.factory;
    }
    
    protected Dialect dialect() {
        return this.dialect;
    }
    
    protected BatchKeyAccess resolveBatchKeyAccess(final boolean dynamicUpdate, final SharedSessionContractImplementor session) {
        if (!dynamicUpdate && !this.entityPersister().optimisticLockStyle().isAllOrDirty() && session.getTransactionCoordinator() != null && session.getTransactionCoordinator().isTransactionActive()) {
            return this::getBatchKey;
        }
        return NoBatchKeyAccess.INSTANCE;
    }
    
    protected abstract BatchKey getBatchKey();
    
    protected MutationOperationGroup createOperationGroup(final ValuesAnalysis valuesAnalysis, final MutationGroup mutationGroup) {
        final int numberOfTableMutations = mutationGroup.getNumberOfTableMutations();
        switch (numberOfTableMutations) {
            case 0: {
                return MutationOperationGroupFactory.noOperations(mutationGroup);
            }
            case 1: {
                final MutationOperation operation = mutationGroup.getSingleTableMutation().createMutationOperation(valuesAnalysis, this.factory());
                return (operation == null) ? MutationOperationGroupFactory.noOperations(mutationGroup) : MutationOperationGroupFactory.singleOperation(mutationGroup, operation);
            }
            default: {
                MutationOperation[] operations = new MutationOperation[numberOfTableMutations];
                int outputIndex = 0;
                int skipped = 0;
                for (int i = 0; i < mutationGroup.getNumberOfTableMutations(); ++i) {
                    final TableMutation tableMutation = mutationGroup.getTableMutation(i);
                    final MutationOperation operation2 = tableMutation.createMutationOperation(valuesAnalysis, this.factory);
                    if (operation2 != null) {
                        operations[outputIndex++] = operation2;
                    }
                    else {
                        ++skipped;
                        ModelMutationLogging.MODEL_MUTATION_LOGGER.debugf("Skipping table update - %s", tableMutation.getTableName());
                    }
                }
                if (skipped != 0) {
                    final MutationOperation[] trimmed = new MutationOperation[outputIndex];
                    System.arraycopy(operations, 0, trimmed, 0, outputIndex);
                    operations = trimmed;
                }
                return MutationOperationGroupFactory.manyOperations(mutationGroup.getMutationType(), this.entityPersister, operations);
            }
        }
    }
    
    protected void handleValueGeneration(final AttributeMapping attributeMapping, final MutationGroupBuilder mutationGroupBuilder, final OnExecutionGenerator generator) {
        final Dialect dialect = this.factory.getJdbcServices().getDialect();
        final boolean writePropertyValue = generator.writePropertyValue();
        final String[] columnValues = (String[])(writePropertyValue ? null : generator.getReferencedColumnValues(dialect));
        attributeMapping.forEachSelectable((j, mapping) -> {
            final String tableName = this.entityPersister.physicalTableNameForMutation(mapping);
            final ColumnValuesTableMutationBuilder tableUpdateBuilder = mutationGroupBuilder.findTableDetailsBuilder(tableName);
            tableUpdateBuilder.addValueColumn(mapping.getSelectionExpression(), writePropertyValue ? "?" : columnValues[j], mapping.getJdbcMapping(), mapping.isLob());
        });
    }
    
    protected void bindPartitionColumnValueBindings(final Object[] loadedState, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings) {
        final AbstractEntityPersister persister = this.entityPersister();
        if (persister.hasPartitionedSelectionMapping()) {
            final AttributeMappingsList attributeMappings = persister.getAttributeMappings();
            for (int size = attributeMappings.size(), i = 0; i < size; ++i) {
                final AttributeMapping attributeMapping = attributeMappings.get(i);
                if (attributeMapping.hasPartitionedSelectionMapping()) {
                    attributeMapping.decompose(loadedState[i], 0, jdbcValueBindings, null, (valueIndex, bindings, noop, value, jdbcValueMapping) -> {
                        if (jdbcValueMapping.isPartitioned()) {
                            bindings.bindValue(value, jdbcValueMapping, ParameterUsage.RESTRICT);
                        }
                        return;
                    }, session);
                }
            }
        }
    }
    
    protected static boolean needsRowId(final AbstractEntityPersister entityPersister, final EntityTableMapping tableMapping) {
        return entityPersister.getRowIdMapping() != null && tableMapping.isIdentifierTable();
    }
    
    protected static void applyKeyRestriction(final Object rowId, final AbstractEntityPersister entityPersister, final RestrictedTableMutationBuilder<?, ?> tableMutationBuilder, final EntityTableMapping tableMapping) {
        if (rowId != null && needsRowId(entityPersister, tableMapping)) {
            tableMutationBuilder.addKeyRestrictionLeniently(entityPersister.getRowIdMapping());
        }
        else {
            tableMutationBuilder.addKeyRestrictions(tableMapping.getKeyMapping());
        }
    }
    
    protected void breakDownKeyJdbcValues(final Object id, final Object rowId, final SharedSessionContractImplementor session, final JdbcValueBindings jdbcValueBindings, final EntityTableMapping tableMapping) {
        if (rowId != null && needsRowId(this.entityPersister(), tableMapping)) {
            jdbcValueBindings.bindValue(rowId, tableMapping.getTableName(), this.entityPersister().getRowIdMapping().getRowIdName(), ParameterUsage.RESTRICT);
        }
        else {
            tableMapping.getKeyMapping().breakDownKeyJdbcValues(id, (jdbcValue, columnMapping) -> jdbcValueBindings.bindValue(jdbcValue, tableMapping.getTableName(), columnMapping.getColumnName(), ParameterUsage.RESTRICT), session);
        }
    }
}
