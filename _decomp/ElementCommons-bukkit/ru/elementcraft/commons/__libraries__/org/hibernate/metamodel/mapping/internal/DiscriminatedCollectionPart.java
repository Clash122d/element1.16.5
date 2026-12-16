// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.StandardVirtualTableGroup;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAliasBase;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatedAssociationModelPart;

public class DiscriminatedCollectionPart implements DiscriminatedAssociationModelPart, CollectionPart
{
    private final Nature nature;
    private final NavigableRole partRole;
    private final CollectionPersister collectionDescriptor;
    private final DiscriminatedAssociationMapping associationMapping;
    
    public DiscriminatedCollectionPart(final Nature nature, final CollectionPersister collectionDescriptor, final JavaType<Object> baseAssociationJtd, final Any bootValueMapping, final AnyType anyType, final MappingModelCreationProcess creationProcess) {
        this.nature = nature;
        this.partRole = collectionDescriptor.getNavigableRole().append(nature.getName());
        this.collectionDescriptor = collectionDescriptor;
        this.associationMapping = DiscriminatedAssociationMapping.from(this.partRole, baseAssociationJtd, this, anyType, bootValueMapping, creationProcess);
    }
    
    @Override
    public Nature getNature() {
        return this.nature;
    }
    
    @Override
    public PluralAttributeMapping getCollectionAttribute() {
        return this.collectionDescriptor.getAttributeMapping();
    }
    
    @Override
    public DiscriminatorMapping getDiscriminatorMapping() {
        return this.associationMapping.getDiscriminatorPart();
    }
    
    @Override
    public void applyDiscriminator(final Consumer<Predicate> predicateConsumer, final String alias, final TableGroup tableGroup, final SqlAstCreationState creationState) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public BasicValuedModelPart getKeyPart() {
        return this.associationMapping.getKeyPart();
    }
    
    @Override
    public EntityMappingType resolveDiscriminatorValue(final Object discriminatorValue) {
        return this.associationMapping.resolveDiscriminatorValueToEntityMapping(discriminatorValue);
    }
    
    @Override
    public Object resolveDiscriminatorForEntityType(final EntityMappingType entityMappingType) {
        return this.associationMapping.resolveDiscriminatorValueToEntityMapping(entityMappingType);
    }
    
    @Override
    public int forEachSelectable(final int offset, final SelectableConsumer consumer) {
        this.associationMapping.getDiscriminatorPart().forEachSelectable(offset, consumer);
        this.associationMapping.getKeyPart().forEachSelectable(offset + 1, consumer);
        return 2;
    }
    
    @Override
    public String getFetchableName() {
        return this.nature.getName();
    }
    
    @Override
    public int getFetchableKey() {
        return (this.nature != Nature.INDEX && this.collectionDescriptor.hasIndex()) ? 1 : 0;
    }
    
    @Override
    public FetchOptions getMappedFetchOptions() {
        return this.associationMapping;
    }
    
    @Override
    public boolean hasPartitionedSelectionMapping() {
        return this.associationMapping.getDiscriminatorPart().isPartitioned() || this.associationMapping.getKeyPart().isPartitioned();
    }
    
    @Override
    public String toString() {
        return "DiscriminatedCollectionPart(" + this.getNavigableRole() + ")@" + System.identityHashCode(this);
    }
    
    @Override
    public Fetch generateFetch(final FetchParent fetchParent, final NavigablePath fetchablePath, final FetchTiming fetchTiming, final boolean selected, final String resultVariable, final DomainResultCreationState creationState) {
        return this.associationMapping.generateFetch(fetchParent, fetchablePath, fetchTiming, selected, resultVariable, creationState);
    }
    
    @Override
    public <T> DomainResult<T> createDomainResult(final NavigablePath navigablePath, final TableGroup tableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        return this.associationMapping.createDomainResult(navigablePath, tableGroup, resultVariable, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState) {
        this.associationMapping.getDiscriminatorPart().applySqlSelections(navigablePath, tableGroup, creationState);
    }
    
    @Override
    public void applySqlSelections(final NavigablePath navigablePath, final TableGroup tableGroup, final DomainResultCreationState creationState, final BiConsumer<SqlSelection, JdbcMapping> selectionConsumer) {
        this.associationMapping.getDiscriminatorPart().applySqlSelections(navigablePath, tableGroup, creationState, selectionConsumer);
    }
    
    @Override
    public MappingType getPartMappingType() {
        return this.associationMapping;
    }
    
    @Override
    public JavaType<?> getJavaType() {
        return this.associationMapping.getJavaType();
    }
    
    @Override
    public MappingType getMappedType() {
        return this.getPartMappingType();
    }
    
    @Override
    public JavaType<?> getExpressibleJavaType() {
        return this.getJavaType();
    }
    
    @Override
    public NavigableRole getNavigableRole() {
        return this.partRole;
    }
    
    @Override
    public EntityMappingType findContainingEntityMapping() {
        return this.collectionDescriptor.getAttributeMapping().findContainingEntityMapping();
    }
    
    @Override
    public ModelPart findSubPart(final String name, final EntityMappingType treatTargetType) {
        return this.associationMapping.findSubPart(name, treatTargetType);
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
    public int getNumberOfFetchables() {
        return 2;
    }
    
    @Override
    public Fetchable getFetchable(final int position) {
        switch (position) {
            case 0: {
                return this.getDiscriminatorPart();
            }
            case 1: {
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
        final int base = this.getDiscriminatorPart().getJdbcTypeCount();
        if (index >= base) {
            return this.getKeyPart().getJdbcMapping(index - base);
        }
        return this.getDiscriminatorPart().getJdbcMapping(index);
    }
    
    @Override
    public SelectableMapping getSelectable(final int columnIndex) {
        return this.getDiscriminatorPart().getSelectable(columnIndex);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        return this.associationMapping.getDiscriminatorPart().disassemble(value, session);
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        this.associationMapping.getDiscriminatorPart().addToCacheKey(cacheKey, value, session);
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.associationMapping.getDiscriminatorPart().forEachDisassembledJdbcValue(value, offset, x, y, valuesConsumer, session);
    }
    
    @Override
    public <X, Y> int breakDownJdbcValues(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.associationMapping.breakDownJdbcValues(offset, x, y, domainValue, valueConsumer, session);
    }
    
    @Override
    public <X, Y> int decompose(final Object domainValue, final int offset, final X x, final Y y, final ModelPart.JdbcValueBiConsumer<X, Y> valueConsumer, final SharedSessionContractImplementor session) {
        return this.associationMapping.decompose(offset, x, y, domainValue, valueConsumer, session);
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        final int span = this.getDiscriminatorPart().forEachJdbcType(offset, action);
        return span + this.getKeyPart().forEachJdbcType(offset + span, action);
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
        return this.collectionDescriptor.getAttributeMapping().getSqlAliasStem();
    }
}
