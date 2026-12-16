// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;

public class BasicAttributeMapping extends AbstractSingularAttributeMapping implements SingularAttributeMapping, BasicValuedModelPart
{
    private final NavigableRole navigableRole;
    private final String tableExpression;
    private final String mappedColumnExpression;
    private final Integer temporalPrecision;
    private final SelectablePath selectablePath;
    private final boolean isFormula;
    private final String customReadExpression;
    private final String customWriteExpression;
    private final String columnDefinition;
    private final Long length;
    private final Integer precision;
    private final Integer scale;
    private final JdbcMapping jdbcMapping;
    private final boolean isLob;
    private final boolean nullable;
    private final boolean insertable;
    private final boolean updateable;
    private final boolean partitioned;
    private final boolean isLazy;
    private final JavaType domainTypeDescriptor;
    
    public BasicAttributeMapping(final String attributeName, final NavigableRole navigableRole, final int stateArrayPosition, final int fetchableIndex, final AttributeMetadata attributeMetadata, final FetchTiming mappedFetchTiming, final FetchStyle mappedFetchStyle, final String tableExpression, final String mappedColumnExpression, final SelectablePath selectablePath, final boolean isFormula, final String customReadExpression, final String customWriteExpression, final String columnDefinition, final Long length, final Integer precision, final Integer scale, final Integer temporalPrecision, final boolean isLob, final boolean nullable, final boolean insertable, final boolean updateable, final boolean partitioned, final JdbcMapping jdbcMapping, final ManagedMappingType declaringType, final PropertyAccess propertyAccess) {
        super(attributeName, stateArrayPosition, fetchableIndex, attributeMetadata, mappedFetchTiming, mappedFetchStyle, declaringType, propertyAccess);
        this.navigableRole = navigableRole;
        this.tableExpression = tableExpression;
        this.mappedColumnExpression = mappedColumnExpression;
        this.temporalPrecision = temporalPrecision;
        if (selectablePath == null) {
            this.selectablePath = new SelectablePath(mappedColumnExpression);
        }
        else {
            this.selectablePath = selectablePath;
        }
        this.isFormula = isFormula;
        this.columnDefinition = columnDefinition;
        this.length = length;
        this.precision = precision;
        this.scale = scale;
        this.isLob = isLob;
        this.nullable = nullable;
        this.insertable = insertable;
        this.updateable = updateable;
        this.partitioned = partitioned;
        this.jdbcMapping = jdbcMapping;
        this.domainTypeDescriptor = jdbcMapping.getJavaTypeDescriptor();
        this.customReadExpression = customReadExpression;
        if (isFormula) {
            this.customWriteExpression = null;
        }
        else {
            this.customWriteExpression = customWriteExpression;
        }
        this.isLazy = (navigableRole.getParent().getParent() == null && declaringType.findContainingEntityMapping().getEntityPersister().getBytecodeEnhancementMetadata().getLazyAttributesMetadata().isLazyAttribute(attributeName));
    }
    
    public static BasicAttributeMapping withSelectableMapping(final ManagedMappingType declaringType, final BasicValuedModelPart original, final PropertyAccess propertyAccess, final boolean insertable, final boolean updateable, final SelectableMapping selectableMapping) {
        String attributeName = null;
        int stateArrayPosition = 0;
        AttributeMetadata attributeMetadata;
        if (original instanceof SingleAttributeIdentifierMapping) {
            final SingleAttributeIdentifierMapping mapping = (SingleAttributeIdentifierMapping)original;
            attributeName = mapping.getAttributeName();
            attributeMetadata = new SimpleAttributeMetadata(propertyAccess, mapping.getExpressibleJavaType().getMutabilityPlan(), selectableMapping.isNullable(), insertable, updateable, false, true);
        }
        else if (original instanceof SingularAttributeMapping) {
            final SingularAttributeMapping mapping2 = (SingularAttributeMapping)original;
            attributeName = mapping2.getAttributeName();
            stateArrayPosition = mapping2.getStateArrayPosition();
            attributeMetadata = mapping2.getAttributeMetadata();
        }
        else {
            attributeMetadata = null;
        }
        return new BasicAttributeMapping(attributeName, original.getNavigableRole(), stateArrayPosition, original.getFetchableKey(), attributeMetadata, FetchTiming.IMMEDIATE, FetchStyle.JOIN, selectableMapping.getContainingTableExpression(), selectableMapping.getSelectionExpression(), selectableMapping.getSelectablePath(), selectableMapping.isFormula(), selectableMapping.getCustomReadExpression(), selectableMapping.getCustomWriteExpression(), selectableMapping.getColumnDefinition(), selectableMapping.getLength(), selectableMapping.getPrecision(), selectableMapping.getScale(), selectableMapping.getTemporalPrecision(), selectableMapping.isLob(), selectableMapping.isNullable(), insertable, updateable, selectableMapping.isPartitioned(), original.getJdbcMapping(), declaringType, propertyAccess);
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
    
    @Override
    public MappingType getMappedType() {
        return this.getJdbcMapping();
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.domainTypeDescriptor;
    }
    
    @Override
    public String getSelectionExpression() {
        return this.mappedColumnExpression;
    }
    
    @Override
    public String getSelectableName() {
        return this.selectablePath.getSelectableName();
    }
    
    @Override
    public SelectablePath getSelectablePath() {
        return this.selectablePath;
    }
    
    @Override
    public boolean isLob() {
        return this.isLob;
    }
    
    @Override
    public boolean isFormula() {
        return this.isFormula;
    }
    
    @Override
    public boolean isNullable() {
        return this.nullable;
    }
    
    public boolean isLazy() {
        return this.isLazy;
    }
    
    @Override
    public boolean isInsertable() {
        return this.insertable;
    }
    
    @Override
    public boolean isUpdateable() {
        return this.updateable;
    }
    
    @Override
    public boolean isPartitioned() {
        return this.partitioned;
    }
    
    @Override
    public String getCustomReadExpression() {
        return this.customReadExpression;
    }
    
    @Override
    public String getCustomWriteExpression() {
        return this.customWriteExpression;
    }
    
    @Override
    public String getWriteExpression() {
        return this.customWriteExpression;
    }
    
    @Override
    public String getColumnDefinition() {
        return this.columnDefinition;
    }
    
    @Override
    public Long getLength() {
        return this.length;
    }
    
    @Override
    public Integer getPrecision() {
        return this.precision;
    }
    
    @Override
    public Integer getScale() {
        return this.scale;
    }
    
    @Override
    public Integer getTemporalPrecision() {
        return this.temporalPrecision;
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.tableExpression;
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public String toString() {
        return "BasicAttributeMapping(" + this.navigableRole + ")@" + System.identityHashCode(this);
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = this.resolveSqlSelection(navigablePath, tableGroup, null, creationState);
        return new BasicResult<T>(sqlSelection.getValuesArrayPosition(), resultVariable, this.jdbcMapping, navigablePath, false, !sqlSelection.isVirtual());
    }
    
    private SqlSelection resolveSqlSelection(final NavigablePath navigablePath, final TableGroup tableGroup, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        final SqlExpressionResolver expressionResolver = creationState.getSqlAstCreationState().getSqlExpressionResolver();
        final TableReference tableReference = tableGroup.resolveTableReference(navigablePath, this, this.getContainingTableExpression());
        return expressionResolver.resolveSqlSelection(expressionResolver.resolveSqlExpression(tableReference, this), this.jdbcMapping.getJdbcJavaType(), fetchParent, creationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.resolveSqlSelection(navigablePath, tableGroup, null, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        selectionConsumer.accept(this.resolveSqlSelection(navigablePath, tableGroup, null, creationState), this.getJdbcMapping());
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        boolean coerceResultType = false;
        int valuesArrayPosition;
        SqlSelection sqlSelection;
        if (fetchTiming == FetchTiming.DELAYED && this.isLazy) {
            valuesArrayPosition = -1;
            sqlSelection = null;
        }
        else {
            final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
            final TableGroup tableGroup = sqlAstCreationState.getFromClauseAccess().getTableGroup(fetchParent.getNavigablePath());
            assert tableGroup != null;
            sqlSelection = this.resolveSqlSelection(fetchablePath, tableGroup, fetchParent, creationState);
            valuesArrayPosition = sqlSelection.getValuesArrayPosition();
            if (sqlSelection.getExpressionType() != null) {
                coerceResultType = (sqlSelection.getExpressionType().getSingleJdbcMapping().getJdbcJavaType() != this.getJdbcMapping().getJdbcJavaType());
            }
        }
        return new BasicFetch<Object>(valuesArrayPosition, fetchParent, fetchablePath, this, this.getJdbcMapping().getValueConverter(), fetchTiming, true, creationState, coerceResultType, sqlSelection != null && !sqlSelection.isVirtual());
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        valuesConsumer.consume(offset, x, y, value, this.getJdbcMapping());
        return this.getJdbcTypeCount();
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.jdbcMapping);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        consumer.accept(offset, this);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        valueConsumer.consume(offset, x, y, this.disassemble(domainValue, session), this);
        return this.getJdbcTypeCount();
    }
}
