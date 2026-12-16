// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.sql.Time;
import java.sql.Timestamp;
import java.sql.Date;
import java.util.Set;
import java.util.Map;
import java.util.Collection;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;

public interface CriteriaBuilder
{
    CriteriaQuery<Object> createQuery();
    
     <T> CriteriaQuery<T> createQuery(final Class<T> p0);
    
    CriteriaQuery<Tuple> createTupleQuery();
    
     <T> CriteriaUpdate<T> createCriteriaUpdate(final Class<T> p0);
    
     <T> CriteriaDelete<T> createCriteriaDelete(final Class<T> p0);
    
     <Y> CompoundSelection<Y> construct(final Class<Y> p0, final Selection<?>... p1);
    
    CompoundSelection<Tuple> tuple(final Selection<?>... p0);
    
    CompoundSelection<Object[]> array(final Selection<?>... p0);
    
    Order asc(final Expression<?> p0);
    
    Order desc(final Expression<?> p0);
    
     <N extends Number> Expression<Double> avg(final Expression<N> p0);
    
     <N extends Number> Expression<N> sum(final Expression<N> p0);
    
    Expression<Long> sumAsLong(final Expression<Integer> p0);
    
    Expression<Double> sumAsDouble(final Expression<Float> p0);
    
     <N extends Number> Expression<N> max(final Expression<N> p0);
    
     <N extends Number> Expression<N> min(final Expression<N> p0);
    
     <X extends Comparable<? super X>> Expression<X> greatest(final Expression<X> p0);
    
     <X extends Comparable<? super X>> Expression<X> least(final Expression<X> p0);
    
    Expression<Long> count(final Expression<?> p0);
    
    Expression<Long> countDistinct(final Expression<?> p0);
    
    Predicate exists(final Subquery<?> p0);
    
     <Y> Expression<Y> all(final Subquery<Y> p0);
    
     <Y> Expression<Y> some(final Subquery<Y> p0);
    
     <Y> Expression<Y> any(final Subquery<Y> p0);
    
    Predicate and(final Expression<Boolean> p0, final Expression<Boolean> p1);
    
    Predicate and(final Predicate... p0);
    
    Predicate or(final Expression<Boolean> p0, final Expression<Boolean> p1);
    
    Predicate or(final Predicate... p0);
    
    Predicate not(final Expression<Boolean> p0);
    
    Predicate conjunction();
    
    Predicate disjunction();
    
    Predicate isTrue(final Expression<Boolean> p0);
    
    Predicate isFalse(final Expression<Boolean> p0);
    
    Predicate isNull(final Expression<?> p0);
    
    Predicate isNotNull(final Expression<?> p0);
    
    Predicate equal(final Expression<?> p0, final Expression<?> p1);
    
    Predicate equal(final Expression<?> p0, final Object p1);
    
    Predicate notEqual(final Expression<?> p0, final Expression<?> p1);
    
    Predicate notEqual(final Expression<?> p0, final Object p1);
    
     <Y extends Comparable<? super Y>> Predicate greaterThan(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> Predicate greaterThan(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> Predicate greaterThanOrEqualTo(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> Predicate greaterThanOrEqualTo(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> Predicate lessThan(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> Predicate lessThan(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> Predicate lessThanOrEqualTo(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y extends Comparable<? super Y>> Predicate lessThanOrEqualTo(final Expression<? extends Y> p0, final Y p1);
    
     <Y extends Comparable<? super Y>> Predicate between(final Expression<? extends Y> p0, final Expression<? extends Y> p1, final Expression<? extends Y> p2);
    
     <Y extends Comparable<? super Y>> Predicate between(final Expression<? extends Y> p0, final Y p1, final Y p2);
    
    Predicate gt(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    Predicate gt(final Expression<? extends Number> p0, final Number p1);
    
    Predicate ge(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    Predicate ge(final Expression<? extends Number> p0, final Number p1);
    
    Predicate lt(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    Predicate lt(final Expression<? extends Number> p0, final Number p1);
    
    Predicate le(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    Predicate le(final Expression<? extends Number> p0, final Number p1);
    
    Expression<Integer> sign(final Expression<? extends Number> p0);
    
     <N extends Number> Expression<N> neg(final Expression<N> p0);
    
     <N extends Number> Expression<N> abs(final Expression<N> p0);
    
     <N extends Number> Expression<N> ceiling(final Expression<N> p0);
    
     <N extends Number> Expression<N> floor(final Expression<N> p0);
    
     <N extends Number> Expression<N> sum(final Expression<? extends N> p0, final Expression<? extends N> p1);
    
     <N extends Number> Expression<N> sum(final Expression<? extends N> p0, final N p1);
    
     <N extends Number> Expression<N> sum(final N p0, final Expression<? extends N> p1);
    
     <N extends Number> Expression<N> prod(final Expression<? extends N> p0, final Expression<? extends N> p1);
    
     <N extends Number> Expression<N> prod(final Expression<? extends N> p0, final N p1);
    
     <N extends Number> Expression<N> prod(final N p0, final Expression<? extends N> p1);
    
     <N extends Number> Expression<N> diff(final Expression<? extends N> p0, final Expression<? extends N> p1);
    
     <N extends Number> Expression<N> diff(final Expression<? extends N> p0, final N p1);
    
     <N extends Number> Expression<N> diff(final N p0, final Expression<? extends N> p1);
    
    Expression<Number> quot(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    Expression<Number> quot(final Expression<? extends Number> p0, final Number p1);
    
    Expression<Number> quot(final Number p0, final Expression<? extends Number> p1);
    
    Expression<Integer> mod(final Expression<Integer> p0, final Expression<Integer> p1);
    
    Expression<Integer> mod(final Expression<Integer> p0, final Integer p1);
    
    Expression<Integer> mod(final Integer p0, final Expression<Integer> p1);
    
    Expression<Double> sqrt(final Expression<? extends Number> p0);
    
    Expression<Double> exp(final Expression<? extends Number> p0);
    
    Expression<Double> ln(final Expression<? extends Number> p0);
    
    Expression<Double> power(final Expression<? extends Number> p0, final Expression<? extends Number> p1);
    
    Expression<Double> power(final Expression<? extends Number> p0, final Number p1);
    
     <T extends Number> Expression<T> round(final Expression<T> p0, final Integer p1);
    
    Expression<Long> toLong(final Expression<? extends Number> p0);
    
    Expression<Integer> toInteger(final Expression<? extends Number> p0);
    
    Expression<Float> toFloat(final Expression<? extends Number> p0);
    
    Expression<Double> toDouble(final Expression<? extends Number> p0);
    
    Expression<BigDecimal> toBigDecimal(final Expression<? extends Number> p0);
    
    Expression<BigInteger> toBigInteger(final Expression<? extends Number> p0);
    
    Expression<String> toString(final Expression<Character> p0);
    
     <T> Expression<T> literal(final T p0);
    
     <T> Expression<T> nullLiteral(final Class<T> p0);
    
     <T> ParameterExpression<T> parameter(final Class<T> p0);
    
     <T> ParameterExpression<T> parameter(final Class<T> p0, final String p1);
    
     <C extends Collection<?>> Predicate isEmpty(final Expression<C> p0);
    
     <C extends Collection<?>> Predicate isNotEmpty(final Expression<C> p0);
    
     <C extends Collection<?>> Expression<Integer> size(final Expression<C> p0);
    
     <C extends Collection<?>> Expression<Integer> size(final C p0);
    
     <E, C extends Collection<E>> Predicate isMember(final Expression<E> p0, final Expression<C> p1);
    
     <E, C extends Collection<E>> Predicate isMember(final E p0, final Expression<C> p1);
    
     <E, C extends Collection<E>> Predicate isNotMember(final Expression<E> p0, final Expression<C> p1);
    
     <E, C extends Collection<E>> Predicate isNotMember(final E p0, final Expression<C> p1);
    
     <V, M extends Map<?, V>> Expression<Collection<V>> values(final M p0);
    
     <K, M extends Map<K, ?>> Expression<Set<K>> keys(final M p0);
    
    Predicate like(final Expression<String> p0, final Expression<String> p1);
    
    Predicate like(final Expression<String> p0, final String p1);
    
    Predicate like(final Expression<String> p0, final Expression<String> p1, final Expression<Character> p2);
    
    Predicate like(final Expression<String> p0, final Expression<String> p1, final char p2);
    
    Predicate like(final Expression<String> p0, final String p1, final Expression<Character> p2);
    
    Predicate like(final Expression<String> p0, final String p1, final char p2);
    
    Predicate notLike(final Expression<String> p0, final Expression<String> p1);
    
    Predicate notLike(final Expression<String> p0, final String p1);
    
    Predicate notLike(final Expression<String> p0, final Expression<String> p1, final Expression<Character> p2);
    
    Predicate notLike(final Expression<String> p0, final Expression<String> p1, final char p2);
    
    Predicate notLike(final Expression<String> p0, final String p1, final Expression<Character> p2);
    
    Predicate notLike(final Expression<String> p0, final String p1, final char p2);
    
    Expression<String> concat(final Expression<String> p0, final Expression<String> p1);
    
    Expression<String> concat(final Expression<String> p0, final String p1);
    
    Expression<String> concat(final String p0, final Expression<String> p1);
    
    Expression<String> substring(final Expression<String> p0, final Expression<Integer> p1);
    
    Expression<String> substring(final Expression<String> p0, final int p1);
    
    Expression<String> substring(final Expression<String> p0, final Expression<Integer> p1, final Expression<Integer> p2);
    
    Expression<String> substring(final Expression<String> p0, final int p1, final int p2);
    
    Expression<String> trim(final Expression<String> p0);
    
    Expression<String> trim(final Trimspec p0, final Expression<String> p1);
    
    Expression<String> trim(final Expression<Character> p0, final Expression<String> p1);
    
    Expression<String> trim(final Trimspec p0, final Expression<Character> p1, final Expression<String> p2);
    
    Expression<String> trim(final char p0, final Expression<String> p1);
    
    Expression<String> trim(final Trimspec p0, final char p1, final Expression<String> p2);
    
    Expression<String> lower(final Expression<String> p0);
    
    Expression<String> upper(final Expression<String> p0);
    
    Expression<Integer> length(final Expression<String> p0);
    
    Expression<Integer> locate(final Expression<String> p0, final Expression<String> p1);
    
    Expression<Integer> locate(final Expression<String> p0, final String p1);
    
    Expression<Integer> locate(final Expression<String> p0, final Expression<String> p1, final Expression<Integer> p2);
    
    Expression<Integer> locate(final Expression<String> p0, final String p1, final int p2);
    
    Expression<Date> currentDate();
    
    Expression<Timestamp> currentTimestamp();
    
    Expression<Time> currentTime();
    
    Expression<LocalDate> localDate();
    
    Expression<LocalDateTime> localDateTime();
    
    Expression<LocalTime> localTime();
    
     <T> In<T> in(final Expression<? extends T> p0);
    
     <Y> Expression<Y> coalesce(final Expression<? extends Y> p0, final Expression<? extends Y> p1);
    
     <Y> Expression<Y> coalesce(final Expression<? extends Y> p0, final Y p1);
    
     <Y> Expression<Y> nullif(final Expression<Y> p0, final Expression<?> p1);
    
     <Y> Expression<Y> nullif(final Expression<Y> p0, final Y p1);
    
     <T> Coalesce<T> coalesce();
    
     <C, R> SimpleCase<C, R> selectCase(final Expression<? extends C> p0);
    
     <R> Case<R> selectCase();
    
     <T> Expression<T> function(final String p0, final Class<T> p1, final Expression<?>... p2);
    
     <X, T, V extends T> Join<X, V> treat(final Join<X, T> p0, final Class<V> p1);
    
     <X, T, E extends T> CollectionJoin<X, E> treat(final CollectionJoin<X, T> p0, final Class<E> p1);
    
     <X, T, E extends T> SetJoin<X, E> treat(final SetJoin<X, T> p0, final Class<E> p1);
    
     <X, T, E extends T> ListJoin<X, E> treat(final ListJoin<X, T> p0, final Class<E> p1);
    
     <X, K, T, V extends T> MapJoin<X, K, V> treat(final MapJoin<X, K, T> p0, final Class<V> p1);
    
     <X, T extends X> Path<T> treat(final Path<X> p0, final Class<T> p1);
    
     <X, T extends X> Root<T> treat(final Root<X> p0, final Class<T> p1);
    
    public enum Trimspec
    {
        LEADING, 
        TRAILING, 
        BOTH;
    }
    
    public interface Case<R> extends Expression<R>
    {
        Case<R> when(final Expression<Boolean> p0, final R p1);
        
        Case<R> when(final Expression<Boolean> p0, final Expression<? extends R> p1);
        
        Expression<R> otherwise(final R p0);
        
        Expression<R> otherwise(final Expression<? extends R> p0);
    }
    
    public interface SimpleCase<C, R> extends Expression<R>
    {
        Expression<C> getExpression();
        
        SimpleCase<C, R> when(final C p0, final R p1);
        
        SimpleCase<C, R> when(final C p0, final Expression<? extends R> p1);
        
        SimpleCase<C, R> when(final Expression<? extends C> p0, final R p1);
        
        SimpleCase<C, R> when(final Expression<? extends C> p0, final Expression<? extends R> p1);
        
        Expression<R> otherwise(final R p0);
        
        Expression<R> otherwise(final Expression<? extends R> p0);
    }
    
    public interface Coalesce<T> extends Expression<T>
    {
        Coalesce<T> value(final T p0);
        
        Coalesce<T> value(final Expression<? extends T> p0);
    }
    
    public interface In<T> extends Predicate
    {
        Expression<T> getExpression();
        
        In<T> value(final T p0);
        
        In<T> value(final Expression<? extends T> p0);
    }
}
