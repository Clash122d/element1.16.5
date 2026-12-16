// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.ColumnValueBindingList;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.OptimisticLockStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.RestrictedTableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableDeleteBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableMutationBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableDeleteBuilderStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableDeleteBuilderSkipped;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.MutationGroupBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperationGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.AbstractEntityPersister;

public class DeleteCoordinatorStandard extends AbstractDeleteCoordinator
{
    public DeleteCoordinatorStandard(final AbstractEntityPersister entityPersister, final SessionFactoryImplementor factory) {
        super(entityPersister, factory);
    }
    
    @Override
    protected MutationOperationGroup generateOperationGroup(final Object rowId, final Object[] loadedState, final boolean applyVersion, final SharedSessionContractImplementor session) {
        final MutationGroupBuilder deleteGroupBuilder = new MutationGroupBuilder(MutationType.DELETE, this.entityPersister());
        this.entityPersister().forEachMutableTableReverse(tableMapping -> {
            if (tableMapping.isCascadeDeleteEnabled()) {
                new(ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableDeleteBuilderSkipped.class)();
                new TableDeleteBuilderSkipped(tableMapping);
            }
            else {
                new(ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder.TableDeleteBuilderStandard.class)();
                new TableDeleteBuilderStandard(this.entityPersister(), tableMapping, this.factory());
            }
            final TableDeleteBuilder tableDeleteBuilder2;
            final TableDeleteBuilder tableDeleteBuilder = tableDeleteBuilder2;
            deleteGroupBuilder.addTableDetailsBuilder(tableDeleteBuilder);
            return;
        });
        this.applyTableDeleteDetails(deleteGroupBuilder, rowId, loadedState, applyVersion, session);
        return this.createOperationGroup(null, deleteGroupBuilder.buildMutationGroup());
    }
    
    private void applyTableDeleteDetails(final MutationGroupBuilder deleteGroupBuilder, final Object rowId, final Object[] loadedState, final boolean applyVersion, final SharedSessionContractImplementor session) {
        deleteGroupBuilder.forEachTableMutationBuilder(builder -> {
            final EntityTableMapping tableMapping = (EntityTableMapping)builder.getMutatingTable().getTableMapping();
            final TableDeleteBuilder tableDeleteBuilder = (TableDeleteBuilder)builder;
            AbstractMutationCoordinator.applyKeyRestriction(rowId, this.entityPersister(), tableDeleteBuilder, tableMapping);
            return;
        });
        if (applyVersion) {
            this.applyOptimisticLocking(deleteGroupBuilder, loadedState, session);
            final AbstractEntityPersister persister = this.entityPersister();
            if (persister.hasPartitionedSelectionMapping()) {
                final AttributeMappingsList attributeMappings = persister.getAttributeMappings();
                for (int m = 0; m < attributeMappings.size(); ++m) {
                    final AttributeMapping attributeMapping = attributeMappings.get(m);
                    for (int jdbcTypeCount = attributeMapping.getJdbcTypeCount(), i = 0; i < jdbcTypeCount; ++i) {
                        final SelectableMapping selectableMapping = attributeMapping.getSelectable(i);
                        if (selectableMapping.isPartitioned()) {
                            final String tableNameForMutation = persister.physicalTableNameForMutation(selectableMapping);
                            final RestrictedTableMutationBuilder<?, ?> rootTableMutationBuilder = deleteGroupBuilder.findTableDetailsBuilder(tableNameForMutation);
                            rootTableMutationBuilder.addKeyRestrictionLeniently(selectableMapping);
                        }
                    }
                }
            }
        }
    }
    
    protected void applyOptimisticLocking(final MutationGroupBuilder mutationGroupBuilder, final Object[] loadedState, final SharedSessionContractImplementor session) {
        final OptimisticLockStyle optimisticLockStyle = this.entityPersister().optimisticLockStyle();
        if (optimisticLockStyle.isVersion() && this.entityPersister().getVersionMapping() != null) {
            this.applyVersionBasedOptLocking(mutationGroupBuilder);
        }
        else if (loadedState != null && this.entityPersister().optimisticLockStyle().isAllOrDirty()) {
            this.applyNonVersionOptLocking(optimisticLockStyle, mutationGroupBuilder, loadedState, session);
        }
    }
    
    protected void applyVersionBasedOptLocking(final MutationGroupBuilder mutationGroupBuilder) {
        assert this.entityPersister().optimisticLockStyle() == OptimisticLockStyle.VERSION;
        assert this.entityPersister().getVersionMapping() != null;
        final String tableNameForMutation = this.entityPersister().physicalTableNameForMutation(this.entityPersister().getVersionMapping());
        final RestrictedTableMutationBuilder<?, ?> rootTableMutationBuilder = mutationGroupBuilder.findTableDetailsBuilder(tableNameForMutation);
        rootTableMutationBuilder.addOptimisticLockRestriction(this.entityPersister().getVersionMapping());
    }
    
    protected void applyNonVersionOptLocking(final OptimisticLockStyle lockStyle, final MutationGroupBuilder mutationGroupBuilder, final Object[] loadedState, final SharedSessionContractImplementor session) {
        final AbstractEntityPersister persister = this.entityPersister();
        assert loadedState != null;
        assert lockStyle.isAllOrDirty();
        assert persister.optimisticLockStyle().isAllOrDirty();
        assert session != null;
        final boolean[] versionability = persister.getPropertyVersionability();
        for (int attributeIndex = 0; attributeIndex < versionability.length; ++attributeIndex) {
            final AttributeMapping attribute;
            if (versionability[attributeIndex] && !(attribute = persister.getAttributeMapping(attributeIndex)).isPluralAttributeMapping()) {
                this.breakDownJdbcValues(mutationGroupBuilder, session, attribute, loadedState[attributeIndex]);
            }
        }
    }
    
    private void breakDownJdbcValues(final MutationGroupBuilder mutationGroupBuilder, final SharedSessionContractImplementor session, final AttributeMapping attribute, final Object loadedValue) {
        final RestrictedTableMutationBuilder<?, ?> tableMutationBuilder = mutationGroupBuilder.findTableDetailsBuilder(attribute.getContainingTableExpression());
        if (tableMutationBuilder != null) {
            final ColumnValueBindingList optimisticLockBindings = tableMutationBuilder.getOptimisticLockBindings();
            if (optimisticLockBindings != null) {
                attribute.breakDownJdbcValues(loadedValue, (valueIndex, value, jdbcValueMapping) -> {
                    if (!tableMutationBuilder.getKeyRestrictionBindings().containsColumn(jdbcValueMapping.getSelectableName(), jdbcValueMapping.getJdbcMapping())) {
                        optimisticLockBindings.consume(valueIndex, value, jdbcValueMapping);
                    }
                }, session);
            }
        }
    }
}
