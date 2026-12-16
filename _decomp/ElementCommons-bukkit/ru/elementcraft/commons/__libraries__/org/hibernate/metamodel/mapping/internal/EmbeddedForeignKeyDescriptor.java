// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CompositeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.MutableInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Junction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.EmbeddableForeignKeyResultImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.VirtualTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.OneToManyTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.util.function.IntFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AssociationKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;

public class EmbeddedForeignKeyDescriptor implements ForeignKeyDescriptor
{
    private final EmbeddedForeignKeyDescriptorSide keySide;
    private final EmbeddedForeignKeyDescriptorSide targetSide;
    private final String keyTable;
    private final SelectableMappings keySelectableMappings;
    private final String targetTable;
    private final SelectableMappings targetSelectableMappings;
    private final AssociationKey associationKey;
    private final boolean hasConstraint;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public EmbeddedForeignKeyDescriptor(final String keyTable, final SelectableMappings keySelectableMappings, final EmbeddableValuedModelPart keyMappingType, final String targetTable, final SelectableMappings targetSelectableMappings, final EmbeddableValuedModelPart targetMappingType, final boolean hasConstraint, final MappingModelCreationProcess creationProcess) {
        this(keyMappingType, targetMappingType, keyTable, keySelectableMappings, targetTable, targetSelectableMappings, hasConstraint, creationProcess);
    }
    
    public EmbeddedForeignKeyDescriptor(final EmbeddableValuedModelPart keyMappingType, final EmbeddableValuedModelPart targetMappingType, final String keyTable, final SelectableMappings keySelectableMappings, final String targetTable, final SelectableMappings targetSelectableMappings, final boolean hasConstraint, final MappingModelCreationProcess creationProcess) {
        this.keyTable = keyTable;
        this.keySelectableMappings = keySelectableMappings;
        this.targetTable = targetTable;
        this.targetSelectableMappings = targetSelectableMappings;
        this.targetSide = new EmbeddedForeignKeyDescriptorSide(Nature.TARGET, targetMappingType);
        this.keySide = new EmbeddedForeignKeyDescriptorSide(Nature.KEY, keyMappingType);
        final List<String> columns = new ArrayList<String>(keySelectableMappings.getJdbcTypeCount());
        keySelectableMappings.forEachSelectable((columnIndex, selection) -> columns.add(selection.getSelectionExpression()));
        this.associationKey = new AssociationKey(keyTable, columns);
        this.hasConstraint = hasConstraint;
        creationProcess.registerInitializationCallback("Embedded (composite) FK descriptor " + targetMappingType.getNavigableRole(), () -> targetMappingType.getEmbeddableTypeDescriptor().getNumberOfAttributeMappings() != 0);
    }
    
    private EmbeddedForeignKeyDescriptor(final EmbeddedForeignKeyDescriptor original, final String keyTable, final ManagedMappingType keyDeclaringType, final TableGroupProducer keyDeclaringTableGroupProducer, final SelectableMappings keySelectableMappings, final MappingModelCreationProcess creationProcess) {
        this.keyTable = keyTable;
        this.keySelectableMappings = keySelectableMappings;
        this.targetTable = original.targetTable;
        this.targetSelectableMappings = original.targetSelectableMappings;
        this.targetSide = original.targetSide;
        this.keySide = new EmbeddedForeignKeyDescriptorSide(Nature.KEY, MappingModelCreationHelper.createInverseModelPart(original.targetSide.getModelPart(), keyDeclaringType, keyDeclaringTableGroupProducer, keySelectableMappings, creationProcess));
        final List<String> columns = new ArrayList<String>(keySelectableMappings.getJdbcTypeCount());
        keySelectableMappings.forEachSelectable((columnIndex, selection) -> columns.add(selection.getSelectionExpression()));
        this.associationKey = new AssociationKey(keyTable, columns);
        this.hasConstraint = original.hasConstraint;
    }
    
    private EmbeddedForeignKeyDescriptor(final EmbeddedForeignKeyDescriptor original, final EmbeddableValuedModelPart targetPart) {
        this.keyTable = original.keyTable;
        this.keySelectableMappings = original.keySelectableMappings;
        this.keySide = original.keySide;
        this.targetTable = targetPart.getContainingTableExpression();
        this.targetSelectableMappings = targetPart;
        this.targetSide = new EmbeddedForeignKeyDescriptorSide(Nature.TARGET, targetPart);
        this.associationKey = original.associationKey;
        this.hasConstraint = original.hasConstraint;
    }
    
    @Override
    public String getKeyTable() {
        return this.keyTable;
    }
    
    @Override
    public String getTargetTable() {
        return this.targetTable;
    }
    
    @Override
    public EmbeddableValuedModelPart getKeyPart() {
        return this.keySide.getModelPart().getEmbeddableTypeDescriptor().getEmbeddedValueMapping();
    }
    
    @Override
    public EmbeddableValuedModelPart getTargetPart() {
        return this.targetSide.getModelPart().getEmbeddableTypeDescriptor().getEmbeddedValueMapping();
    }
    
    @Override
    public boolean isKeyPart(final ValuedModelPart modelPart) {
        final EmbeddableValuedModelPart keyPart = this.getKeyPart();
        if (this == modelPart || keyPart == modelPart) {
            return true;
        }
        EmbeddableValuedModelPart declaringModelPart;
        for (AttributeMapping attributeMapping = modelPart.asAttributeMapping(); attributeMapping != null && attributeMapping.getDeclaringType() instanceof EmbeddableMappingType; attributeMapping = declaringModelPart.asAttributeMapping()) {
            declaringModelPart = ((EmbeddableMappingType)attributeMapping.getDeclaringType()).getEmbeddedValueMapping();
            if (declaringModelPart == keyPart) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Side getKeySide() {
        return this.keySide;
    }
    
    @Override
    public Side getTargetSide() {
        return this.targetSide;
    }
    
    @Override
    public int compare(final Object key1, final Object key2) {
        return this.getKeyPart().getEmbeddableTypeDescriptor().compare(key1, key2);
    }
    
    @Override
    public ForeignKeyDescriptor withKeySelectionMapping(final ManagedMappingType declaringType, final TableGroupProducer declaringTableGroupProducer, final IntFunction<SelectableMapping> selectableMappingAccess, final MappingModelCreationProcess creationProcess) {
        final SelectableMapping[] selectionMappings = new SelectableMapping[this.keySelectableMappings.getJdbcTypeCount()];
        for (int i = 0; i < selectionMappings.length; ++i) {
            selectionMappings[i] = selectableMappingAccess.apply(i);
        }
        return new EmbeddedForeignKeyDescriptor(this, selectionMappings[0].getContainingTableExpression(), declaringType, declaringTableGroupProducer, new SelectableMappingsImpl(selectionMappings), creationProcess);
    }
    
    @Override
    public ForeignKeyDescriptor withTargetPart(final ValuedModelPart targetPart) {
        return new EmbeddedForeignKeyDescriptor(this, (EmbeddableValuedModelPart)targetPart);
    }
    
    @Override
    public DomainResult<?> createKeyDomainResult(final NavigablePath navigablePath, final TableGroup targetTableGroup, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        assert this.isTargetTableGroup(targetTableGroup);
        return this.createDomainResult(navigablePath, targetTableGroup, null, Nature.KEY, fetchParent, creationState);
    }
    
    @Override
    public DomainResult<?> createKeyDomainResult(final NavigablePath navigablePath, final TableGroup targetTableGroup, final Nature fromSide, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        if (!EmbeddedForeignKeyDescriptor.$assertionsDisabled) {
            if (fromSide == Nature.TARGET) {
                if (targetTableGroup.getTableReference(navigablePath, this.associationKey.getTable(), false) != null) {
                    return this.createDomainResult(navigablePath.append("{fk}"), targetTableGroup, null, Nature.KEY, fetchParent, creationState);
                }
            }
            else if (this.isTargetTableGroup(targetTableGroup)) {
                return this.createDomainResult(navigablePath.append("{fk}"), targetTableGroup, null, Nature.KEY, fetchParent, creationState);
            }
            throw new AssertionError();
        }
        return this.createDomainResult(navigablePath.append("{fk}"), targetTableGroup, null, Nature.KEY, fetchParent, creationState);
    }
    
    @Override
    public DomainResult<?> createTargetDomainResult(final NavigablePath navigablePath, final TableGroup targetTableGroup, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        assert this.isTargetTableGroup(targetTableGroup);
        return this.createDomainResult(navigablePath, targetTableGroup, null, Nature.TARGET, fetchParent, creationState);
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup targetTableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        assert this.isTargetTableGroup(targetTableGroup);
        return this.createDomainResult(navigablePath, targetTableGroup, resultVariable, Nature.KEY, null, creationState);
    }
    
    private boolean isTargetTableGroup(TableGroup tableGroup) {
        tableGroup = getUnderlyingTableGroup(tableGroup);
        TableGroupProducer tableGroupProducer;
        if (tableGroup instanceof OneToManyTableGroup) {
            tableGroupProducer = (TableGroupProducer)((OneToManyTableGroup)tableGroup).getElementTableGroup().getModelPart();
        }
        else {
            tableGroupProducer = (TableGroupProducer)tableGroup.getModelPart();
        }
        return tableGroupProducer.containsTableReference(this.targetSide.getModelPart().getContainingTableExpression());
    }
    
    private static TableGroup getUnderlyingTableGroup(TableGroup tableGroup) {
        if (tableGroup.isVirtual()) {
            tableGroup = getUnderlyingTableGroup(((VirtualTableGroup)tableGroup).getUnderlyingTableGroup());
        }
        return tableGroup;
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        throw new UnsupportedOperationException();
    }
    
    private <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final Nature nature, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        EmbeddableValuedModelPart modelPart;
        NavigablePath resultNavigablePath;
        if (nature == Nature.KEY) {
            modelPart = this.keySide.getModelPart();
            resultNavigablePath = navigablePath.append("{fk}");
        }
        else {
            modelPart = this.targetSide.getModelPart();
            resultNavigablePath = navigablePath.append("{fk-target}");
        }
        creationState.getSqlAstCreationState().getFromClauseAccess().resolveTableGroup(resultNavigablePath, np -> {
            final TableGroupJoin tableGroupJoin = modelPart.createTableGroupJoin(resultNavigablePath, tableGroup, null, null, SqlAstJoinType.INNER, true, false, creationState.getSqlAstCreationState());
            tableGroup.addTableGroupJoin(tableGroupJoin);
            return tableGroupJoin.getJoinedGroup();
        });
        final Nature currentForeignKeyResolvingKey = creationState.getCurrentlyResolvingForeignKeyPart();
        try {
            creationState.setCurrentlyResolvingForeignKeyPart(nature);
            return new EmbeddableForeignKeyResultImpl<T>(resultNavigablePath, modelPart, resultVariable, fetchParent, creationState);
        }
        finally {
            creationState.setCurrentlyResolvingForeignKeyPart(currentForeignKeyResolvingKey);
        }
    }
    
    @Override
    public Predicate generateJoinPredicate(final TableGroup targetSideTableGroup, final TableGroup keySideTableGroup, final SqlAstCreationState creationState) {
        final TableReference lhsTableReference = targetSideTableGroup.resolveTableReference(targetSideTableGroup.getNavigablePath(), this.targetTable);
        final TableReference rhsTableKeyReference = keySideTableGroup.resolveTableReference(null, this.keyTable);
        return this.generateJoinPredicate(lhsTableReference, rhsTableKeyReference, creationState);
    }
    
    @Override
    public Predicate generateJoinPredicate(final TableReference targetSideReference, final TableReference keySideReference, final SqlAstCreationState creationState) {
        final Junction predicate = new Junction(Junction.Nature.CONJUNCTION);
        this.targetSelectableMappings.forEachSelectable((i, selection) -> {
            new ComparisonPredicate(new ColumnReference(targetSideReference, selection), ComparisonOperator.EQUAL, new ColumnReference(keySideReference, this.keySelectableMappings.getSelectable(i)));
            final ComparisonPredicate comparisonPredicate2;
            final ComparisonPredicate comparisonPredicate = comparisonPredicate2;
            predicate.add(comparisonPredicate);
            return;
        });
        return predicate;
    }
    
    @Override
    public boolean isSimpleJoinPredicate(final Predicate predicate) {
        if (!(predicate instanceof Junction)) {
            return false;
        }
        final Junction junction = (Junction)predicate;
        if (junction.getNature() != Junction.Nature.CONJUNCTION) {
            return false;
        }
        final List<Predicate> predicates = junction.getPredicates();
        if (predicates.size() != this.keySelectableMappings.getJdbcTypeCount()) {
            return false;
        }
        Boolean lhsIsKey = null;
        for (int i = 0; i < predicates.size(); ++i) {
            final Predicate p = predicates.get(i);
            if (!(p instanceof ComparisonPredicate)) {
                return false;
            }
            final ComparisonPredicate comparisonPredicate = (ComparisonPredicate)p;
            if (comparisonPredicate.getOperator() != ComparisonOperator.EQUAL) {
                return false;
            }
            final Expression lhsExpr = comparisonPredicate.getLeftHandExpression();
            final Expression rhsExpr = comparisonPredicate.getRightHandExpression();
            if (!(lhsExpr instanceof ColumnReference) || !(rhsExpr instanceof ColumnReference)) {
                return false;
            }
            final ColumnReference lhs = (ColumnReference)lhsExpr;
            final ColumnReference rhs = (ColumnReference)rhsExpr;
            if (lhsIsKey == null) {
                final String keyExpression = this.keySelectableMappings.getSelectable(i).getSelectionExpression();
                final String targetExpression = this.targetSelectableMappings.getSelectable(i).getSelectionExpression();
                if (keyExpression.equals(targetExpression)) {
                    if (!lhs.getColumnExpression().equals(keyExpression) || !rhs.getColumnExpression().equals(keyExpression)) {
                        return false;
                    }
                }
                else if (keyExpression.equals(lhs.getColumnExpression())) {
                    if (!targetExpression.equals(rhs.getColumnExpression())) {
                        return false;
                    }
                    lhsIsKey = true;
                }
                else {
                    if (!keyExpression.equals(rhs.getColumnExpression())) {
                        return false;
                    }
                    if (!targetExpression.equals(lhs.getColumnExpression())) {
                        return false;
                    }
                    lhsIsKey = false;
                }
            }
            else {
                String lhsSelectionExpression;
                String rhsSelectionExpression;
                if (lhsIsKey) {
                    lhsSelectionExpression = this.keySelectableMappings.getSelectable(i).getSelectionExpression();
                    rhsSelectionExpression = this.targetSelectableMappings.getSelectable(i).getSelectionExpression();
                }
                else {
                    lhsSelectionExpression = this.targetSelectableMappings.getSelectable(i).getSelectionExpression();
                    rhsSelectionExpression = this.keySelectableMappings.getSelectable(i).getSelectionExpression();
                }
                if (!lhs.getColumnExpression().equals(lhsSelectionExpression) || !rhs.getColumnExpression().equals(rhsSelectionExpression)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        return this.keySelectableMappings.getSelectable(columnIndex);
    }
    
    @Override
    public int visitKeySelectables(final int offset, final SelectableConsumer consumer) {
        return this.keySelectableMappings.forEachSelectable(offset, consumer);
    }
    
    @Override
    public int visitTargetSelectables(final int offset, final SelectableConsumer consumer) {
        return this.targetSelectableMappings.forEachSelectable(offset, consumer);
    }
    
    @Override
    public boolean hasConstraint() {
        return this.hasConstraint;
    }
    
    @Override
    public AssociationKey getAssociationKey() {
        return this.associationKey;
    }
    
    @Override
    public MappingType getMappedType() {
        return this.getPartMappingType();
    }
    
    @Override
    public MappingType getPartMappingType() {
        return this.targetSide.getModelPart().getPartMappingType();
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.targetSide.getModelPart().getJavaType();
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.targetSide.getModelPart().getNavigableRole();
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        if (domainValue == null) {
            final int jdbcTypeCount = this.keySelectableMappings.getJdbcTypeCount();
            for (int i = 0; i < jdbcTypeCount; ++i) {
                valueConsumer.consume(offset + i, x, y, null, this.keySelectableMappings.getSelectable(i));
            }
            return jdbcTypeCount;
        }
        if (domainValue instanceof Object[]) {
            final Object[] values = (Object[])domainValue;
            final int jdbcTypeCount2 = this.keySelectableMappings.getJdbcTypeCount();
            for (int j = 0; j < jdbcTypeCount2; ++j) {
                valueConsumer.consume(offset + j, x, y, values[j], this.keySelectableMappings.getSelectable(j));
            }
            return jdbcTypeCount2;
        }
        final MutableInteger columnPosition = new MutableInteger();
        return this.keySide.getModelPart().breakDownJdbcValues(domainValue, offset, x, y, (valueIndex, arg1, arg2, jdbcValue, jdbcValueMapping) -> valueConsumer.consume(offset, arg1, arg2, jdbcValue, this.keySelectableMappings.getSelectable(columnPosition.getAndIncrement())), session);
    }
    
    @Override
    public Object getAssociationKeyFromSide(final Object targetObject, final Side side, final SharedSessionContractImplementor session) {
        final ModelPart modelPart = side.getModelPart();
        if (modelPart instanceof SingleAttributeIdentifierMapping) {
            return ((SingleAttributeIdentifierMapping)modelPart).getIdentifierIfNotUnsaved(targetObject, session);
        }
        if (modelPart instanceof CompositeIdentifierMapping) {
            return ((CompositeIdentifierMapping)modelPart).getIdentifierIfNotUnsaved(targetObject, session);
        }
        return targetObject;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.targetSide.getModelPart().findContainingEntityMapping();
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.targetSide.getModelPart().getJdbcMapping(index);
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        return this.targetSide.getModelPart().forEachJdbcType(offset, action);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.targetSide.getModelPart().forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.targetSide.getModelPart().disassemble(value, session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.targetSide.getModelPart().addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return this.keySide.getModelPart().hasPartitionedSelectionMapping();
    }
    
    @Override
    public boolean isEmbedded() {
        return true;
    }
}
