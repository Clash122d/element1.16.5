// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlExpressionResolver;
import java.util.Locale;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal.UnsavedValueFactory;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.IdentifierValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicEntityIdentifierMapping;

public class BasicEntityIdentifierMappingImpl implements BasicEntityIdentifierMapping, FetchOptions
{
    private final NavigableRole idRole;
    private final String attributeName;
    private final IdentifierValue unsavedStrategy;
    private final PropertyAccess propertyAccess;
    private final EntityPersister entityPersister;
    private final String rootTable;
    private final String pkColumnName;
    private final String columnDefinition;
    private final Long length;
    private final Integer precision;
    private final Integer scale;
    private final boolean insertable;
    private final boolean updateable;
    private final BasicType<Object> idType;
    private final SessionFactoryImplementor sessionFactory;
    
    public BasicEntityIdentifierMappingImpl(final EntityPersister entityPersister, final Supplier<?> instanceCreator, final String attributeName, final String rootTable, final String pkColumnName, final String columnDefinition, final Long length, final Integer precision, final Integer scale, final boolean insertable, final boolean updateable, final BasicType<?> idType, final MappingModelCreationProcess creationProcess) {
        this.columnDefinition = columnDefinition;
        this.length = length;
        this.precision = precision;
        this.scale = scale;
        this.insertable = insertable;
        this.updateable = updateable;
        assert attributeName != null;
        this.attributeName = attributeName;
        this.rootTable = rootTable;
        this.pkColumnName = pkColumnName;
        this.idType = (BasicType<Object>)idType;
        this.entityPersister = entityPersister;
        final PersistentClass bootEntityDescriptor = creationProcess.getCreationContext().getBootModel().getEntityBinding(entityPersister.getEntityName());
        this.propertyAccess = entityPersister.getRepresentationStrategy().resolvePropertyAccess(bootEntityDescriptor.getIdentifierProperty());
        this.idRole = entityPersister.getNavigableRole().append("{id}");
        this.sessionFactory = creationProcess.getCreationContext().getSessionFactory();
        this.unsavedStrategy = UnsavedValueFactory.getUnsavedIdentifierValue(bootEntityDescriptor.getIdentifier(), this.getJavaType(), this.propertyAccess.getGetter(), instanceCreator);
    }
    
    @Override
    public String toString() {
        return "EntityIdentifierMapping(" + this.idRole.getFullPath();
    }
    
    @Override
    public PropertyAccess getPropertyAccess() {
        return this.propertyAccess;
    }
    
    @Override
    public String getAttributeName() {
        return this.attributeName;
    }
    
    @Override
    public EntityIdentifierMapping.Nature getNature() {
        return EntityIdentifierMapping.Nature.SIMPLE;
    }
    
    @Override
    public IdentifierValue getUnsavedStrategy() {
        return this.unsavedStrategy;
    }
    
    @Override
    public Object getIdentifier(final Object entity) {
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(entity);
        if (lazyInitializer != null) {
            return lazyInitializer.getIdentifier();
        }
        return this.propertyAccess.getGetter().get(entity);
    }
    
    @Override
    public void setIdentifier(final Object entity, final Object id, final SharedSessionContractImplementor session) {
        this.propertyAccess.getSetter().set(entity, id);
    }
    
    @Override
    public Object instantiate() {
        return this.entityPersister.getRepresentationStrategy().getInstantiator().instantiate(this.sessionFactory);
    }
    
    @Override
    public MappingType getPartMappingType() {
        final JdbcMapping jdbcMapping = this.getJdbcMapping();
        Objects.requireNonNull(jdbcMapping);
        return jdbcMapping::getJavaTypeDescriptor;
    }
    
    @Override
    public MappingType getMappedType() {
        final JdbcMapping jdbcMapping = this.getJdbcMapping();
        Objects.requireNonNull(jdbcMapping);
        return jdbcMapping::getJavaTypeDescriptor;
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
    public EntityMappingType findContainingEntityMapping() {
        return this.entityPersister;
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        action.accept(offset, this.idType);
        return this.getJdbcTypeCount();
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.getMappedType().getMappedJavaType();
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.idRole;
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlSelection sqlSelection = this.resolveSqlSelection(navigablePath, tableGroup, null, creationState);
        return new BasicResult<T>(sqlSelection.getValuesArrayPosition(), resultVariable, this.entityPersister.getIdentifierMapping().getSingleJdbcMapping(), navigablePath, false, !sqlSelection.isVirtual());
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.resolveSqlSelection(navigablePath, tableGroup, null, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        selectionConsumer.accept(this.resolveSqlSelection(navigablePath, tableGroup, null, creationState), this.getJdbcMapping());
    }
    
    private SqlSelection resolveSqlSelection(final NavigablePath navigablePath, final TableGroup tableGroup, final FetchParent fetchParent, final DomainResultCreationState creationState) {
        final SqlExpressionResolver expressionResolver = creationState.getSqlAstCreationState().getSqlExpressionResolver();
        TableReference rootTableReference;
        try {
            rootTableReference = tableGroup.resolveTableReference(navigablePath, this.rootTable);
        }
        catch (final Exception e) {
            throw new IllegalStateException(String.format(Locale.ROOT, "Could not resolve table reference `%s` relative to TableGroup `%s` related with NavigablePath `%s`", this.rootTable, tableGroup, navigablePath), e);
        }
        final Expression expression = expressionResolver.resolveSqlExpression(rootTableReference, this);
        return expressionResolver.resolveSqlSelection(expression, this.idType.getJdbcJavaType(), fetchParent, this.sessionFactory.getTypeConfiguration());
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.rootTable;
    }
    
    @Override
    public String getSelectionExpression() {
        return this.pkColumnName;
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
    public Integer getTemporalPrecision() {
        return null;
    }
    
    @Override
    public Integer getScale() {
        return this.scale;
    }
    
    @Override
    public JdbcMapping getJdbcMapping() {
        return this.idType;
    }
    
    @Override
    public String getFetchableName() {
        return this.entityPersister.getIdentifierPropertyName();
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return this;
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.idType.disassemble(value, session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.idType.addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.idType.forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        final SqlAstCreationState sqlAstCreationState = creationState.getSqlAstCreationState();
        final TableGroup tableGroup = sqlAstCreationState.getFromClauseAccess().getTableGroup(fetchParent.getNavigablePath());
        assert tableGroup != null;
        final SqlSelection sqlSelection = this.resolveSqlSelection(fetchablePath, tableGroup, fetchParent, creationState);
        final JdbcMappingContainer selectionType = sqlSelection.getExpressionType();
        return new BasicFetch<Object>(sqlSelection.getValuesArrayPosition(), fetchParent, fetchablePath, this, this.getJdbcMapping().getValueConverter(), FetchTiming.IMMEDIATE, true, creationState, selectionType != null && selectionType.getSingleJdbcMapping().getJdbcJavaType() != this.getJdbcMapping().getJdbcJavaType(), !sqlSelection.isVirtual());
    }
    
    @Override
    public FetchStyle getStyle() {
        return FetchStyle.JOIN;
    }
    
    @Override
    public FetchTiming getTiming() {
        return FetchTiming.IMMEDIATE;
    }
}
