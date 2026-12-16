// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBindingList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.RestrictedTableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationOperationGroupFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.MutationGroupSingle;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableUpdateBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.RestrictedTableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableUpdateBuilderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;

public class DeleteCoordinatorSoft extends AbstractDeleteCoordinator
{
    public DeleteCoordinatorSoft(final AbstractEntityPersister entityPersister, final SessionFactoryImplementor factory) {
        super(entityPersister, factory);
    }
    
    @Override
    protected MutationOperationGroup generateOperationGroup(final Object rowId, final Object[] loadedState, final boolean applyVersion, final SharedSessionContractImplementor session) {
        final EntityTableMapping rootTableMapping = this.entityPersister().getIdentifierTableMapping();
        final TableUpdateBuilderStandard<MutationOperation> tableUpdateBuilder = new TableUpdateBuilderStandard<MutationOperation>(this.entityPersister(), rootTableMapping, this.factory());
        AbstractMutationCoordinator.applyKeyRestriction(rowId, this.entityPersister(), tableUpdateBuilder, rootTableMapping);
        this.applySoftDelete(this.entityPersister().getSoftDeleteMapping(), tableUpdateBuilder);
        this.applyPartitionKeyRestriction(tableUpdateBuilder);
        this.applyOptimisticLocking(tableUpdateBuilder, loadedState, session);
        final RestrictedTableMutation<MutationOperation> tableMutation = tableUpdateBuilder.buildMutation();
        final MutationGroupSingle mutationGroup = new MutationGroupSingle(MutationType.DELETE, this.entityPersister(), tableMutation);
        final MutationOperation mutationOperation = tableMutation.createMutationOperation(null, this.factory());
        return MutationOperationGroupFactory.singleOperation(mutationGroup, mutationOperation);
    }
    
    private void applyPartitionKeyRestriction(final TableUpdateBuilder<?> tableUpdateBuilder) {
        final AbstractEntityPersister persister = this.entityPersister();
        if (persister.hasPartitionedSelectionMapping()) {
            final AttributeMappingsList attributeMappings = persister.getAttributeMappings();
            for (int m = 0; m < attributeMappings.size(); ++m) {
                final AttributeMapping attributeMapping = attributeMappings.get(m);
                for (int jdbcTypeCount = attributeMapping.getJdbcTypeCount(), i = 0; i < jdbcTypeCount; ++i) {
                    final SelectableMapping selectableMapping = attributeMapping.getSelectable(i);
                    if (selectableMapping.isPartitioned()) {
                        tableUpdateBuilder.addKeyRestrictionLeniently(selectableMapping);
                    }
                }
            }
        }
    }
    
    private void applySoftDelete(final SoftDeleteMapping softDeleteMapping, final TableUpdateBuilderStandard<MutationOperation> tableUpdateBuilder) {
        tableUpdateBuilder.addLiteralRestriction(softDeleteMapping.getSelectionExpression(), softDeleteMapping.getNonDeletedLiteralText(), softDeleteMapping.getJdbcMapping());
        tableUpdateBuilder.addValueColumn(softDeleteMapping.getSelectionExpression(), softDeleteMapping.getDeletedLiteralText(), softDeleteMapping.getJdbcMapping());
    }
    
    protected void applyOptimisticLocking(final TableUpdateBuilderStandard<MutationOperation> tableUpdateBuilder, final Object[] loadedState, final SharedSessionContractImplementor session) {
        final OptimisticLockStyle optimisticLockStyle = this.entityPersister().optimisticLockStyle();
        if (optimisticLockStyle.isVersion() && this.entityPersister().getVersionMapping() != null) {
            this.applyVersionBasedOptLocking(tableUpdateBuilder);
        }
        else if (loadedState != null && this.entityPersister().optimisticLockStyle().isAllOrDirty()) {
            this.applyNonVersionOptLocking(optimisticLockStyle, tableUpdateBuilder, loadedState, session);
        }
    }
    
    protected void applyVersionBasedOptLocking(final TableUpdateBuilderStandard<MutationOperation> tableUpdateBuilder) {
        assert this.entityPersister().optimisticLockStyle() == OptimisticLockStyle.VERSION;
        assert this.entityPersister().getVersionMapping() != null;
        tableUpdateBuilder.addOptimisticLockRestriction(this.entityPersister().getVersionMapping());
    }
    
    protected void applyNonVersionOptLocking(final OptimisticLockStyle lockStyle, final TableUpdateBuilderStandard<MutationOperation> tableUpdateBuilder, final Object[] loadedState, final SharedSessionContractImplementor session) {
        final AbstractEntityPersister persister = this.entityPersister();
        assert loadedState != null;
        assert lockStyle.isAllOrDirty();
        assert persister.optimisticLockStyle().isAllOrDirty();
        assert session != null;
        final boolean[] versionability = persister.getPropertyVersionability();
        for (int attributeIndex = 0; attributeIndex < versionability.length; ++attributeIndex) {
            final AttributeMapping attribute;
            if (versionability[attributeIndex] && !(attribute = persister.getAttributeMapping(attributeIndex)).isPluralAttributeMapping()) {
                this.breakDownJdbcValues(tableUpdateBuilder, session, attribute, loadedState[attributeIndex]);
            }
        }
    }
    
    private void breakDownJdbcValues(final TableUpdateBuilderStandard<MutationOperation> tableUpdateBuilder, final SharedSessionContractImplementor session, final AttributeMapping attribute, final Object loadedValue) {
        if (!tableUpdateBuilder.getMutatingTable().getTableName().equals(attribute.getContainingTableExpression())) {
            return;
        }
        final ColumnValueBindingList optimisticLockBindings = tableUpdateBuilder.getOptimisticLockBindings();
        if (optimisticLockBindings != null) {
            attribute.breakDownJdbcValues(loadedValue, (valueIndex, value, jdbcValueMapping) -> {
                if (!tableUpdateBuilder.getKeyRestrictionBindings().containsColumn(jdbcValueMapping.getSelectableName(), jdbcValueMapping.getJdbcMapping())) {
                    optimisticLockBindings.consume(valueIndex, value, jdbcValueMapping);
                }
            }, session);
        }
    }
}
