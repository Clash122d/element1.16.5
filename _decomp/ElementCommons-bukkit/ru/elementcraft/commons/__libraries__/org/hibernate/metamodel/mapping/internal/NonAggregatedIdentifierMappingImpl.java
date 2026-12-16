// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.NonAggregatedIdentifierMappingFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.embeddable.internal.NonAggregatedIdentifierMappingResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SqlTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.Clause;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.RootClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.AbstractCompositeIdentifierMapping;

public class NonAggregatedIdentifierMappingImpl extends AbstractCompositeIdentifierMapping implements NonAggregatedIdentifierMapping
{
    private final EntityPersister entityDescriptor;
    private final VirtualIdEmbeddable virtualIdEmbeddable;
    private final IdClassEmbeddable idClassEmbeddable;
    private final IdentifierValueMapper identifierValueMapper;
    
    public NonAggregatedIdentifierMappingImpl(final EntityPersister entityPersister, final RootClass bootEntityDescriptor, final String rootTableName, final String[] rootTableKeyColumnNames, final MappingModelCreationProcess creationProcess) {
        super(entityPersister, rootTableName, creationProcess);
        this.entityDescriptor = entityPersister;
        if (bootEntityDescriptor.getIdentifierMapper() == null || bootEntityDescriptor.getIdentifierMapper() == bootEntityDescriptor.getIdentifier()) {
            final Component virtualIdSource = (Component)bootEntityDescriptor.getIdentifier();
            this.virtualIdEmbeddable = new VirtualIdEmbeddable(virtualIdSource, this, entityPersister, rootTableName, rootTableKeyColumnNames, creationProcess);
            this.idClassEmbeddable = null;
            this.identifierValueMapper = this.virtualIdEmbeddable;
        }
        else {
            final Component virtualIdSource = bootEntityDescriptor.getIdentifierMapper();
            final Component idClassSource = (Component)bootEntityDescriptor.getIdentifier();
            this.virtualIdEmbeddable = new VirtualIdEmbeddable(virtualIdSource, this, entityPersister, rootTableName, rootTableKeyColumnNames, creationProcess);
            this.idClassEmbeddable = new IdClassEmbeddable(idClassSource, bootEntityDescriptor, this, entityPersister, rootTableName, rootTableKeyColumnNames, this.virtualIdEmbeddable, creationProcess);
            this.identifierValueMapper = this.idClassEmbeddable;
        }
    }
    
    protected NonAggregatedIdentifierMappingImpl(final NonAggregatedIdentifierMappingImpl original) {
        super(original);
        this.entityDescriptor = original.entityDescriptor;
        this.virtualIdEmbeddable = original.virtualIdEmbeddable;
        this.idClassEmbeddable = original.idClassEmbeddable;
        this.identifierValueMapper = original.identifierValueMapper;
    }
    
    @Override
    public EmbeddableMappingType getMappedType() {
        return this.virtualIdEmbeddable;
    }
    
    @Override
    public EmbeddableMappingType getPartMappingType() {
        return this.getMappedType();
    }
    
    @Override
    public IdClassEmbeddable getIdClassEmbeddable() {
        return this.idClassEmbeddable;
    }
    
    @Override
    public VirtualIdEmbeddable getVirtualIdEmbeddable() {
        return this.virtualIdEmbeddable;
    }
    
    @Override
    public IdentifierValueMapper getIdentifierValueMapper() {
        return this.identifierValueMapper;
    }
    
    @Override
    public boolean hasContainingClass() {
        return this.idClassEmbeddable != null;
    }
    
    @Override
    public EmbeddableMappingType getMappedIdEmbeddableTypeDescriptor() {
        return this.identifierValueMapper;
    }
    
    @Override
    public boolean areEqual(final Object one, final Object other, final SharedSessionContractImplementor session) {
        return this.identifierValueMapper.areEqual(one, other, session);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.identifierValueMapper.disassemble(value, session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.identifierValueMapper.addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.identifierValueMapper.forEachJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public SqlTuple toSqlExpression(final TableGroup tableGroup, final Clause clause, final SqmToSqlAstConverter walker, final SqlAstCreationState sqlAstCreationState) {
        if (this.hasContainingClass()) {
            final SelectableMappings selectableMappings = this.getEmbeddableTypeDescriptor();
            final List<ColumnReference> columnReferences = (List<ColumnReference>)CollectionHelper.arrayList(selectableMappings.getJdbcTypeCount());
            final NavigablePath navigablePath = tableGroup.getNavigablePath().append(this.getNavigableRole().getNavigableName());
            final TableReference defaultTableReference = tableGroup.resolveTableReference(navigablePath, this.getContainingTableExpression());
            this.identifierValueMapper.forEachSelectable(0, (columnIndex, selection) -> {
                final TableReference tableReference = (defaultTableReference.resolveTableReference(selection.getContainingTableExpression()) != null) ? defaultTableReference : tableGroup.resolveTableReference(navigablePath, selection.getContainingTableExpression());
                final Expression columnReference = sqlAstCreationState.getSqlExpressionResolver().resolveSqlExpression(tableReference, selection);
                columnReferences.add(columnReference);
                return;
            });
            return new SqlTuple(columnReferences, this);
        }
        return super.toSqlExpression(tableGroup, clause, walker, sqlAstCreationState);
    }
    
    @Override
    public EntityIdentifierMapping.Nature getNature() {
        return EntityIdentifierMapping.Nature.VIRTUAL;
    }
    
    @Override
    public String getAttributeName() {
        return null;
    }
    
    @Override
    public Object getIdentifier(final Object entity) {
        return this.getIdentifier(entity, null);
    }
    
    @Override
    public Object getIdentifier(final Object entity, final MergeContext mergeContext) {
        if (!this.hasContainingClass()) {
            return entity;
        }
        final LazyInitializer lazyInitializer = HibernateProxy.extractLazyInitializer(entity);
        if (lazyInitializer != null) {
            return lazyInitializer.getIdentifier();
        }
        final EmbeddableMappingType embeddableTypeDescriptor = this.getEmbeddableTypeDescriptor();
        final Object[] propertyValues = new Object[embeddableTypeDescriptor.getNumberOfAttributeMappings()];
        for (int i = 0; i < propertyValues.length; ++i) {
            final AttributeMapping attributeMapping = embeddableTypeDescriptor.getAttributeMapping(i);
            final Object o = attributeMapping.getValue(entity);
            if (o == null) {
                final AttributeMapping idClassAttributeMapping = this.identifierValueMapper.getAttributeMapping(i);
                if (idClassAttributeMapping.getPropertyAccess().getGetter().getReturnTypeClass().isPrimitive()) {
                    propertyValues[i] = idClassAttributeMapping.getExpressibleJavaType().getDefaultValue();
                }
                else {
                    propertyValues[i] = null;
                }
            }
            else if (attributeMapping instanceof ToOneAttributeMapping && !(this.identifierValueMapper.getAttributeMapping(i) instanceof ToOneAttributeMapping)) {
                final Object toOne = getIfMerged(o, mergeContext);
                final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)attributeMapping;
                final ModelPart targetPart = toOneAttributeMapping.getForeignKeyDescriptor().getPart(toOneAttributeMapping.getSideNature().inverse());
                if (targetPart.isEntityIdentifierMapping()) {
                    propertyValues[i] = ((EntityIdentifierMapping)targetPart).getIdentifier(toOne, mergeContext);
                }
                else {
                    propertyValues[i] = toOne;
                }
            }
            else {
                propertyValues[i] = o;
            }
        }
        return this.identifierValueMapper.getRepresentationStrategy().getInstantiator().instantiate(() -> propertyValues, this.sessionFactory);
    }
    
    private static Object getIfMerged(final Object o, final MergeContext mergeContext) {
        if (mergeContext != null) {
            final Object merged = mergeContext.get(o);
            if (merged != null) {
                return merged;
            }
        }
        return o;
    }
    
    @Override
    public void setIdentifier(final Object entity, final Object id, final SharedSessionContractImplementor session) {
        final Object[] propertyValues = new Object[this.identifierValueMapper.getNumberOfAttributeMappings()];
        final EmbeddableMappingType embeddableTypeDescriptor = this.getEmbeddableTypeDescriptor();
        for (int i = 0; i < propertyValues.length; ++i) {
            final AttributeMapping attribute = embeddableTypeDescriptor.getAttributeMapping(i);
            final AttributeMapping mappedIdAttributeMapping = this.identifierValueMapper.getAttributeMapping(i);
            Object o = mappedIdAttributeMapping.getValue(id);
            if (attribute instanceof ToOneAttributeMapping && !(mappedIdAttributeMapping instanceof ToOneAttributeMapping)) {
                final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)attribute;
                final EntityPersister entityPersister = toOneAttributeMapping.getEntityMappingType().getEntityPersister();
                final EntityKey entityKey = session.generateEntityKey(o, entityPersister);
                final PersistenceContext persistenceContext = session.getPersistenceContext();
                final EntityHolder holder = persistenceContext.getEntityHolder(entityKey);
                o = ((holder == null) ? null : holder.getManagedObject());
                if (o == null) {
                    o = this.entityDescriptor.getPropertyValue(entity, toOneAttributeMapping.getAttributeName());
                    if (o == null) {
                        if (holder != null && holder.isEventuallyInitialized()) {
                            o = holder.getEntity();
                        }
                        else {
                            o = session.internalLoad(entityPersister.getEntityName(), entityKey.getIdentifier(), true, true);
                        }
                    }
                }
            }
            propertyValues[i] = o;
        }
        embeddableTypeDescriptor.setValues(entity, propertyValues);
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.identifierValueMapper.breakDownJdbcValues(domainValue, offset, x, y, valueConsumer, session);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.identifierValueMapper.applySqlSelections(navigablePath, tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.identifierValueMapper.applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        return new NonAggregatedIdentifierMappingResult<T>(navigablePath, this, resultVariable, creationState);
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        return new NonAggregatedIdentifierMappingFetch(fetchablePath, this, fetchParent, fetchTiming, selected, creationState);
    }
    
    @Override
    public String getSqlAliasStem() {
        return "id";
    }
    
    @Override
    public String getFetchableName() {
        return "{id}";
    }
    
    @Override
    public int getNumberOfFetchables() {
        return this.getPartMappingType().getNumberOfFetchables();
    }
    
    @Override
    public Fetchable getFetchable(final int position) {
        return this.getPartMappingType().getFetchable(position);
    }
}
