// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CompoundSelection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ParameterExpression;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import java.util.Collection;
import java.util.Set;
import java.util.Map;
import java.time.Instant;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import java.math.BigInteger;
import java.math.BigDecimal;
import java.time.temporal.Temporal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.MapJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ListJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.SetJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CollectionJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;

@Incubating
public interface HibernateCriteriaBuilder extends CriteriaBuilder
{
     <X, T> JpaExpression<X> cast(final JpaExpression<T> p0, final Class<X> p1);
    
    JpaPredicate wrap(final Expression<Boolean> p0);
    
    JpaPredicate wrap(final Expression<Boolean>... p0);
    
     <T extends HibernateCriteriaBuilder> T unwrap(final Class<T> p0);
    
    JpaCriteriaQuery<Object> createQuery();
    
     <T> JpaCriteriaQuery<T> createQuery(final Class<T> p0);
    
    JpaCriteriaQuery<Tuple> createTupleQuery();
    
     <T> JpaCriteriaUpdate<T> createCriteriaUpdate(final Class<T> p0);
    
     <T> JpaCriteriaDelete<T> createCriteriaDelete(final Class<T> p0);
    
     <T> JpaCriteriaInsertValues<T> createCriteriaInsertValues(final Class<T> p0);
    
     <T> JpaCriteriaInsertSelect<T> createCriteriaInsertSelect(final Class<T> p0);
    
    @Incubating
    JpaValues values(final Expression<?>... p0);
    
    @Incubating
    JpaValues values(final List<? extends Expression<?>> p0);
    
     <T> JpaCriteriaQuery<T> createQuery(final String p0, final Class<T> p1);
    
    default <T> JpaCriteriaQuery<T> unionAll(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.union(true, query1, queries);
    }
    
    default <T> JpaCriteriaQuery<T> union(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.union(false, query1, queries);
    }
    
     <T> JpaCriteriaQuery<T> union(final boolean p0, final CriteriaQuery<? extends T> p1, final CriteriaQuery<?>... p2);
    
    default <T> JpaCriteriaQuery<T> intersectAll(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.intersect(true, query1, queries);
    }
    
    default <T> JpaCriteriaQuery<T> intersect(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.intersect(false, query1, queries);
    }
    
     <T> JpaCriteriaQuery<T> intersect(final boolean p0, final CriteriaQuery<? extends T> p1, final CriteriaQuery<?>... p2);
    
    default <T> JpaCriteriaQuery<T> exceptAll(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.except(true, query1, queries);
    }
    
    default <T> JpaCriteriaQuery<T> except(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.except(false, query1, queries);
    }
    
     <T> JpaCriteriaQuery<T> except(final boolean p0, final CriteriaQuery<? extends T> p1, final CriteriaQuery<?>... p2);
    
    default <T> JpaSubQuery<T> unionAll(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.union(true, query1, queries);
    }
    
    default <T> JpaSubQuery<T> union(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.union(false, query1, queries);
    }
    
     <T> JpaSubQuery<T> union(final boolean p0, final Subquery<? extends T> p1, final Subquery<?>... p2);
    
    default <T> JpaSubQuery<T> intersectAll(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.intersect(true, query1, queries);
    }
    
    default <T> JpaSubQuery<T> intersect(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.intersect(false, query1, queries);
    }
    
     <T> JpaSubQuery<T> intersect(final boolean p0, final Subquery<? extends T> p1, final Subquery<?>... p2);
    
    default <T> JpaSubQuery<T> exceptAll(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.except(true, query1, queries);
    }
    
    default <T> JpaSubQuery<T> except(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.except(false, query1, queries);
    }
    
     <T> JpaSubQuery<T> except(final boolean p0, final Subquery<? extends T> p1, final Subquery<?>... p2);
    
    JpaExpression<Integer> sign(final Expression<? extends Number> p0);
    
     <N extends Number> JpaExpression<N> ceiling(final Expression<N> p0);
    
     <N extends Number> JpaExpression<N> floor(final Expression<N> p0);
    
    JpaExpression<Double> exp(final Expression<? extends Number> p0);
    
    JpaExpression<Double> ln(final Expression<? extends Number> p0);
    
    JpaExpression<Double> power(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    JpaExpression<Double> power(final Expression<? extends Number> p0, final Number p1);
    
     <T extends Number> JpaExpression<T> round(final Expression<T> p0, final Integer p1);
    
     <T extends Number> JpaExpression<T> truncate(final Expression<T> p0, final Integer p1);
    
    JpaExpression<LocalDate> localDate();
    
    JpaExpression<LocalDateTime> localDateTime();
    
    JpaExpression<LocalTime> localTime();
    
     <P, F> JpaExpression<F> fk(final Path<P> p0);
    
     <X, T extends X> JpaPath<T> treat(final Path<X> p0, final Class<T> p1);
    
     <X, T extends X> JpaRoot<T> treat(final Root<X> p0, final Class<T> p1);
    
     <X, T, V extends T> JpaJoin<X, V> treat(final Join<X, T> p0, final Class<V> p1);
    
     <X, T, E extends T> JpaCollectionJoin<X, E> treat(final CollectionJoin<X, T> p0, final Class<E> p1);
    
     <X, T, E extends T> JpaSetJoin<X, E> treat(final SetJoin<X, T> p0, final Class<E> p1);
    
     <X, T, E extends T> JpaListJoin<X, E> treat(final ListJoin<X, T> p0, final Class<E> p1);
    
     <X, K, T, V extends T> JpaMapJoin<X, K, V> treat(final MapJoin<X, K, T> p0, final Class<V> p1);
    
     <Y> JpaCompoundSelection<Y> construct(final Class<Y> p0, final Selection<?>... p1);
    
     <Y> JpaCompoundSelection<Y> construct(final Class<Y> p0, final List<? extends JpaSelection<?>> p1);
    
    JpaCompoundSelection<Tuple> tuple(final Selection<?>... p0);
    
    JpaCompoundSelection<Tuple> tuple(final List<? extends JpaSelection<?>> p0);
    
    JpaCompoundSelection<Object[]> array(final Selection<?>... p0);
    
    JpaCompoundSelection<Object[]> array(final List<? extends JpaSelection<?>> p0);
    
     <Y> JpaCompoundSelection<Y> array(final Class<Y> p0, final Selection<?>... p1);
    
     <Y> JpaCompoundSelection<Y> array(final Class<Y> p0, final List<? extends JpaSelection<?>> p1);
    
     <N extends Number> JpaExpression<Double> avg(final Expression<N> p0);
    
     <N extends Number> JpaExpression<N> sum(final Expression<N> p0);
    
    JpaExpression<Long> sumAsLong(final Expression<Integer> p0);
    
    JpaExpression<Double> sumAsDouble(final Expression<Float> p0);
    
     <N extends Number> JpaExpression<N> max(final Expression<N> p0);
    
     <N extends Number> JpaExpression<N> min(final Expression<N> p0);
    
     <X extends Comparable<? super X>> JpaExpression<X> greatest(final Expression<X> p0);
    
     <X extends Comparable<? super X>> JpaExpression<X> least(final Expression<X> p0);
    
    JpaExpression<Long> count(final Expression<?> p0);
    
    JpaExpression<Long> countDistinct(final Expression<?> p0);
    
    JpaExpression<Long> count();
    
     <N extends Number> JpaExpression<N> neg(final Expression<N> p0);
    
     <N extends Number> JpaExpression<N> abs(final Expression<N> p0);
    
     <N extends Number> JpaExpression<N> sum(final Expression<? extends N> p0, final Expression<? extends N> p1);
    
     <N extends Number> JpaExpression<N> sum(final Expression<? extends N> p0, final N p1);
    
     <N extends Number> JpaExpression<N> sum(final N p0, final Expression<? extends N> p1);
    
     <N extends Number> JpaExpression<N> prod(final Expression<? extends N> p0, final Expression<? extends N> p1);
    
     <N extends Number> JpaExpression<N> prod(final Expression<? extends N> p0, final N p1);
    
     <N extends Number> JpaExpression<N> prod(final N p0, final Expression<? extends N> p1);
    
     <N extends Number> JpaExpression<N> diff(final Expression<? extends N> p0, final Expression<? extends N> p1);
    
     <N extends Number> JpaExpression<N> diff(final Expression<? extends N> p0, final N p1);
    
     <N extends Number> JpaExpression<N> diff(final N p0, final Expression<? extends N> p1);
    
    JpaExpression<Number> quot(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    JpaExpression<Number> quot(final Expression<? extends Number> p0, final Number p1);
    
    JpaExpression<Number> quot(final Number p0, final Expression<? extends Number> p1);
    
    JpaExpression<Integer> mod(final Expression<Integer> p0, final Expression<Integer> p1);
    
    JpaExpression<Integer> mod(final Expression<Integer> p0, final Integer p1);
    
    JpaExpression<Integer> mod(final Integer p0, final Expression<Integer> p1);
    
    JpaExpression<Double> sqrt(final Expression<? extends Number> p0);
    
    JpaExpression<Duration> durationSum(final Expression<Duration> p0, final Expression<Duration> p1);
    
    JpaExpression<Duration> durationSum(final Expression<Duration> p0, final Duration p1);
    
    JpaExpression<Duration> durationDiff(final Expression<Duration> p0, final Expression<Duration> p1);
    
    JpaExpression<Duration> durationDiff(final Expression<Duration> p0, final Duration p1);
    
    JpaExpression<Duration> durationScaled(final Expression<? extends Number> p0, final Expression<Duration> p1);
    
    JpaExpression<Duration> durationScaled(final Number p0, final Expression<Duration> p1);
    
    JpaExpression<Duration> durationScaled(final Expression<? extends Number> p0, final Duration p1);
    
    @Incubating
    JpaExpression<Duration> duration(final long p0, final TemporalUnit p1);
    
    @Incubating
    JpaExpression<Long> durationByUnit(final TemporalUnit p0, final Expression<Duration> p1);
    
     <T extends Temporal> JpaExpression<Duration> durationBetween(final Expression<T> p0, final Expression<T> p1);
    
     <T extends Temporal> JpaExpression<Duration> durationBetween(final Expression<T> p0, final T p1);
    
     <T extends Temporal> JpaExpression<T> addDuration(final Expression<T> p0, final Expression<Duration> p1);
    
     <T extends Temporal> JpaExpression<T> addDuration(final Expression<T> p0, final Duration p1);
    
     <T extends Temporal> JpaExpression<T> addDuration(final T p0, final Expression<Duration> p1);
    
     <T extends Temporal> JpaExpression<T> subtractDuration(final Expression<T> p0, final Expression<Duration> p1);
    
     <T extends Temporal> JpaExpression<T> subtractDuration(final Expression<T> p0, final Duration p1);
    
     <T extends Temporal> JpaExpression<T> subtractDuration(final T p0, final Expression<Duration> p1);
    
    JpaExpression<Long> toLong(final Expression<? extends Number> p0);
    
    JpaExpression<Integer> toInteger(final Expression<? extends Number> p0);
    
    JpaExpression<Float> toFloat(final Expression<? extends Number> p0);
    
    JpaExpression<Double> toDouble(final Expression<? extends Number> p0);
    
    JpaExpression<BigDecimal> toBigDecimal(final Expression<? extends Number> p0);
    
    JpaExpression<BigInteger> toBigInteger(final Expression<? extends Number> p0);
    
    JpaExpression<String> toString(final Expression<Character> p0);
    
     <T> JpaExpression<T> literal(final T p0);
    
     <T> List<? extends JpaExpression<T>> literals(final T... p0);
    
     <T> List<? extends JpaExpression<T>> literals(final List<T> p0);
    
     <T> JpaExpression<T> nullLiteral(final Class<T> p0);
    
     <T> JpaParameterExpression<T> parameter(final Class<T> p0);
    
     <T> JpaParameterExpression<T> parameter(final Class<T> p0, final String p1);
    
    JpaExpression<String> concat(final Expression<String> p0, final Expression<String> p1);
    
    JpaExpression<String> concat(final Expression<String> p0, final String p1);
    
    JpaExpression<String> concat(final String p0, final Expression<String> p1);
    
    JpaExpression<String> concat(final String p0, final String p1);
    
    JpaFunction<String> substring(final Expression<String> p0, final Expression<Integer> p1);
    
    JpaFunction<String> substring(final Expression<String> p0, final int p1);
    
    JpaFunction<String> substring(final Expression<String> p0, final Expression<Integer> p1, final Expression<Integer> p2);
    
    JpaFunction<String> substring(final Expression<String> p0, final int p1, final int p2);
    
    JpaFunction<String> trim(final Expression<String> p0);
    
    JpaFunction<String> trim(final Trimspec p0, final Expression<String> p1);
    
    JpaFunction<String> trim(final Expression<Character> p0, final Expression<String> p1);
    
    JpaFunction<String> trim(final Trimspec p0, final Expression<Character> p1, final Expression<String> p2);
    
    JpaFunction<String> trim(final char p0, final Expression<String> p1);
    
    JpaFunction<String> trim(final Trimspec p0, final char p1, final Expression<String> p2);
    
    JpaFunction<String> lower(final Expression<String> p0);
    
    JpaFunction<String> upper(final Expression<String> p0);
    
    JpaFunction<Integer> length(final Expression<String> p0);
    
    JpaFunction<Integer> locate(final Expression<String> p0, final Expression<String> p1);
    
    JpaFunction<Integer> locate(final Expression<String> p0, final String p1);
    
    JpaFunction<Integer> locate(final Expression<String> p0, final Expression<String> p1, final Expression<Integer> p2);
    
    JpaFunction<Integer> locate(final Expression<String> p0, final String p1, final int p2);
    
    JpaFunction<Date> currentDate();
    
    JpaFunction<Time> currentTime();
    
    JpaFunction<Timestamp> currentTimestamp();
    
    JpaFunction<Instant> currentInstant();
    
     <T> JpaFunction<T> function(final String p0, final Class<T> p1, final Expression<?>... p2);
    
     <Y> JpaExpression<Y> all(final Subquery<Y> p0);
    
     <Y> JpaExpression<Y> some(final Subquery<Y> p0);
    
     <Y> JpaExpression<Y> any(final Subquery<Y> p0);
    
     <K, M extends Map<K, ?>> JpaExpression<Set<K>> keys(final M p0);
    
     <K, L extends List<?>> JpaExpression<Set<K>> indexes(final L p0);
    
     <T> JpaExpression<T> value(final T p0);
    
     <V, M extends Map<?, V>> Expression<Collection<V>> values(final M p0);
    
     <C extends Collection<?>> JpaExpression<Integer> size(final Expression<C> p0);
    
     <C extends Collection<?>> JpaExpression<Integer> size(final C p0);
    
     <T> JpaCoalesce<T> coalesce();
    
     <Y> JpaCoalesce<Y> coalesce(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y> JpaCoalesce<Y> coalesce(final Expression<? extends Y> p0, final Y p1);
    
     <Y> JpaExpression<Y> nullif(final Expression<Y> p0, final Expression<?> p1);
    
     <Y> JpaExpression<Y> nullif(final Expression<Y> p0, final Y p1);
    
     <C, R> JpaSimpleCase<C, R> selectCase(final Expression<? extends C> p0);
    
     <R> JpaSearchedCase<R> selectCase();
    
    JpaPredicate and(final Expression<Boolean> p0, final Expression<Boolean> p1);
    
    JpaPredicate and(final Predicate... p0);
    
    JpaPredicate or(final Expression<Boolean> p0, final Expression<Boolean> p1);
    
    JpaPredicate or(final Predicate... p0);
    
    JpaPredicate not(final Expression<Boolean> p0);
    
    JpaPredicate conjunction();
    
    JpaPredicate disjunction();
    
    JpaPredicate isTrue(final Expression<Boolean> p0);
    
    JpaPredicate isFalse(final Expression<Boolean> p0);
    
    JpaPredicate isNull(final Expression<?> p0);
    
    JpaPredicate isNotNull(final Expression<?> p0);
    
    JpaPredicate equal(final Expression<?> p0, final Expression<?> p1);
    
    JpaPredicate equal(final Expression<?> p0, final Object p1);
    
    JpaPredicate notEqual(final Expression<?> p0, final Expression<?> p1);
    
    JpaPredicate notEqual(final Expression<?> p0, final Object p1);
    
    JpaPredicate distinctFrom(final Expression<?> p0, final Expression<?> p1);
    
    JpaPredicate distinctFrom(final Expression<?> p0, final Object p1);
    
    JpaPredicate notDistinctFrom(final Expression<?> p0, final Expression<?> p1);
    
    JpaPredicate notDistinctFrom(final Expression<?> p0, final Object p1);
    
     <Y extends Comparable<? super Y>> JpaPredicate greaterThan(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> JpaPredicate greaterThan(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> JpaPredicate greaterThanOrEqualTo(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> JpaPredicate greaterThanOrEqualTo(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> JpaPredicate lessThan(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> JpaPredicate lessThan(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> JpaPredicate lessThanOrEqualTo(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> JpaPredicate lessThanOrEqualTo(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> JpaPredicate between(final Expression<? extends Y> p0, final Expression<? extends Y> p1, final Expression<? extends Y> p2);
    
     <Y extends Comparable<? super Y>> JpaPredicate between(final Expression<? extends Y> p0, final Y p1, final Y p2);
    
    JpaPredicate gt(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    JpaPredicate gt(final Expression<? extends Number> p0, final Number p1);
    
    JpaPredicate ge(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    JpaPredicate ge(final Expression<? extends Number> p0, final Number p1);
    
    JpaPredicate lt(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    JpaPredicate lt(final Expression<? extends Number> p0, final Number p1);
    
    JpaPredicate le(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    JpaPredicate le(final Expression<? extends Number> p0, final Number p1);
    
     <C extends Collection<?>> JpaPredicate isEmpty(final Expression<C> p0);
    
     <C extends Collection<?>> JpaPredicate isNotEmpty(final Expression<C> p0);
    
     <E, C extends Collection<E>> JpaPredicate isMember(final Expression<E> p0, final Expression<C> p1);
    
     <E, C extends Collection<E>> JpaPredicate isMember(final E p0, final Expression<C> p1);
    
     <E, C extends Collection<E>> JpaPredicate isNotMember(final Expression<E> p0, final Expression<C> p1);
    
     <E, C extends Collection<E>> JpaPredicate isNotMember(final E p0, final Expression<C> p1);
    
    JpaPredicate like(final Expression<String> p0, final Expression<String> p1);
    
    JpaPredicate like(final Expression<String> p0, final String p1);
    
    JpaPredicate like(final Expression<String> p0, final Expression<String> p1, final Expression<Character> p2);
    
    JpaPredicate like(final Expression<String> p0, final Expression<String> p1, final char p2);
    
    JpaPredicate like(final Expression<String> p0, final String p1, final Expression<Character> p2);
    
    JpaPredicate like(final Expression<String> p0, final String p1, final char p2);
    
    JpaPredicate ilike(final Expression<String> p0, final Expression<String> p1);
    
    JpaPredicate ilike(final Expression<String> p0, final String p1);
    
    JpaPredicate ilike(final Expression<String> p0, final Expression<String> p1, final Expression<Character> p2);
    
    JpaPredicate ilike(final Expression<String> p0, final Expression<String> p1, final char p2);
    
    JpaPredicate ilike(final Expression<String> p0, final String p1, final Expression<Character> p2);
    
    JpaPredicate ilike(final Expression<String> p0, final String p1, final char p2);
    
    JpaPredicate notLike(final Expression<String> p0, final Expression<String> p1);
    
    JpaPredicate notLike(final Expression<String> p0, final String p1);
    
    JpaPredicate notLike(final Expression<String> p0, final Expression<String> p1, final Expression<Character> p2);
    
    JpaPredicate notLike(final Expression<String> p0, final Expression<String> p1, final char p2);
    
    JpaPredicate notLike(final Expression<String> p0, final String p1, final Expression<Character> p2);
    
    JpaPredicate notLike(final Expression<String> p0, final String p1, final char p2);
    
    JpaPredicate notIlike(final Expression<String> p0, final Expression<String> p1);
    
    JpaPredicate notIlike(final Expression<String> p0, final String p1);
    
    JpaPredicate notIlike(final Expression<String> p0, final Expression<String> p1, final Expression<Character> p2);
    
    JpaPredicate notIlike(final Expression<String> p0, final Expression<String> p1, final char p2);
    
    JpaPredicate notIlike(final Expression<String> p0, final String p1, final Expression<Character> p2);
    
    JpaPredicate notIlike(final Expression<String> p0, final String p1, final char p2);
    
     <T> JpaInPredicate<T> in(final Expression<? extends T> p0);
    
     <T> JpaInPredicate<T> in(final Expression<? extends T> p0, final Expression<? extends T>... p1);
    
     <T> JpaInPredicate<T> in(final Expression<? extends T> p0, final T... p1);
    
     <T> JpaInPredicate<T> in(final Expression<? extends T> p0, final Collection<T> p1);
    
    JpaPredicate exists(final Subquery<?> p0);
    
     <M extends Map<?, ?>> JpaPredicate isMapEmpty(final JpaExpression<M> p0);
    
     <M extends Map<?, ?>> JpaPredicate isMapNotEmpty(final JpaExpression<M> p0);
    
     <M extends Map<?, ?>> JpaExpression<Integer> mapSize(final JpaExpression<M> p0);
    
     <M extends Map<?, ?>> JpaExpression<Integer> mapSize(final M p0);
    
    JpaOrder sort(final JpaExpression<?> p0, final SortDirection p1, final NullPrecedence p2, final boolean p3);
    
    JpaOrder sort(final JpaExpression<?> p0, final SortDirection p1, final NullPrecedence p2);
    
    JpaOrder sort(final JpaExpression<?> p0, final SortDirection p1);
    
    JpaOrder sort(final JpaExpression<?> p0);
    
    JpaOrder asc(final Expression<?> p0);
    
    JpaOrder desc(final Expression<?> p0);
    
    JpaOrder asc(final Expression<?> p0, final boolean p1);
    
    JpaOrder desc(final Expression<?> p0, final boolean p1);
    
    @Incubating
    JpaSearchOrder search(final JpaCteCriteriaAttribute p0, final SortDirection p1, final NullPrecedence p2);
    
    @Incubating
    JpaSearchOrder search(final JpaCteCriteriaAttribute p0, final SortDirection p1);
    
    @Incubating
    JpaSearchOrder search(final JpaCteCriteriaAttribute p0);
    
    @Incubating
    JpaSearchOrder asc(final JpaCteCriteriaAttribute p0);
    
    @Incubating
    JpaSearchOrder desc(final JpaCteCriteriaAttribute p0);
    
    @Incubating
    JpaSearchOrder asc(final JpaCteCriteriaAttribute p0, final boolean p1);
    
    @Incubating
    JpaSearchOrder desc(final JpaCteCriteriaAttribute p0, final boolean p1);
    
    @Incubating
     <T> JpaExpression<T> sql(final String p0, final Class<T> p1, final Expression<?>... p2);
    
    @Incubating
    JpaFunction<String> format(final Expression<? extends TemporalAccessor> p0, final String p1);
    
    @Incubating
    JpaFunction<Integer> year(final Expression<? extends TemporalAccessor> p0);
    
    @Incubating
    JpaFunction<Integer> month(final Expression<? extends TemporalAccessor> p0);
    
    @Incubating
    JpaFunction<Integer> day(final Expression<? extends TemporalAccessor> p0);
    
    @Incubating
    JpaFunction<Integer> hour(final Expression<? extends TemporalAccessor> p0);
    
    @Incubating
    JpaFunction<Integer> minute(final Expression<? extends TemporalAccessor> p0);
    
    @Incubating
    JpaFunction<Float> second(final Expression<? extends TemporalAccessor> p0);
    
    @Incubating
     <T extends TemporalAccessor> JpaFunction<T> truncate(final Expression<T> p0, final TemporalUnit p1);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final String p1, final int p2);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final Expression<String> p1, final int p2);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final String p1, final Expression<Integer> p2);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final Expression<String> p1, final Expression<Integer> p2);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final String p1, final int p2, final int p3);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final Expression<String> p1, final int p2, final int p3);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final String p1, final Expression<Integer> p2, final int p3);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final Expression<String> p1, final Expression<Integer> p2, final int p3);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final String p1, final int p2, final Expression<Integer> p3);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final Expression<String> p1, final int p2, final Expression<Integer> p3);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final String p1, final Expression<Integer> p2, final Expression<Integer> p3);
    
    @Incubating
    JpaFunction<String> overlay(final Expression<String> p0, final Expression<String> p1, final Expression<Integer> p2, final Expression<Integer> p3);
    
    @Incubating
    JpaFunction<String> pad(final Expression<String> p0, final int p1);
    
    @Incubating
    JpaFunction<String> pad(final Trimspec p0, final Expression<String> p1, final int p2);
    
    @Incubating
    JpaFunction<String> pad(final Expression<String> p0, final Expression<Integer> p1);
    
    @Incubating
    JpaFunction<String> pad(final Trimspec p0, final Expression<String> p1, final Expression<Integer> p2);
    
    @Incubating
    JpaFunction<String> pad(final Expression<String> p0, final int p1, final char p2);
    
    @Incubating
    JpaFunction<String> pad(final Trimspec p0, final Expression<String> p1, final int p2, final char p3);
    
    @Incubating
    JpaFunction<String> pad(final Expression<String> p0, final Expression<Integer> p1, final char p2);
    
    @Incubating
    JpaFunction<String> pad(final Trimspec p0, final Expression<String> p1, final Expression<Integer> p2, final char p3);
    
    @Incubating
    JpaFunction<String> pad(final Expression<String> p0, final int p1, final Expression<Character> p2);
    
    @Incubating
    JpaFunction<String> pad(final Trimspec p0, final Expression<String> p1, final int p2, final Expression<Character> p3);
    
    @Incubating
    JpaFunction<String> pad(final Expression<String> p0, final Expression<Integer> p1, final Expression<Character> p2);
    
    @Incubating
    JpaFunction<String> pad(final Trimspec p0, final Expression<String> p1, final Expression<Integer> p2, final Expression<Character> p3);
    
    JpaFunction<String> repeat(final Expression<String> p0, final Expression<Integer> p1);
    
    JpaFunction<String> repeat(final Expression<String> p0, final int p1);
    
    JpaFunction<String> repeat(final String p0, final Expression<Integer> p1);
    
    @Incubating
    JpaFunction<String> left(final Expression<String> p0, final int p1);
    
    @Incubating
    JpaFunction<String> left(final Expression<String> p0, final Expression<Integer> p1);
    
    @Incubating
    JpaFunction<String> right(final Expression<String> p0, final int p1);
    
    @Incubating
    JpaFunction<String> right(final Expression<String> p0, final Expression<Integer> p1);
    
    @Incubating
    JpaFunction<String> replace(final Expression<String> p0, final String p1, final String p2);
    
    @Incubating
    JpaFunction<String> replace(final Expression<String> p0, final String p1, final Expression<String> p2);
    
    @Incubating
    JpaFunction<String> replace(final Expression<String> p0, final Expression<String> p1, final String p2);
    
    @Incubating
    JpaFunction<String> replace(final Expression<String> p0, final Expression<String> p1, final Expression<String> p2);
    
    @Incubating
    JpaFunction<String> collate(final Expression<String> p0, final String p1);
    
    @Incubating
    JpaExpression<Double> log10(final Expression<? extends Number> p0);
    
    @Incubating
    JpaExpression<Double> log(final Number p0, final Expression<? extends Number> p1);
    
    @Incubating
    JpaExpression<Double> log(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    @Incubating
    JpaExpression<Double> pi();
    
    @Incubating
    JpaExpression<Double> sin(final Expression<? extends Number> p0);
    
    @Incubating
    JpaExpression<Double> cos(final Expression<? extends Number> p0);
    
    @Incubating
    JpaExpression<Double> tan(final Expression<? extends Number> p0);
    
    @Incubating
    JpaExpression<Double> asin(final Expression<? extends Number> p0);
    
    @Incubating
    JpaExpression<Double> acos(final Expression<? extends Number> p0);
    
    @Incubating
    JpaExpression<Double> atan(final Expression<? extends Number> p0);
    
    @Incubating
    JpaExpression<Double> atan2(final Number p0, final Expression<? extends Number> p1);
    
    @Incubating
    JpaExpression<Double> atan2(final Expression<? extends Number> p0, final Number p1);
    
    @Incubating
    JpaExpression<Double> atan2(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    @Incubating
    JpaExpression<Double> sinh(final Expression<? extends Number> p0);
    
    @Incubating
    JpaExpression<Double> cosh(final Expression<? extends Number> p0);
    
    @Incubating
    JpaExpression<Double> tanh(final Expression<? extends Number> p0);
    
    @Incubating
    JpaExpression<Double> degrees(final Expression<? extends Number> p0);
    
    @Incubating
    JpaExpression<Double> radians(final Expression<? extends Number> p0);
    
    @Incubating
    JpaWindow createWindow();
    
    @Incubating
    JpaWindowFrame frameUnboundedPreceding();
    
    @Incubating
    JpaWindowFrame frameBetweenPreceding(final int p0);
    
    @Incubating
    JpaWindowFrame frameBetweenPreceding(final Expression<?> p0);
    
    @Incubating
    JpaWindowFrame frameCurrentRow();
    
    @Incubating
    JpaWindowFrame frameBetweenFollowing(final int p0);
    
    @Incubating
    JpaWindowFrame frameBetweenFollowing(final Expression<?> p0);
    
    @Incubating
    JpaWindowFrame frameUnboundedFollowing();
    
    @Incubating
     <T> JpaExpression<T> windowFunction(final String p0, final Class<T> p1, final JpaWindow p2, final Expression<?>... p3);
    
    @Incubating
    JpaExpression<Long> rowNumber(final JpaWindow p0);
    
    @Incubating
     <T> JpaExpression<T> firstValue(final Expression<T> p0, final JpaWindow p1);
    
    @Incubating
     <T> JpaExpression<T> lastValue(final Expression<T> p0, final JpaWindow p1);
    
    @Incubating
     <T> JpaExpression<T> nthValue(final Expression<T> p0, final int p1, final JpaWindow p2);
    
    @Incubating
     <T> JpaExpression<T> nthValue(final Expression<T> p0, final Expression<Integer> p1, final JpaWindow p2);
    
    @Incubating
    JpaExpression<Long> rank(final JpaWindow p0);
    
    @Incubating
    JpaExpression<Long> denseRank(final JpaWindow p0);
    
    @Incubating
    JpaExpression<Double> percentRank(final JpaWindow p0);
    
    @Incubating
    JpaExpression<Double> cumeDist(final JpaWindow p0);
    
    @Incubating
     <T> JpaExpression<T> functionAggregate(final String p0, final Class<T> p1, final JpaPredicate p2, final Expression<?>... p3);
    
    @Incubating
     <T> JpaExpression<T> functionAggregate(final String p0, final Class<T> p1, final JpaWindow p2, final Expression<?>... p3);
    
    @Incubating
     <T> JpaExpression<T> functionAggregate(final String p0, final Class<T> p1, final JpaPredicate p2, final JpaWindow p3, final Expression<?>... p4);
    
    @Incubating
     <N extends Number> JpaExpression<Number> sum(final Expression<N> p0, final JpaPredicate p1);
    
    @Incubating
     <N extends Number> JpaExpression<Number> sum(final Expression<N> p0, final JpaWindow p1);
    
    @Incubating
     <N extends Number> JpaExpression<Number> sum(final Expression<N> p0, final JpaPredicate p1, final JpaWindow p2);
    
    @Incubating
     <N extends Number> JpaExpression<Double> avg(final Expression<N> p0, final JpaPredicate p1);
    
    @Incubating
     <N extends Number> JpaExpression<Double> avg(final Expression<N> p0, final JpaWindow p1);
    
    @Incubating
     <N extends Number> JpaExpression<Double> avg(final Expression<N> p0, final JpaPredicate p1, final JpaWindow p2);
    
    @Incubating
    JpaExpression<Long> count(final Expression<?> p0, final JpaPredicate p1);
    
    @Incubating
    JpaExpression<Long> count(final Expression<?> p0, final JpaWindow p1);
    
    @Incubating
    JpaExpression<Long> count(final Expression<?> p0, final JpaPredicate p1, final JpaWindow p2);
    
    @Incubating
     <T> JpaExpression<T> functionWithinGroup(final String p0, final Class<T> p1, final JpaOrder p2, final Expression<?>... p3);
    
    @Incubating
     <T> JpaExpression<T> functionWithinGroup(final String p0, final Class<T> p1, final JpaOrder p2, final JpaPredicate p3, final Expression<?>... p4);
    
    @Incubating
     <T> JpaExpression<T> functionWithinGroup(final String p0, final Class<T> p1, final JpaOrder p2, final JpaWindow p3, final Expression<?>... p4);
    
    @Incubating
     <T> JpaExpression<T> functionWithinGroup(final String p0, final Class<T> p1, final JpaOrder p2, final JpaPredicate p3, final JpaWindow p4, final Expression<?>... p5);
    
    @Incubating
    JpaExpression<String> listagg(final JpaOrder p0, final Expression<String> p1, final String p2);
    
    @Incubating
    JpaExpression<String> listagg(final JpaOrder p0, final Expression<String> p1, final Expression<String> p2);
    
    @Incubating
    JpaExpression<String> listagg(final JpaOrder p0, final JpaPredicate p1, final Expression<String> p2, final String p3);
    
    @Incubating
    JpaExpression<String> listagg(final JpaOrder p0, final JpaPredicate p1, final Expression<String> p2, final Expression<String> p3);
    
    @Incubating
    JpaExpression<String> listagg(final JpaOrder p0, final JpaWindow p1, final Expression<String> p2, final String p3);
    
    @Incubating
    JpaExpression<String> listagg(final JpaOrder p0, final JpaWindow p1, final Expression<String> p2, final Expression<String> p3);
    
    @Incubating
    JpaExpression<String> listagg(final JpaOrder p0, final JpaPredicate p1, final JpaWindow p2, final Expression<String> p3, final String p4);
    
    @Incubating
    JpaExpression<String> listagg(final JpaOrder p0, final JpaPredicate p1, final JpaWindow p2, final Expression<String> p3, final Expression<String> p4);
    
    @Incubating
     <T> JpaExpression<T> mode(final Expression<T> p0, final SortDirection p1, final NullPrecedence p2);
    
    @Incubating
     <T> JpaExpression<T> mode(final JpaPredicate p0, final Expression<T> p1, final SortDirection p2, final NullPrecedence p3);
    
    @Incubating
     <T> JpaExpression<T> mode(final JpaWindow p0, final Expression<T> p1, final SortDirection p2, final NullPrecedence p3);
    
    @Incubating
     <T> JpaExpression<T> mode(final JpaPredicate p0, final JpaWindow p1, final Expression<T> p2, final SortDirection p3, final NullPrecedence p4);
    
    @Incubating
     <T> JpaExpression<T> percentileCont(final Expression<? extends Number> p0, final Expression<T> p1, final SortDirection p2, final NullPrecedence p3);
    
    @Incubating
     <T> JpaExpression<T> percentileCont(final Expression<? extends Number> p0, final JpaPredicate p1, final Expression<T> p2, final SortDirection p3, final NullPrecedence p4);
    
    @Incubating
     <T> JpaExpression<T> percentileCont(final Expression<? extends Number> p0, final JpaWindow p1, final Expression<T> p2, final SortDirection p3, final NullPrecedence p4);
    
    @Incubating
     <T> JpaExpression<T> percentileCont(final Expression<? extends Number> p0, final JpaPredicate p1, final JpaWindow p2, final Expression<T> p3, final SortDirection p4, final NullPrecedence p5);
    
    @Incubating
     <T> JpaExpression<T> percentileDisc(final Expression<? extends Number> p0, final Expression<T> p1, final SortDirection p2, final NullPrecedence p3);
    
    @Incubating
     <T> JpaExpression<T> percentileDisc(final Expression<? extends Number> p0, final JpaPredicate p1, final Expression<T> p2, final SortDirection p3, final NullPrecedence p4);
    
    @Incubating
     <T> JpaExpression<T> percentileDisc(final Expression<? extends Number> p0, final JpaWindow p1, final Expression<T> p2, final SortDirection p3, final NullPrecedence p4);
    
    @Incubating
     <T> JpaExpression<T> percentileDisc(final Expression<? extends Number> p0, final JpaPredicate p1, final JpaWindow p2, final Expression<T> p3, final SortDirection p4, final NullPrecedence p5);
    
    @Incubating
    JpaExpression<Long> rank(final JpaOrder p0, final Expression<?>... p1);
    
    @Incubating
    JpaExpression<Long> rank(final JpaOrder p0, final JpaPredicate p1, final Expression<?>... p2);
    
    @Incubating
    JpaExpression<Long> rank(final JpaOrder p0, final JpaWindow p1, final Expression<?>... p2);
    
    @Incubating
    JpaExpression<Long> rank(final JpaOrder p0, final JpaPredicate p1, final JpaWindow p2, final Expression<?>... p3);
    
    @Incubating
    JpaExpression<Double> percentRank(final JpaOrder p0, final Expression<?>... p1);
    
    @Incubating
    JpaExpression<Double> percentRank(final JpaOrder p0, final JpaPredicate p1, final Expression<?>... p2);
    
    @Incubating
    JpaExpression<Double> percentRank(final JpaOrder p0, final JpaWindow p1, final Expression<?>... p2);
    
    @Incubating
    JpaExpression<Double> percentRank(final JpaOrder p0, final JpaPredicate p1, final JpaWindow p2, final Expression<?>... p3);
    
    @Incubating
     <T> JpaExpression<T[]> arrayAgg(final JpaOrder p0, final Expression<? extends T> p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayAgg(final JpaOrder p0, final JpaPredicate p1, final Expression<? extends T> p2);
    
    @Incubating
     <T> JpaExpression<T[]> arrayAgg(final JpaOrder p0, final JpaWindow p1, final Expression<? extends T> p2);
    
    @Incubating
     <T> JpaExpression<T[]> arrayAgg(final JpaOrder p0, final JpaPredicate p1, final JpaWindow p2, final Expression<? extends T> p3);
    
    @Incubating
     <T> JpaExpression<T[]> arrayLiteral(final T... p0);
    
    @Incubating
     <T> JpaExpression<Integer> arrayLength(final Expression<T[]> p0);
    
    @Incubating
     <T> JpaExpression<Integer> arrayPosition(final Expression<T[]> p0, final T p1);
    
    @Incubating
     <T> JpaExpression<Integer> arrayPosition(final Expression<T[]> p0, final Expression<T> p1);
    
    @Incubating
     <T> JpaExpression<int[]> arrayPositions(final Expression<T[]> p0, final Expression<T> p1);
    
    @Incubating
     <T> JpaExpression<int[]> arrayPositions(final Expression<T[]> p0, final T p1);
    
    @Incubating
     <T> JpaExpression<List<Integer>> arrayPositionsList(final Expression<T[]> p0, final Expression<T> p1);
    
    @Incubating
     <T> JpaExpression<List<Integer>> arrayPositionsList(final Expression<T[]> p0, final T p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayConcat(final Expression<T[]> p0, final Expression<T[]> p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayConcat(final Expression<T[]> p0, final T[] p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayConcat(final T[] p0, final Expression<T[]> p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayAppend(final Expression<T[]> p0, final Expression<T> p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayAppend(final Expression<T[]> p0, final T p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayPrepend(final Expression<T> p0, final Expression<T[]> p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayPrepend(final T p0, final Expression<T[]> p1);
    
    @Incubating
     <T> JpaExpression<T> arrayGet(final Expression<T[]> p0, final Expression<Integer> p1);
    
    @Incubating
     <T> JpaExpression<T> arrayGet(final Expression<T[]> p0, final Integer p1);
    
    @Incubating
     <T> JpaExpression<T[]> arraySet(final Expression<T[]> p0, final Expression<Integer> p1, final Expression<T> p2);
    
    @Incubating
     <T> JpaExpression<T[]> arraySet(final Expression<T[]> p0, final Expression<Integer> p1, final T p2);
    
    @Incubating
     <T> JpaExpression<T[]> arraySet(final Expression<T[]> p0, final Integer p1, final Expression<T> p2);
    
    @Incubating
     <T> JpaExpression<T[]> arraySet(final Expression<T[]> p0, final Integer p1, final T p2);
    
    @Incubating
     <T> JpaExpression<T[]> arrayRemove(final Expression<T[]> p0, final Expression<T> p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayRemove(final Expression<T[]> p0, final T p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayRemoveIndex(final Expression<T[]> p0, final Expression<Integer> p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayRemoveIndex(final Expression<T[]> p0, final Integer p1);
    
    @Incubating
     <T> JpaExpression<T[]> arraySlice(final Expression<T[]> p0, final Expression<Integer> p1, final Expression<Integer> p2);
    
    @Incubating
     <T> JpaExpression<T[]> arraySlice(final Expression<T[]> p0, final Expression<Integer> p1, final Integer p2);
    
    @Incubating
     <T> JpaExpression<T[]> arraySlice(final Expression<T[]> p0, final Integer p1, final Expression<Integer> p2);
    
    @Incubating
     <T> JpaExpression<T[]> arraySlice(final Expression<T[]> p0, final Integer p1, final Integer p2);
    
    @Incubating
     <T> JpaExpression<T[]> arrayReplace(final Expression<T[]> p0, final Expression<T> p1, final Expression<T> p2);
    
    @Incubating
     <T> JpaExpression<T[]> arrayReplace(final Expression<T[]> p0, final Expression<T> p1, final T p2);
    
    @Incubating
     <T> JpaExpression<T[]> arrayReplace(final Expression<T[]> p0, final T p1, final Expression<T> p2);
    
    @Incubating
     <T> JpaExpression<T[]> arrayReplace(final Expression<T[]> p0, final T p1, final T p2);
    
    @Incubating
     <T> JpaExpression<T[]> arrayTrim(final Expression<T[]> p0, final Expression<Integer> p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayTrim(final Expression<T[]> p0, final Integer p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayFill(final Expression<T> p0, final Expression<Integer> p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayFill(final Expression<T> p0, final Integer p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayFill(final T p0, final Expression<Integer> p1);
    
    @Incubating
     <T> JpaExpression<T[]> arrayFill(final T p0, final Integer p1);
    
    @Incubating
    JpaExpression<String> arrayToString(final Expression<? extends Object[]> p0, final Expression<String> p1);
    
    @Incubating
    JpaExpression<String> arrayToString(final Expression<? extends Object[]> p0, final String p1);
    
    @Incubating
     <T> JpaPredicate arrayContains(final Expression<T[]> p0, final Expression<T> p1);
    
    @Incubating
     <T> JpaPredicate arrayContains(final Expression<T[]> p0, final T p1);
    
    @Incubating
     <T> JpaPredicate arrayContains(final T[] p0, final Expression<T> p1);
    
    @Incubating
     <T> JpaPredicate arrayContainsNullable(final Expression<T[]> p0, final Expression<T> p1);
    
    @Incubating
     <T> JpaPredicate arrayContainsNullable(final Expression<T[]> p0, final T p1);
    
    @Incubating
     <T> JpaPredicate arrayContainsNullable(final T[] p0, final Expression<T> p1);
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayContainsAll(final Expression<T[]> arrayExpression, final Expression<T[]> subArrayExpression) {
        return this.arrayIncludes((Expression<Object[]>)arrayExpression, (Expression<Object[]>)subArrayExpression);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayContainsAll(final Expression<T[]> arrayExpression, final T[] subArray) {
        return this.arrayIncludes((Expression<Object[]>)arrayExpression, subArray);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayContainsAll(final T[] array, final Expression<T[]> subArrayExpression) {
        return this.arrayIncludes(array, (Expression<Object[]>)subArrayExpression);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayContainsAllNullable(final Expression<T[]> arrayExpression, final Expression<T[]> subArrayExpression) {
        return this.arrayIncludesNullable((Expression<Object[]>)arrayExpression, (Expression<Object[]>)subArrayExpression);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayContainsAllNullable(final Expression<T[]> arrayExpression, final T[] subArray) {
        return this.arrayIncludesNullable((Expression<Object[]>)arrayExpression, subArray);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayContainsAllNullable(final T[] array, final Expression<T[]> subArrayExpression) {
        return this.arrayIncludesNullable(array, (Expression<Object[]>)subArrayExpression);
    }
    
    @Incubating
     <T> JpaPredicate arrayIncludes(final Expression<T[]> p0, final Expression<T[]> p1);
    
    @Incubating
     <T> JpaPredicate arrayIncludes(final Expression<T[]> p0, final T[] p1);
    
    @Incubating
     <T> JpaPredicate arrayIncludes(final T[] p0, final Expression<T[]> p1);
    
    @Incubating
     <T> JpaPredicate arrayIncludesNullable(final Expression<T[]> p0, final Expression<T[]> p1);
    
    @Incubating
     <T> JpaPredicate arrayIncludesNullable(final Expression<T[]> p0, final T[] p1);
    
    @Incubating
     <T> JpaPredicate arrayIncludesNullable(final T[] p0, final Expression<T[]> p1);
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayOverlaps(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return this.arrayIntersects((Expression<Object[]>)arrayExpression1, (Expression<Object[]>)arrayExpression2);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayOverlaps(final Expression<T[]> arrayExpression1, final T[] array2) {
        return this.arrayIntersects((Expression<Object[]>)arrayExpression1, array2);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayOverlaps(final T[] array1, final Expression<T[]> arrayExpression2) {
        return this.arrayIntersects(array1, (Expression<Object[]>)arrayExpression2);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayOverlapsNullable(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return this.arrayIntersectsNullable((Expression<Object[]>)arrayExpression1, (Expression<Object[]>)arrayExpression2);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayOverlapsNullable(final Expression<T[]> arrayExpression1, final T[] array2) {
        return this.arrayIntersectsNullable((Expression<Object[]>)arrayExpression1, array2);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <T> JpaPredicate arrayOverlapsNullable(final T[] array1, final Expression<T[]> arrayExpression2) {
        return this.arrayIntersectsNullable(array1, (Expression<Object[]>)arrayExpression2);
    }
    
    @Incubating
     <T> JpaPredicate arrayIntersects(final Expression<T[]> p0, final Expression<T[]> p1);
    
    @Incubating
     <T> JpaPredicate arrayIntersects(final Expression<T[]> p0, final T[] p1);
    
    @Incubating
     <T> JpaPredicate arrayIntersects(final T[] p0, final Expression<T[]> p1);
    
    @Incubating
     <T> JpaPredicate arrayIntersectsNullable(final Expression<T[]> p0, final Expression<T[]> p1);
    
    @Incubating
     <T> JpaPredicate arrayIntersectsNullable(final Expression<T[]> p0, final T[] p1);
    
    @Incubating
     <T> JpaPredicate arrayIntersectsNullable(final T[] p0, final Expression<T[]> p1);
    
    @Incubating
     <E, C extends Collection<E>> JpaExpression<C> collectionLiteral(final E... p0);
    
    @Incubating
    JpaExpression<Integer> collectionLength(final Expression<? extends Collection<?>> p0);
    
    @Incubating
     <E> JpaExpression<Integer> collectionPosition(final Expression<? extends Collection<? extends E>> p0, final E p1);
    
    @Incubating
     <E> JpaExpression<Integer> collectionPosition(final Expression<? extends Collection<? extends E>> p0, final Expression<E> p1);
    
    @Incubating
     <T> JpaExpression<int[]> collectionPositions(final Expression<? extends Collection<? super T>> p0, final Expression<T> p1);
    
    @Incubating
     <T> JpaExpression<int[]> collectionPositions(final Expression<? extends Collection<? super T>> p0, final T p1);
    
    @Incubating
     <T> JpaExpression<List<Integer>> collectionPositionsList(final Expression<? extends Collection<? super T>> p0, final Expression<T> p1);
    
    @Incubating
     <T> JpaExpression<List<Integer>> collectionPositionsList(final Expression<? extends Collection<? super T>> p0, final T p1);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionConcat(final Expression<C> p0, final Expression<? extends Collection<? extends E>> p1);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionConcat(final Expression<C> p0, final Collection<? extends E> p1);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionConcat(final C p0, final Expression<? extends Collection<? extends E>> p1);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionAppend(final Expression<C> p0, final Expression<? extends E> p1);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionAppend(final Expression<C> p0, final E p1);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionPrepend(final Expression<? extends E> p0, final Expression<C> p1);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionPrepend(final E p0, final Expression<C> p1);
    
    @Incubating
     <E> JpaExpression<E> collectionGet(final Expression<? extends Collection<E>> p0, final Expression<Integer> p1);
    
    @Incubating
     <E> JpaExpression<E> collectionGet(final Expression<? extends Collection<E>> p0, final Integer p1);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionSet(final Expression<C> p0, final Expression<Integer> p1, final Expression<? extends E> p2);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionSet(final Expression<C> p0, final Expression<Integer> p1, final E p2);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionSet(final Expression<C> p0, final Integer p1, final Expression<? extends E> p2);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionSet(final Expression<C> p0, final Integer p1, final E p2);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionRemove(final Expression<C> p0, final Expression<? extends E> p1);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionRemove(final Expression<C> p0, final E p1);
    
    @Incubating
     <C extends Collection<?>> JpaExpression<C> collectionRemoveIndex(final Expression<C> p0, final Expression<Integer> p1);
    
    @Incubating
     <C extends Collection<?>> JpaExpression<C> collectionRemoveIndex(final Expression<C> p0, final Integer p1);
    
    @Incubating
     <C extends Collection<?>> JpaExpression<C> collectionSlice(final Expression<C> p0, final Expression<Integer> p1, final Expression<Integer> p2);
    
    @Incubating
     <C extends Collection<?>> JpaExpression<C> collectionSlice(final Expression<C> p0, final Expression<Integer> p1, final Integer p2);
    
    @Incubating
     <C extends Collection<?>> JpaExpression<C> collectionSlice(final Expression<C> p0, final Integer p1, final Expression<Integer> p2);
    
    @Incubating
     <C extends Collection<?>> JpaExpression<C> collectionSlice(final Expression<C> p0, final Integer p1, final Integer p2);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionReplace(final Expression<C> p0, final Expression<? extends E> p1, final Expression<? extends E> p2);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionReplace(final Expression<C> p0, final Expression<? extends E> p1, final E p2);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionReplace(final Expression<C> p0, final E p1, final Expression<? extends E> p2);
    
    @Incubating
     <E, C extends Collection<? super E>> JpaExpression<C> collectionReplace(final Expression<C> p0, final E p1, final E p2);
    
    @Incubating
     <C extends Collection<?>> JpaExpression<C> collectionTrim(final Expression<C> p0, final Expression<Integer> p1);
    
    @Incubating
     <C extends Collection<?>> JpaExpression<C> collectionTrim(final Expression<C> p0, final Integer p1);
    
    @Incubating
     <T> JpaExpression<Collection<T>> collectionFill(final Expression<T> p0, final Expression<Integer> p1);
    
    @Incubating
     <T> JpaExpression<Collection<T>> collectionFill(final Expression<T> p0, final Integer p1);
    
    @Incubating
     <T> JpaExpression<Collection<T>> collectionFill(final T p0, final Expression<Integer> p1);
    
    @Incubating
     <T> JpaExpression<Collection<T>> collectionFill(final T p0, final Integer p1);
    
    @Incubating
     <T> JpaExpression<String> collectionToString(final Expression<? extends Collection<?>> p0, final Expression<String> p1);
    
    @Incubating
     <T> JpaExpression<String> collectionToString(final Expression<? extends Collection<?>> p0, final String p1);
    
    @Incubating
     <E> JpaPredicate collectionContains(final Expression<? extends Collection<E>> p0, final Expression<? extends E> p1);
    
    @Incubating
     <E> JpaPredicate collectionContains(final Expression<? extends Collection<E>> p0, final E p1);
    
    @Incubating
     <E> JpaPredicate collectionContains(final Collection<E> p0, final Expression<E> p1);
    
    @Incubating
     <E> JpaPredicate collectionContainsNullable(final Expression<? extends Collection<E>> p0, final Expression<? extends E> p1);
    
    @Incubating
     <E> JpaPredicate collectionContainsNullable(final Expression<? extends Collection<E>> p0, final E p1);
    
    @Incubating
     <E> JpaPredicate collectionContainsNullable(final Collection<E> p0, final Expression<E> p1);
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionContainsAll(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.collectionIncludes((Expression<? extends Collection<Object>>)collectionExpression, (Expression<? extends Collection<?>>)subCollectionExpression);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionContainsAll(final Expression<? extends Collection<E>> collectionExpression, final Collection<? extends E> subCollection) {
        return this.collectionIncludes((Expression<? extends Collection<Object>>)collectionExpression, (Collection<?>)subCollection);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionContainsAll(final Collection<E> collection, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.collectionIncludes((Collection<Object>)collection, subCollectionExpression);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionContainsAllNullable(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.collectionIncludesNullable((Expression<? extends Collection<Object>>)collectionExpression, (Expression<? extends Collection<?>>)subCollectionExpression);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionContainsAllNullable(final Expression<? extends Collection<E>> collectionExpression, final Collection<? extends E> subCollection) {
        return this.collectionIncludesNullable((Expression<? extends Collection<Object>>)collectionExpression, (Collection<?>)subCollection);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionContainsAllNullable(final Collection<E> collection, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.collectionIncludesNullable((Collection<Object>)collection, subCollectionExpression);
    }
    
    @Incubating
     <E> JpaPredicate collectionIncludes(final Expression<? extends Collection<E>> p0, final Expression<? extends Collection<? extends E>> p1);
    
    @Incubating
     <E> JpaPredicate collectionIncludes(final Expression<? extends Collection<E>> p0, final Collection<? extends E> p1);
    
    @Incubating
     <E> JpaPredicate collectionIncludes(final Collection<E> p0, final Expression<? extends Collection<? extends E>> p1);
    
    @Incubating
     <E> JpaPredicate collectionIncludesNullable(final Expression<? extends Collection<E>> p0, final Expression<? extends Collection<? extends E>> p1);
    
    @Incubating
     <E> JpaPredicate collectionIncludesNullable(final Expression<? extends Collection<E>> p0, final Collection<? extends E> p1);
    
    @Incubating
     <E> JpaPredicate collectionIncludesNullable(final Collection<E> p0, final Expression<? extends Collection<? extends E>> p1);
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionOverlaps(final Expression<? extends Collection<E>> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.collectionIntersects((Expression<? extends Collection<Object>>)collectionExpression1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionOverlaps(final Expression<? extends Collection<E>> collectionExpression1, final Collection<? extends E> collection2) {
        return this.collectionIntersects((Expression<? extends Collection<Object>>)collectionExpression1, (Collection<?>)collection2);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionOverlaps(final Collection<E> collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.collectionIntersects((Collection<Object>)collection1, collectionExpression2);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionOverlapsNullable(final Expression<? extends Collection<E>> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.collectionIntersectsNullable((Expression<? extends Collection<Object>>)collectionExpression1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionOverlapsNullable(final Expression<? extends Collection<E>> collectionExpression1, final Collection<? extends E> collection2) {
        return this.collectionIntersectsNullable((Expression<? extends Collection<Object>>)collectionExpression1, (Collection<?>)collection2);
    }
    
    @Incubating
    @Deprecated(forRemoval = true)
    default <E> JpaPredicate collectionOverlapsNullable(final Collection<E> collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.collectionIntersectsNullable((Collection<Object>)collection1, collectionExpression2);
    }
    
    @Incubating
     <E> JpaPredicate collectionIntersects(final Expression<? extends Collection<E>> p0, final Expression<? extends Collection<? extends E>> p1);
    
    @Incubating
     <E> JpaPredicate collectionIntersects(final Expression<? extends Collection<E>> p0, final Collection<? extends E> p1);
    
    @Incubating
     <E> JpaPredicate collectionIntersects(final Collection<E> p0, final Expression<? extends Collection<? extends E>> p1);
    
    @Incubating
     <E> JpaPredicate collectionIntersectsNullable(final Expression<? extends Collection<E>> p0, final Expression<? extends Collection<? extends E>> p1);
    
    @Incubating
     <E> JpaPredicate collectionIntersectsNullable(final Expression<? extends Collection<E>> p0, final Collection<? extends E> p1);
    
    @Incubating
     <E> JpaPredicate collectionIntersectsNullable(final Collection<E> p0, final Expression<? extends Collection<? extends E>> p1);
}
