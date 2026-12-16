// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ManagedMappingType;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metadata.CollectionMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.Filter;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.entry.CacheEntryStructure;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.CollectionDataAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Restrictable;

public interface CollectionPersister extends Restrictable
{
    NavigableRole getNavigableRole();
    
    default String getRole() {
        return this.getNavigableRole().getFullPath();
    }
    
    default PluralAttributeMapping getAttributeMapping() {
        throw new UnsupportedOperationException("CollectionPersister used for [" + this.getRole() + "] does not support SQL AST");
    }
    
    EntityPersister getOwnerEntityPersister();
    
    void initialize(final Object p0, final SharedSessionContractImplementor p1) throws HibernateException;
    
    boolean hasCache();
    
    default boolean needsRemove() {
        return true;
    }
    
    CollectionDataAccess getCacheAccessStrategy();
    
    CacheEntryStructure getCacheEntryStructure();
    
    @Incubating
    boolean useShallowQueryCacheLayout();
    
    Class<?> getElementClass();
    
    boolean isPrimitiveArray();
    
    boolean isArray();
    
    boolean isOneToMany();
    
    boolean isManyToMany();
    
    String getManyToManyFilterFragment(final TableGroup p0, final Map<String, Filter> p1);
    
    boolean hasIndex();
    
    boolean isLazy();
    
    boolean isInverse();
    
    void remove(final Object p0, final SharedSessionContractImplementor p1);
    
    void recreate(final PersistentCollection<?> p0, final Object p1, final SharedSessionContractImplementor p2);
    
    void deleteRows(final PersistentCollection<?> p0, final Object p1, final SharedSessionContractImplementor p2);
    
    void updateRows(final PersistentCollection<?> p0, final Object p1, final SharedSessionContractImplementor p2);
    
    void insertRows(final PersistentCollection<?> p0, final Object p1, final SharedSessionContractImplementor p2);
    
    void processQueuedOps(final PersistentCollection<?> p0, final Object p1, final SharedSessionContractImplementor p2);
    
    @Deprecated
    IdentifierGenerator getIdentifierGenerator();
    
    default BeforeExecutionGenerator getGenerator() {
        return this.getIdentifierGenerator();
    }
    
    boolean hasOrphanDelete();
    
    boolean hasOrdering();
    
    boolean hasManyToManyOrdering();
    
    String[] getCollectionSpaces();
    
    @Deprecated(since = "6.0")
    CollectionMetadata getCollectionMetadata();
    
    boolean isCascadeDeleteEnabled();
    
    boolean isVersioned();
    
    boolean isMutable();
    
    void postInstantiate() throws MappingException;
    
    SessionFactoryImplementor getFactory();
    
    boolean isAffectedByEnabledFilters(final SharedSessionContractImplementor p0);
    
    default boolean isAffectedByEnabledFilters(final LoadQueryInfluencers influencers) {
        throw new UnsupportedOperationException("CollectionPersister used for [" + this.getRole() + "] does not support SQL AST");
    }
    
    default boolean isAffectedByEnabledFilters(final LoadQueryInfluencers influencers, final boolean onlyApplyForLoadByKeyFilters) {
        throw new UnsupportedOperationException("CollectionPersister used for [" + this.getRole() + "] does not support SQL AST");
    }
    
    default boolean isAffectedByEnabledFilters(final Set<ManagedMappingType> visitedTypes, final LoadQueryInfluencers influencers, final boolean onlyApplyForLoadByKey) {
        throw new UnsupportedOperationException("CollectionPersister used for [" + this.getRole() + "] does not support SQL AST");
    }
    
    default boolean isAffectedByEntityGraph(final LoadQueryInfluencers influencers) {
        throw new UnsupportedOperationException("CollectionPersister used for [" + this.getRole() + "] does not support SQL AST");
    }
    
    default boolean isAffectedByEnabledFetchProfiles(final LoadQueryInfluencers influencers) {
        throw new UnsupportedOperationException("CollectionPersister used for [" + this.getRole() + "] does not support SQL AST");
    }
    
    default boolean isExtraLazy() {
        return false;
    }
    
    int getSize(final Object p0, final SharedSessionContractImplementor p1);
    
    boolean indexExists(final Object p0, final Object p1, final SharedSessionContractImplementor p2);
    
    boolean elementExists(final Object p0, final Object p1, final SharedSessionContractImplementor p2);
    
    Object getElementByIndex(final Object p0, final Object p1, final SharedSessionContractImplementor p2, final Object p3);
    
    default int getBatchSize() {
        return -1;
    }
    
    default boolean isBatchLoadable() {
        return this.getBatchSize() > 1;
    }
    
    default boolean isSubselectLoadable() {
        return false;
    }
    
    String getMappedByProperty();
    
    Comparator<?> getSortingComparator();
    
    CollectionSemantics<?, ?> getCollectionSemantics();
    
    void applyBaseManyToManyRestrictions(final Consumer<Predicate> p0, final TableGroup p1, final boolean p2, final Map<String, Filter> p3, final Set<String> p4, final SqlAstCreationState p5);
    
    @Deprecated(since = "6", forRemoval = true)
    String[] getKeyColumnAliases(final String p0);
    
    @Deprecated(since = "6", forRemoval = true)
    String[] getIndexColumnAliases(final String p0);
    
    @Deprecated(since = "6", forRemoval = true)
    String[] getElementColumnAliases(final String p0);
    
    @Deprecated(since = "6", forRemoval = true)
    String getIdentifierColumnAlias(final String p0);
    
    @Deprecated(forRemoval = true)
    CollectionType getCollectionType();
    
    @Deprecated(forRemoval = true)
    Type getKeyType();
    
    @Deprecated(forRemoval = true)
    Type getIndexType();
    
    @Deprecated(forRemoval = true)
    Type getElementType();
    
    @Deprecated(forRemoval = true)
    Type getIdentifierType();
}
