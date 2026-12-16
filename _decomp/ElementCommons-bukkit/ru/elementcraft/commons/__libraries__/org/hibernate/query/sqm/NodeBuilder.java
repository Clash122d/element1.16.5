// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CompoundSelection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ParameterExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCollectionJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaMapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaInPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSubQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmInPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSearchedCase;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSimpleCase;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCoalesce;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmModifiedSubQueryExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import java.time.Instant;
import java.sql.Time;
import java.sql.Timestamp;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaParameterExpression;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmMapJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.MapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmListJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSetJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.SetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBagJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CollectionJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSingularJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertSelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertValuesStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCompoundSelection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaWindow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaOrder;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmTuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;

public interface NodeBuilder extends HibernateCriteriaBuilder
{
    JpaMetamodel getDomainModel();
    
    TypeConfiguration getTypeConfiguration();
    
    boolean isJpaQueryComplianceEnabled();
    
    QueryEngine getQueryEngine();
    
     <R> SqmTuple<R> tuple(final Class<R> p0, final SqmExpression<?>... p1);
    
     <R> SqmTuple<R> tuple(final Class<R> p0, final List<? extends SqmExpression<?>> p1);
    
     <R> SqmTuple<R> tuple(final SqmExpressible<R> p0, final SqmExpression<?>... p1);
    
     <R> SqmTuple<R> tuple(final SqmExpressible<R> p0, final List<? extends SqmExpression<?>> p1);
    
     <T> SqmExpression<T[]> arrayAgg(final JpaOrder p0, final Expression<? extends T> p1);
    
     <T> SqmExpression<T[]> arrayAgg(final JpaOrder p0, final JpaPredicate p1, final Expression<? extends T> p2);
    
     <T> SqmExpression<T[]> arrayAgg(final JpaOrder p0, final JpaWindow p1, final Expression<? extends T> p2);
    
     <T> SqmExpression<T[]> arrayAgg(final JpaOrder p0, final JpaPredicate p1, final JpaWindow p2, final Expression<? extends T> p3);
    
     <T> SqmExpression<T[]> arrayLiteral(final T... p0);
    
     <T> SqmExpression<Integer> arrayLength(final Expression<T[]> p0);
    
     <T> SqmExpression<Integer> arrayPosition(final Expression<T[]> p0, final T p1);
    
     <T> SqmExpression<Integer> arrayPosition(final Expression<T[]> p0, final Expression<T> p1);
    
     <T> SqmExpression<int[]> arrayPositions(final Expression<T[]> p0, final Expression<T> p1);
    
     <T> SqmExpression<int[]> arrayPositions(final Expression<T[]> p0, final T p1);
    
     <T> SqmExpression<List<Integer>> arrayPositionsList(final Expression<T[]> p0, final Expression<T> p1);
    
     <T> SqmExpression<List<Integer>> arrayPositionsList(final Expression<T[]> p0, final T p1);
    
     <T> SqmExpression<T[]> arrayConcat(final Expression<T[]> p0, final Expression<T[]> p1);
    
     <T> SqmExpression<T[]> arrayConcat(final Expression<T[]> p0, final T[] p1);
    
     <T> SqmExpression<T[]> arrayConcat(final T[] p0, final Expression<T[]> p1);
    
     <T> SqmExpression<T[]> arrayAppend(final Expression<T[]> p0, final Expression<T> p1);
    
     <T> SqmExpression<T[]> arrayAppend(final Expression<T[]> p0, final T p1);
    
     <T> SqmExpression<T[]> arrayPrepend(final Expression<T> p0, final Expression<T[]> p1);
    
     <T> SqmExpression<T[]> arrayPrepend(final T p0, final Expression<T[]> p1);
    
     <T> SqmExpression<T> arrayGet(final Expression<T[]> p0, final Expression<Integer> p1);
    
     <T> SqmExpression<T> arrayGet(final Expression<T[]> p0, final Integer p1);
    
     <T> SqmExpression<T[]> arraySet(final Expression<T[]> p0, final Expression<Integer> p1, final Expression<T> p2);
    
     <T> SqmExpression<T[]> arraySet(final Expression<T[]> p0, final Expression<Integer> p1, final T p2);
    
     <T> SqmExpression<T[]> arraySet(final Expression<T[]> p0, final Integer p1, final Expression<T> p2);
    
     <T> SqmExpression<T[]> arraySet(final Expression<T[]> p0, final Integer p1, final T p2);
    
     <T> SqmExpression<T[]> arrayRemove(final Expression<T[]> p0, final Expression<T> p1);
    
     <T> SqmExpression<T[]> arrayRemove(final Expression<T[]> p0, final T p1);
    
     <T> SqmExpression<T[]> arrayRemoveIndex(final Expression<T[]> p0, final Expression<Integer> p1);
    
     <T> SqmExpression<T[]> arrayRemoveIndex(final Expression<T[]> p0, final Integer p1);
    
     <T> SqmExpression<T[]> arraySlice(final Expression<T[]> p0, final Expression<Integer> p1, final Expression<Integer> p2);
    
     <T> SqmExpression<T[]> arraySlice(final Expression<T[]> p0, final Expression<Integer> p1, final Integer p2);
    
     <T> SqmExpression<T[]> arraySlice(final Expression<T[]> p0, final Integer p1, final Expression<Integer> p2);
    
     <T> SqmExpression<T[]> arraySlice(final Expression<T[]> p0, final Integer p1, final Integer p2);
    
     <T> SqmExpression<T[]> arrayReplace(final Expression<T[]> p0, final Expression<T> p1, final Expression<T> p2);
    
     <T> SqmExpression<T[]> arrayReplace(final Expression<T[]> p0, final Expression<T> p1, final T p2);
    
     <T> SqmExpression<T[]> arrayReplace(final Expression<T[]> p0, final T p1, final Expression<T> p2);
    
     <T> SqmExpression<T[]> arrayReplace(final Expression<T[]> p0, final T p1, final T p2);
    
     <T> SqmExpression<T[]> arrayTrim(final Expression<T[]> p0, final Expression<Integer> p1);
    
     <T> SqmExpression<T[]> arrayTrim(final Expression<T[]> p0, final Integer p1);
    
     <T> SqmExpression<T[]> arrayFill(final Expression<T> p0, final Expression<Integer> p1);
    
     <T> SqmExpression<T[]> arrayFill(final Expression<T> p0, final Integer p1);
    
     <T> SqmExpression<T[]> arrayFill(final T p0, final Expression<Integer> p1);
    
     <T> SqmExpression<T[]> arrayFill(final T p0, final Integer p1);
    
    SqmExpression<String> arrayToString(final Expression<? extends Object[]> p0, final Expression<String> p1);
    
    SqmExpression<String> arrayToString(final Expression<? extends Object[]> p0, final String p1);
    
     <T> SqmPredicate arrayContains(final Expression<T[]> p0, final Expression<T> p1);
    
     <T> SqmPredicate arrayContains(final Expression<T[]> p0, final T p1);
    
     <T> SqmPredicate arrayContains(final T[] p0, final Expression<T> p1);
    
     <T> SqmPredicate arrayContainsNullable(final Expression<T[]> p0, final Expression<T> p1);
    
     <T> SqmPredicate arrayContainsNullable(final Expression<T[]> p0, final T p1);
    
     <T> SqmPredicate arrayContainsNullable(final T[] p0, final Expression<T> p1);
    
    default <T> SqmPredicate arrayContainsAll(final Expression<T[]> arrayExpression, final Expression<T[]> subArrayExpression) {
        return this.arrayIncludes((Expression<Object[]>)arrayExpression, (Expression<Object[]>)subArrayExpression);
    }
    
    default <T> SqmPredicate arrayContainsAll(final Expression<T[]> arrayExpression, final T[] subArray) {
        return this.arrayIncludes((Expression<Object[]>)arrayExpression, (Object[])subArray);
    }
    
    default <T> SqmPredicate arrayContainsAll(final T[] array, final Expression<T[]> subArrayExpression) {
        return this.arrayIncludes((Object[])array, (Expression<Object[]>)subArrayExpression);
    }
    
    default <T> SqmPredicate arrayContainsAllNullable(final Expression<T[]> arrayExpression, final Expression<T[]> subArrayExpression) {
        return this.arrayIncludesNullable((Expression<Object[]>)arrayExpression, (Expression<Object[]>)subArrayExpression);
    }
    
    default <T> SqmPredicate arrayContainsAllNullable(final Expression<T[]> arrayExpression, final T[] subArray) {
        return this.arrayIncludesNullable((Expression<Object[]>)arrayExpression, (Object[])subArray);
    }
    
    default <T> SqmPredicate arrayContainsAllNullable(final T[] array, final Expression<T[]> subArrayExpression) {
        return this.arrayIncludesNullable((Object[])array, (Expression<Object[]>)subArrayExpression);
    }
    
     <T> SqmPredicate arrayIncludes(final Expression<T[]> p0, final Expression<T[]> p1);
    
     <T> SqmPredicate arrayIncludes(final Expression<T[]> p0, final T[] p1);
    
     <T> SqmPredicate arrayIncludes(final T[] p0, final Expression<T[]> p1);
    
     <T> SqmPredicate arrayIncludesNullable(final Expression<T[]> p0, final Expression<T[]> p1);
    
     <T> SqmPredicate arrayIncludesNullable(final Expression<T[]> p0, final T[] p1);
    
     <T> SqmPredicate arrayIncludesNullable(final T[] p0, final Expression<T[]> p1);
    
    default <T> SqmPredicate arrayOverlaps(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return this.arrayIntersects((Expression<Object[]>)arrayExpression1, (Expression<Object[]>)arrayExpression2);
    }
    
    default <T> SqmPredicate arrayOverlaps(final Expression<T[]> arrayExpression1, final T[] array2) {
        return this.arrayIntersects((Expression<Object[]>)arrayExpression1, (Object[])array2);
    }
    
    default <T> SqmPredicate arrayOverlaps(final T[] array1, final Expression<T[]> arrayExpression2) {
        return this.arrayIntersects((Object[])array1, (Expression<Object[]>)arrayExpression2);
    }
    
    default <T> SqmPredicate arrayOverlapsNullable(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return this.arrayIntersectsNullable((Expression<Object[]>)arrayExpression1, (Expression<Object[]>)arrayExpression2);
    }
    
    default <T> SqmPredicate arrayOverlapsNullable(final Expression<T[]> arrayExpression1, final T[] array2) {
        return this.arrayIntersectsNullable((Expression<Object[]>)arrayExpression1, (Object[])array2);
    }
    
    default <T> SqmPredicate arrayOverlapsNullable(final T[] array1, final Expression<T[]> arrayExpression2) {
        return this.arrayIntersectsNullable((Object[])array1, (Expression<Object[]>)arrayExpression2);
    }
    
     <T> SqmPredicate arrayIntersects(final Expression<T[]> p0, final Expression<T[]> p1);
    
     <T> SqmPredicate arrayIntersects(final Expression<T[]> p0, final T[] p1);
    
     <T> SqmPredicate arrayIntersects(final T[] p0, final Expression<T[]> p1);
    
     <T> SqmPredicate arrayIntersectsNullable(final Expression<T[]> p0, final Expression<T[]> p1);
    
     <T> SqmPredicate arrayIntersectsNullable(final Expression<T[]> p0, final T[] p1);
    
     <T> SqmPredicate arrayIntersectsNullable(final T[] p0, final Expression<T[]> p1);
    
     <E, C extends Collection<E>> SqmExpression<C> collectionLiteral(final E... p0);
    
    SqmExpression<Integer> collectionLength(final Expression<? extends Collection<?>> p0);
    
     <E> SqmExpression<Integer> collectionPosition(final Expression<? extends Collection<? extends E>> p0, final E p1);
    
     <E> SqmExpression<Integer> collectionPosition(final Expression<? extends Collection<? extends E>> p0, final Expression<E> p1);
    
     <T> SqmExpression<int[]> collectionPositions(final Expression<? extends Collection<? super T>> p0, final Expression<T> p1);
    
     <T> SqmExpression<int[]> collectionPositions(final Expression<? extends Collection<? super T>> p0, final T p1);
    
     <T> SqmExpression<List<Integer>> collectionPositionsList(final Expression<? extends Collection<? super T>> p0, final Expression<T> p1);
    
     <T> SqmExpression<List<Integer>> collectionPositionsList(final Expression<? extends Collection<? super T>> p0, final T p1);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionConcat(final Expression<C> p0, final Expression<? extends Collection<? extends E>> p1);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionConcat(final Expression<C> p0, final Collection<? extends E> p1);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionConcat(final C p0, final Expression<? extends Collection<? extends E>> p1);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionAppend(final Expression<C> p0, final Expression<? extends E> p1);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionAppend(final Expression<C> p0, final E p1);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionPrepend(final Expression<? extends E> p0, final Expression<C> p1);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionPrepend(final E p0, final Expression<C> p1);
    
     <E> SqmExpression<E> collectionGet(final Expression<? extends Collection<E>> p0, final Expression<Integer> p1);
    
     <E> SqmExpression<E> collectionGet(final Expression<? extends Collection<E>> p0, final Integer p1);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionSet(final Expression<C> p0, final Expression<Integer> p1, final Expression<? extends E> p2);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionSet(final Expression<C> p0, final Expression<Integer> p1, final E p2);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionSet(final Expression<C> p0, final Integer p1, final Expression<? extends E> p2);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionSet(final Expression<C> p0, final Integer p1, final E p2);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionRemove(final Expression<C> p0, final Expression<? extends E> p1);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionRemove(final Expression<C> p0, final E p1);
    
     <C extends Collection<?>> SqmExpression<C> collectionRemoveIndex(final Expression<C> p0, final Expression<Integer> p1);
    
     <C extends Collection<?>> SqmExpression<C> collectionRemoveIndex(final Expression<C> p0, final Integer p1);
    
     <C extends Collection<?>> SqmExpression<C> collectionSlice(final Expression<C> p0, final Expression<Integer> p1, final Expression<Integer> p2);
    
     <C extends Collection<?>> SqmExpression<C> collectionSlice(final Expression<C> p0, final Expression<Integer> p1, final Integer p2);
    
     <C extends Collection<?>> SqmExpression<C> collectionSlice(final Expression<C> p0, final Integer p1, final Expression<Integer> p2);
    
     <C extends Collection<?>> SqmExpression<C> collectionSlice(final Expression<C> p0, final Integer p1, final Integer p2);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionReplace(final Expression<C> p0, final Expression<? extends E> p1, final Expression<? extends E> p2);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionReplace(final Expression<C> p0, final Expression<? extends E> p1, final E p2);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionReplace(final Expression<C> p0, final E p1, final Expression<? extends E> p2);
    
     <E, C extends Collection<? super E>> SqmExpression<C> collectionReplace(final Expression<C> p0, final E p1, final E p2);
    
     <C extends Collection<?>> SqmExpression<C> collectionTrim(final Expression<C> p0, final Expression<Integer> p1);
    
     <C extends Collection<?>> SqmExpression<C> collectionTrim(final Expression<C> p0, final Integer p1);
    
     <T> SqmExpression<Collection<T>> collectionFill(final Expression<T> p0, final Expression<Integer> p1);
    
     <T> SqmExpression<Collection<T>> collectionFill(final Expression<T> p0, final Integer p1);
    
     <T> SqmExpression<Collection<T>> collectionFill(final T p0, final Expression<Integer> p1);
    
     <T> SqmExpression<Collection<T>> collectionFill(final T p0, final Integer p1);
    
     <T> SqmExpression<String> collectionToString(final Expression<? extends Collection<?>> p0, final Expression<String> p1);
    
     <T> SqmExpression<String> collectionToString(final Expression<? extends Collection<?>> p0, final String p1);
    
     <E> SqmPredicate collectionContains(final Expression<? extends Collection<E>> p0, final Expression<? extends E> p1);
    
     <E> SqmPredicate collectionContains(final Expression<? extends Collection<E>> p0, final E p1);
    
     <E> SqmPredicate collectionContains(final Collection<E> p0, final Expression<E> p1);
    
     <E> SqmPredicate collectionContainsNullable(final Expression<? extends Collection<E>> p0, final Expression<? extends E> p1);
    
     <E> SqmPredicate collectionContainsNullable(final Expression<? extends Collection<E>> p0, final E p1);
    
     <E> SqmPredicate collectionContainsNullable(final Collection<E> p0, final Expression<E> p1);
    
    default <E> SqmPredicate collectionContainsAll(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.collectionIncludes((Expression<? extends Collection<Object>>)collectionExpression, (Expression<? extends Collection<?>>)subCollectionExpression);
    }
    
    default <E> SqmPredicate collectionContainsAll(final Expression<? extends Collection<E>> collectionExpression, final Collection<? extends E> subCollection) {
        return this.collectionIncludes((Expression<? extends Collection<Object>>)collectionExpression, (Collection<?>)subCollection);
    }
    
    default <E> SqmPredicate collectionContainsAll(final Collection<E> collection, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.collectionIncludes((Collection<Object>)collection, (Expression<? extends Collection<?>>)subCollectionExpression);
    }
    
    default <E> SqmPredicate collectionContainsAllNullable(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.collectionIncludesNullable((Expression<? extends Collection<Object>>)collectionExpression, (Expression<? extends Collection<?>>)subCollectionExpression);
    }
    
    default <E> SqmPredicate collectionContainsAllNullable(final Expression<? extends Collection<E>> collectionExpression, final Collection<? extends E> subCollection) {
        return this.collectionIncludesNullable((Expression<? extends Collection<Object>>)collectionExpression, (Collection<?>)subCollection);
    }
    
    default <E> SqmPredicate collectionContainsAllNullable(final Collection<E> collection, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.collectionIncludesNullable((Collection<Object>)collection, (Expression<? extends Collection<?>>)subCollectionExpression);
    }
    
     <E> SqmPredicate collectionIncludes(final Expression<? extends Collection<E>> p0, final Expression<? extends Collection<? extends E>> p1);
    
     <E> SqmPredicate collectionIncludes(final Expression<? extends Collection<E>> p0, final Collection<? extends E> p1);
    
     <E> SqmPredicate collectionIncludes(final Collection<E> p0, final Expression<? extends Collection<? extends E>> p1);
    
     <E> SqmPredicate collectionIncludesNullable(final Expression<? extends Collection<E>> p0, final Expression<? extends Collection<? extends E>> p1);
    
     <E> SqmPredicate collectionIncludesNullable(final Expression<? extends Collection<E>> p0, final Collection<? extends E> p1);
    
     <E> SqmPredicate collectionIncludesNullable(final Collection<E> p0, final Expression<? extends Collection<? extends E>> p1);
    
    default <E> SqmPredicate collectionOverlaps(final Expression<? extends Collection<E>> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.collectionIntersects((Expression<? extends Collection<Object>>)collectionExpression1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
    default <E> SqmPredicate collectionOverlaps(final Expression<? extends Collection<E>> collectionExpression1, final Collection<? extends E> collection2) {
        return this.collectionIntersects((Expression<? extends Collection<Object>>)collectionExpression1, (Collection<?>)collection2);
    }
    
    default <E> SqmPredicate collectionOverlaps(final Collection<E> collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.collectionIntersects((Collection<Object>)collection1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
    default <E> SqmPredicate collectionOverlapsNullable(final Expression<? extends Collection<E>> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.collectionIntersectsNullable((Expression<? extends Collection<Object>>)collectionExpression1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
    default <E> SqmPredicate collectionOverlapsNullable(final Expression<? extends Collection<E>> collectionExpression1, final Collection<? extends E> collection2) {
        return this.collectionIntersectsNullable((Expression<? extends Collection<Object>>)collectionExpression1, (Collection<?>)collection2);
    }
    
    default <E> SqmPredicate collectionOverlapsNullable(final Collection<E> collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.collectionIntersectsNullable((Collection<Object>)collection1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
     <E> SqmPredicate collectionIntersects(final Expression<? extends Collection<E>> p0, final Expression<? extends Collection<? extends E>> p1);
    
     <E> SqmPredicate collectionIntersects(final Expression<? extends Collection<E>> p0, final Collection<? extends E> p1);
    
     <E> SqmPredicate collectionIntersects(final Collection<E> p0, final Expression<? extends Collection<? extends E>> p1);
    
     <E> SqmPredicate collectionIntersectsNullable(final Expression<? extends Collection<E>> p0, final Expression<? extends Collection<? extends E>> p1);
    
     <E> SqmPredicate collectionIntersectsNullable(final Expression<? extends Collection<E>> p0, final Collection<? extends E> p1);
    
     <E> SqmPredicate collectionIntersectsNullable(final Collection<E> p0, final Expression<? extends Collection<? extends E>> p1);
    
    SqmSelectStatement<Object> createQuery();
    
     <T> SqmSelectStatement<T> createQuery(final Class<T> p0);
    
     <T> SqmSelectStatement<T> createQuery(final String p0, final Class<T> p1);
    
    SqmSelectStatement<Tuple> createTupleQuery();
    
     <Y> JpaCompoundSelection<Y> construct(final Class<Y> p0, final Selection<?>[] p1);
    
     <Y> JpaCompoundSelection<Y> construct(final Class<Y> p0, final List<? extends JpaSelection<?>> p1);
    
    JpaCompoundSelection<Tuple> tuple(final Selection<?>[] p0);
    
    JpaCompoundSelection<Tuple> tuple(final List<? extends JpaSelection<?>> p0);
    
    JpaCompoundSelection<Object[]> array(final Selection<?>[] p0);
    
    JpaCompoundSelection<Object[]> array(final List<? extends JpaSelection<?>> p0);
    
     <T> SqmUpdateStatement<T> createCriteriaUpdate(final Class<T> p0);
    
     <T> SqmDeleteStatement<T> createCriteriaDelete(final Class<T> p0);
    
     <T> SqmInsertValuesStatement<T> createCriteriaInsertValues(final Class<T> p0);
    
     <T> SqmInsertSelectStatement<T> createCriteriaInsertSelect(final Class<T> p0);
    
    SqmValues values(final Expression<?>... p0);
    
    SqmValues values(final List<? extends Expression<?>> p0);
    
     <N extends Number> SqmExpression<N> abs(final Expression<N> p0);
    
     <X, T> SqmExpression<X> cast(final JpaExpression<T> p0, final Class<X> p1);
    
    SqmPredicate wrap(final Expression<Boolean> p0);
    
    SqmPredicate wrap(final Expression<Boolean>... p0);
    
     <P, F> SqmExpression<F> fk(final Path<P> p0);
    
     <X, T extends X> SqmPath<T> treat(final Path<X> p0, final Class<T> p1);
    
     <X, T extends X> SqmRoot<T> treat(final Root<X> p0, final Class<T> p1);
    
     <X, T, V extends T> SqmSingularJoin<X, V> treat(final Join<X, T> p0, final Class<V> p1);
    
     <X, T, E extends T> SqmBagJoin<X, E> treat(final CollectionJoin<X, T> p0, final Class<E> p1);
    
     <X, T, E extends T> SqmSetJoin<X, E> treat(final SetJoin<X, T> p0, final Class<E> p1);
    
     <X, T, E extends T> SqmListJoin<X, E> treat(final ListJoin<X, T> p0, final Class<E> p1);
    
     <X, K, T, V extends T> SqmMapJoin<X, K, V> treat(final MapJoin<X, K, T> p0, final Class<V> p1);
    
     <N extends Number> SqmExpression<Double> avg(final Expression<N> p0);
    
     <N extends Number> SqmExpression<N> sum(final Expression<N> p0);
    
    SqmExpression<Long> sumAsLong(final Expression<Integer> p0);
    
    SqmExpression<Double> sumAsDouble(final Expression<Float> p0);
    
     <N extends Number> SqmExpression<N> max(final Expression<N> p0);
    
     <N extends Number> SqmExpression<N> min(final Expression<N> p0);
    
     <X extends Comparable<? super X>> SqmExpression<X> greatest(final Expression<X> p0);
    
     <X extends Comparable<? super X>> SqmExpression<X> least(final Expression<X> p0);
    
    SqmExpression<Long> count(final Expression<?> p0);
    
    SqmExpression<Long> countDistinct(final Expression<?> p0);
    
    SqmExpression<Long> count();
    
     <N extends Number> SqmExpression<N> neg(final Expression<N> p0);
    
     <N extends Number> SqmExpression<N> sum(final Expression<? extends N> p0, final Expression<? extends N> p1);
    
     <N extends Number> SqmExpression<N> sum(final Expression<? extends N> p0, final N p1);
    
     <N extends Number> SqmExpression<N> sum(final N p0, final Expression<? extends N> p1);
    
     <N extends Number> SqmExpression<N> prod(final Expression<? extends N> p0, final Expression<? extends N> p1);
    
     <N extends Number> SqmExpression<N> prod(final Expression<? extends N> p0, final N p1);
    
     <N extends Number> SqmExpression<N> prod(final N p0, final Expression<? extends N> p1);
    
     <N extends Number> SqmExpression<N> diff(final Expression<? extends N> p0, final Expression<? extends N> p1);
    
     <N extends Number> SqmExpression<N> diff(final Expression<? extends N> p0, final N p1);
    
     <N extends Number> SqmExpression<N> diff(final N p0, final Expression<? extends N> p1);
    
    SqmExpression<Number> quot(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    SqmExpression<Number> quot(final Expression<? extends Number> p0, final Number p1);
    
    SqmExpression<Number> quot(final Number p0, final Expression<? extends Number> p1);
    
    SqmExpression<Integer> mod(final Expression<Integer> p0, final Expression<Integer> p1);
    
    SqmExpression<Integer> mod(final Expression<Integer> p0, final Integer p1);
    
    SqmExpression<Integer> mod(final Integer p0, final Expression<Integer> p1);
    
    SqmExpression<Double> sqrt(final Expression<? extends Number> p0);
    
    SqmExpression<Long> toLong(final Expression<? extends Number> p0);
    
    SqmExpression<Integer> toInteger(final Expression<? extends Number> p0);
    
    SqmExpression<Float> toFloat(final Expression<? extends Number> p0);
    
    SqmExpression<Double> toDouble(final Expression<? extends Number> p0);
    
    SqmExpression<BigDecimal> toBigDecimal(final Expression<? extends Number> p0);
    
    SqmExpression<BigInteger> toBigInteger(final Expression<? extends Number> p0);
    
    SqmExpression<String> toString(final Expression<Character> p0);
    
     <T> SqmExpression<T> literal(final T p0);
    
     <T> List<? extends SqmExpression<T>> literals(final T[] p0);
    
     <T> List<? extends SqmExpression<T>> literals(final List<T> p0);
    
     <T> SqmExpression<T> nullLiteral(final Class<T> p0);
    
     <T> JpaParameterExpression<T> parameter(final Class<T> p0);
    
     <T> JpaParameterExpression<T> parameter(final Class<T> p0, final String p1);
    
    SqmExpression<String> concat(final Expression<String> p0, final Expression<String> p1);
    
    SqmExpression<String> concat(final Expression<String> p0, final String p1);
    
    SqmExpression<String> concat(final String p0, final Expression<String> p1);
    
    SqmExpression<String> concat(final String p0, final String p1);
    
    SqmFunction<String> substring(final Expression<String> p0, final Expression<Integer> p1);
    
    SqmFunction<String> substring(final Expression<String> p0, final int p1);
    
    SqmFunction<String> substring(final Expression<String> p0, final Expression<Integer> p1, final Expression<Integer> p2);
    
    SqmFunction<String> substring(final Expression<String> p0, final int p1, final int p2);
    
    SqmFunction<String> trim(final Expression<String> p0);
    
    SqmFunction<String> trim(final CriteriaBuilder.Trimspec p0, final Expression<String> p1);
    
    SqmFunction<String> trim(final Expression<Character> p0, final Expression<String> p1);
    
    SqmFunction<String> trim(final CriteriaBuilder.Trimspec p0, final Expression<Character> p1, final Expression<String> p2);
    
    SqmFunction<String> trim(final char p0, final Expression<String> p1);
    
    SqmFunction<String> trim(final CriteriaBuilder.Trimspec p0, final char p1, final Expression<String> p2);
    
    SqmFunction<String> lower(final Expression<String> p0);
    
    SqmFunction<String> upper(final Expression<String> p0);
    
    SqmFunction<Integer> length(final Expression<String> p0);
    
    SqmFunction<Integer> locate(final Expression<String> p0, final Expression<String> p1);
    
    SqmFunction<Integer> locate(final Expression<String> p0, final String p1);
    
    SqmFunction<Integer> locate(final Expression<String> p0, final Expression<String> p1, final Expression<Integer> p2);
    
    SqmFunction<Integer> locate(final Expression<String> p0, final String p1, final int p2);
    
    SqmFunction<Date> currentDate();
    
    SqmFunction<Timestamp> currentTimestamp();
    
    SqmFunction<Time> currentTime();
    
    SqmFunction<Instant> currentInstant();
    
     <T> SqmFunction<T> function(final String p0, final Class<T> p1, final Expression<?>[] p2);
    
     <Y> SqmModifiedSubQueryExpression<Y> all(final Subquery<Y> p0);
    
     <Y> SqmModifiedSubQueryExpression<Y> some(final Subquery<Y> p0);
    
     <Y> SqmModifiedSubQueryExpression<Y> any(final Subquery<Y> p0);
    
     <K, M extends Map<K, ?>> SqmExpression<Set<K>> keys(final M p0);
    
     <K, L extends List<?>> SqmExpression<Set<K>> indexes(final L p0);
    
     <V, M extends Map<?, V>> Expression<Collection<V>> values(final M p0);
    
     <C extends Collection<?>> SqmExpression<Integer> size(final Expression<C> p0);
    
     <C extends Collection<?>> SqmExpression<Integer> size(final C p0);
    
     <T> JpaCoalesce<T> coalesce();
    
     <Y> JpaCoalesce<Y> coalesce(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y> JpaCoalesce<Y> coalesce(final Expression<? extends Y> p0, final Y p1);
    
     <Y> SqmExpression<Y> nullif(final Expression<Y> p0, final Expression<?> p1);
    
     <Y> SqmExpression<Y> nullif(final Expression<Y> p0, final Y p1);
    
     <C, R> JpaSimpleCase<C, R> selectCase(final Expression<? extends C> p0);
    
     <R> JpaSearchedCase<R> selectCase();
    
    SqmPredicate and(final Expression<Boolean> p0, final Expression<Boolean> p1);
    
    SqmPredicate and(final Predicate... p0);
    
    SqmPredicate or(final Expression<Boolean> p0, final Expression<Boolean> p1);
    
    SqmPredicate or(final Predicate... p0);
    
    SqmPredicate not(final Expression<Boolean> p0);
    
    SqmPredicate conjunction();
    
    SqmPredicate disjunction();
    
    SqmPredicate isTrue(final Expression<Boolean> p0);
    
    SqmPredicate isFalse(final Expression<Boolean> p0);
    
    SqmPredicate isNull(final Expression<?> p0);
    
    SqmPredicate isNotNull(final Expression<?> p0);
    
    SqmPredicate equal(final Expression<?> p0, final Expression<?> p1);
    
    SqmPredicate equal(final Expression<?> p0, final Object p1);
    
    SqmPredicate notEqual(final Expression<?> p0, final Expression<?> p1);
    
    SqmPredicate notEqual(final Expression<?> p0, final Object p1);
    
    SqmPredicate distinctFrom(final Expression<?> p0, final Expression<?> p1);
    
    SqmPredicate distinctFrom(final Expression<?> p0, final Object p1);
    
    SqmPredicate notDistinctFrom(final Expression<?> p0, final Expression<?> p1);
    
    SqmPredicate notDistinctFrom(final Expression<?> p0, final Object p1);
    
     <Y extends Comparable<? super Y>> SqmPredicate greaterThan(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> SqmPredicate greaterThan(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> SqmPredicate greaterThanOrEqualTo(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> SqmPredicate greaterThanOrEqualTo(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> SqmPredicate lessThan(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> SqmPredicate lessThan(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> SqmPredicate lessThanOrEqualTo(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> SqmPredicate lessThanOrEqualTo(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> SqmPredicate between(final Expression<? extends Y> p0, final Expression<? extends Y> p1, final Expression<? extends Y> p2);
    
     <Y extends Comparable<? super Y>> SqmPredicate between(final Expression<? extends Y> p0, final Y p1, final Y p2);
    
    SqmPredicate gt(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    SqmPredicate gt(final Expression<? extends Number> p0, final Number p1);
    
    SqmPredicate ge(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    SqmPredicate ge(final Expression<? extends Number> p0, final Number p1);
    
    SqmPredicate lt(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    SqmPredicate lt(final Expression<? extends Number> p0, final Number p1);
    
    SqmPredicate le(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    SqmPredicate le(final Expression<? extends Number> p0, final Number p1);
    
     <C extends Collection<?>> SqmPredicate isEmpty(final Expression<C> p0);
    
     <C extends Collection<?>> SqmPredicate isNotEmpty(final Expression<C> p0);
    
     <E, C extends Collection<E>> SqmPredicate isMember(final Expression<E> p0, final Expression<C> p1);
    
     <E, C extends Collection<E>> SqmPredicate isMember(final E p0, final Expression<C> p1);
    
     <E, C extends Collection<E>> SqmPredicate isNotMember(final Expression<E> p0, final Expression<C> p1);
    
     <E, C extends Collection<E>> SqmPredicate isNotMember(final E p0, final Expression<C> p1);
    
    SqmPredicate like(final Expression<String> p0, final Expression<String> p1);
    
    SqmPredicate like(final Expression<String> p0, final String p1);
    
    SqmPredicate like(final Expression<String> p0, final Expression<String> p1, final Expression<Character> p2);
    
    SqmPredicate like(final Expression<String> p0, final Expression<String> p1, final char p2);
    
    SqmPredicate like(final Expression<String> p0, final String p1, final Expression<Character> p2);
    
    SqmPredicate like(final Expression<String> p0, final String p1, final char p2);
    
    SqmPredicate notLike(final Expression<String> p0, final Expression<String> p1);
    
    SqmPredicate notLike(final Expression<String> p0, final String p1);
    
    SqmPredicate notLike(final Expression<String> p0, final Expression<String> p1, final Expression<Character> p2);
    
    SqmPredicate notLike(final Expression<String> p0, final Expression<String> p1, final char p2);
    
    SqmPredicate notLike(final Expression<String> p0, final String p1, final Expression<Character> p2);
    
    SqmPredicate notLike(final Expression<String> p0, final String p1, final char p2);
    
     <T> SqmInPredicate<T> in(final Expression<? extends T> p0);
    
     <T> SqmInPredicate<T> in(final Expression<? extends T> p0, final Expression<? extends T>... p1);
    
     <T> SqmInPredicate<T> in(final Expression<? extends T> p0, final T... p1);
    
     <T> SqmInPredicate<T> in(final Expression<? extends T> p0, final Collection<T> p1);
    
     <T> SqmInPredicate<T> in(final Expression<? extends T> p0, final SqmSubQuery<T> p1);
    
    SqmPredicate exists(final Subquery<?> p0);
    
     <M extends Map<?, ?>> SqmPredicate isMapEmpty(final JpaExpression<M> p0);
    
     <M extends Map<?, ?>> SqmPredicate isMapNotEmpty(final JpaExpression<M> p0);
    
     <M extends Map<?, ?>> SqmExpression<Integer> mapSize(final JpaExpression<M> p0);
    
     <M extends Map<?, ?>> SqmExpression<Integer> mapSize(final M p0);
    
    SqmSortSpecification sort(final JpaExpression<?> p0, final SortDirection p1, final NullPrecedence p2);
    
    SqmSortSpecification sort(final JpaExpression<?> p0, final SortDirection p1, final NullPrecedence p2, final boolean p3);
    
    SqmSortSpecification sort(final JpaExpression<?> p0, final SortDirection p1);
    
    SqmSortSpecification sort(final JpaExpression<?> p0);
    
    SqmSortSpecification asc(final Expression<?> p0);
    
    SqmSortSpecification desc(final Expression<?> p0);
    
    BasicType<Boolean> getBooleanType();
    
    BasicType<Integer> getIntegerType();
    
    BasicType<Long> getLongType();
    
    BasicType<Character> getCharacterType();
    
    SessionFactoryImplementor getSessionFactory();
}
