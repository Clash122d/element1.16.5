// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;

public class AnyKeyPart implements BasicValuedModelPart, FetchOptions
{
    public static final String KEY_NAME = "{key}";
    private final NavigableRole navigableRole;
    private final String table;
    private final String column;
    private final DiscriminatedAssociationModelPart anyPart;
    private final String customReadExpression;
    private final String customWriteExpression;
    private final String columnDefinition;
    private final Long length;
    private final Integer precision;
    private final Integer scale;
    private final boolean nullable;
    private final boolean insertable;
    private final boolean updateable;
    private final boolean partitioned;
    private final JdbcMapping jdbcMapping;
    
    public AnyKeyPart(final NavigableRole navigableRole, final DiscriminatedAssociationModelPart anyPart, final String table, final String column, final String customReadExpression, final String customWriteExpression, final String columnDefinition, final Long length, final Integer precision, final Integer scale, final boolean nullable, final boolean insertable, final boolean updateable, final boolean partitioned, final JdbcMapping jdbcMapping) {
        this.navigableRole = navigableRole;
        this.table = table;
        this.column = column;
        this.anyPart = anyPart;
        this.customReadExpression = customReadExpression;
        this.customWriteExpression = customWriteExpression;
        this.columnDefinition = columnDefinition;
        this.length = length;
        this.precision = precision;
        this.scale = scale;
        this.nullable = nullable;
        this.insertable = insertable;
        this.updateable = updateable;
        this.partitioned = partitioned;
        this.jdbcMapping = jdbcMapping;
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
        return this.nullable;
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
    public Integer getScale() {
        return this.scale;
    }
    
    @Override
    public Integer getTemporalPrecision() {
        return null;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.jdbcMapping.getMappedJavaType();
    }
    
    @Override
    public String getPartName() {
        return "{key}";
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.anyPart.findContainingEntityMapping();
    }
    
    @Override
    public MappingType getMappedType() {
        return this.jdbcMapping;
    }
    
    @Override
    public String getFetchableName() {
        return this.getPartName();
    }
    
    @Override
    public int getFetchableKey() {
        return 1;
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return this;
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        final FromClauseAccess fromClauseAccess = creationState.getSqlAstCreationState().getFromClauseAccess();
        final SqlExpressionResolver sqlExpressionResolver = creationState.getSqlAstCreationState().getSqlExpressionResolver();
        final SessionFactoryImplementor sessionFactory = creationState.getSqlAstCreationState().getCreationContext().getSessionFactory();
        final TableGroup tableGroup = fromClauseAccess.getTableGroup(fetchParent.getNavigablePath().getParent());
        final TableReference tableReference = tableGroup.resolveTableReference(fetchablePath, this.table);
        final Expression columnReference = sqlExpressionResolver.resolveSqlExpression(tableReference, this);
        final SqlSelection sqlSelection = sqlExpressionResolver.resolveSqlSelection(columnReference, this.jdbcMapping.getJdbcJavaType(), fetchParent, sessionFactory.getTypeConfiguration());
        return new BasicFetch<Object>(sqlSelection.getValuesArrayPosition(), fetchParent, fetchablePath, this, fetchTiming, creationState, !sqlSelection.isVirtual());
    }
    
    @Override
    public FetchStyle getStyle() {
        return FetchStyle.SELECT;
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.IMMEDIATE;
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        consumer.accept(offset, this);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        valueConsumer.consume(offset, x, y, domainValue, this);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.jdbcMapping);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        valuesConsumer.consume(offset, x, y, value, this.jdbcMapping);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        if (index != 0) {
            throw new IndexOutOfBoundsException(index);
        }
        return this.jdbcMapping;
    }
    
    @Override
    public JdbcMapping getSingleJdbcMapping() {
        return this.jdbcMapping;
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return value;
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        valuesConsumer.consume(offset, x, y, value, this.jdbcMapping);
        return 1;
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = this.resolveSqlSelection(navigablePath, tableGroup, creationState);
        return new BasicResult<T>(sqlSelection.getValuesArrayPosition(), resultVariable, this.jdbcMapping, navigablePath, false, !sqlSelection.isVirtual());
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
        final TableReference tableReference = tableGroup.resolveTableReference(navigablePath, this, this.getContainingTableExpression());
        final SqlExpressionResolver expressionResolver = creationState.getSqlAstCreationState().getSqlExpressionResolver();
        return expressionResolver.resolveSqlSelection(expressionResolver.resolveSqlExpression(tableReference, this), this.jdbcMapping.getJdbcJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getSessionFactory().getTypeConfiguration());
    }
}
