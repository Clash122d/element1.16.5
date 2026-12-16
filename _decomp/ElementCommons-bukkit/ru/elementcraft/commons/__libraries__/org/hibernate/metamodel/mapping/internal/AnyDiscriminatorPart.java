// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappedDiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DefaultDiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ClassJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorMapping;

public class AnyDiscriminatorPart implements DiscriminatorMapping, FetchOptions
{
    public static final String ROLE_NAME = "{discriminator}";
    private final NavigableRole navigableRole;
    private final DiscriminatedAssociationModelPart declaringType;
    private final String table;
    private final String column;
    private final String customReadExpression;
    private final String customWriteExpression;
    private final String columnDefinition;
    private final Long length;
    private final Integer precision;
    private final Integer scale;
    private final boolean insertable;
    private final boolean updateable;
    private final boolean partitioned;
    private final BasicType<?> underlyingJdbcMapping;
    private final DiscriminatorConverter<?, ?> valueConverter;
    
    public AnyDiscriminatorPart(final NavigableRole partRole, final DiscriminatedAssociationModelPart declaringType, final String table, final String column, final String customReadExpression, final String customWriteExpression, final String columnDefinition, final Long length, final Integer precision, final Integer scale, final boolean insertable, final boolean updateable, final boolean partitioned, final BasicType<?> underlyingJdbcMapping, final Map<Object, String> valueToEntityNameMap, final MappingMetamodelImplementor mappingMetamodel) {
        this.navigableRole = partRole;
        this.declaringType = declaringType;
        this.table = table;
        this.column = column;
        this.customReadExpression = customReadExpression;
        this.customWriteExpression = customWriteExpression;
        this.columnDefinition = columnDefinition;
        this.length = length;
        this.precision = precision;
        this.scale = scale;
        this.insertable = insertable;
        this.updateable = updateable;
        this.partitioned = partitioned;
        this.underlyingJdbcMapping = underlyingJdbcMapping;
        this.valueConverter = (DiscriminatorConverter<?, ?>)(valueToEntityNameMap.isEmpty() ? DefaultDiscriminatorConverter.fromMappingMetamodel(partRole, (JavaType<Object>)ClassJavaType.INSTANCE, underlyingJdbcMapping, mappingMetamodel) : MappedDiscriminatorConverter.fromValueMappings(partRole, (JavaType<Object>)ClassJavaType.INSTANCE, underlyingJdbcMapping, valueToEntityNameMap, mappingMetamodel));
    }
    
    @Override
    public DiscriminatorConverter<?, ?> getValueConverter() {
        return this.valueConverter;
    }
    
    public JdbcMapping jdbcMapping() {
        return this.underlyingJdbcMapping;
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.table;
    }
    
    @Override
    public String getSelectionExpression() {
        return this.column;
    }
    
    @Override
    public boolean isFormula() {
        return false;
    }
    
    @Override
    public boolean isNullable() {
        return false;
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
    public Integer getTemporalPrecision() {
        return null;
    }
    
    @Override
    public Integer getScale() {
        return this.scale;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping();
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.jdbcMapping().getMappedJavaType();
    }
    
    @Override
    public String getPartName() {
        return "{discriminator}";
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public JdbcMapping getUnderlyingJdbcMapping() {
        return this.underlyingJdbcMapping;
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.underlyingJdbcMapping.disassemble(value, session, value);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        cacheKey.addValue(this.underlyingJdbcMapping.disassemble(value, session, value));
        cacheKey.addHashCode(this.underlyingJdbcMapping.getHashCode(value));
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        valueConsumer.consume(offset, x, y, domainValue, this);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.declaringType.findContainingEntityMapping();
    }
    
    @Override
    public MappingType getMappedType() {
        return null;
    }
    
    @Override
    public String getFetchableName() {
        return this.getPartName();
    }
    
    @Override
    public int getFetchableKey() {
        return 0;
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return this;
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.jdbcMapping());
        return this.getJdbcTypeCount();
    }
    
    @Override
    public int forEachSelectable(final SelectableConsumer consumer) {
        return this.forEachSelectable(0, consumer);
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        consumer.accept(offset, this);
        return 1;
    }
    
    @Override
    public BasicFetch<?> generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final SessionFactoryImplementor sessionFactory = sqlAstCreationState.getCreationContext().getSessionFactory();
        final FromClauseAccess fromClauseAccess = sqlAstCreationState.getFromClauseAccess();
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        final TableGroup tableGroup = fromClauseAccess.getTableGroup(fetchablePath.getParent().getParent());
        final TableReference tableReference = tableGroup.resolveTableReference(fetchablePath, this.table);
        final Expression columnReference = sqlExpressionResolver.resolveSqlExpression(tableReference, this);
        final SqlSelection sqlSelection = sqlExpressionResolver.resolveSqlSelection(columnReference, this.jdbcMapping().getJdbcJavaType(), fetchParent, sessionFactory.getTypeConfiguration());
        return new BasicFetch<Object>(sqlSelection.getValuesArrayPosition(), fetchParent, fetchablePath, this, fetchTiming, creationState, !sqlSelection.isVirtual());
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
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = this.resolveSqlSelection(navigablePath, tableGroup, creationState);
        return new BasicResult<T>(sqlSelection.getValuesArrayPosition(), resultVariable, this.jdbcMapping(), navigablePath, false, !sqlSelection.isVirtual());
    }
    
    @Override
    public Expression resolveSqlExpression(final NavigablePath navigablePath, final JdbcMapping jdbcMappingToUse, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        return creationState.getSqlExpressionResolver().resolveSqlExpression(tableGroup.resolveTableReference(navigablePath, this, this.getContainingTableExpression()), this);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.resolveSqlSelection(navigablePath, tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        selectionConsumer.accept(this.resolveSqlSelection(navigablePath, tableGroup, creationState), this.getJdbcMapping());
    }
    
    private SqlSelection resolveSqlSelection(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        return sqlAstCreationState.getSqlExpressionResolver().resolveSqlSelection(this.resolveSqlExpression(navigablePath, null, tableGroup, sqlAstCreationState), this.jdbcMapping().getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
    }
}
