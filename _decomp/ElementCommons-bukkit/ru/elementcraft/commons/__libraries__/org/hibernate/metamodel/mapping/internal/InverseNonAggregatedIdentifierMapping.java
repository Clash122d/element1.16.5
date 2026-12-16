// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityHolder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.PersistenceContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.MergeContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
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
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.NonAggregatedIdentifierMapping;

public class InverseNonAggregatedIdentifierMapping extends EmbeddedAttributeMapping implements NonAggregatedIdentifierMapping
{
    private final IdClassEmbeddable idClassEmbeddable;
    private final EntityMappingType entityDescriptor;
    private final IdentifierValueMapper identifierValueMapper;
    
    InverseNonAggregatedIdentifierMapping(final ManagedMappingType keyDeclaringType, final TableGroupProducer declaringTableGroupProducer, final SelectableMappings selectableMappings, final NonAggregatedIdentifierMapping inverseModelPart, final EmbeddableMappingType embeddableTypeDescriptor, final MappingModelCreationProcess creationProcess) {
        super(keyDeclaringType, declaringTableGroupProducer, selectableMappings, inverseModelPart, embeddableTypeDescriptor, creationProcess);
        this.entityDescriptor = inverseModelPart.findContainingEntityMapping();
        if (inverseModelPart.getIdClassEmbeddable() == null) {
            this.idClassEmbeddable = null;
            this.identifierValueMapper = (IdentifierValueMapper)super.getEmbeddableTypeDescriptor();
        }
        else {
            this.idClassEmbeddable = (IdClassEmbeddable)inverseModelPart.getIdClassEmbeddable().createInverseMappingType(this, declaringTableGroupProducer, selectableMappings, creationProcess);
            this.identifierValueMapper = this.idClassEmbeddable;
        }
    }
    
    @Override
    public Object instantiate() {
        return null;
    }
    
    @Override
    public String getPartName() {
        return super.getPartName();
    }
    
    @Override
    public EntityIdentifierMapping.Nature getNature() {
        return EntityIdentifierMapping.Nature.VIRTUAL;
    }
    
    @Override
    public EmbeddableMappingType getPartMappingType() {
        return (EmbeddableMappingType)super.getPartMappingType();
    }
    
    @Override
    public IdClassEmbeddable getIdClassEmbeddable() {
        return this.idClassEmbeddable;
    }
    
    @Override
    public VirtualIdEmbeddable getVirtualIdEmbeddable() {
        return (VirtualIdEmbeddable)this.getMappedType();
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
    public Object getIdentifier(final Object entity) {
        return this.getIdentifier(entity, null);
    }
    
    @Override
    public Object getIdentifier(final Object entity, final MergeContext mergeContext) {
        if (this.hasContainingClass()) {
            final Object id = this.identifierValueMapper.getRepresentationStrategy().getInstantiator().instantiate(null, null);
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
            this.identifierValueMapper.setValues(id, propertyValues);
            return id;
        }
        return entity;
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
        for (int position = 0; position < propertyValues.length; ++position) {
            final AttributeMapping attribute = embeddableTypeDescriptor.getAttributeMapping(position);
            final AttributeMapping mappedIdAttributeMapping = this.identifierValueMapper.getAttributeMapping(position);
            Object o = mappedIdAttributeMapping.getValue(id);
            if (attribute instanceof ToOneAttributeMapping && !(mappedIdAttributeMapping instanceof ToOneAttributeMapping)) {
                final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)attribute;
                final EntityPersister entityPersister = toOneAttributeMapping.getEntityMappingType().getEntityPersister();
                final EntityKey entityKey = session.generateEntityKey(o, entityPersister);
                final PersistenceContext persistenceContext = session.getPersistenceContext();
                final EntityHolder holder = persistenceContext.getEntityHolder(entityKey);
                o = ((holder == null) ? null : holder.getManagedObject());
                if (o == null) {
                    o = this.entityDescriptor.findAttributeMapping(toOneAttributeMapping.getAttributeName()).getValue(entity);
                }
            }
            propertyValues[position] = o;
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
