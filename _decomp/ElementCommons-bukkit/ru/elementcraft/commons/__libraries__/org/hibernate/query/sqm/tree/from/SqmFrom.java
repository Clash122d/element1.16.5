// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.From;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CollectionJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.SetJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ListJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.MapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCollectionJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaMapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmListJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ListAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSetJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SetAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBagJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.CollectionAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.JoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSingularJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.function.Consumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmVisitableNode;

public interface SqmFrom<O, T> extends SqmVisitableNode, SqmPath<T>, JpaFrom<O, T>
{
    SqmPathSource<T> getReferencedPathSource();
    
    boolean hasJoins();
    
    List<SqmJoin<T, ?>> getSqmJoins();
    
    void addSqmJoin(final SqmJoin<T, ?> p0);
    
    void visitSqmJoins(final Consumer<SqmJoin<T, ?>> p0);
    
    List<SqmFrom<?, ?>> getSqmTreats();
    
    default boolean hasTreats() {
        return !CollectionHelper.isEmpty(this.getSqmTreats());
    }
    
     <S extends T> SqmFrom<?, S> treatAs(final Class<S> p0);
    
     <S extends T> SqmFrom<?, S> treatAs(final EntityDomainType<S> p0);
    
     <S extends T> SqmFrom<?, S> treatAs(final Class<S> p0, final String p1);
    
     <S extends T> SqmFrom<?, S> treatAs(final EntityDomainType<S> p0, final String p1);
    
    SqmFrom<O, T> getCorrelationParent();
    
     <A> SqmSingularJoin<T, A> join(final SingularAttribute<? super T, A> p0);
    
     <A> SqmSingularJoin<T, A> join(final SingularAttribute<? super T, A> p0, final JoinType p1);
    
     <E> SqmBagJoin<T, E> join(final CollectionAttribute<? super T, E> p0);
    
     <E> SqmBagJoin<T, E> join(final CollectionAttribute<? super T, E> p0, final JoinType p1);
    
     <E> SqmSetJoin<T, E> join(final SetAttribute<? super T, E> p0);
    
     <E> SqmSetJoin<T, E> join(final SetAttribute<? super T, E> p0, final JoinType p1);
    
     <E> SqmListJoin<T, E> join(final ListAttribute<? super T, E> p0);
    
     <E> SqmListJoin<T, E> join(final ListAttribute<? super T, E> p0, final JoinType p1);
    
     <K, V> SqmMapJoin<T, K, V> join(final MapAttribute<? super T, K, V> p0);
    
     <K, V> SqmMapJoin<T, K, V> join(final MapAttribute<? super T, K, V> p0, final JoinType p1);
    
     <X, Y> SqmAttributeJoin<X, Y> join(final String p0);
    
     <X, Y> SqmAttributeJoin<X, Y> join(final String p0, final JoinType p1);
    
     <X, Y> SqmBagJoin<X, Y> joinCollection(final String p0);
    
     <X, Y> SqmBagJoin<X, Y> joinCollection(final String p0, final JoinType p1);
    
     <X, Y> SqmSetJoin<X, Y> joinSet(final String p0);
    
     <X, Y> SqmSetJoin<X, Y> joinSet(final String p0, final JoinType p1);
    
     <X, Y> SqmListJoin<X, Y> joinList(final String p0);
    
     <X, Y> SqmListJoin<X, Y> joinList(final String p0, final JoinType p1);
    
     <X, K, V> SqmMapJoin<X, K, V> joinMap(final String p0);
    
     <X, K, V> SqmMapJoin<X, K, V> joinMap(final String p0, final JoinType p1);
    
    SqmFrom<O, T> copy(final SqmCopyContext p0);
}
