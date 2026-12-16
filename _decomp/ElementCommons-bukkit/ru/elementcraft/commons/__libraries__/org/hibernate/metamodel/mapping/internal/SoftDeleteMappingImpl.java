// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.TableDetails;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeletableModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SoftDeleteMapping;

public class SoftDeleteMappingImpl implements SoftDeleteMapping
{
    public static final String ROLE_NAME = "{soft-delete}";
    private final SoftDeletableModelPart softDeletable;
    private final String columnName;
    private final String tableName;
    private final Object deletedLiteralValue;
    private final String deletedLiteralText;
    private final Object nonDeletedLiteralValue;
    private final String nonDeletedLiteralText;
    private final JdbcMapping jdbcMapping;
    private final NavigableRole navigableRole;
    
    public SoftDeleteMappingImpl(final SoftDeletableModelPart softDeletable, final String columnName, final String tableName, final Object deletedLiteralValue, final String deletedLiteralText, final Object nonDeletedLiteralValue, final String nonDeletedLiteralText, final JdbcMapping jdbcMapping) {
        this.softDeletable = softDeletable;
        this.columnName = columnName;
        this.tableName = tableName;
        this.deletedLiteralValue = deletedLiteralValue;
        this.deletedLiteralText = deletedLiteralText;
        this.nonDeletedLiteralValue = nonDeletedLiteralValue;
        this.nonDeletedLiteralText = nonDeletedLiteralText;
        this.jdbcMapping = jdbcMapping;
        this.navigableRole = softDeletable.getNavigableRole().append("{soft-delete}");
    }
    
    @Override
    public String getColumnName() {
        return this.columnName;
    }
    
    @Override
    public String getTableName() {
        return this.tableName;
    }
    
    @Override
    public Object getDeletedLiteralValue() {
        return this.deletedLiteralValue;
    }
    
    @Override
    public String getDeletedLiteralText() {
        return this.deletedLiteralText;
    }
    
    @Override
    public Object getNonDeletedLiteralValue() {
        return this.nonDeletedLiteralValue;
    }
    
    @Override
    public String getNonDeletedLiteralText() {
        return this.nonDeletedLiteralText;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.jdbcMapping;
    }
    
    @Override
    public String getPartName() {
        return "{soft-delete}";
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.jdbcMapping);
        return 1;
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return value;
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        valuesConsumer.consume(offset, x, y, value, this.getJdbcMapping());
        return 1;
    }
    
    @Override
    public MappingType getPartMappingType() {
        return this.jdbcMapping;
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.jdbcMapping.getMappedJavaType();
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return false;
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = this.resolveSqlSelection(navigablePath, tableGroup, creationState);
        return new BasicResult<T>(sqlSelection.getValuesArrayPosition(), resultVariable, this.getJdbcMapping(), navigablePath, false, !sqlSelection.isVirtual());
    }
    
    private SqlSelection resolveSqlSelection(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        final TableDetails indicatorTable = this.softDeletable.getSoftDeleteTableDetails();
        final TableReference tableReference = tableGroup.resolveTableReference(navigablePath.getRealParent(), indicatorTable.getTableName());
        final SqlExpressionResolver expressionResolver = creationState.getSqlAstCreationState().getSqlExpressionResolver();
        final SqlSelection sqlSelection = expressionResolver.resolveSqlSelection(expressionResolver.resolveSqlExpression(tableReference, this), this.getJavaType(), null, creationState.getSqlAstCreationState().getCreationContext().getMappingMetamodel().getTypeConfiguration());
        return sqlSelection;
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.resolveSqlSelection(navigablePath, tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        final SqlSelection sqlSelection = this.resolveSqlSelection(navigablePath, tableGroup, creationState);
        selectionConsumer.accept(sqlSelection, this.getJdbcMapping());
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        valueConsumer.consume(offset, x, y, this.disassemble(domainValue, session), this);
        return 1;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.softDeletable.findContainingEntityMapping();
    }
    
    @Override
    public String toString() {
        return "SoftDeleteMappingImpl(" + this.tableName + "." + this.columnName;
    }
}
