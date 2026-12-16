// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityRowIdMapping;

public class EntityRowIdMappingImpl implements EntityRowIdMapping
{
    private final String rowIdName;
    private final EntityMappingType declaringType;
    private final String tableExpression;
    private final BasicType<Object> rowIdType;
    
    public EntityRowIdMappingImpl(final String rowIdName, final String tableExpression, final EntityMappingType declaringType) {
        this.rowIdName = rowIdName;
        this.tableExpression = tableExpression;
        this.declaringType = declaringType;
        final SessionFactoryImplementor factory = declaringType.getEntityPersister().getFactory();
        this.rowIdType = factory.getTypeConfiguration().getBasicTypeRegistry().resolve(Object.class, factory.getJdbcServices().getDialect().rowIdSqlType());
    }
    
    @Override
    public String getRowIdName() {
        return this.rowIdName;
    }
    
    @Override
    public MappingType getPartMappingType() {
        return this.rowIdType;
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.rowIdType.getJavaTypeDescriptor();
    }
    
    @Override
    public String getPartName() {
        return this.rowIdName;
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return null;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.declaringType;
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return false;
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        final TableReference columnTableReference = tableGroup.resolveTableReference(navigablePath, this.tableExpression);
        final SqlSelection sqlSelection = sqlExpressionResolver.resolveSqlSelection(sqlExpressionResolver.resolveSqlExpression(columnTableReference, this), this.rowIdType.getJdbcJavaType(), null, sqlAstCreationState.getCreationContext().getSessionFactory().getTypeConfiguration());
        return new BasicResult<T>(sqlSelection.getValuesArrayPosition(), resultVariable, this.rowIdType, navigablePath, false, !sqlSelection.isVirtual());
    }
    
    @Override
    public int getJdbcTypeCount() {
        return 1;
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        if (index != 0) {
            throw new IndexOutOfBoundsException(index);
        }
        return this.getJdbcMapping();
    }
    
    @Override
    public JdbcMapping getSingleJdbcMapping() {
        return this.getJdbcMapping();
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.rowIdType.disassemble(value, session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.rowIdType.addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.rowIdType.forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.getJdbcMapping());
        return this.getJdbcTypeCount();
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        valueConsumer.consume(offset, x, y, domainValue, this);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.tableExpression;
    }
    
    @Override
    public String getSelectionExpression() {
        return this.rowIdName;
    }
    
    @Override
    public String getCustomReadExpression() {
        return null;
    }
    
    @Override
    public String getCustomWriteExpression() {
        return null;
    }
    
    @Override
    public String getColumnDefinition() {
        return null;
    }
    
    @Override
    public Long getLength() {
        return null;
    }
    
    @Override
    public Integer getPrecision() {
        return null;
    }
    
    @Override
    public Integer getScale() {
        return null;
    }
    
    @Override
    public Integer getTemporalPrecision() {
        return null;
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
        return false;
    }
    
    @Override
    public boolean isUpdateable() {
        return false;
    }
    
    @Override
    public boolean isPartitioned() {
        return false;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.rowIdType.getJdbcMapping();
    }
    
    @Override
    public MappingType getMappedType() {
        return this.rowIdType;
    }
    
    @Override
    public String getFetchableName() {
        return this.rowIdName;
    }
    
    @Override
    public int getFetchableKey() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        throw new UnsupportedOperationException();
    }
}
