// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.OrderByFragment;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi.Loadable;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroupJoinProducer;

public interface PluralAttributeMapping extends AttributeMapping, TableGroupJoinProducer, FetchableContainer, Loadable, Restrictable, SoftDeletableModelPart
{
    CollectionPersister getCollectionDescriptor();
    
    ForeignKeyDescriptor getKeyDescriptor();
    
    CollectionPart getIndexDescriptor();
    
    CollectionMappingType<?> getMappedType();
    
    void applySoftDeleteRestrictions(final TableGroup p0, final PredicateConsumer p1);
    
    IndexMetadata getIndexMetadata();
    
    CollectionPart getElementDescriptor();
    
    CollectionIdentifierDescriptor getIdentifierDescriptor();
    
    default SoftDeleteMapping getSoftDeleteMapping() {
        return null;
    }
    
    OrderByFragment getOrderByFragment();
    
    OrderByFragment getManyToManyOrderByFragment();
    
    default void visitKeyFetchables(final Consumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        final CollectionPart indexDescriptor = this.getIndexDescriptor();
        if (indexDescriptor != null) {
            fetchableConsumer.accept(indexDescriptor);
        }
    }
    
    default int getNumberOfKeyFetchables() {
        return (this.getIndexDescriptor() != null) ? 1 : 0;
    }
    
    default Fetchable getKeyFetchable(final int position) {
        final CollectionPart indexDescriptor = this.getIndexDescriptor();
        if (indexDescriptor != null && position == 0) {
            return indexDescriptor;
        }
        throw new IndexOutOfBoundsException(position);
    }
    
    default void visitKeyFetchables(final IndexedConsumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        final CollectionPart indexDescriptor = this.getIndexDescriptor();
        if (indexDescriptor != null) {
            fetchableConsumer.accept(0, indexDescriptor);
        }
    }
    
    default void visitFetchables(final Consumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        fetchableConsumer.accept(this.getElementDescriptor());
    }
    
    default int getNumberOfFetchables() {
        return 1;
    }
    
    default int getNumberOfFetchableKeys() {
        return this.getNumberOfKeyFetchables() + this.getNumberOfFetchables();
    }
    
    default void visitFetchables(final IndexedConsumer<? super Fetchable> fetchableConsumer, final EntityMappingType treatTargetType) {
        fetchableConsumer.accept(0, this.getElementDescriptor());
    }
    
    default Fetchable getFetchable(final int position) {
        if (position == 0) {
            return this.getElementDescriptor();
        }
        throw new IndexOutOfBoundsException(position);
    }
    
    default <T> DomainResult<T> createSnapshotDomainResult(final NavigablePath navigablePath, final TableGroup parentTableGroup, final String resultVariable, final DomainResultCreationState creationState) {
        return new BasicResult<T>(0, null, (JavaType<T>)this.getJavaType(), null, null, false, false);
    }
    
    String getSeparateCollectionTable();
    
    boolean isBidirectionalAttributeName(final NavigablePath p0, final ToOneAttributeMapping p1);
    
    default boolean incrementFetchDepth() {
        return true;
    }
    
    default void applyFilterRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final boolean onlyApplyLoadByKeyFilters, final SqlAstCreationState creationState) {
        this.getCollectionDescriptor().applyFilterRestrictions(predicateConsumer, tableGroup, useQualifier, enabledFilters, onlyApplyLoadByKeyFilters, creationState);
    }
    
    default void applyBaseRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final boolean onlyApplyLoadByKeyFilters, final Set<String> treatAsDeclarations, final SqlAstCreationState creationState) {
        this.getCollectionDescriptor().applyBaseRestrictions(predicateConsumer, tableGroup, useQualifier, enabledFilters, onlyApplyLoadByKeyFilters, treatAsDeclarations, creationState);
    }
    
    default void applyBaseManyToManyRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final Map<String, Filter> enabledFilters, final Set<String> treatAsDeclarations, final SqlAstCreationState creationState) {
        this.getCollectionDescriptor().applyBaseManyToManyRestrictions(predicateConsumer, tableGroup, useQualifier, enabledFilters, treatAsDeclarations, creationState);
    }
    
    default boolean hasWhereRestrictions() {
        return this.getCollectionDescriptor().hasWhereRestrictions();
    }
    
    default void applyWhereRestrictions(final Consumer<Predicate> predicateConsumer, final TableGroup tableGroup, final boolean useQualifier, final SqlAstCreationState creationState) {
        this.getCollectionDescriptor().applyWhereRestrictions(predicateConsumer, tableGroup, useQualifier, creationState);
    }
    
    default PluralAttributeMapping asPluralAttributeMapping() {
        return this;
    }
    
    default boolean isPluralAttributeMapping() {
        return true;
    }
    
    public interface IndexMetadata
    {
        CollectionPart getIndexDescriptor();
        
        int getListIndexBase();
        
        String getIndexPropertyName();
    }
    
    @FunctionalInterface
    public interface PredicateConsumer
    {
        void applyPredicate(final Predicate p0);
    }
}
