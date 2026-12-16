// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistentAttributeInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Hibernate;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.interceptor.EnhancementAsProxyLazinessInterceptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.ManagedTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.CacheHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.ComparisonPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.ComparisonOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.UnknownTableReferenceException;
import java.util.Locale;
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
import java.util.function.IntFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PropertyBasedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AssociationKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;

public class SimpleForeignKeyDescriptor implements ForeignKeyDescriptor, BasicValuedModelPart, FetchOptions
{
    private final SimpleForeignKeyDescriptorSide keySide;
    private final SimpleForeignKeyDescriptorSide targetSide;
    private final boolean refersToPrimaryKey;
    private final boolean hasConstraint;
    private AssociationKey associationKey;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public SimpleForeignKeyDescriptor(final ManagedMappingType keyDeclaringType, final BasicValuedModelPart keyModelPart, final PropertyAccess keyPropertyAccess, final SelectableMapping keySelectableMapping, final BasicValuedModelPart targetModelPart, final boolean insertable, final boolean updateable, final boolean refersToPrimaryKey, final boolean hasConstraint) {
        this(BasicAttributeMapping.withSelectableMapping(keyDeclaringType, keyModelPart, keyPropertyAccess, insertable, updateable, keySelectableMapping), targetModelPart, refersToPrimaryKey, hasConstraint, false);
    }
    
    public SimpleForeignKeyDescriptor(final BasicValuedModelPart keyModelPart, final BasicValuedModelPart targetModelPart, final boolean refersToPrimaryKey, final boolean hasConstraint, final boolean swapDirection) {
        assert targetModelPart != null;
        if (swapDirection) {
            this.keySide = new SimpleForeignKeyDescriptorSide(Nature.KEY, targetModelPart);
            this.targetSide = new SimpleForeignKeyDescriptorSide(Nature.TARGET, keyModelPart);
        }
        else {
            this.keySide = new SimpleForeignKeyDescriptorSide(Nature.KEY, keyModelPart);
            this.targetSide = new SimpleForeignKeyDescriptorSide(Nature.TARGET, targetModelPart);
        }
        this.refersToPrimaryKey = refersToPrimaryKey;
        this.hasConstraint = hasConstraint;
    }
    
    public SimpleForeignKeyDescriptor(final ManagedMappingType keyDeclaringType, final SelectableMapping keySelectableMapping, final BasicValuedModelPart targetModelPart, final boolean refersToPrimaryKey, final boolean hasConstraint) {
        this(keyDeclaringType, keySelectableMapping, ((PropertyBasedMapping)targetModelPart).getPropertyAccess(), targetModelPart, refersToPrimaryKey, hasConstraint, false);
    }
    
    public SimpleForeignKeyDescriptor(final ManagedMappingType keyDeclaringType, final SelectableMapping keySelectableMapping, final PropertyAccess valueAccess, final BasicValuedModelPart targetModelPart, final boolean refersToPrimaryKey, final boolean hasConstraint, final boolean swapDirection) {
        this(BasicAttributeMapping.withSelectableMapping(keyDeclaringType, targetModelPart, valueAccess, keySelectableMapping.isInsertable(), keySelectableMapping.isUpdateable(), keySelectableMapping), targetModelPart, refersToPrimaryKey, hasConstraint, swapDirection);
    }
    
    protected SimpleForeignKeyDescriptor(final SimpleForeignKeyDescriptor original) {
        this.keySide = original.keySide;
        this.targetSide = original.targetSide;
        this.refersToPrimaryKey = original.refersToPrimaryKey;
        this.hasConstraint = original.hasConstraint;
        this.associationKey = original.associationKey;
    }
    
    @Override
    public String getKeyTable() {
        return this.keySide.getModelPart().getContainingTableExpression();
    }
    
    @Override
    public String getTargetTable() {
        return this.targetSide.getModelPart().getContainingTableExpression();
    }
    
    @Override
    public BasicValuedModelPart getKeyPart() {
        return this.keySide.getModelPart();
    }
    
    @Override
    public BasicValuedModelPart getTargetPart() {
        return this.targetSide.getModelPart();
    }
    
    @Override
    public boolean isKeyPart(final ValuedModelPart modelPart) {
        return this == modelPart || this.keySide.getModelPart() == modelPart;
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
        return this.keySide.getModelPart().getJavaType().getComparator().compare(key1, key2);
    }
    
    @Override
    public ForeignKeyDescriptor withKeySelectionMapping(final ManagedMappingType declaringType, final TableGroupProducer declaringTableGroupProducer, final IntFunction<SelectableMapping> selectableMappingAccess, final MappingModelCreationProcess creationProcess) {
        final SelectableMapping selectableMapping = selectableMappingAccess.apply(0);
        return new SimpleForeignKeyDescriptor(declaringType, this.keySide.getModelPart(), ((PropertyBasedMapping)this.keySide.getModelPart()).getPropertyAccess(), selectableMapping, this.targetSide.getModelPart(), selectableMapping.isInsertable(), selectableMapping.isUpdateable(), this.refersToPrimaryKey, this.hasConstraint);
    }
    
    @Override
    public ForeignKeyDescriptor withTargetPart(final ValuedModelPart targetPart) {
        return new SimpleForeignKeyDescriptor(this.keySide.getModelPart(), targetPart.asBasicValuedModelPart(), this.refersToPrimaryKey, this.hasConstraint, false);
    }
    
    @Override
    public DomainResult<?> createKeyDomainResult(final NavigablePath navigablePath, final TableGroup targetTableGroup, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        assert this.isTargetTableGroup(targetTableGroup);
        return this.createDomainResult(navigablePath.append("{fk}"), targetTableGroup, this.keySide.getModelPart(), fetchParent, creationState);
    }
    
    @Override
    public DomainResult<?> createKeyDomainResult(final NavigablePath navigablePath, final TableGroup targetTableGroup, final Nature fromSide, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        if (!SimpleForeignKeyDescriptor.$assertionsDisabled) {
            if (fromSide == Nature.TARGET) {
                if (targetTableGroup.getTableReference(navigablePath, this.associationKey.getTable(), false) != null) {
                    return this.createDomainResult(navigablePath.append("{fk}"), targetTableGroup, this.keySide.getModelPart(), fetchParent, creationState);
                }
            }
            else if (this.isTargetTableGroup(targetTableGroup)) {
                return this.createDomainResult(navigablePath.append("{fk}"), targetTableGroup, this.keySide.getModelPart(), fetchParent, creationState);
            }
            throw new AssertionError();
        }
        return this.createDomainResult(navigablePath.append("{fk}"), targetTableGroup, this.keySide.getModelPart(), fetchParent, creationState);
    }
    
    @Override
    public DomainResult<?> createTargetDomainResult(final NavigablePath navigablePath, final TableGroup targetTableGroup, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        assert this.isTargetTableGroup(targetTableGroup);
        return this.createDomainResult(navigablePath.append("{fk-target}"), targetTableGroup, this.targetSide.getModelPart(), fetchParent, creationState);
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup targetTableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        assert this.isTargetTableGroup(targetTableGroup);
        return this.createDomainResult(navigablePath.append("{fk}"), targetTableGroup, this.keySide.getModelPart(), null, creationState);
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
    
    private <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final BasicValuedModelPart selectableMapping, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        TableReference tableReference;
        try {
            tableReference = tableGroup.resolveTableReference(navigablePath, selectableMapping, selectableMapping.getContainingTableExpression());
        }
        catch (final IllegalStateException tableNotFoundException) {
            throw new UnknownTableReferenceException(selectableMapping.getContainingTableExpression(), String.format(Locale.ROOT, "Unable to determine TableReference (`%s`) for `%s`", selectableMapping.getContainingTableExpression(), this.getNavigableRole().getFullPath()));
        }
        final JavaType<?> javaType = selectableMapping.getJdbcMapping().getJdbcJavaType();
        final SqlSelection sqlSelection = sqlExpressionResolver.resolveSqlSelection(sqlExpressionResolver.resolveSqlExpression(tableReference, selectableMapping), javaType, fetchParent, sqlAstCreationState.getCreationContext().getSessionFactory().getTypeConfiguration());
        final JdbcMappingContainer selectionType = sqlSelection.getExpressionType();
        return new BasicResult<T>(sqlSelection.getValuesArrayPosition(), null, selectableMapping.getJdbcMapping(), navigablePath, selectionType != null && selectionType.getSingleJdbcMapping().getJdbcJavaType() != javaType, !sqlSelection.isVirtual());
    }
    
    @Override
    public Predicate generateJoinPredicate(final TableReference targetSideReference, final TableReference keySideReference, final SqlAstCreationState creationState) {
        return new ComparisonPredicate(new ColumnReference(targetSideReference, this.targetSide.getModelPart()), ComparisonOperator.EQUAL, new ColumnReference(keySideReference, this.keySide.getModelPart()));
    }
    
    @Override
    public Predicate generateJoinPredicate(final TableGroup targetSideTableGroup, final TableGroup keySideTableGroup, final SqlAstCreationState creationState) {
        final TableReference lhsTableReference = targetSideTableGroup.resolveTableReference(targetSideTableGroup.getNavigablePath(), this.targetSide.getModelPart().getContainingTableExpression());
        final TableReference rhsTableKeyReference = keySideTableGroup.resolveTableReference(null, this.keySide.getModelPart().getContainingTableExpression());
        return this.generateJoinPredicate(lhsTableReference, rhsTableKeyReference, creationState);
    }
    
    @Override
    public boolean isSimpleJoinPredicate(final Predicate predicate) {
        if (!(predicate instanceof ComparisonPredicate)) {
            return false;
        }
        final ComparisonPredicate comparisonPredicate = (ComparisonPredicate)predicate;
        if (comparisonPredicate.getOperator() != ComparisonOperator.EQUAL) {
            return false;
        }
        final Expression lhsExpr = comparisonPredicate.getLeftHandExpression();
        final Expression rhsExpr = comparisonPredicate.getRightHandExpression();
        if (!(lhsExpr instanceof ColumnReference) || !(rhsExpr instanceof ColumnReference)) {
            return false;
        }
        final String lhs = ((ColumnReference)lhsExpr).getColumnExpression();
        final String rhs = ((ColumnReference)rhsExpr).getColumnExpression();
        final String keyExpression = this.keySide.getModelPart().getSelectionExpression();
        final String targetExpression = this.targetSide.getModelPart().getSelectionExpression();
        return (lhs.equals(keyExpression) && rhs.equals(targetExpression)) || (lhs.equals(targetExpression) && rhs.equals(keyExpression));
    }
    
    @Override
    public MappingType getPartMappingType() {
        return this.targetSide.getModelPart().getMappedType();
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        consumer.accept(offset, this);
        return 1;
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.targetSide.getModelPart().getJdbcMapping().getJavaTypeDescriptor();
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.targetSide.getModelPart().getNavigableRole();
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.targetSide.getModelPart().findContainingEntityMapping();
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.getJdbcMapping().convertToRelationalValue(value);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        CacheHelper.addBasicValueToCacheKey(cacheKey, value, this.getJdbcMapping(), session);
    }
    
    @Override
    public Object getAssociationKeyFromSide(Object targetObject, final Side side, final SharedSessionContractImplementor session) {
        if (targetObject == null) {
            return null;
        }
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(targetObject);
        if (lazyInitializer != null) {
            if (this.refersToPrimaryKey) {
                return lazyInitializer.getIdentifier();
            }
            targetObject = lazyInitializer.getImplementation();
        }
        final ModelPart modelPart = side.getModelPart();
        if (modelPart.isEntityIdentifierMapping()) {
            return ((EntityIdentifierMapping)modelPart).getIdentifierIfNotUnsaved(targetObject, session);
        }
        if (lazyInitializer == null && ManagedTypeHelper.isPersistentAttributeInterceptable(targetObject)) {
            final PersistentAttributeInterceptor interceptor = ManagedTypeHelper.asPersistentAttributeInterceptable(targetObject).$$_hibernate_getInterceptor();
            if (interceptor instanceof EnhancementAsProxyLazinessInterceptor && !((EnhancementAsProxyLazinessInterceptor)interceptor).isInitialized()) {
                Hibernate.initialize(targetObject);
            }
        }
        return ((PropertyBasedMapping)modelPart).getPropertyAccess().getGetter().get(targetObject);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        valuesConsumer.consume(offset, x, y, value, this.getJdbcMapping());
        return this.getJdbcTypeCount();
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        valueConsumer.consume(offset, x, y, this.disassemble(domainValue, session), this.keySide.getModelPart());
        return this.getJdbcTypeCount();
    }
    
    @Override
    public int visitKeySelectables(final int offset, final SelectableConsumer consumer) {
        consumer.accept(offset, this.keySide.getModelPart());
        return this.getJdbcTypeCount();
    }
    
    @Override
    public int visitTargetSelectables(final int offset, final SelectableConsumer consumer) {
        consumer.accept(offset, this.targetSide.getModelPart());
        return this.getJdbcTypeCount();
    }
    
    @Override
    public boolean hasConstraint() {
        return this.hasConstraint;
    }
    
    @Override
    public AssociationKey getAssociationKey() {
        if (this.associationKey == null) {
            final List<String> associationKeyColumns = Collections.singletonList(this.keySide.getModelPart().getSelectionExpression());
            this.associationKey = new AssociationKey(this.keySide.getModelPart().getContainingTableExpression(), associationKeyColumns);
        }
        return this.associationKey;
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        if (index != 0) {
            throw new IndexOutOfBoundsException(index);
        }
        return this.targetSide.getModelPart().getJdbcMapping();
    }
    
    @Override
    public JdbcMapping getSingleJdbcMapping() {
        return this.targetSide.getModelPart().getJdbcMapping();
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.targetSide.getModelPart().getJdbcMapping());
        return this.getJdbcTypeCount();
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        valuesConsumer.consume(offset, x, y, this.disassemble(value, session), this.targetSide.getModelPart().getJdbcMapping());
        return this.getJdbcTypeCount();
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.keySide.getModelPart().getContainingTableExpression();
    }
    
    @Override
    public String getSelectionExpression() {
        return this.keySide.getModelPart().getSelectionExpression();
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        return this.keySide.getModelPart();
    }
    
    @Override
    public boolean isFormula() {
        return this.keySide.getModelPart().isFormula();
    }
    
    @Override
    public boolean isNullable() {
        return this.keySide.getModelPart().isNullable();
    }
    
    @Override
    public boolean isInsertable() {
        return this.keySide.getModelPart().isInsertable();
    }
    
    @Override
    public boolean isUpdateable() {
        return this.keySide.getModelPart().isUpdateable();
    }
    
    @Override
    public boolean isPartitioned() {
        return this.keySide.getModelPart().isPartitioned();
    }
    
    @Override
    public String getCustomReadExpression() {
        return this.keySide.getModelPart().getCustomReadExpression();
    }
    
    @Override
    public String getCustomWriteExpression() {
        return this.keySide.getModelPart().getCustomWriteExpression();
    }
    
    @Override
    public String getColumnDefinition() {
        return this.keySide.getModelPart().getColumnDefinition();
    }
    
    @Override
    public Long getLength() {
        return this.keySide.getModelPart().getLength();
    }
    
    @Override
    public Integer getPrecision() {
        return this.keySide.getModelPart().getPrecision();
    }
    
    @Override
    public Integer getScale() {
        return this.keySide.getModelPart().getScale();
    }
    
    @Override
    public Integer getTemporalPrecision() {
        return this.keySide.getModelPart().getTemporalPrecision();
    }
    
    @Override
    public String getFetchableName() {
        return "{fk}";
    }
    
    @Override
    public int getFetchableKey() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return this;
    }
    
    @Override
    public FetchStyle getStyle() {
        return FetchStyle.JOIN;
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.IMMEDIATE;
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        return null;
    }
    
    @Override
    public MappingType getMappedType() {
        return null;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.keySide.getModelPart().getJdbcMapping();
    }
    
    @Override
    public String toString() {
        return String.format("SimpleForeignKeyDescriptor : %s.%s -> %s.%s", this.keySide.getModelPart().getContainingTableExpression(), this.keySide.getModelPart().getSelectionExpression(), this.targetSide.getModelPart().getContainingTableExpression(), this.targetSide.getModelPart().getSelectionExpression());
    }
    
    @Override
    public boolean isEmbedded() {
        return false;
    }
}
