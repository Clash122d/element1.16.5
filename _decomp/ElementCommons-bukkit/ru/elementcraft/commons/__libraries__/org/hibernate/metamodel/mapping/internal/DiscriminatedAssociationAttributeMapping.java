// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardVirtualTableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;

public class DiscriminatedAssociationAttributeMapping extends AbstractSingularAttributeMapping implements DiscriminatedAssociationModelPart
{
    private final NavigableRole navigableRole;
    private final DiscriminatedAssociationMapping discriminatorMapping;
    private final SessionFactoryImplementor sessionFactory;
    
    public DiscriminatedAssociationAttributeMapping(final NavigableRole attributeRole, final JavaType<?> baseAssociationJtd, final ManagedMappingType declaringType, final int stateArrayPosition, final int fetchableIndex, final AttributeMetadata attributeMetadata, final FetchTiming fetchTiming, final PropertyAccess propertyAccess, final Property bootProperty, final AnyType anyType, final Any bootValueMapping, final MappingModelCreationProcess creationProcess) {
        super(bootProperty.getName(), stateArrayPosition, fetchableIndex, attributeMetadata, fetchTiming, FetchStyle.SELECT, declaringType, propertyAccess);
        this.navigableRole = attributeRole;
        this.discriminatorMapping = DiscriminatedAssociationMapping.from(attributeRole, baseAssociationJtd, this, anyType, bootValueMapping, creationProcess);
        this.sessionFactory = creationProcess.getCreationContext().getSessionFactory();
    }
    
    @Override
    public DiscriminatorMapping getDiscriminatorMapping() {
        return this.discriminatorMapping.getDiscriminatorPart();
    }
    
    @Override
    public BasicValuedModelPart getKeyPart() {
        return this.discriminatorMapping.getKeyPart();
    }
    
    @Override
    public EntityMappingType resolveDiscriminatorValue(final Object discriminatorValue) {
        return this.discriminatorMapping.resolveDiscriminatorValueToEntityMapping(discriminatorValue);
    }
    
    @Override
    public Object resolveDiscriminatorForEntityType(final EntityMappingType entityMappingType) {
        return this.discriminatorMapping.resolveDiscriminatorValueToEntityMapping(entityMappingType);
    }
    
    @Override
    public String toString() {
        return "DiscriminatedAssociationAttributeMapping(" + this.navigableRole + ")@" + System.identityHashCode(this);
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        return this.discriminatorMapping.generateFetch(fetchParent, fetchablePath, fetchTiming, selected, resultVariable, creationState);
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        return this.discriminatorMapping.createDomainResult(navigablePath, tableGroup, resultVariable, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.discriminatorMapping.getDiscriminatorPart().applySqlSelections(navigablePath, tableGroup, creationState);
        this.discriminatorMapping.getKeyPart().applySqlSelections(navigablePath, tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.discriminatorMapping.getDiscriminatorPart().applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
        this.discriminatorMapping.getKeyPart().applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.navigableRole;
    }
    
    @Override
    public MappingType getMappedType() {
        return this.discriminatorMapping;
    }
    
    @Override
    public int getNumberOfFetchables() {
        return 2;
    }
    
    @Override
    public Fetchable getFetchable(final int position) {
        switch (position) {
            case 0: {
                assert this.getDiscriminatorPart().getFetchableKey() == 0;
                return this.getDiscriminatorPart();
            }
            case 1: {
                assert this.getKeyPart().getFetchableKey() == 1;
                return this.getKeyPart();
            }
            default: {
                throw new IndexOutOfBoundsException(position);
            }
        }
    }
    
    @Override
    public String getContainingTableExpression() {
        return this.getDiscriminatorPart().getContainingTableExpression();
    }
    
    @Override
    public int getJdbcTypeCount() {
        return this.getDiscriminatorPart().getJdbcTypeCount() + this.getKeyPart().getJdbcTypeCount();
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        switch (index) {
            case 0: {
                return this.discriminatorMapping.getDiscriminatorPart().getJdbcMapping();
            }
            case 1: {
                return this.discriminatorMapping.getKeyPart().getJdbcMapping();
            }
            default: {
                throw new IndexOutOfBoundsException(index);
            }
        }
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        if (columnIndex == 0) {
            return this.getDiscriminatorPart();
        }
        return this.getKeyPart();
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        if (value == null) {
            return null;
        }
        final EntityMappingType concreteMappingType = this.determineConcreteType(value, session);
        final EntityIdentifierMapping identifierMapping = concreteMappingType.getIdentifierMapping();
        final Object discriminator = this.discriminatorMapping.getModelPart().resolveDiscriminatorForEntityType(concreteMappingType);
        final Object identifier = identifierMapping.getIdentifier(value);
        return new Object[] { this.discriminatorMapping.getDiscriminatorPart().disassemble(discriminator, session), identifierMapping.disassemble(identifier, session) };
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        if (value == null) {
            cacheKey.addValue(null);
            cacheKey.addHashCode(0);
        }
        else {
            final EntityMappingType concreteMappingType = this.determineConcreteType(value, session);
            final Object discriminator = this.discriminatorMapping.getModelPart().resolveDiscriminatorForEntityType(concreteMappingType);
            this.discriminatorMapping.getDiscriminatorPart().addToCacheKey(cacheKey, discriminator, session);
            final EntityIdentifierMapping identifierMapping = concreteMappingType.getIdentifierMapping();
            identifierMapping.addToCacheKey(cacheKey, identifierMapping.getIdentifier(value), session);
        }
    }
    
    private EntityMappingType determineConcreteType(final Object entity, final SharedSessionContractImplementor session) {
        String entityName;
        if (session == null) {
            entityName = this.sessionFactory.bestGuessEntityName(entity);
        }
        else {
            entityName = session.bestGuessEntityName(entity);
        }
        return this.sessionFactory.getRuntimeMetamodels().getEntityMappingType(entityName);
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        this.discriminatorMapping.getDiscriminatorPart().forEachSelectable(offset, consumer);
        this.discriminatorMapping.getKeyPart().forEachSelectable(offset + 1, consumer);
        return 2;
    }
    
    @Override
    public int forEachJdbcType(final IndexedConsumer<JdbcMapping> action) {
        action.accept(0, this.discriminatorMapping.getDiscriminatorPart().getJdbcMapping());
        action.accept(1, this.discriminatorMapping.getKeyPart().getJdbcMapping());
        return 2;
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        if (value == null) {
            valuesConsumer.consume(offset, x, y, null, this.discriminatorMapping.getDiscriminatorPart().getJdbcMapping());
            valuesConsumer.consume(offset + 1, x, y, null, this.discriminatorMapping.getKeyPart().getJdbcMapping());
        }
        else if (value.getClass().isArray()) {
            final Object[] values = (Object[])value;
            valuesConsumer.consume(offset, x, y, values[0], this.discriminatorMapping.getDiscriminatorPart().getJdbcMapping());
            valuesConsumer.consume(offset + 1, x, y, values[1], this.discriminatorMapping.getKeyPart().getJdbcMapping());
        }
        else {
            final EntityMappingType concreteMappingType = this.determineConcreteType(value, session);
            final Object discriminator = this.discriminatorMapping.getModelPart().resolveDiscriminatorForEntityType(concreteMappingType);
            final Object disassembledDiscriminator = this.discriminatorMapping.getDiscriminatorPart().disassemble(discriminator, session);
            valuesConsumer.consume(offset, x, y, disassembledDiscriminator, this.discriminatorMapping.getDiscriminatorPart().getJdbcMapping());
            final EntityIdentifierMapping identifierMapping = concreteMappingType.getIdentifierMapping();
            final Object identifier = identifierMapping.getIdentifier(value);
            final Object disassembledKey = this.discriminatorMapping.getKeyPart().disassemble(identifier, session);
            valuesConsumer.consume(offset + 1, x, y, disassembledKey, this.discriminatorMapping.getKeyPart().getJdbcMapping());
        }
        return 2;
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.discriminatorMapping.breakDownJdbcValues(offset, x, y, domainValue, valueConsumer, session);
    }
    
    @Override
    public <X, Y> int decompose(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.discriminatorMapping.decompose(offset, x, y, domainValue, valueConsumer, session);
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        final int span = this.getDiscriminatorPart().forEachJdbcType(offset, action);
        return span + this.getKeyPart().forEachJdbcType(offset + span, action);
    }
    
    @Override
    public void visitFetchables(final Consumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        fetchableConsumer.accept(this.getDiscriminatorPart());
        fetchableConsumer.accept(this.getKeyPart());
    }
    
    @Override
    public void visitFetchables(final IndexedConsumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        this.forEachSubPart((IndexedConsumer<ModelPart>)fetchableConsumer, treatTargetType);
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        return this.discriminatorMapping.findSubPart(name, treatTargetType);
    }
    
    @Override
    public void forEachSubPart(final IndexedConsumer<ModelPart> consumer, final EntityMappingType treatTarget) {
        consumer.accept(0, this.getDiscriminatorPart());
        consumer.accept(1, this.getKeyPart());
    }
    
    @Override
    public void visitSubParts(final Consumer<ModelPart> consumer, final EntityMappingType treatTargetType) {
        consumer.accept(this.getDiscriminatorPart());
        consumer.accept(this.getKeyPart());
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return this.discriminatorMapping.getDiscriminatorPart().isPartitioned() || this.discriminatorMapping.getKeyPart().isPartitioned();
    }
    
    @Override
    public TableGroupJoin createTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType requestedJoinType, final boolean fetched, final boolean addsPredicate, final SqlAstCreationState creationState) {
        final SqlAstJoinType joinType = Objects.requireNonNullElse(requestedJoinType, SqlAstJoinType.INNER);
        final TableGroup tableGroup = this.createRootTableGroupJoin(navigablePath, lhs, explicitSourceAlias, explicitSqlAliasBase, requestedJoinType, fetched, null, creationState);
        return new TableGroupJoin(navigablePath, joinType, tableGroup);
    }
    
    @Override
    public TableGroup createRootTableGroupJoin(final NavigablePath navigablePath, final TableGroup lhs, final String explicitSourceAlias, final SqlAliasBase explicitSqlAliasBase, final SqlAstJoinType sqlAstJoinType, final boolean fetched, final Consumer<Predicate> predicateConsumer, final SqlAstCreationState creationState) {
        return new StandardVirtualTableGroup(navigablePath, this, lhs, fetched);
    }
    
    @Override
    public SqlAstJoinType getDefaultSqlAstJoinType(final TableGroup parentTableGroup) {
        return SqlAstJoinType.LEFT;
    }
    
    @Override
    public String getSqlAliasStem() {
        return this.getAttributeName();
    }
    
    @Override
    public void applyDiscriminator(final Consumer<Predicate> predicateConsumer, final String alias, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        throw new UnsupportedOperationException();
    }
    
    public static class MutabilityPlanImpl implements MutabilityPlan<Object>
    {
        private final AnyType anyType;
        
        public MutabilityPlanImpl(final AnyType anyType) {
            this.anyType = anyType;
        }
        
        @Override
        public boolean isMutable() {
            return this.anyType.isMutable();
        }
        
        @Override
        public Object deepCopy(final Object value) {
            return value;
        }
        
        @Override
        public Serializable disassemble(final Object value, final SharedSessionContract session) {
            final SharedSessionContractImplementor persistenceContext = (SharedSessionContractImplementor)session;
            return this.anyType.disassemble(value, persistenceContext, null);
        }
        
        @Override
        public Object assemble(final Serializable cached, final SharedSessionContract session) {
            final SharedSessionContractImplementor persistenceContext = (SharedSessionContractImplementor)session;
            return this.anyType.assemble(cached, persistenceContext, null);
        }
    }
}
