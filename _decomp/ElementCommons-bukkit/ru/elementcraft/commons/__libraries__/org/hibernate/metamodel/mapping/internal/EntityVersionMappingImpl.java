// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.UnsavedValueFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.VersionJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.VersionValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;

public class EntityVersionMappingImpl implements EntityVersionMapping, FetchOptions
{
    private final String attributeName;
    private final EntityMappingType declaringType;
    private final String columnTableExpression;
    private final String columnExpression;
    private final String columnDefinition;
    private final Long length;
    private final Integer precision;
    private final Integer scale;
    private final Integer temporalPrecision;
    private final BasicType<?> versionBasicType;
    private final VersionValue unsavedValueStrategy;
    private BasicAttributeMapping attributeMapping;
    
    public EntityVersionMappingImpl(final RootClass bootEntityDescriptor, final Supplier<?> templateInstanceAccess, final String attributeName, final String columnTableExpression, final String columnExpression, final String columnDefinition, final Long length, final Integer precision, final Integer scale, final Integer temporalPrecision, final BasicType<?> versionBasicType, final EntityMappingType declaringType, final MappingModelCreationProcess creationProcess) {
        this.attributeName = attributeName;
        this.columnDefinition = columnDefinition;
        this.length = length;
        this.precision = precision;
        this.scale = scale;
        this.temporalPrecision = temporalPrecision;
        this.declaringType = declaringType;
        this.columnTableExpression = columnTableExpression;
        this.columnExpression = columnExpression;
        this.versionBasicType = versionBasicType;
        this.unsavedValueStrategy = UnsavedValueFactory.getUnsavedVersionValue((KeyValue)bootEntityDescriptor.getVersion().getValue(), (VersionJavaType<Object>)(VersionJavaType)versionBasicType.getJavaTypeDescriptor(), declaringType.getRepresentationStrategy().resolvePropertyAccess(bootEntityDescriptor.getVersion()).getGetter(), templateInstanceAccess);
    }
    
    @Override
    public BasicAttributeMapping getVersionAttribute() {
        return (BasicAttributeMapping)this.declaringType.findAttributeMapping(this.attributeName);
    }
    
    @Override
    public VersionValue getUnsavedStrategy() {
        return this.unsavedValueStrategy;
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.columnTableExpression;
    }
    
    @Override
    public String getSelectionExpression() {
        return this.columnExpression;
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
        return true;
    }
    
    @Override
    public boolean isUpdateable() {
        return true;
    }
    
    @Override
    public boolean isPartitioned() {
        return false;
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return false;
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
    public MappingType getPartMappingType() {
        return this.versionBasicType;
    }
    
    @Override
    public MappingType getMappedType() {
        return this.versionBasicType;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.versionBasicType.getJdbcMapping();
    }
    
    @Override
    public VersionJavaType<?> getJavaType() {
        return (VersionJavaType)this.versionBasicType.getJavaTypeDescriptor();
    }
    
    @Override
    public String getPartName() {
        return this.attributeName;
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.getVersionAttribute().getNavigableRole();
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.declaringType;
    }
    
    @Override
    public String getFetchableName() {
        return this.attributeName;
    }
    
    @Override
    public int getFetchableKey() {
        return this.getVersionAttribute().getFetchableKey();
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return this;
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final TableGroup tableGroup = sqlAstCreationState.getFromClauseAccess().findTableGroup(fetchParent.getNavigablePath());
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        final TableReference columnTableReference = tableGroup.resolveTableReference(fetchablePath, this.columnTableExpression);
        final SqlSelection sqlSelection = sqlExpressionResolver.resolveSqlSelection(sqlExpressionResolver.resolveSqlExpression(columnTableReference, this), this.versionBasicType.getJdbcJavaType(), fetchParent, sqlAstCreationState.getCreationContext().getSessionFactory().getTypeConfiguration());
        return new BasicFetch<Object>(sqlSelection.getValuesArrayPosition(), fetchParent, fetchablePath, this, fetchTiming, creationState, !sqlSelection.isVirtual());
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = this.resolveSqlSelection(tableGroup, creationState);
        return new BasicResult<T>(sqlSelection.getValuesArrayPosition(), resultVariable, this.versionBasicType, navigablePath, false, !sqlSelection.isVirtual());
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.resolveSqlSelection(tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        selectionConsumer.accept(this.resolveSqlSelection(tableGroup, creationState), this.getJdbcMapping());
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        valueConsumer.consume(offset, x, y, domainValue, this);
        return this.getJdbcTypeCount();
    }
    
    private SqlSelection resolveSqlSelection(final TableGroup tableGroup, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final SqlExpressionResolver sqlExpressionResolver = sqlAstCreationState.getSqlExpressionResolver();
        final TableReference columnTableReference = tableGroup.resolveTableReference(tableGroup.getNavigablePath().append(this.getNavigableRole().getNavigableName()), this.columnTableExpression);
        return sqlExpressionResolver.resolveSqlSelection(sqlExpressionResolver.resolveSqlExpression(columnTableReference, this), this.versionBasicType.getJdbcJavaType(), null, sqlAstCreationState.getCreationContext().getSessionFactory().getTypeConfiguration());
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
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.versionBasicType.disassemble(value, session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.versionBasicType.addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.versionBasicType.forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.getJdbcMapping());
        return this.getJdbcTypeCount();
    }
}
