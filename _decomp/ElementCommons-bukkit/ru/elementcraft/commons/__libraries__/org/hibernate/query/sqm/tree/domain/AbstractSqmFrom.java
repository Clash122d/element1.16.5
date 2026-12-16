// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.From;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CollectionJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.SetJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ListJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.MapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCollectionJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaMapJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmUtil;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Fetch;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCrossJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCteJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoinedFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteria;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmDerivedJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaDerivedJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmEntityJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaEntityJoin;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.MapPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ListPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ListAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SetPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SetAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BagPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.CollectionAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.JoinType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import java.util.Collection;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;

public abstract class AbstractSqmFrom<O, T> extends AbstractSqmPath<T> implements SqmFrom<O, T>
{
    private String alias;
    private List<SqmJoin<T, ?>> joins;
    private List<SqmFrom<?, ?>> treats;
    
    protected AbstractSqmFrom(final NavigablePath navigablePath, final SqmPathSource<T> referencedNavigable, final SqmFrom<?, ?> lhs, final String alias, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedNavigable, lhs, nodeBuilder);
        if (lhs == null) {
            throw new IllegalArgumentException("LHS cannot be null");
        }
        this.alias = alias;
    }
    
    protected AbstractSqmFrom(final EntityDomainType<T> entityType, final String alias, final NodeBuilder nodeBuilder) {
        super(SqmCreationHelper.buildRootNavigablePath(entityType.getHibernateEntityName(), alias), entityType, null, nodeBuilder);
        this.alias = alias;
    }
    
    protected AbstractSqmFrom(final NavigablePath navigablePath, final SqmPathSource<T> entityType, final String alias, final NodeBuilder nodeBuilder) {
        super(navigablePath, entityType, null, nodeBuilder);
        this.alias = alias;
    }
    
    protected AbstractSqmFrom(final NavigablePath navigablePath, final SqmPathSource<T> referencedNavigable, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedNavigable, null, nodeBuilder);
    }
    
    protected void copyTo(final AbstractSqmFrom<O, T> target, final SqmCopyContext context) {
        super.copyTo(target, context);
        if (this.joins != null) {
            target.joins = new ArrayList<SqmJoin<T, ?>>(this.joins.size());
            for (final SqmJoin<T, ?> join : this.joins) {
                target.joins.add(join.copy(context));
            }
        }
        if (this.treats != null) {
            target.treats = new ArrayList<SqmFrom<?, ?>>(this.treats.size());
            for (final SqmFrom<?, ?> treat : this.treats) {
                target.treats.add(treat.copy(context));
            }
        }
    }
    
    @Override
    public String getExplicitAlias() {
        return this.alias;
    }
    
    @Override
    public void setExplicitAlias(final String explicitAlias) {
        this.alias = explicitAlias;
    }
    
    @Override
    public SqmPath<?> resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        SqmPath<?> resolvedPath = null;
        for (final SqmJoin<?, ?> sqmJoin : this.getSqmJoins()) {
            if (sqmJoin instanceof SqmSingularJoin && name.equals(sqmJoin.getReferencedPathSource().getPathName())) {
                final SqmAttributeJoin<?, ?> attributeJoin = (SqmAttributeJoin)sqmJoin;
                if (attributeJoin.getOn() != null) {
                    continue;
                }
                resolvedPath = sqmJoin;
                if (attributeJoin.isFetched()) {
                    break;
                }
                continue;
            }
        }
        if (resolvedPath != null) {
            return resolvedPath;
        }
        final SqmPath<?> sqmPath = this.get(name);
        creationState.getProcessingStateStack().getCurrent().getPathRegistry().register(sqmPath);
        return sqmPath;
    }
    
    @Override
    public boolean hasJoins() {
        return this.joins != null && !this.joins.isEmpty();
    }
    
    @Override
    public List<SqmJoin<T, ?>> getSqmJoins() {
        return (this.joins == null) ? Collections.emptyList() : Collections.unmodifiableList((List<? extends SqmJoin<T, ?>>)this.joins);
    }
    
    @Override
    public void addSqmJoin(final SqmJoin<T, ?> join) {
        if (this.joins == null) {
            this.joins = new ArrayList<SqmJoin<T, ?>>();
        }
        this.joins.add(join);
        this.findRoot().addOrderedJoin(join);
    }
    
    @Internal
    public void removeLeftFetchJoins() {
        if (this.joins != null) {
            for (final SqmJoin<T, ?> join : new ArrayList(this.joins)) {
                if (join instanceof SqmAttributeJoin) {
                    final SqmAttributeJoin<T, ?> attributeJoin = (SqmAttributeJoin)join;
                    if (!attributeJoin.isFetched()) {
                        continue;
                    }
                    if (join.getSqmJoinType() == SqmJoinType.LEFT) {
                        this.joins.remove(join);
                        final List<SqmJoin<?, ?>> orderedJoins = this.findRoot().getOrderedJoins();
                        if (orderedJoins == null) {
                            continue;
                        }
                        orderedJoins.remove(join);
                    }
                    else {
                        attributeJoin.clearFetched();
                    }
                }
            }
        }
    }
    
    @Override
    public void visitSqmJoins(final Consumer<SqmJoin<T, ?>> consumer) {
        if (this.joins != null) {
            this.joins.forEach(consumer);
        }
    }
    
    @Override
    public List<SqmFrom<?, ?>> getSqmTreats() {
        return (this.treats == null) ? Collections.emptyList() : this.treats;
    }
    
    protected <S, X extends SqmFrom<?, S>> X findTreat(final ManagedDomainType<S> targetType, final String alias) {
        if (this.treats != null) {
            for (final SqmFrom<?, ?> treat : this.treats) {
                if (treat.getModel() == targetType && Objects.equals(treat.getExplicitAlias(), alias)) {
                    return (X)treat;
                }
            }
        }
        return null;
    }
    
    protected <X extends SqmFrom<?, ?>> X addTreat(final X treat) {
        if (this.treats == null) {
            this.treats = new ArrayList<SqmFrom<?, ?>>();
        }
        this.treats.add(treat);
        return treat;
    }
    
    @Override
    public JpaPath<?> getParentPath() {
        return this.getLhs();
    }
    
    @Override
    public SqmFrom<O, T> getCorrelationParent() {
        throw new IllegalStateException("Not correlated");
    }
    
    public abstract SqmCorrelation<O, T> createCorrelation();
    
    @Override
    public boolean isCorrelated() {
        return false;
    }
    
    @Override
    public Set<Join<T, ?>> getJoins() {
        return this.getSqmJoins().stream().filter(sqmJoin -> sqmJoin instanceof SqmAttributeJoin && !((SqmAttributeJoin)sqmJoin).isFetched()).collect((Collector<? super Object, ?, Set<Join<T, ?>>>)Collectors.toSet());
    }
    
    @Override
    public <A> SqmSingularJoin<T, A> join(final SingularAttribute<? super T, A> attribute) {
        return this.join(attribute, JoinType.INNER);
    }
    
    @Override
    public <A> SqmSingularJoin<T, A> join(final SingularAttribute<? super T, A> attribute, final JoinType jt) {
        final SqmSingularJoin<T, A> join = this.buildSingularJoin((SingularPersistentAttribute<? super T, A>)(SingularPersistentAttribute)attribute, SqmJoinType.from(jt), false);
        this.addSqmJoin(join);
        return join;
    }
    
    @Override
    public <A> SqmBagJoin<T, A> join(final CollectionAttribute<? super T, A> attribute) {
        return this.join(attribute, JoinType.INNER);
    }
    
    @Override
    public <E> SqmBagJoin<T, E> join(final CollectionAttribute<? super T, E> attribute, final JoinType jt) {
        final SqmBagJoin<T, E> join = this.buildBagJoin((BagPersistentAttribute<? super T, E>)(BagPersistentAttribute)attribute, SqmJoinType.from(jt), false);
        this.addSqmJoin(join);
        return join;
    }
    
    @Override
    public <E> SqmSetJoin<T, E> join(final SetAttribute<? super T, E> attribute) {
        return this.join(attribute, JoinType.INNER);
    }
    
    @Override
    public <E> SqmSetJoin<T, E> join(final SetAttribute<? super T, E> attribute, final JoinType jt) {
        final SqmSetJoin<T, E> join = this.buildSetJoin((SetPersistentAttribute<? super T, E>)(SetPersistentAttribute)attribute, SqmJoinType.from(jt), false);
        this.addSqmJoin(join);
        return join;
    }
    
    @Override
    public <E> SqmListJoin<T, E> join(final ListAttribute<? super T, E> attribute) {
        return this.join(attribute, JoinType.INNER);
    }
    
    @Override
    public <E> SqmListJoin<T, E> join(final ListAttribute<? super T, E> attribute, final JoinType jt) {
        final SqmListJoin<T, E> join = this.buildListJoin((ListPersistentAttribute<? super T, E>)(ListPersistentAttribute)attribute, SqmJoinType.from(jt), false);
        this.addSqmJoin(join);
        return join;
    }
    
    @Override
    public <K, V> SqmMapJoin<T, K, V> join(final MapAttribute<? super T, K, V> attribute) {
        return this.join(attribute, JoinType.INNER);
    }
    
    @Override
    public <K, V> SqmMapJoin<T, K, V> join(final MapAttribute<? super T, K, V> attribute, final JoinType jt) {
        final SqmMapJoin<T, K, V> join = this.buildMapJoin((MapPersistentAttribute<? super T, K, V>)(MapPersistentAttribute)attribute, SqmJoinType.from(jt), false);
        this.addSqmJoin((SqmJoin<T, ?>)join);
        return join;
    }
    
    @Override
    public <X, Y> SqmAttributeJoin<X, Y> join(final String attributeName) {
        return this.join(attributeName, JoinType.INNER);
    }
    
    @Override
    public <X, Y> SqmAttributeJoin<X, Y> join(final String attributeName, final JoinType jt) {
        final SqmPathSource<?> subPathSource = this.getReferencedPathSource().getSubPathSource(attributeName, this.nodeBuilder().getJpaMetamodel());
        return this.buildJoin(subPathSource, SqmJoinType.from(jt), false);
    }
    
    @Override
    public <X, Y> SqmBagJoin<X, Y> joinCollection(final String attributeName) {
        return this.joinCollection(attributeName, JoinType.INNER);
    }
    
    @Override
    public <X, Y> SqmBagJoin<X, Y> joinCollection(final String attributeName, final JoinType jt) {
        final SqmPathSource<?> joinedPathSource = this.getReferencedPathSource().getSubPathSource(attributeName, this.nodeBuilder().getJpaMetamodel());
        if (joinedPathSource instanceof BagPersistentAttribute) {
            final SqmBagJoin<T, Y> join = this.buildBagJoin((BagPersistentAttribute<? super T, Y>)(BagPersistentAttribute)joinedPathSource, SqmJoinType.from(jt), false);
            this.addSqmJoin(join);
            return (SqmBagJoin<X, Y>)join;
        }
        throw new IllegalArgumentException(String.format(Locale.ROOT, "Passed attribute name [%s] did not correspond to a collection (bag) reference [%s] relative to %s", attributeName, joinedPathSource, this.getNavigablePath()));
    }
    
    @Override
    public <X, Y> SqmSetJoin<X, Y> joinSet(final String attributeName) {
        return this.joinSet(attributeName, JoinType.INNER);
    }
    
    @Override
    public <X, Y> SqmSetJoin<X, Y> joinSet(final String attributeName, final JoinType jt) {
        final SqmPathSource<?> joinedPathSource = this.getReferencedPathSource().getSubPathSource(attributeName, this.nodeBuilder().getJpaMetamodel());
        if (joinedPathSource instanceof SetPersistentAttribute) {
            final SqmSetJoin<T, Y> join = this.buildSetJoin((SetPersistentAttribute<? super T, Y>)(SetPersistentAttribute)joinedPathSource, SqmJoinType.from(jt), false);
            this.addSqmJoin(join);
            return (SqmSetJoin<X, Y>)join;
        }
        throw new IllegalArgumentException(String.format(Locale.ROOT, "Passed attribute name [%s] did not correspond to a collection (set) reference [%s] relative to %s", attributeName, joinedPathSource, this.getNavigablePath()));
    }
    
    @Override
    public <X, Y> SqmListJoin<X, Y> joinList(final String attributeName) {
        return this.joinList(attributeName, JoinType.INNER);
    }
    
    @Override
    public <X, Y> SqmListJoin<X, Y> joinList(final String attributeName, final JoinType jt) {
        final SqmPathSource<?> joinedPathSource = this.getReferencedPathSource().getSubPathSource(attributeName, this.nodeBuilder().getJpaMetamodel());
        if (joinedPathSource instanceof ListPersistentAttribute) {
            final SqmListJoin<T, Y> join = this.buildListJoin((ListPersistentAttribute<? super T, Y>)(ListPersistentAttribute)joinedPathSource, SqmJoinType.from(jt), false);
            this.addSqmJoin(join);
            return (SqmListJoin<X, Y>)join;
        }
        throw new IllegalArgumentException(String.format(Locale.ROOT, "Passed attribute name [%s] did not correspond to a collection (list) reference [%s] relative to %s", attributeName, joinedPathSource, this.getNavigablePath()));
    }
    
    @Override
    public <X, K, V> SqmMapJoin<X, K, V> joinMap(final String attributeName) {
        return this.joinMap(attributeName, JoinType.INNER);
    }
    
    @Override
    public <X, K, V> SqmMapJoin<X, K, V> joinMap(final String attributeName, final JoinType jt) {
        final SqmPathSource<?> joinedPathSource = this.getReferencedPathSource().getSubPathSource(attributeName, this.nodeBuilder().getJpaMetamodel());
        if (joinedPathSource instanceof MapPersistentAttribute) {
            final SqmMapJoin<T, K, V> join = this.buildMapJoin((MapPersistentAttribute<? super T, K, V>)(MapPersistentAttribute)joinedPathSource, SqmJoinType.from(jt), false);
            this.addSqmJoin((SqmJoin<T, ?>)join);
            return (SqmMapJoin<X, K, V>)join;
        }
        throw new IllegalArgumentException(String.format(Locale.ROOT, "Passed attribute name [%s] did not correspond to a collection (map) reference [%s] relative to %s", attributeName, joinedPathSource, this.getNavigablePath()));
    }
    
    @Override
    public <X> JpaEntityJoin<X> join(final Class<X> entityJavaType) {
        return this.join((EntityDomainType<X>)this.nodeBuilder().getDomainModel().entity((Class<X>)entityJavaType));
    }
    
    @Override
    public <X> JpaEntityJoin<X> join(final EntityDomainType<X> entity) {
        return this.join(entity, SqmJoinType.INNER);
    }
    
    @Override
    public <X> JpaEntityJoin<X> join(final Class<X> entityJavaType, final SqmJoinType joinType) {
        return this.join((EntityDomainType<X>)this.nodeBuilder().getDomainModel().entity((Class<X>)entityJavaType), joinType);
    }
    
    @Override
    public <X> JpaEntityJoin<X> join(final EntityDomainType<X> entity, final SqmJoinType joinType) {
        final SqmEntityJoin<X> join = new SqmEntityJoin<X>(entity, null, joinType, this.findRoot());
        this.addSqmJoin((SqmJoin<T, ?>)join);
        return join;
    }
    
    @Override
    public <X> JpaDerivedJoin<X> join(final Subquery<X> subquery) {
        return this.join(subquery, SqmJoinType.INNER, false, null);
    }
    
    @Override
    public <X> JpaDerivedJoin<X> join(final Subquery<X> subquery, final SqmJoinType joinType) {
        return this.join(subquery, joinType, false, null);
    }
    
    @Override
    public <X> JpaDerivedJoin<X> joinLateral(final Subquery<X> subquery) {
        return this.join(subquery, SqmJoinType.INNER, true, null);
    }
    
    @Override
    public <X> JpaDerivedJoin<X> joinLateral(final Subquery<X> subquery, final SqmJoinType joinType) {
        return this.join(subquery, joinType, true, null);
    }
    
    @Override
    public <X> JpaDerivedJoin<X> join(final Subquery<X> subquery, final SqmJoinType joinType, final boolean lateral) {
        return this.join(subquery, joinType, lateral, null);
    }
    
    public <X> JpaDerivedJoin<X> join(final Subquery<X> subquery, final SqmJoinType joinType, final boolean lateral, final String alias) {
        this.validateComplianceFromSubQuery();
        final JpaDerivedJoin<X> join = new SqmDerivedJoin<X>((SqmSubQuery)subquery, alias, joinType, lateral, this.findRoot());
        this.addSqmJoin((SqmJoin)join);
        return join;
    }
    
    @Override
    public <X> JpaJoinedFrom<?, X> join(final JpaCteCriteria<X> cte) {
        return this.join(cte, SqmJoinType.INNER, null);
    }
    
    @Override
    public <X> JpaJoinedFrom<?, X> join(final JpaCteCriteria<X> cte, final SqmJoinType joinType) {
        return this.join(cte, joinType, null);
    }
    
    public <X> JpaJoinedFrom<?, X> join(final JpaCteCriteria<X> cte, final SqmJoinType joinType, final String alias) {
        this.validateComplianceFromSubQuery();
        final JpaJoinedFrom<?, X> join = (JpaJoinedFrom<?, X>)new SqmCteJoin((SqmCteStatement)cte, alias, joinType, this.findRoot());
        this.addSqmJoin((SqmJoin)join);
        return join;
    }
    
    private void validateComplianceFromSubQuery() {
        if (this.nodeBuilder().isJpaQueryComplianceEnabled()) {
            throw new IllegalStateException("The JPA specification does not support subqueries in the from clause. Please disable the JPA query compliance if you want to use this feature.");
        }
    }
    
    @Override
    public <X> JpaCrossJoin<X> crossJoin(final Class<X> entityJavaType) {
        return this.crossJoin((EntityDomainType<X>)this.nodeBuilder().getDomainModel().entity((Class<X>)entityJavaType));
    }
    
    @Override
    public <X> JpaCrossJoin<X> crossJoin(final EntityDomainType<X> entity) {
        final SqmCrossJoin<X> crossJoin = new SqmCrossJoin<X>(entity, null, this.findRoot());
        this.addSqmJoin((SqmJoin<T, ?>)crossJoin);
        return crossJoin;
    }
    
    @Override
    public Set<Fetch<T, ?>> getFetches() {
        return this.getSqmJoins().stream().filter(sqmJoin -> sqmJoin instanceof SqmAttributeJoin && ((SqmAttributeJoin)sqmJoin).isFetched()).collect((Collector<? super Object, ?, Set<Fetch<T, ?>>>)Collectors.toSet());
    }
    
    @Override
    public <A> SqmSingularJoin<T, A> fetch(final SingularAttribute<? super T, A> attribute) {
        return this.fetch(attribute, JoinType.INNER);
    }
    
    @Override
    public <A> SqmSingularJoin<T, A> fetch(final SingularAttribute<? super T, A> attribute, final JoinType jt) {
        final SingularPersistentAttribute<? super T, A> persistentAttribute = (SingularPersistentAttribute)attribute;
        final SqmAttributeJoin<T, A> compatibleFetchJoin = SqmUtil.findCompatibleFetchJoin((SqmFrom<?, T>)this, (SqmPathSource<A>)persistentAttribute, SqmJoinType.from(jt));
        if (compatibleFetchJoin != null) {
            return (SqmSingularJoin)compatibleFetchJoin;
        }
        final SqmSingularJoin<T, A> join = this.buildSingularJoin(persistentAttribute, SqmJoinType.from(jt), true);
        this.addSqmJoin(join);
        return join;
    }
    
    @Override
    public <A> SqmAttributeJoin<T, A> fetch(final PluralAttribute<? super T, ?, A> attribute) {
        return this.fetch(attribute, JoinType.INNER);
    }
    
    @Override
    public <A> SqmAttributeJoin<T, A> fetch(final PluralAttribute<? super T, ?, A> attribute, final JoinType jt) {
        return this.buildJoin((SqmPathSource<A>)(PluralPersistentAttribute)attribute, SqmJoinType.from(jt), true);
    }
    
    @Override
    public <X, A> SqmAttributeJoin<X, A> fetch(final String attributeName) {
        return this.fetch(attributeName, JoinType.INNER);
    }
    
    @Override
    public <X, A> SqmAttributeJoin<X, A> fetch(final String attributeName, final JoinType jt) {
        final SqmPathSource<A> fetchedPathSource = (SqmPathSource<A>)this.getReferencedPathSource().getSubPathSource(attributeName);
        return this.buildJoin(fetchedPathSource, SqmJoinType.from(jt), true);
    }
    
    private <A> SqmAttributeJoin<T, A> buildJoin(final SqmPathSource<A> joinedPathSource, final SqmJoinType joinType, final boolean fetched) {
        if (fetched) {
            final SqmAttributeJoin<T, A> compatibleFetchJoin = SqmUtil.findCompatibleFetchJoin((SqmFrom<?, T>)this, joinedPathSource, joinType);
            if (compatibleFetchJoin != null) {
                return compatibleFetchJoin;
            }
        }
        SqmAttributeJoin<T, A> sqmJoin;
        if (joinedPathSource instanceof SingularPersistentAttribute) {
            sqmJoin = (SqmAttributeJoin<T, A>)this.buildSingularJoin((SingularPersistentAttribute<? super T, Object>)(SingularPersistentAttribute)joinedPathSource, joinType, fetched);
        }
        else if (joinedPathSource instanceof BagPersistentAttribute) {
            sqmJoin = (SqmAttributeJoin<T, A>)this.buildBagJoin((BagPersistentAttribute<? super T, Object>)(BagPersistentAttribute)joinedPathSource, joinType, fetched);
        }
        else if (joinedPathSource instanceof ListPersistentAttribute) {
            sqmJoin = (SqmAttributeJoin<T, A>)this.buildListJoin((ListPersistentAttribute<? super T, Object>)(ListPersistentAttribute)joinedPathSource, joinType, fetched);
        }
        else if (joinedPathSource instanceof MapPersistentAttribute) {
            sqmJoin = (SqmAttributeJoin<T, A>)this.buildMapJoin((MapPersistentAttribute<? super T, Object, Object>)(MapPersistentAttribute)joinedPathSource, joinType, fetched);
        }
        else {
            if (!(joinedPathSource instanceof SetPersistentAttribute)) {
                throw new IllegalArgumentException(String.format(Locale.ROOT, "Passed attribute [%s] did not correspond to a joinable reference [%s] relative to %s", joinedPathSource.getPathName(), joinedPathSource, this.getNavigablePath()));
            }
            sqmJoin = (SqmAttributeJoin<T, A>)this.buildSetJoin((SetPersistentAttribute<? super T, Object>)(SetPersistentAttribute)joinedPathSource, joinType, fetched);
        }
        this.addSqmJoin(sqmJoin);
        return sqmJoin;
    }
    
    private <A> SqmSingularJoin<T, A> buildSingularJoin(final SingularPersistentAttribute<? super T, A> attribute, final SqmJoinType joinType, final boolean fetched) {
        if (attribute.getSqmPathType() instanceof ManagedDomainType) {
            return new SqmSingularJoin<T, A>(this, (SingularPersistentAttribute<T, A>)attribute, null, joinType, fetched, this.nodeBuilder());
        }
        throw new SemanticException("Attribute '" + attribute + "' is not joinable");
    }
    
    private <E> SqmBagJoin<T, E> buildBagJoin(final BagPersistentAttribute<? super T, E> attribute, final SqmJoinType joinType, final boolean fetched) {
        return new SqmBagJoin<T, E>(this, (BagPersistentAttribute<T, E>)attribute, null, joinType, fetched, this.nodeBuilder());
    }
    
    private <E> SqmListJoin<T, E> buildListJoin(final ListPersistentAttribute<? super T, E> attribute, final SqmJoinType joinType, final boolean fetched) {
        return new SqmListJoin<T, E>(this, (ListPersistentAttribute<T, E>)attribute, null, joinType, fetched, this.nodeBuilder());
    }
    
    private <K, V> SqmMapJoin<T, K, V> buildMapJoin(final MapPersistentAttribute<? super T, K, V> attribute, final SqmJoinType joinType, final boolean fetched) {
        return new SqmMapJoin<T, K, V>(this, (MapPersistentAttribute<T, K, V>)attribute, null, joinType, fetched, this.nodeBuilder());
    }
    
    private <E> SqmSetJoin<T, E> buildSetJoin(final SetPersistentAttribute<? super T, E> attribute, final SqmJoinType joinType, final boolean fetched) {
        return new SqmSetJoin<T, E>(this, (SetPersistentAttribute<T, E>)attribute, null, joinType, fetched, this.nodeBuilder());
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        if (this.alias == null) {
            sb.append("alias_").append(System.identityHashCode(this));
        }
        else {
            sb.append(this.alias);
        }
    }
    
    @Override
    public JpaSelection<T> alias(final String name) {
        if (this.getExplicitAlias() == null) {
            this.setExplicitAlias(name);
        }
        return super.alias(name);
    }
}
