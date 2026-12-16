// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaDelete;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CompoundSelection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Order;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ParameterExpression;
import java.time.temporal.Temporal;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaWindowFrame;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaWindow;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import java.time.temporal.TemporalAccessor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSearchOrder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaOrder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaInPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSearchedCase;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSimpleCase;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCoalesce;
import java.util.Collection;
import java.util.Set;
import java.util.Map;
import java.time.Instant;
import java.sql.Timestamp;
import java.sql.Time;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaFunction;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaParameterExpression;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCompoundSelection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaMapJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.MapJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaListJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.ListJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSetJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.SetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCollectionJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CollectionJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Join;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaRoot;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Root;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSubQuery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Subquery;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaQuery;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertSelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaInsertValues;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaUpdate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCriteriaQuery;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.CriteriaBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.HibernateCriteriaBuilder;

public class HibernateCriteriaBuilderDelegate implements HibernateCriteriaBuilder
{
    private final HibernateCriteriaBuilder criteriaBuilder;
    
    public HibernateCriteriaBuilderDelegate(final HibernateCriteriaBuilder criteriaBuilder) {
        this.criteriaBuilder = criteriaBuilder;
    }
    
    public HibernateCriteriaBuilderDelegate(final CriteriaBuilder criteriaBuilder) {
        this.criteriaBuilder = (HibernateCriteriaBuilder)criteriaBuilder;
    }
    
    protected HibernateCriteriaBuilder getCriteriaBuilder() {
        return this.criteriaBuilder;
    }
    
    @Override
    public <X, T> JpaExpression<X> cast(final JpaExpression<T> expression, final Class<X> castTargetJavaType) {
        return this.criteriaBuilder.cast(expression, castTargetJavaType);
    }
    
    @Override
    public JpaPredicate wrap(final Expression<Boolean> expression) {
        return this.criteriaBuilder.wrap(expression);
    }
    
    @SafeVarargs
    @Override
    public final JpaPredicate wrap(final Expression<Boolean>... expressions) {
        return this.criteriaBuilder.wrap(expressions);
    }
    
    @Override
    public <T extends HibernateCriteriaBuilder> T unwrap(final Class<T> clazz) {
        return this.criteriaBuilder.unwrap(clazz);
    }
    
    @Override
    public JpaCriteriaQuery<Object> createQuery() {
        return this.criteriaBuilder.createQuery();
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> createQuery(final Class<T> resultClass) {
        return this.criteriaBuilder.createQuery(resultClass);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> createQuery(final String hql, final Class<T> resultClass) {
        return this.criteriaBuilder.createQuery(hql, resultClass);
    }
    
    @Override
    public JpaCriteriaQuery<Tuple> createTupleQuery() {
        return this.criteriaBuilder.createTupleQuery();
    }
    
    @Override
    public <T> JpaCriteriaUpdate<T> createCriteriaUpdate(final Class<T> targetEntity) {
        return this.criteriaBuilder.createCriteriaUpdate(targetEntity);
    }
    
    @Override
    public <T> JpaCriteriaDelete<T> createCriteriaDelete(final Class<T> targetEntity) {
        return this.criteriaBuilder.createCriteriaDelete(targetEntity);
    }
    
    @Override
    public <T> JpaCriteriaInsertValues<T> createCriteriaInsertValues(final Class<T> targetEntity) {
        return this.criteriaBuilder.createCriteriaInsertValues(targetEntity);
    }
    
    @Override
    public <T> JpaCriteriaInsertSelect<T> createCriteriaInsertSelect(final Class<T> targetEntity) {
        return this.criteriaBuilder.createCriteriaInsertSelect(targetEntity);
    }
    
    @Incubating
    @Override
    public JpaValues values(final Expression<?>... expressions) {
        return this.criteriaBuilder.values(expressions);
    }
    
    @Incubating
    @Override
    public JpaValues values(final List<? extends Expression<?>> expressions) {
        return this.criteriaBuilder.values(expressions);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> unionAll(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.criteriaBuilder.unionAll(query1, queries);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> union(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.criteriaBuilder.union(query1, queries);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> union(final boolean all, final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.criteriaBuilder.union(all, query1, queries);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> intersectAll(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.criteriaBuilder.intersectAll(query1, queries);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> intersect(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.criteriaBuilder.intersect(query1, queries);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> intersect(final boolean all, final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.criteriaBuilder.intersect(all, query1, queries);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> exceptAll(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.criteriaBuilder.exceptAll(query1, queries);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> except(final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.criteriaBuilder.except(query1, queries);
    }
    
    @Override
    public <T> JpaCriteriaQuery<T> except(final boolean all, final CriteriaQuery<? extends T> query1, final CriteriaQuery<?>... queries) {
        return this.criteriaBuilder.except(all, query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> unionAll(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.criteriaBuilder.unionAll(query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> union(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.criteriaBuilder.union(query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> union(final boolean all, final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.criteriaBuilder.union(all, query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> intersectAll(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.criteriaBuilder.intersectAll(query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> intersect(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.criteriaBuilder.intersect(query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> intersect(final boolean all, final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.criteriaBuilder.intersect(all, query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> exceptAll(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.criteriaBuilder.exceptAll(query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> except(final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.criteriaBuilder.except(query1, queries);
    }
    
    @Override
    public <T> JpaSubQuery<T> except(final boolean all, final Subquery<? extends T> query1, final Subquery<?>... queries) {
        return this.criteriaBuilder.except(all, query1, queries);
    }
    
    @Override
    public JpaExpression<Integer> sign(final Expression<? extends Number> x) {
        return this.criteriaBuilder.sign(x);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> ceiling(final Expression<N> x) {
        return this.criteriaBuilder.ceiling(x);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> floor(final Expression<N> x) {
        return this.criteriaBuilder.floor(x);
    }
    
    @Override
    public JpaExpression<Double> exp(final Expression<? extends Number> x) {
        return this.criteriaBuilder.exp(x);
    }
    
    @Override
    public JpaExpression<Double> ln(final Expression<? extends Number> x) {
        return this.criteriaBuilder.ln(x);
    }
    
    @Override
    public JpaExpression<Double> power(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return this.criteriaBuilder.power(x, y);
    }
    
    @Override
    public JpaExpression<Double> power(final Expression<? extends Number> x, final Number y) {
        return this.criteriaBuilder.power(x, y);
    }
    
    @Override
    public <T extends Number> JpaExpression<T> round(final Expression<T> x, final Integer n) {
        return this.criteriaBuilder.round(x, n);
    }
    
    @Override
    public <T extends Number> JpaExpression<T> truncate(final Expression<T> x, final Integer n) {
        return this.criteriaBuilder.truncate(x, n);
    }
    
    @Override
    public JpaExpression<LocalDate> localDate() {
        return this.criteriaBuilder.localDate();
    }
    
    @Override
    public JpaExpression<LocalDateTime> localDateTime() {
        return this.criteriaBuilder.localDateTime();
    }
    
    @Override
    public JpaExpression<LocalTime> localTime() {
        return this.criteriaBuilder.localTime();
    }
    
    @Override
    public <P, F> JpaExpression<F> fk(final Path<P> path) {
        return this.criteriaBuilder.fk(path);
    }
    
    @Override
    public <X, T extends X> JpaPath<T> treat(final Path<X> path, final Class<T> type) {
        return this.criteriaBuilder.treat(path, type);
    }
    
    @Override
    public <X, T extends X> JpaRoot<T> treat(final Root<X> root, final Class<T> type) {
        return this.criteriaBuilder.treat(root, type);
    }
    
    @Override
    public <X, T, V extends T> JpaJoin<X, V> treat(final Join<X, T> join, final Class<V> type) {
        return this.criteriaBuilder.treat(join, type);
    }
    
    @Override
    public <X, T, E extends T> JpaCollectionJoin<X, E> treat(final CollectionJoin<X, T> join, final Class<E> type) {
        return this.criteriaBuilder.treat(join, type);
    }
    
    @Override
    public <X, T, E extends T> JpaSetJoin<X, E> treat(final SetJoin<X, T> join, final Class<E> type) {
        return this.criteriaBuilder.treat(join, type);
    }
    
    @Override
    public <X, T, E extends T> JpaListJoin<X, E> treat(final ListJoin<X, T> join, final Class<E> type) {
        return this.criteriaBuilder.treat(join, type);
    }
    
    @Override
    public <X, K, T, V extends T> JpaMapJoin<X, K, V> treat(final MapJoin<X, K, T> join, final Class<V> type) {
        return this.criteriaBuilder.treat(join, type);
    }
    
    @Override
    public <Y> JpaCompoundSelection<Y> construct(final Class<Y> resultClass, final Selection<?>... selections) {
        return this.criteriaBuilder.construct(resultClass, selections);
    }
    
    @Override
    public <Y> JpaCompoundSelection<Y> construct(final Class<Y> resultClass, final List<? extends JpaSelection<?>> arguments) {
        return this.criteriaBuilder.construct(resultClass, arguments);
    }
    
    @Override
    public JpaCompoundSelection<Tuple> tuple(final Selection<?>... selections) {
        return this.criteriaBuilder.tuple(selections);
    }
    
    @Override
    public JpaCompoundSelection<Tuple> tuple(final List<? extends JpaSelection<?>> selections) {
        return this.criteriaBuilder.tuple(selections);
    }
    
    @Override
    public JpaCompoundSelection<Object[]> array(final Selection<?>... selections) {
        return this.criteriaBuilder.array(selections);
    }
    
    @Override
    public JpaCompoundSelection<Object[]> array(final List<? extends JpaSelection<?>> selections) {
        return this.criteriaBuilder.array(selections);
    }
    
    @Override
    public <Y> JpaCompoundSelection<Y> array(final Class<Y> resultClass, final Selection<?>... selections) {
        return this.criteriaBuilder.array(resultClass, selections);
    }
    
    @Override
    public <Y> JpaCompoundSelection<Y> array(final Class<Y> resultClass, final List<? extends JpaSelection<?>> selections) {
        return this.criteriaBuilder.array(resultClass, selections);
    }
    
    @Override
    public <N extends Number> JpaExpression<Double> avg(final Expression<N> argument) {
        return this.criteriaBuilder.avg(argument);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> sum(final Expression<N> argument) {
        return this.criteriaBuilder.sum(argument);
    }
    
    @Override
    public JpaExpression<Long> sumAsLong(final Expression<Integer> argument) {
        return this.criteriaBuilder.sumAsLong(argument);
    }
    
    @Override
    public JpaExpression<Double> sumAsDouble(final Expression<Float> argument) {
        return this.criteriaBuilder.sumAsDouble(argument);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> max(final Expression<N> argument) {
        return this.criteriaBuilder.max(argument);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> min(final Expression<N> argument) {
        return this.criteriaBuilder.min(argument);
    }
    
    @Override
    public <X extends Comparable<? super X>> JpaExpression<X> greatest(final Expression<X> argument) {
        return this.criteriaBuilder.greatest(argument);
    }
    
    @Override
    public <X extends Comparable<? super X>> JpaExpression<X> least(final Expression<X> argument) {
        return this.criteriaBuilder.least(argument);
    }
    
    @Override
    public JpaExpression<Long> count(final Expression<?> argument) {
        return this.criteriaBuilder.count(argument);
    }
    
    @Override
    public JpaExpression<Long> count() {
        return this.criteriaBuilder.count();
    }
    
    @Override
    public JpaExpression<Long> countDistinct(final Expression<?> x) {
        return this.criteriaBuilder.countDistinct(x);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> neg(final Expression<N> x) {
        return this.criteriaBuilder.neg(x);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> abs(final Expression<N> x) {
        return this.criteriaBuilder.abs(x);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> sum(final Expression<? extends N> x, final Expression<? extends N> y) {
        return this.criteriaBuilder.sum(x, y);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> sum(final Expression<? extends N> x, final N y) {
        return this.criteriaBuilder.sum(x, y);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> sum(final N x, final Expression<? extends N> y) {
        return this.criteriaBuilder.sum(x, y);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> prod(final Expression<? extends N> x, final Expression<? extends N> y) {
        return this.criteriaBuilder.prod(x, y);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> prod(final Expression<? extends N> x, final N y) {
        return this.criteriaBuilder.prod(x, y);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> prod(final N x, final Expression<? extends N> y) {
        return this.criteriaBuilder.prod(x, y);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> diff(final Expression<? extends N> x, final Expression<? extends N> y) {
        return this.criteriaBuilder.diff(x, y);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> diff(final Expression<? extends N> x, final N y) {
        return this.criteriaBuilder.diff(x, y);
    }
    
    @Override
    public <N extends Number> JpaExpression<N> diff(final N x, final Expression<? extends N> y) {
        return this.criteriaBuilder.diff(x, y);
    }
    
    @Override
    public JpaExpression<Number> quot(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return this.criteriaBuilder.quot(x, y);
    }
    
    @Override
    public JpaExpression<Number> quot(final Expression<? extends Number> x, final Number y) {
        return this.criteriaBuilder.quot(x, y);
    }
    
    @Override
    public JpaExpression<Number> quot(final Number x, final Expression<? extends Number> y) {
        return this.criteriaBuilder.quot(x, y);
    }
    
    @Override
    public JpaExpression<Integer> mod(final Expression<Integer> x, final Expression<Integer> y) {
        return this.criteriaBuilder.mod(x, y);
    }
    
    @Override
    public JpaExpression<Integer> mod(final Expression<Integer> x, final Integer y) {
        return this.criteriaBuilder.mod(x, y);
    }
    
    @Override
    public JpaExpression<Integer> mod(final Integer x, final Expression<Integer> y) {
        return this.criteriaBuilder.mod(x, y);
    }
    
    @Override
    public JpaExpression<Double> sqrt(final Expression<? extends Number> x) {
        return this.criteriaBuilder.sqrt(x);
    }
    
    @Override
    public JpaExpression<Long> toLong(final Expression<? extends Number> number) {
        return this.criteriaBuilder.toLong(number);
    }
    
    @Override
    public JpaExpression<Integer> toInteger(final Expression<? extends Number> number) {
        return this.criteriaBuilder.toInteger(number);
    }
    
    @Override
    public JpaExpression<Float> toFloat(final Expression<? extends Number> number) {
        return this.criteriaBuilder.toFloat(number);
    }
    
    @Override
    public JpaExpression<Double> toDouble(final Expression<? extends Number> number) {
        return this.criteriaBuilder.toDouble(number);
    }
    
    @Override
    public JpaExpression<BigDecimal> toBigDecimal(final Expression<? extends Number> number) {
        return this.criteriaBuilder.toBigDecimal(number);
    }
    
    @Override
    public JpaExpression<BigInteger> toBigInteger(final Expression<? extends Number> number) {
        return this.criteriaBuilder.toBigInteger(number);
    }
    
    @Override
    public JpaExpression<String> toString(final Expression<Character> character) {
        return this.criteriaBuilder.toString(character);
    }
    
    @Override
    public <T> JpaExpression<T> literal(final T value) {
        return this.criteriaBuilder.literal(value);
    }
    
    @SafeVarargs
    @Override
    public final <T> List<? extends JpaExpression<T>> literals(final T... values) {
        return this.criteriaBuilder.literals(values);
    }
    
    @Override
    public <T> List<? extends JpaExpression<T>> literals(final List<T> values) {
        return this.criteriaBuilder.literals(values);
    }
    
    @Override
    public <T> JpaExpression<T> nullLiteral(final Class<T> resultClass) {
        return this.criteriaBuilder.nullLiteral(resultClass);
    }
    
    @Override
    public <T> JpaParameterExpression<T> parameter(final Class<T> paramClass) {
        return this.criteriaBuilder.parameter(paramClass);
    }
    
    @Override
    public <T> JpaParameterExpression<T> parameter(final Class<T> paramClass, final String name) {
        return this.criteriaBuilder.parameter(paramClass, name);
    }
    
    @Override
    public JpaExpression<String> concat(final Expression<String> x, final Expression<String> y) {
        return this.criteriaBuilder.concat(x, y);
    }
    
    @Override
    public JpaExpression<String> concat(final Expression<String> x, final String y) {
        return this.criteriaBuilder.concat(x, y);
    }
    
    @Override
    public JpaExpression<String> concat(final String x, final Expression<String> y) {
        return this.criteriaBuilder.concat(x, y);
    }
    
    @Override
    public JpaExpression<String> concat(final String x, final String y) {
        return this.criteriaBuilder.concat(x, y);
    }
    
    @Override
    public JpaFunction<String> substring(final Expression<String> x, final Expression<Integer> from) {
        return this.criteriaBuilder.substring(x, from);
    }
    
    @Override
    public JpaFunction<String> substring(final Expression<String> x, final int from) {
        return this.criteriaBuilder.substring(x, from);
    }
    
    @Override
    public JpaFunction<String> substring(final Expression<String> x, final Expression<Integer> from, final Expression<Integer> len) {
        return this.criteriaBuilder.substring(x, from, len);
    }
    
    @Override
    public JpaFunction<String> substring(final Expression<String> x, final int from, final int len) {
        return this.criteriaBuilder.substring(x, from, len);
    }
    
    @Override
    public JpaFunction<String> trim(final Expression<String> x) {
        return this.criteriaBuilder.trim(x);
    }
    
    @Override
    public JpaFunction<String> trim(final CriteriaBuilder.Trimspec ts, final Expression<String> x) {
        return this.criteriaBuilder.trim(ts, x);
    }
    
    @Override
    public JpaFunction<String> trim(final Expression<Character> t, final Expression<String> x) {
        return this.criteriaBuilder.trim(t, x);
    }
    
    @Override
    public JpaFunction<String> trim(final CriteriaBuilder.Trimspec ts, final Expression<Character> t, final Expression<String> x) {
        return this.criteriaBuilder.trim(ts, t, x);
    }
    
    @Override
    public JpaFunction<String> trim(final char t, final Expression<String> x) {
        return this.criteriaBuilder.trim(t, x);
    }
    
    @Override
    public JpaFunction<String> trim(final CriteriaBuilder.Trimspec ts, final char t, final Expression<String> x) {
        return this.criteriaBuilder.trim(ts, t, x);
    }
    
    @Override
    public JpaFunction<String> lower(final Expression<String> x) {
        return this.criteriaBuilder.lower(x);
    }
    
    @Override
    public JpaFunction<String> upper(final Expression<String> x) {
        return this.criteriaBuilder.upper(x);
    }
    
    @Override
    public JpaFunction<Integer> length(final Expression<String> x) {
        return this.criteriaBuilder.length(x);
    }
    
    @Override
    public JpaFunction<Integer> locate(final Expression<String> x, final Expression<String> pattern) {
        return this.criteriaBuilder.locate(x, pattern);
    }
    
    @Override
    public JpaFunction<Integer> locate(final Expression<String> x, final String pattern) {
        return this.criteriaBuilder.locate(x, pattern);
    }
    
    @Override
    public JpaFunction<Integer> locate(final Expression<String> x, final Expression<String> pattern, final Expression<Integer> from) {
        return this.criteriaBuilder.locate(x, pattern, from);
    }
    
    @Override
    public JpaFunction<Integer> locate(final Expression<String> x, final String pattern, final int from) {
        return this.criteriaBuilder.locate(x, pattern, from);
    }
    
    @Override
    public JpaFunction<Date> currentDate() {
        return this.criteriaBuilder.currentDate();
    }
    
    @Override
    public JpaFunction<Time> currentTime() {
        return this.criteriaBuilder.currentTime();
    }
    
    @Override
    public JpaFunction<Timestamp> currentTimestamp() {
        return this.criteriaBuilder.currentTimestamp();
    }
    
    @Override
    public JpaFunction<Instant> currentInstant() {
        return this.criteriaBuilder.currentInstant();
    }
    
    @Override
    public <T> JpaFunction<T> function(final String name, final Class<T> type, final Expression<?>... args) {
        return this.criteriaBuilder.function(name, type, args);
    }
    
    @Override
    public <Y> JpaExpression<Y> all(final Subquery<Y> subquery) {
        return this.criteriaBuilder.all(subquery);
    }
    
    @Override
    public <Y> JpaExpression<Y> some(final Subquery<Y> subquery) {
        return this.criteriaBuilder.some(subquery);
    }
    
    @Override
    public <Y> JpaExpression<Y> any(final Subquery<Y> subquery) {
        return this.criteriaBuilder.any(subquery);
    }
    
    @Override
    public <K, M extends Map<K, ?>> JpaExpression<Set<K>> keys(final M map) {
        return this.criteriaBuilder.keys(map);
    }
    
    @Override
    public <K, L extends List<?>> JpaExpression<Set<K>> indexes(final L list) {
        return this.criteriaBuilder.indexes(list);
    }
    
    @Override
    public <T> JpaExpression<T> value(final T value) {
        return this.criteriaBuilder.value(value);
    }
    
    @Override
    public <V, M extends Map<?, V>> Expression<Collection<V>> values(final M map) {
        return this.criteriaBuilder.values(map);
    }
    
    @Override
    public <C extends Collection<?>> JpaExpression<Integer> size(final Expression<C> collection) {
        return this.criteriaBuilder.size(collection);
    }
    
    @Override
    public <C extends Collection<?>> JpaExpression<Integer> size(final C collection) {
        return this.criteriaBuilder.size(collection);
    }
    
    @Override
    public <T> JpaCoalesce<T> coalesce() {
        return this.criteriaBuilder.coalesce();
    }
    
    @Override
    public <Y> JpaCoalesce<Y> coalesce(final Expression<? extends Y> x, final Expression<? extends Y> y) {
        return this.criteriaBuilder.coalesce(x, y);
    }
    
    @Override
    public <Y> JpaCoalesce<Y> coalesce(final Expression<? extends Y> x, final Y y) {
        return this.criteriaBuilder.coalesce(x, y);
    }
    
    @Override
    public <Y> JpaExpression<Y> nullif(final Expression<Y> x, final Expression<?> y) {
        return this.criteriaBuilder.nullif(x, y);
    }
    
    @Override
    public <Y> JpaExpression<Y> nullif(final Expression<Y> x, final Y y) {
        return this.criteriaBuilder.nullif(x, y);
    }
    
    @Override
    public <C, R> JpaSimpleCase<C, R> selectCase(final Expression<? extends C> expression) {
        return this.criteriaBuilder.selectCase(expression);
    }
    
    @Override
    public <R> JpaSearchedCase<R> selectCase() {
        return this.criteriaBuilder.selectCase();
    }
    
    @Override
    public JpaPredicate and(final Expression<Boolean> x, final Expression<Boolean> y) {
        return this.criteriaBuilder.and(x, y);
    }
    
    @Override
    public JpaPredicate and(final Predicate... restrictions) {
        return this.criteriaBuilder.and(restrictions);
    }
    
    @Override
    public JpaPredicate or(final Expression<Boolean> x, final Expression<Boolean> y) {
        return this.criteriaBuilder.or(x, y);
    }
    
    @Override
    public JpaPredicate or(final Predicate... restrictions) {
        return this.criteriaBuilder.or(restrictions);
    }
    
    @Override
    public JpaPredicate not(final Expression<Boolean> restriction) {
        return this.criteriaBuilder.not(restriction);
    }
    
    @Override
    public JpaPredicate conjunction() {
        return this.criteriaBuilder.conjunction();
    }
    
    @Override
    public JpaPredicate disjunction() {
        return this.criteriaBuilder.disjunction();
    }
    
    @Override
    public JpaPredicate isTrue(final Expression<Boolean> x) {
        return this.criteriaBuilder.isTrue(x);
    }
    
    @Override
    public JpaPredicate isFalse(final Expression<Boolean> x) {
        return this.criteriaBuilder.isFalse(x);
    }
    
    @Override
    public JpaPredicate isNull(final Expression<?> x) {
        return this.criteriaBuilder.isNull(x);
    }
    
    @Override
    public JpaPredicate isNotNull(final Expression<?> x) {
        return this.criteriaBuilder.isNotNull(x);
    }
    
    @Override
    public JpaPredicate equal(final Expression<?> x, final Expression<?> y) {
        return this.criteriaBuilder.equal(x, y);
    }
    
    @Override
    public JpaPredicate equal(final Expression<?> x, final Object y) {
        return this.criteriaBuilder.equal(x, y);
    }
    
    @Override
    public JpaPredicate notEqual(final Expression<?> x, final Expression<?> y) {
        return this.criteriaBuilder.notEqual(x, y);
    }
    
    @Override
    public JpaPredicate notEqual(final Expression<?> x, final Object y) {
        return this.criteriaBuilder.notEqual(x, y);
    }
    
    @Override
    public JpaPredicate distinctFrom(final Expression<?> x, final Expression<?> y) {
        return this.criteriaBuilder.distinctFrom(x, y);
    }
    
    @Override
    public JpaPredicate distinctFrom(final Expression<?> x, final Object y) {
        return this.criteriaBuilder.distinctFrom(x, y);
    }
    
    @Override
    public JpaPredicate notDistinctFrom(final Expression<?> x, final Expression<?> y) {
        return this.criteriaBuilder.notDistinctFrom(x, y);
    }
    
    @Override
    public JpaPredicate notDistinctFrom(final Expression<?> x, final Object y) {
        return this.criteriaBuilder.notDistinctFrom(x, y);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> JpaPredicate greaterThan(final Expression<? extends Y> x, final Expression<? extends Y> y) {
        return this.criteriaBuilder.greaterThan((Expression<? extends Comparable>)x, (Expression<? extends Comparable>)y);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> JpaPredicate greaterThan(final Expression<? extends Y> x, final Y y) {
        return this.criteriaBuilder.greaterThan(x, y);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> JpaPredicate greaterThanOrEqualTo(final Expression<? extends Y> x, final Expression<? extends Y> y) {
        return this.criteriaBuilder.greaterThanOrEqualTo((Expression<? extends Comparable>)x, (Expression<? extends Comparable>)y);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> JpaPredicate greaterThanOrEqualTo(final Expression<? extends Y> x, final Y y) {
        return this.criteriaBuilder.greaterThanOrEqualTo(x, y);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> JpaPredicate lessThan(final Expression<? extends Y> x, final Expression<? extends Y> y) {
        return this.criteriaBuilder.lessThan((Expression<? extends Comparable>)x, (Expression<? extends Comparable>)y);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> JpaPredicate lessThan(final Expression<? extends Y> x, final Y y) {
        return this.criteriaBuilder.lessThan(x, y);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> JpaPredicate lessThanOrEqualTo(final Expression<? extends Y> x, final Expression<? extends Y> y) {
        return this.criteriaBuilder.lessThanOrEqualTo((Expression<? extends Comparable>)x, (Expression<? extends Comparable>)y);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> JpaPredicate lessThanOrEqualTo(final Expression<? extends Y> x, final Y y) {
        return this.criteriaBuilder.lessThanOrEqualTo(x, y);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> JpaPredicate between(final Expression<? extends Y> value, final Expression<? extends Y> lower, final Expression<? extends Y> upper) {
        return this.criteriaBuilder.between((Expression<? extends Comparable>)value, (Expression<? extends Comparable>)lower, (Expression<? extends Comparable>)upper);
    }
    
    @Override
    public <Y extends Comparable<? super Y>> JpaPredicate between(final Expression<? extends Y> value, final Y lower, final Y upper) {
        return this.criteriaBuilder.between(value, lower, upper);
    }
    
    @Override
    public JpaPredicate gt(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return this.criteriaBuilder.gt(x, y);
    }
    
    @Override
    public JpaPredicate gt(final Expression<? extends Number> x, final Number y) {
        return this.criteriaBuilder.gt(x, y);
    }
    
    @Override
    public JpaPredicate ge(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return this.criteriaBuilder.ge(x, y);
    }
    
    @Override
    public JpaPredicate ge(final Expression<? extends Number> x, final Number y) {
        return this.criteriaBuilder.ge(x, y);
    }
    
    @Override
    public JpaPredicate lt(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return this.criteriaBuilder.lt(x, y);
    }
    
    @Override
    public JpaPredicate lt(final Expression<? extends Number> x, final Number y) {
        return this.criteriaBuilder.lt(x, y);
    }
    
    @Override
    public JpaPredicate le(final Expression<? extends Number> x, final Expression<? extends Number> y) {
        return this.criteriaBuilder.le(x, y);
    }
    
    @Override
    public JpaPredicate le(final Expression<? extends Number> x, final Number y) {
        return this.criteriaBuilder.le(x, y);
    }
    
    @Override
    public <C extends Collection<?>> JpaPredicate isEmpty(final Expression<C> collection) {
        return this.criteriaBuilder.isEmpty(collection);
    }
    
    @Override
    public <C extends Collection<?>> JpaPredicate isNotEmpty(final Expression<C> collection) {
        return this.criteriaBuilder.isNotEmpty(collection);
    }
    
    @Override
    public <E, C extends Collection<E>> JpaPredicate isMember(final Expression<E> elem, final Expression<C> collection) {
        return this.criteriaBuilder.isMember(elem, collection);
    }
    
    @Override
    public <E, C extends Collection<E>> JpaPredicate isMember(final E elem, final Expression<C> collection) {
        return this.criteriaBuilder.isMember(elem, collection);
    }
    
    @Override
    public <E, C extends Collection<E>> JpaPredicate isNotMember(final Expression<E> elem, final Expression<C> collection) {
        return this.criteriaBuilder.isNotMember(elem, collection);
    }
    
    @Override
    public <E, C extends Collection<E>> JpaPredicate isNotMember(final E elem, final Expression<C> collection) {
        return this.criteriaBuilder.isNotMember(elem, collection);
    }
    
    @Override
    public JpaPredicate like(final Expression<String> x, final Expression<String> pattern) {
        return this.criteriaBuilder.like(x, pattern);
    }
    
    @Override
    public JpaPredicate like(final Expression<String> x, final String pattern) {
        return this.criteriaBuilder.like(x, pattern);
    }
    
    @Override
    public JpaPredicate like(final Expression<String> x, final Expression<String> pattern, final Expression<Character> escapeChar) {
        return this.criteriaBuilder.like(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate like(final Expression<String> x, final Expression<String> pattern, final char escapeChar) {
        return this.criteriaBuilder.like(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate like(final Expression<String> x, final String pattern, final Expression<Character> escapeChar) {
        return this.criteriaBuilder.like(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate like(final Expression<String> x, final String pattern, final char escapeChar) {
        return this.criteriaBuilder.like(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate ilike(final Expression<String> x, final Expression<String> pattern) {
        return this.criteriaBuilder.ilike(x, pattern);
    }
    
    @Override
    public JpaPredicate ilike(final Expression<String> x, final String pattern) {
        return this.criteriaBuilder.ilike(x, pattern);
    }
    
    @Override
    public JpaPredicate ilike(final Expression<String> x, final Expression<String> pattern, final Expression<Character> escapeChar) {
        return this.criteriaBuilder.ilike(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate ilike(final Expression<String> x, final Expression<String> pattern, final char escapeChar) {
        return this.criteriaBuilder.ilike(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate ilike(final Expression<String> x, final String pattern, final Expression<Character> escapeChar) {
        return this.criteriaBuilder.ilike(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate ilike(final Expression<String> x, final String pattern, final char escapeChar) {
        return this.criteriaBuilder.ilike(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate notLike(final Expression<String> x, final Expression<String> pattern) {
        return this.criteriaBuilder.notLike(x, pattern);
    }
    
    @Override
    public JpaPredicate notLike(final Expression<String> x, final String pattern) {
        return this.criteriaBuilder.notLike(x, pattern);
    }
    
    @Override
    public JpaPredicate notLike(final Expression<String> x, final Expression<String> pattern, final Expression<Character> escapeChar) {
        return this.criteriaBuilder.notLike(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate notLike(final Expression<String> x, final Expression<String> pattern, final char escapeChar) {
        return this.criteriaBuilder.notLike(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate notLike(final Expression<String> x, final String pattern, final Expression<Character> escapeChar) {
        return this.criteriaBuilder.notLike(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate notLike(final Expression<String> x, final String pattern, final char escapeChar) {
        return this.criteriaBuilder.notLike(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate notIlike(final Expression<String> x, final Expression<String> pattern) {
        return this.criteriaBuilder.notIlike(x, pattern);
    }
    
    @Override
    public JpaPredicate notIlike(final Expression<String> x, final String pattern) {
        return this.criteriaBuilder.notIlike(x, pattern);
    }
    
    @Override
    public JpaPredicate notIlike(final Expression<String> x, final Expression<String> pattern, final Expression<Character> escapeChar) {
        return this.criteriaBuilder.notIlike(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate notIlike(final Expression<String> x, final Expression<String> pattern, final char escapeChar) {
        return this.criteriaBuilder.notIlike(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate notIlike(final Expression<String> x, final String pattern, final Expression<Character> escapeChar) {
        return this.criteriaBuilder.notIlike(x, pattern, escapeChar);
    }
    
    @Override
    public JpaPredicate notIlike(final Expression<String> x, final String pattern, final char escapeChar) {
        return this.criteriaBuilder.notIlike(x, pattern, escapeChar);
    }
    
    @Override
    public <T> JpaInPredicate<T> in(final Expression<? extends T> expression) {
        return this.criteriaBuilder.in(expression);
    }
    
    @SafeVarargs
    @Override
    public final <T> JpaInPredicate<T> in(final Expression<? extends T> expression, final Expression<? extends T>... values) {
        return this.criteriaBuilder.in(expression, values);
    }
    
    @SafeVarargs
    @Override
    public final <T> JpaInPredicate<T> in(final Expression<? extends T> expression, final T... values) {
        return this.criteriaBuilder.in(expression, values);
    }
    
    @Override
    public <T> JpaInPredicate<T> in(final Expression<? extends T> expression, final Collection<T> values) {
        return this.criteriaBuilder.in(expression, values);
    }
    
    @Override
    public JpaPredicate exists(final Subquery<?> subquery) {
        return this.criteriaBuilder.exists(subquery);
    }
    
    @Override
    public <M extends Map<?, ?>> JpaPredicate isMapEmpty(final JpaExpression<M> mapExpression) {
        return this.criteriaBuilder.isMapEmpty(mapExpression);
    }
    
    @Override
    public <M extends Map<?, ?>> JpaPredicate isMapNotEmpty(final JpaExpression<M> mapExpression) {
        return this.criteriaBuilder.isMapNotEmpty(mapExpression);
    }
    
    @Override
    public <M extends Map<?, ?>> JpaExpression<Integer> mapSize(final JpaExpression<M> mapExpression) {
        return this.criteriaBuilder.mapSize(mapExpression);
    }
    
    @Override
    public <M extends Map<?, ?>> JpaExpression<Integer> mapSize(final M map) {
        return this.criteriaBuilder.mapSize(map);
    }
    
    @Override
    public JpaOrder sort(final JpaExpression<?> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.sort(sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public JpaOrder sort(final JpaExpression<?> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence, final boolean ignoreCase) {
        return this.criteriaBuilder.sort(sortExpression, sortOrder, nullPrecedence, ignoreCase);
    }
    
    @Override
    public JpaOrder sort(final JpaExpression<?> sortExpression, final SortDirection sortOrder) {
        return this.criteriaBuilder.sort(sortExpression, sortOrder);
    }
    
    @Override
    public JpaOrder sort(final JpaExpression<?> sortExpression) {
        return this.criteriaBuilder.sort(sortExpression);
    }
    
    @Override
    public JpaOrder asc(final Expression<?> x) {
        return this.criteriaBuilder.asc(x);
    }
    
    @Override
    public JpaOrder desc(final Expression<?> x) {
        return this.criteriaBuilder.desc(x);
    }
    
    @Override
    public JpaOrder asc(final Expression<?> x, final boolean nullsFirst) {
        return this.criteriaBuilder.asc(x, nullsFirst);
    }
    
    @Override
    public JpaOrder desc(final Expression<?> x, final boolean nullsFirst) {
        return this.criteriaBuilder.desc(x, nullsFirst);
    }
    
    @Incubating
    @Override
    public JpaSearchOrder search(final JpaCteCriteriaAttribute cteAttribute, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.search(cteAttribute, sortOrder, nullPrecedence);
    }
    
    @Incubating
    @Override
    public JpaSearchOrder search(final JpaCteCriteriaAttribute cteAttribute, final SortDirection sortOrder) {
        return this.criteriaBuilder.search(cteAttribute, sortOrder);
    }
    
    @Incubating
    @Override
    public JpaSearchOrder search(final JpaCteCriteriaAttribute cteAttribute) {
        return this.criteriaBuilder.search(cteAttribute);
    }
    
    @Incubating
    @Override
    public JpaSearchOrder asc(final JpaCteCriteriaAttribute x) {
        return this.criteriaBuilder.asc(x);
    }
    
    @Incubating
    @Override
    public JpaSearchOrder desc(final JpaCteCriteriaAttribute x) {
        return this.criteriaBuilder.desc(x);
    }
    
    @Incubating
    @Override
    public JpaSearchOrder asc(final JpaCteCriteriaAttribute x, final boolean nullsFirst) {
        return this.criteriaBuilder.asc(x, nullsFirst);
    }
    
    @Incubating
    @Override
    public JpaSearchOrder desc(final JpaCteCriteriaAttribute x, final boolean nullsFirst) {
        return this.criteriaBuilder.desc(x, nullsFirst);
    }
    
    @Override
    public <T> JpaExpression<T> sql(final String pattern, final Class<T> type, final Expression<?>... arguments) {
        return this.criteriaBuilder.sql(pattern, type, arguments);
    }
    
    @Override
    public JpaFunction<String> format(final Expression<? extends TemporalAccessor> datetime, final String pattern) {
        return this.criteriaBuilder.format(datetime, pattern);
    }
    
    @Override
    public JpaFunction<Integer> year(final Expression<? extends TemporalAccessor> datetime) {
        return this.criteriaBuilder.year(datetime);
    }
    
    @Override
    public JpaFunction<Integer> month(final Expression<? extends TemporalAccessor> datetime) {
        return this.criteriaBuilder.month(datetime);
    }
    
    @Override
    public JpaFunction<Integer> day(final Expression<? extends TemporalAccessor> datetime) {
        return this.criteriaBuilder.day(datetime);
    }
    
    @Override
    public JpaFunction<Integer> hour(final Expression<? extends TemporalAccessor> datetime) {
        return this.criteriaBuilder.hour(datetime);
    }
    
    @Override
    public JpaFunction<Integer> minute(final Expression<? extends TemporalAccessor> datetime) {
        return this.criteriaBuilder.minute(datetime);
    }
    
    @Override
    public JpaFunction<Float> second(final Expression<? extends TemporalAccessor> datetime) {
        return this.criteriaBuilder.second(datetime);
    }
    
    @Override
    public <T extends TemporalAccessor> JpaFunction<T> truncate(final Expression<T> datetime, final TemporalUnit temporalUnit) {
        return this.criteriaBuilder.truncate(datetime, temporalUnit);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final String replacement, final int start) {
        return this.criteriaBuilder.overlay(string, replacement, start);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final int start) {
        return this.criteriaBuilder.overlay(string, replacement, start);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final String replacement, final Expression<Integer> start) {
        return this.criteriaBuilder.overlay(string, replacement, start);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final Expression<Integer> start) {
        return this.criteriaBuilder.overlay(string, replacement, start);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final String replacement, final int start, final int length) {
        return this.criteriaBuilder.overlay(string, replacement, start, length);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final int start, final int length) {
        return this.criteriaBuilder.overlay(string, replacement, start, length);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final String replacement, final Expression<Integer> start, final int length) {
        return this.criteriaBuilder.overlay(string, replacement, start, length);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final Expression<Integer> start, final int length) {
        return this.criteriaBuilder.overlay(string, replacement, start, length);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final String replacement, final int start, final Expression<Integer> length) {
        return this.criteriaBuilder.overlay(string, replacement, start, length);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final int start, final Expression<Integer> length) {
        return this.criteriaBuilder.overlay(string, replacement, start, length);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final String replacement, final Expression<Integer> start, final Expression<Integer> length) {
        return this.criteriaBuilder.overlay(string, replacement, start, length);
    }
    
    @Override
    public JpaFunction<String> overlay(final Expression<String> string, final Expression<String> replacement, final Expression<Integer> start, final Expression<Integer> length) {
        return this.criteriaBuilder.overlay(string, replacement, start, length);
    }
    
    @Override
    public JpaFunction<String> pad(final Expression<String> x, final int length) {
        return this.criteriaBuilder.pad(x, length);
    }
    
    @Override
    public JpaFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final int length) {
        return this.criteriaBuilder.pad(ts, x, length);
    }
    
    @Override
    public JpaFunction<String> pad(final Expression<String> x, final Expression<Integer> length) {
        return this.criteriaBuilder.pad(x, length);
    }
    
    @Override
    public JpaFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final Expression<Integer> length) {
        return this.criteriaBuilder.pad(ts, x, length);
    }
    
    @Override
    public JpaFunction<String> pad(final Expression<String> x, final int length, final char padChar) {
        return this.criteriaBuilder.pad(x, length, padChar);
    }
    
    @Override
    public JpaFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final int length, final char padChar) {
        return this.criteriaBuilder.pad(ts, x, length, padChar);
    }
    
    @Override
    public JpaFunction<String> pad(final Expression<String> x, final Expression<Integer> length, final char padChar) {
        return this.criteriaBuilder.pad(x, length, padChar);
    }
    
    @Override
    public JpaFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final Expression<Integer> length, final char padChar) {
        return this.criteriaBuilder.pad(ts, x, length, padChar);
    }
    
    @Override
    public JpaFunction<String> pad(final Expression<String> x, final int length, final Expression<Character> padChar) {
        return this.criteriaBuilder.pad(x, length, padChar);
    }
    
    @Override
    public JpaFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final int length, final Expression<Character> padChar) {
        return this.criteriaBuilder.pad(ts, x, length, padChar);
    }
    
    @Override
    public JpaFunction<String> pad(final Expression<String> x, final Expression<Integer> length, final Expression<Character> padChar) {
        return this.criteriaBuilder.pad(x, length, padChar);
    }
    
    @Override
    public JpaFunction<String> pad(final CriteriaBuilder.Trimspec ts, final Expression<String> x, final Expression<Integer> length, final Expression<Character> padChar) {
        return this.criteriaBuilder.pad(ts, x, length, padChar);
    }
    
    @Override
    public JpaFunction<String> repeat(final Expression<String> x, final Expression<Integer> times) {
        return this.criteriaBuilder.repeat(x, times);
    }
    
    @Override
    public JpaFunction<String> repeat(final Expression<String> x, final int times) {
        return this.criteriaBuilder.repeat(x, times);
    }
    
    @Override
    public JpaFunction<String> repeat(final String x, final Expression<Integer> times) {
        return this.criteriaBuilder.repeat(x, times);
    }
    
    @Override
    public JpaFunction<String> left(final Expression<String> x, final int length) {
        return this.criteriaBuilder.left(x, length);
    }
    
    @Override
    public JpaFunction<String> left(final Expression<String> x, final Expression<Integer> length) {
        return this.criteriaBuilder.left(x, length);
    }
    
    @Override
    public JpaFunction<String> right(final Expression<String> x, final int length) {
        return this.criteriaBuilder.right(x, length);
    }
    
    @Override
    public JpaFunction<String> right(final Expression<String> x, final Expression<Integer> length) {
        return this.criteriaBuilder.right(x, length);
    }
    
    @Override
    public JpaFunction<String> replace(final Expression<String> x, final String pattern, final String replacement) {
        return this.criteriaBuilder.replace(x, pattern, replacement);
    }
    
    @Override
    public JpaFunction<String> replace(final Expression<String> x, final String pattern, final Expression<String> replacement) {
        return this.criteriaBuilder.replace(x, pattern, replacement);
    }
    
    @Override
    public JpaFunction<String> replace(final Expression<String> x, final Expression<String> pattern, final String replacement) {
        return this.criteriaBuilder.replace(x, pattern, replacement);
    }
    
    @Override
    public JpaFunction<String> replace(final Expression<String> x, final Expression<String> pattern, final Expression<String> replacement) {
        return this.criteriaBuilder.replace(x, pattern, replacement);
    }
    
    @Override
    public JpaFunction<String> collate(final Expression<String> x, final String collation) {
        return this.criteriaBuilder.collate(x, collation);
    }
    
    @Override
    public JpaExpression<Double> log10(final Expression<? extends Number> x) {
        return this.criteriaBuilder.log10(x);
    }
    
    @Override
    public JpaExpression<Double> log(final Number b, final Expression<? extends Number> x) {
        return this.criteriaBuilder.log(b, x);
    }
    
    @Override
    public JpaExpression<Double> log(final Expression<? extends Number> b, final Expression<? extends Number> x) {
        return this.criteriaBuilder.log(b, x);
    }
    
    @Override
    public JpaExpression<Double> pi() {
        return this.criteriaBuilder.pi();
    }
    
    @Override
    public JpaExpression<Double> sin(final Expression<? extends Number> x) {
        return this.criteriaBuilder.sin(x);
    }
    
    @Override
    public JpaExpression<Double> cos(final Expression<? extends Number> x) {
        return this.criteriaBuilder.cos(x);
    }
    
    @Override
    public JpaExpression<Double> tan(final Expression<? extends Number> x) {
        return this.criteriaBuilder.tan(x);
    }
    
    @Override
    public JpaExpression<Double> asin(final Expression<? extends Number> x) {
        return this.criteriaBuilder.asin(x);
    }
    
    @Override
    public JpaExpression<Double> acos(final Expression<? extends Number> x) {
        return this.criteriaBuilder.acos(x);
    }
    
    @Override
    public JpaExpression<Double> atan(final Expression<? extends Number> x) {
        return this.criteriaBuilder.atan(x);
    }
    
    @Override
    public JpaExpression<Double> atan2(final Number y, final Expression<? extends Number> x) {
        return this.criteriaBuilder.atan2(y, x);
    }
    
    @Override
    public JpaExpression<Double> atan2(final Expression<? extends Number> y, final Number x) {
        return this.criteriaBuilder.atan2(y, x);
    }
    
    @Override
    public JpaExpression<Double> atan2(final Expression<? extends Number> y, final Expression<? extends Number> x) {
        return this.criteriaBuilder.atan2(y, x);
    }
    
    @Override
    public JpaExpression<Double> sinh(final Expression<? extends Number> x) {
        return this.criteriaBuilder.sinh(x);
    }
    
    @Override
    public JpaExpression<Double> cosh(final Expression<? extends Number> x) {
        return this.criteriaBuilder.cosh(x);
    }
    
    @Override
    public JpaExpression<Double> tanh(final Expression<? extends Number> x) {
        return this.criteriaBuilder.tanh(x);
    }
    
    @Override
    public JpaExpression<Double> degrees(final Expression<? extends Number> x) {
        return this.criteriaBuilder.degrees(x);
    }
    
    @Override
    public JpaExpression<Double> radians(final Expression<? extends Number> x) {
        return this.criteriaBuilder.radians(x);
    }
    
    @Override
    public JpaWindow createWindow() {
        return this.criteriaBuilder.createWindow();
    }
    
    @Override
    public JpaWindowFrame frameUnboundedPreceding() {
        return this.criteriaBuilder.frameUnboundedPreceding();
    }
    
    @Override
    public JpaWindowFrame frameBetweenPreceding(final int offset) {
        return this.criteriaBuilder.frameBetweenPreceding(offset);
    }
    
    @Override
    public JpaWindowFrame frameBetweenPreceding(final Expression<?> offset) {
        return this.criteriaBuilder.frameBetweenPreceding(offset);
    }
    
    @Override
    public JpaWindowFrame frameCurrentRow() {
        return this.criteriaBuilder.frameCurrentRow();
    }
    
    @Override
    public JpaWindowFrame frameBetweenFollowing(final int offset) {
        return this.criteriaBuilder.frameBetweenFollowing(offset);
    }
    
    @Override
    public JpaWindowFrame frameBetweenFollowing(final Expression<?> offset) {
        return this.criteriaBuilder.frameBetweenFollowing(offset);
    }
    
    @Override
    public JpaWindowFrame frameUnboundedFollowing() {
        return this.criteriaBuilder.frameUnboundedFollowing();
    }
    
    @Override
    public <T> JpaExpression<T> windowFunction(final String name, final Class<T> type, final JpaWindow window, final Expression<?>... args) {
        return this.criteriaBuilder.windowFunction(name, type, window, args);
    }
    
    @Override
    public JpaExpression<Long> rowNumber(final JpaWindow window) {
        return this.criteriaBuilder.rowNumber(window);
    }
    
    @Override
    public <T> JpaExpression<T> firstValue(final Expression<T> argument, final JpaWindow window) {
        return this.criteriaBuilder.firstValue(argument, window);
    }
    
    @Override
    public <T> JpaExpression<T> lastValue(final Expression<T> argument, final JpaWindow window) {
        return this.criteriaBuilder.lastValue(argument, window);
    }
    
    @Override
    public <T> JpaExpression<T> nthValue(final Expression<T> argument, final int n, final JpaWindow window) {
        return this.criteriaBuilder.nthValue(argument, n, window);
    }
    
    @Override
    public <T> JpaExpression<T> nthValue(final Expression<T> argument, final Expression<Integer> n, final JpaWindow window) {
        return this.criteriaBuilder.nthValue(argument, n, window);
    }
    
    @Override
    public JpaExpression<Long> rank(final JpaWindow window) {
        return this.criteriaBuilder.rank(window);
    }
    
    @Override
    public JpaExpression<Long> denseRank(final JpaWindow window) {
        return this.criteriaBuilder.denseRank(window);
    }
    
    @Override
    public JpaExpression<Double> percentRank(final JpaWindow window) {
        return this.criteriaBuilder.percentRank(window);
    }
    
    @Override
    public JpaExpression<Double> cumeDist(final JpaWindow window) {
        return this.criteriaBuilder.cumeDist(window);
    }
    
    @Override
    public <T> JpaExpression<T> functionAggregate(final String name, final Class<T> type, final JpaPredicate filter, final Expression<?>... args) {
        return this.criteriaBuilder.functionAggregate(name, type, filter, args);
    }
    
    @Override
    public <T> JpaExpression<T> functionAggregate(final String name, final Class<T> type, final JpaWindow window, final Expression<?>... args) {
        return this.criteriaBuilder.functionAggregate(name, type, window, args);
    }
    
    @Override
    public <T> JpaExpression<T> functionAggregate(final String name, final Class<T> type, final JpaPredicate filter, final JpaWindow window, final Expression<?>... args) {
        return this.criteriaBuilder.functionAggregate(name, type, filter, window, args);
    }
    
    @Override
    public <N extends Number> JpaExpression<Number> sum(final Expression<N> argument, final JpaPredicate filter) {
        return this.criteriaBuilder.sum(argument, filter);
    }
    
    @Override
    public <N extends Number> JpaExpression<Number> sum(final Expression<N> argument, final JpaWindow window) {
        return this.criteriaBuilder.sum(argument, window);
    }
    
    @Override
    public <N extends Number> JpaExpression<Number> sum(final Expression<N> argument, final JpaPredicate filter, final JpaWindow window) {
        return this.criteriaBuilder.sum(argument, filter, window);
    }
    
    @Override
    public <N extends Number> JpaExpression<Double> avg(final Expression<N> argument, final JpaPredicate filter) {
        return this.criteriaBuilder.avg(argument, filter);
    }
    
    @Override
    public <N extends Number> JpaExpression<Double> avg(final Expression<N> argument, final JpaWindow window) {
        return this.criteriaBuilder.avg(argument, window);
    }
    
    @Override
    public <N extends Number> JpaExpression<Double> avg(final Expression<N> argument, final JpaPredicate filter, final JpaWindow window) {
        return this.criteriaBuilder.avg(argument, filter, window);
    }
    
    @Override
    public JpaExpression<Long> count(final Expression<?> argument, final JpaPredicate filter) {
        return this.criteriaBuilder.count(argument, filter);
    }
    
    @Override
    public JpaExpression<Long> count(final Expression<?> argument, final JpaWindow window) {
        return this.criteriaBuilder.count(argument, window);
    }
    
    @Override
    public JpaExpression<Long> count(final Expression<?> argument, final JpaPredicate filter, final JpaWindow window) {
        return this.criteriaBuilder.count(argument, filter, window);
    }
    
    @Override
    public <T> JpaExpression<T> functionWithinGroup(final String name, final Class<T> type, final JpaOrder order, final Expression<?>... args) {
        return this.criteriaBuilder.functionWithinGroup(name, type, order, args);
    }
    
    @Override
    public <T> JpaExpression<T> functionWithinGroup(final String name, final Class<T> type, final JpaOrder order, final JpaPredicate filter, final Expression<?>... args) {
        return this.criteriaBuilder.functionWithinGroup(name, type, order, filter, args);
    }
    
    @Override
    public <T> JpaExpression<T> functionWithinGroup(final String name, final Class<T> type, final JpaOrder order, final JpaWindow window, final Expression<?>... args) {
        return this.criteriaBuilder.functionWithinGroup(name, type, order, window, args);
    }
    
    @Override
    public <T> JpaExpression<T> functionWithinGroup(final String name, final Class<T> type, final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<?>... args) {
        return this.criteriaBuilder.functionWithinGroup(name, type, order, filter, window, args);
    }
    
    @Override
    public JpaExpression<String> listagg(final JpaOrder order, final Expression<String> argument, final String separator) {
        return this.criteriaBuilder.listagg(order, argument, separator);
    }
    
    @Override
    public JpaExpression<String> listagg(final JpaOrder order, final Expression<String> argument, final Expression<String> separator) {
        return this.criteriaBuilder.listagg(order, argument, separator);
    }
    
    @Override
    public JpaExpression<String> listagg(final JpaOrder order, final JpaPredicate filter, final Expression<String> argument, final String separator) {
        return this.criteriaBuilder.listagg(order, filter, argument, separator);
    }
    
    @Override
    public JpaExpression<String> listagg(final JpaOrder order, final JpaPredicate filter, final Expression<String> argument, final Expression<String> separator) {
        return this.criteriaBuilder.listagg(order, filter, argument, separator);
    }
    
    @Override
    public JpaExpression<String> listagg(final JpaOrder order, final JpaWindow window, final Expression<String> argument, final String separator) {
        return this.criteriaBuilder.listagg(order, window, argument, separator);
    }
    
    @Override
    public JpaExpression<String> listagg(final JpaOrder order, final JpaWindow window, final Expression<String> argument, final Expression<String> separator) {
        return this.criteriaBuilder.listagg(order, window, argument, separator);
    }
    
    @Override
    public JpaExpression<String> listagg(final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<String> argument, final String separator) {
        return this.criteriaBuilder.listagg(order, filter, window, argument, separator);
    }
    
    @Override
    public JpaExpression<String> listagg(final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<String> argument, final Expression<String> separator) {
        return this.criteriaBuilder.listagg(order, filter, window, argument, separator);
    }
    
    @Override
    public <T> JpaExpression<T> mode(final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.mode(sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> JpaExpression<T> mode(final JpaPredicate filter, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.mode(filter, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> JpaExpression<T> mode(final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.mode(window, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> JpaExpression<T> mode(final JpaPredicate filter, final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.mode(filter, window, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> JpaExpression<T> percentileCont(final Expression<? extends Number> argument, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.percentileCont(argument, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> JpaExpression<T> percentileCont(final Expression<? extends Number> argument, final JpaPredicate filter, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.percentileCont(argument, filter, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> JpaExpression<T> percentileCont(final Expression<? extends Number> argument, final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.percentileCont(argument, window, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> JpaExpression<T> percentileCont(final Expression<? extends Number> argument, final JpaPredicate filter, final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.percentileCont(argument, filter, window, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> JpaExpression<T> percentileDisc(final Expression<? extends Number> argument, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.percentileDisc(argument, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> JpaExpression<T> percentileDisc(final Expression<? extends Number> argument, final JpaPredicate filter, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.percentileDisc(argument, filter, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> JpaExpression<T> percentileDisc(final Expression<? extends Number> argument, final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.percentileDisc(argument, window, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public <T> JpaExpression<T> percentileDisc(final Expression<? extends Number> argument, final JpaPredicate filter, final JpaWindow window, final Expression<T> sortExpression, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        return this.criteriaBuilder.percentileDisc(argument, filter, window, sortExpression, sortOrder, nullPrecedence);
    }
    
    @Override
    public JpaExpression<Long> rank(final JpaOrder order, final Expression<?>... arguments) {
        return this.criteriaBuilder.rank(order, arguments);
    }
    
    @Override
    public JpaExpression<Long> rank(final JpaOrder order, final JpaPredicate filter, final Expression<?>... arguments) {
        return this.criteriaBuilder.rank(order, filter, arguments);
    }
    
    @Override
    public JpaExpression<Long> rank(final JpaOrder order, final JpaWindow window, final Expression<?>... arguments) {
        return this.criteriaBuilder.rank(order, window, arguments);
    }
    
    @Override
    public JpaExpression<Long> rank(final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<?>... arguments) {
        return this.criteriaBuilder.rank(order, filter, window, arguments);
    }
    
    @Override
    public JpaExpression<Double> percentRank(final JpaOrder order, final Expression<?>... arguments) {
        return this.criteriaBuilder.percentRank(order, arguments);
    }
    
    @Override
    public JpaExpression<Double> percentRank(final JpaOrder order, final JpaPredicate filter, final Expression<?>... arguments) {
        return this.criteriaBuilder.percentRank(order, filter, arguments);
    }
    
    @Override
    public JpaExpression<Double> percentRank(final JpaOrder order, final JpaWindow window, final Expression<?>... arguments) {
        return this.criteriaBuilder.percentRank(order, window, arguments);
    }
    
    @Override
    public JpaExpression<Double> percentRank(final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<?>... arguments) {
        return this.criteriaBuilder.percentRank(order, filter, window, arguments);
    }
    
    @Override
    public JpaExpression<Duration> durationSum(final Expression<Duration> x, final Expression<Duration> y) {
        return this.criteriaBuilder.durationSum(x, y);
    }
    
    @Override
    public JpaExpression<Duration> durationSum(final Expression<Duration> x, final Duration y) {
        return this.criteriaBuilder.durationSum(x, y);
    }
    
    @Override
    public JpaExpression<Duration> durationDiff(final Expression<Duration> x, final Expression<Duration> y) {
        return this.criteriaBuilder.durationDiff(x, y);
    }
    
    @Override
    public JpaExpression<Duration> durationDiff(final Expression<Duration> x, final Duration y) {
        return this.criteriaBuilder.durationDiff(x, y);
    }
    
    @Override
    public JpaExpression<Duration> durationScaled(final Expression<? extends Number> number, final Expression<Duration> duration) {
        return this.criteriaBuilder.durationScaled(number, duration);
    }
    
    @Override
    public JpaExpression<Duration> durationScaled(final Number number, final Expression<Duration> duration) {
        return this.criteriaBuilder.durationScaled(number, duration);
    }
    
    @Override
    public JpaExpression<Duration> durationScaled(final Expression<? extends Number> number, final Duration duration) {
        return this.criteriaBuilder.durationScaled(number, duration);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<Duration> durationBetween(final Expression<T> x, final Expression<T> y) {
        return this.criteriaBuilder.durationBetween(x, y);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<Duration> durationBetween(final Expression<T> x, final T y) {
        return this.criteriaBuilder.durationBetween(x, y);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> addDuration(final Expression<T> datetime, final Expression<Duration> duration) {
        return this.criteriaBuilder.addDuration(datetime, duration);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> addDuration(final Expression<T> datetime, final Duration duration) {
        return this.criteriaBuilder.addDuration(datetime, duration);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> addDuration(final T datetime, final Expression<Duration> duration) {
        return this.criteriaBuilder.addDuration(datetime, duration);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> subtractDuration(final Expression<T> datetime, final Expression<Duration> duration) {
        return this.criteriaBuilder.subtractDuration(datetime, duration);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> subtractDuration(final Expression<T> datetime, final Duration duration) {
        return this.criteriaBuilder.subtractDuration(datetime, duration);
    }
    
    @Override
    public <T extends Temporal> JpaExpression<T> subtractDuration(final T datetime, final Expression<Duration> duration) {
        return this.criteriaBuilder.subtractDuration(datetime, duration);
    }
    
    @Override
    public JpaExpression<Long> durationByUnit(final TemporalUnit unit, final Expression<Duration> duration) {
        return this.criteriaBuilder.durationByUnit(unit, duration);
    }
    
    @Override
    public JpaExpression<Duration> duration(final long magnitude, final TemporalUnit unit) {
        return this.criteriaBuilder.duration(magnitude, unit);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayAgg(final JpaOrder order, final Expression<? extends T> argument) {
        return this.criteriaBuilder.arrayAgg(order, argument);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayAgg(final JpaOrder order, final JpaPredicate filter, final Expression<? extends T> argument) {
        return this.criteriaBuilder.arrayAgg(order, filter, argument);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayAgg(final JpaOrder order, final JpaWindow window, final Expression<? extends T> argument) {
        return this.criteriaBuilder.arrayAgg(order, window, argument);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayAgg(final JpaOrder order, final JpaPredicate filter, final JpaWindow window, final Expression<? extends T> argument) {
        return this.criteriaBuilder.arrayAgg(order, filter, window, argument);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayLiteral(final T... elements) {
        return this.criteriaBuilder.arrayLiteral(elements);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<Integer> arrayLength(final Expression<T[]> arrayExpression) {
        return this.criteriaBuilder.arrayLength(arrayExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<Integer> arrayPosition(final Expression<T[]> arrayExpression, final T element) {
        return this.criteriaBuilder.arrayPosition(arrayExpression, element);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<Integer> arrayPosition(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return this.criteriaBuilder.arrayPosition(arrayExpression, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<int[]> arrayPositions(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return this.criteriaBuilder.arrayPositions(arrayExpression, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<int[]> arrayPositions(final Expression<T[]> arrayExpression, final T element) {
        return this.criteriaBuilder.arrayPositions(arrayExpression, element);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<List<Integer>> arrayPositionsList(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return this.criteriaBuilder.arrayPositionsList(arrayExpression, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<List<Integer>> arrayPositionsList(final Expression<T[]> arrayExpression, final T element) {
        return this.criteriaBuilder.arrayPositionsList(arrayExpression, element);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayConcat(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return this.criteriaBuilder.arrayConcat(arrayExpression1, arrayExpression2);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayConcat(final Expression<T[]> arrayExpression1, final T[] array2) {
        return this.criteriaBuilder.arrayConcat(arrayExpression1, array2);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayConcat(final T[] array1, final Expression<T[]> arrayExpression2) {
        return this.criteriaBuilder.arrayConcat(array1, arrayExpression2);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayAppend(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return this.criteriaBuilder.arrayAppend(arrayExpression, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayAppend(final Expression<T[]> arrayExpression, final T element) {
        return this.criteriaBuilder.arrayAppend(arrayExpression, element);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayPrepend(final Expression<T> elementExpression, final Expression<T[]> arrayExpression) {
        return this.criteriaBuilder.arrayPrepend(elementExpression, arrayExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayPrepend(final T element, final Expression<T[]> arrayExpression) {
        return this.criteriaBuilder.arrayPrepend(element, arrayExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T> arrayGet(final Expression<T[]> arrayExpression, final Expression<Integer> indexExpression) {
        return this.criteriaBuilder.arrayGet(arrayExpression, indexExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T> arrayGet(final Expression<T[]> arrayExpression, final Integer index) {
        return this.criteriaBuilder.arrayGet(arrayExpression, index);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arraySet(final Expression<T[]> arrayExpression, final Expression<Integer> indexExpression, final Expression<T> elementExpression) {
        return this.criteriaBuilder.arraySet(arrayExpression, indexExpression, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arraySet(final Expression<T[]> arrayExpression, final Expression<Integer> indexExpression, final T element) {
        return this.criteriaBuilder.arraySet(arrayExpression, indexExpression, element);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arraySet(final Expression<T[]> arrayExpression, final Integer index, final Expression<T> elementExpression) {
        return this.criteriaBuilder.arraySet(arrayExpression, index, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arraySet(final Expression<T[]> arrayExpression, final Integer index, final T element) {
        return this.criteriaBuilder.arraySet(arrayExpression, index, element);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayRemove(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return this.criteriaBuilder.arrayRemove(arrayExpression, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayRemove(final Expression<T[]> arrayExpression, final T element) {
        return this.criteriaBuilder.arrayRemove(arrayExpression, element);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayRemoveIndex(final Expression<T[]> arrayExpression, final Expression<Integer> indexExpression) {
        return this.criteriaBuilder.arrayRemoveIndex(arrayExpression, indexExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayRemoveIndex(final Expression<T[]> arrayExpression, final Integer index) {
        return this.criteriaBuilder.arrayRemoveIndex(arrayExpression, index);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arraySlice(final Expression<T[]> arrayExpression, final Expression<Integer> lowerIndexExpression, final Expression<Integer> upperIndexExpression) {
        return this.criteriaBuilder.arraySlice(arrayExpression, lowerIndexExpression, upperIndexExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arraySlice(final Expression<T[]> arrayExpression, final Expression<Integer> lowerIndexExpression, final Integer upperIndex) {
        return this.criteriaBuilder.arraySlice(arrayExpression, lowerIndexExpression, upperIndex);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arraySlice(final Expression<T[]> arrayExpression, final Integer lowerIndex, final Expression<Integer> upperIndexExpression) {
        return this.criteriaBuilder.arraySlice(arrayExpression, lowerIndex, upperIndexExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arraySlice(final Expression<T[]> arrayExpression, final Integer lowerIndex, final Integer upperIndex) {
        return this.criteriaBuilder.arraySlice(arrayExpression, lowerIndex, upperIndex);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayReplace(final Expression<T[]> arrayExpression, final Expression<T> oldElementExpression, final Expression<T> newElementExpression) {
        return this.criteriaBuilder.arrayReplace(arrayExpression, oldElementExpression, newElementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayReplace(final Expression<T[]> arrayExpression, final Expression<T> oldElementExpression, final T newElement) {
        return this.criteriaBuilder.arrayReplace(arrayExpression, oldElementExpression, newElement);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayReplace(final Expression<T[]> arrayExpression, final T oldElement, final Expression<T> newElementExpression) {
        return this.criteriaBuilder.arrayReplace(arrayExpression, oldElement, newElementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayReplace(final Expression<T[]> arrayExpression, final T oldElement, final T newElement) {
        return this.criteriaBuilder.arrayReplace(arrayExpression, oldElement, newElement);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayTrim(final Expression<T[]> arrayExpression, final Expression<Integer> elementCountExpression) {
        return this.criteriaBuilder.arrayTrim(arrayExpression, elementCountExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayTrim(final Expression<T[]> arrayExpression, final Integer elementCount) {
        return this.criteriaBuilder.arrayTrim(arrayExpression, elementCount);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayFill(final Expression<T> elementExpression, final Expression<Integer> elementCountExpression) {
        return this.criteriaBuilder.arrayFill(elementExpression, elementCountExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayFill(final Expression<T> elementExpression, final Integer elementCount) {
        return this.criteriaBuilder.arrayFill(elementExpression, elementCount);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayFill(final T element, final Expression<Integer> elementCountExpression) {
        return this.criteriaBuilder.arrayFill(element, elementCountExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<T[]> arrayFill(final T element, final Integer elementCount) {
        return this.criteriaBuilder.arrayFill(element, elementCount);
    }
    
    @Incubating
    @Override
    public JpaExpression<String> arrayToString(final Expression<? extends Object[]> arrayExpression, final Expression<String> separatorExpression) {
        return this.criteriaBuilder.arrayToString(arrayExpression, separatorExpression);
    }
    
    @Incubating
    @Override
    public JpaExpression<String> arrayToString(final Expression<? extends Object[]> arrayExpression, final String separator) {
        return this.criteriaBuilder.arrayToString(arrayExpression, separator);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayContains(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return this.criteriaBuilder.arrayContains(arrayExpression, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayContains(final Expression<T[]> arrayExpression, final T element) {
        return this.criteriaBuilder.arrayContains(arrayExpression, element);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayContains(final T[] array, final Expression<T> elementExpression) {
        return this.criteriaBuilder.arrayContains(array, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayContainsNullable(final Expression<T[]> arrayExpression, final Expression<T> elementExpression) {
        return this.criteriaBuilder.arrayContainsNullable(arrayExpression, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayContainsNullable(final Expression<T[]> arrayExpression, final T element) {
        return this.criteriaBuilder.arrayContainsNullable(arrayExpression, element);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayContainsNullable(final T[] array, final Expression<T> elementExpression) {
        return this.criteriaBuilder.arrayContainsNullable(array, elementExpression);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayContainsAll(final Expression<T[]> arrayExpression, final Expression<T[]> subArrayExpression) {
        return this.criteriaBuilder.arrayContainsAll(arrayExpression, subArrayExpression);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayContainsAll(final Expression<T[]> arrayExpression, final T[] subArray) {
        return this.criteriaBuilder.arrayContainsAll(arrayExpression, subArray);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayContainsAll(final T[] array, final Expression<T[]> subArrayExpression) {
        return this.criteriaBuilder.arrayContainsAll(array, subArrayExpression);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayContainsAllNullable(final Expression<T[]> arrayExpression, final Expression<T[]> subArrayExpression) {
        return this.criteriaBuilder.arrayContainsAllNullable(arrayExpression, subArrayExpression);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayContainsAllNullable(final Expression<T[]> arrayExpression, final T[] subArray) {
        return this.criteriaBuilder.arrayContainsAllNullable(arrayExpression, subArray);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayContainsAllNullable(final T[] array, final Expression<T[]> subArrayExpression) {
        return this.criteriaBuilder.arrayContainsAllNullable(array, subArrayExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIncludes(final Expression<T[]> arrayExpression, final Expression<T[]> subArrayExpression) {
        return this.criteriaBuilder.arrayIncludes(arrayExpression, subArrayExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIncludes(final Expression<T[]> arrayExpression, final T[] subArray) {
        return this.criteriaBuilder.arrayIncludes(arrayExpression, subArray);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIncludes(final T[] array, final Expression<T[]> subArrayExpression) {
        return this.criteriaBuilder.arrayIncludes(array, subArrayExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIncludesNullable(final Expression<T[]> arrayExpression, final Expression<T[]> subArrayExpression) {
        return this.criteriaBuilder.arrayIncludesNullable(arrayExpression, subArrayExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIncludesNullable(final Expression<T[]> arrayExpression, final T[] subArray) {
        return this.criteriaBuilder.arrayIncludesNullable(arrayExpression, subArray);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIncludesNullable(final T[] array, final Expression<T[]> subArrayExpression) {
        return this.criteriaBuilder.arrayIncludesNullable(array, subArrayExpression);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayOverlaps(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return this.criteriaBuilder.arrayOverlaps(arrayExpression1, arrayExpression2);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayOverlaps(final Expression<T[]> arrayExpression1, final T[] array2) {
        return this.criteriaBuilder.arrayOverlaps(arrayExpression1, array2);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayOverlaps(final T[] array1, final Expression<T[]> arrayExpression2) {
        return this.criteriaBuilder.arrayOverlaps(array1, arrayExpression2);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayOverlapsNullable(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return this.criteriaBuilder.arrayOverlapsNullable(arrayExpression1, arrayExpression2);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayOverlapsNullable(final Expression<T[]> arrayExpression1, final T[] array2) {
        return this.criteriaBuilder.arrayOverlapsNullable(arrayExpression1, array2);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <T> JpaPredicate arrayOverlapsNullable(final T[] array1, final Expression<T[]> arrayExpression2) {
        return this.criteriaBuilder.arrayOverlapsNullable(array1, arrayExpression2);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIntersects(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return this.criteriaBuilder.arrayIntersects(arrayExpression1, arrayExpression2);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIntersects(final Expression<T[]> arrayExpression1, final T[] array2) {
        return this.criteriaBuilder.arrayIntersects(arrayExpression1, array2);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIntersects(final T[] array1, final Expression<T[]> arrayExpression2) {
        return this.criteriaBuilder.arrayIntersects(array1, arrayExpression2);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIntersectsNullable(final Expression<T[]> arrayExpression1, final Expression<T[]> arrayExpression2) {
        return this.criteriaBuilder.arrayIntersectsNullable(arrayExpression1, arrayExpression2);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIntersectsNullable(final Expression<T[]> arrayExpression1, final T[] array2) {
        return this.criteriaBuilder.arrayIntersectsNullable(arrayExpression1, array2);
    }
    
    @Incubating
    @Override
    public <T> JpaPredicate arrayIntersectsNullable(final T[] array1, final Expression<T[]> arrayExpression2) {
        return this.criteriaBuilder.arrayIntersectsNullable(array1, arrayExpression2);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<E>> JpaExpression<C> collectionLiteral(final E... elements) {
        return this.criteriaBuilder.collectionLiteral(elements);
    }
    
    @Incubating
    @Override
    public JpaExpression<Integer> collectionLength(final Expression<? extends Collection<?>> collectionExpression) {
        return this.criteriaBuilder.collectionLength(collectionExpression);
    }
    
    @Incubating
    @Override
    public <E> JpaExpression<Integer> collectionPosition(final Expression<? extends Collection<? extends E>> collectionExpression, final E element) {
        return this.criteriaBuilder.collectionPosition(collectionExpression, element);
    }
    
    @Incubating
    @Override
    public <E> JpaExpression<Integer> collectionPosition(final Expression<? extends Collection<? extends E>> collectionExpression, final Expression<E> elementExpression) {
        return this.criteriaBuilder.collectionPosition(collectionExpression, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<int[]> collectionPositions(final Expression<? extends Collection<? super T>> collectionExpression, final Expression<T> elementExpression) {
        return this.criteriaBuilder.collectionPositions(collectionExpression, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<int[]> collectionPositions(final Expression<? extends Collection<? super T>> collectionExpression, final T element) {
        return this.criteriaBuilder.collectionPositions(collectionExpression, element);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<List<Integer>> collectionPositionsList(final Expression<? extends Collection<? super T>> collectionExpression, final Expression<T> elementExpression) {
        return this.criteriaBuilder.collectionPositionsList(collectionExpression, elementExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<List<Integer>> collectionPositionsList(final Expression<? extends Collection<? super T>> collectionExpression, final T element) {
        return this.criteriaBuilder.collectionPositionsList(collectionExpression, element);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionConcat(final Expression<C> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.criteriaBuilder.collectionConcat(collectionExpression1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionConcat(final Expression<C> collectionExpression1, final Collection<? extends E> collection2) {
        return this.criteriaBuilder.collectionConcat(collectionExpression1, (Collection<?>)collection2);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionConcat(final C collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.criteriaBuilder.collectionConcat(collection1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionAppend(final Expression<C> collectionExpression, final Expression<? extends E> elementExpression) {
        return this.criteriaBuilder.collectionAppend(collectionExpression, (Expression<?>)elementExpression);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionAppend(final Expression<C> collectionExpression, final E element) {
        return this.criteriaBuilder.collectionAppend(collectionExpression, element);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionPrepend(final Expression<? extends E> elementExpression, final Expression<C> collectionExpression) {
        return this.criteriaBuilder.collectionPrepend((Expression<?>)elementExpression, collectionExpression);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionPrepend(final E element, final Expression<C> collectionExpression) {
        return this.criteriaBuilder.collectionPrepend(element, collectionExpression);
    }
    
    @Incubating
    @Override
    public <E> JpaExpression<E> collectionGet(final Expression<? extends Collection<E>> collectionExpression, final Expression<Integer> indexExpression) {
        return this.criteriaBuilder.collectionGet(collectionExpression, indexExpression);
    }
    
    @Incubating
    @Override
    public <E> JpaExpression<E> collectionGet(final Expression<? extends Collection<E>> collectionExpression, final Integer index) {
        return this.criteriaBuilder.collectionGet(collectionExpression, index);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionSet(final Expression<C> collectionExpression, final Expression<Integer> indexExpression, final Expression<? extends E> elementExpression) {
        return this.criteriaBuilder.collectionSet(collectionExpression, indexExpression, (Expression<?>)elementExpression);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionSet(final Expression<C> collectionExpression, final Expression<Integer> indexExpression, final E element) {
        return this.criteriaBuilder.collectionSet(collectionExpression, indexExpression, element);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionSet(final Expression<C> collectionExpression, final Integer index, final Expression<? extends E> elementExpression) {
        return this.criteriaBuilder.collectionSet(collectionExpression, index, (Expression<?>)elementExpression);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionSet(final Expression<C> collectionExpression, final Integer index, final E element) {
        return this.criteriaBuilder.collectionSet(collectionExpression, index, element);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionRemove(final Expression<C> collectionExpression, final Expression<? extends E> elementExpression) {
        return this.criteriaBuilder.collectionRemove(collectionExpression, (Expression<?>)elementExpression);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionRemove(final Expression<C> collectionExpression, final E element) {
        return this.criteriaBuilder.collectionRemove(collectionExpression, element);
    }
    
    @Incubating
    @Override
    public <C extends Collection<?>> JpaExpression<C> collectionRemoveIndex(final Expression<C> collectionExpression, final Expression<Integer> indexExpression) {
        return this.criteriaBuilder.collectionRemoveIndex(collectionExpression, indexExpression);
    }
    
    @Incubating
    @Override
    public <C extends Collection<?>> JpaExpression<C> collectionRemoveIndex(final Expression<C> collectionExpression, final Integer index) {
        return this.criteriaBuilder.collectionRemoveIndex(collectionExpression, index);
    }
    
    @Incubating
    @Override
    public <C extends Collection<?>> JpaExpression<C> collectionSlice(final Expression<C> collectionExpression, final Expression<Integer> lowerIndexExpression, final Expression<Integer> upperIndexExpression) {
        return this.criteriaBuilder.collectionSlice(collectionExpression, lowerIndexExpression, upperIndexExpression);
    }
    
    @Incubating
    @Override
    public <C extends Collection<?>> JpaExpression<C> collectionSlice(final Expression<C> collectionExpression, final Expression<Integer> lowerIndexExpression, final Integer upperIndex) {
        return this.criteriaBuilder.collectionSlice(collectionExpression, lowerIndexExpression, upperIndex);
    }
    
    @Incubating
    @Override
    public <C extends Collection<?>> JpaExpression<C> collectionSlice(final Expression<C> collectionExpression, final Integer lowerIndex, final Expression<Integer> upperIndexExpression) {
        return this.criteriaBuilder.collectionSlice(collectionExpression, lowerIndex, upperIndexExpression);
    }
    
    @Incubating
    @Override
    public <C extends Collection<?>> JpaExpression<C> collectionSlice(final Expression<C> collectionExpression, final Integer lowerIndex, final Integer upperIndex) {
        return this.criteriaBuilder.collectionSlice(collectionExpression, lowerIndex, upperIndex);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionReplace(final Expression<C> collectionExpression, final Expression<? extends E> oldElementExpression, final Expression<? extends E> newElementExpression) {
        return this.criteriaBuilder.collectionReplace(collectionExpression, (Expression<?>)oldElementExpression, (Expression<?>)newElementExpression);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionReplace(final Expression<C> collectionExpression, final Expression<? extends E> oldElementExpression, final E newElement) {
        return this.criteriaBuilder.collectionReplace(collectionExpression, oldElementExpression, newElement);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionReplace(final Expression<C> collectionExpression, final E oldElement, final Expression<? extends E> newElementExpression) {
        return this.criteriaBuilder.collectionReplace(collectionExpression, oldElement, newElementExpression);
    }
    
    @Incubating
    @Override
    public <E, C extends Collection<? super E>> JpaExpression<C> collectionReplace(final Expression<C> collectionExpression, final E oldElement, final E newElement) {
        return this.criteriaBuilder.collectionReplace(collectionExpression, oldElement, newElement);
    }
    
    @Incubating
    @Override
    public <C extends Collection<?>> JpaExpression<C> collectionTrim(final Expression<C> arrayExpression, final Expression<Integer> elementCountExpression) {
        return this.criteriaBuilder.collectionTrim(arrayExpression, elementCountExpression);
    }
    
    @Incubating
    @Override
    public <C extends Collection<?>> JpaExpression<C> collectionTrim(final Expression<C> arrayExpression, final Integer elementCount) {
        return this.criteriaBuilder.collectionTrim(arrayExpression, elementCount);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<Collection<T>> collectionFill(final Expression<T> elementExpression, final Expression<Integer> elementCountExpression) {
        return this.criteriaBuilder.collectionFill(elementExpression, elementCountExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<Collection<T>> collectionFill(final Expression<T> elementExpression, final Integer elementCount) {
        return this.criteriaBuilder.collectionFill(elementExpression, elementCount);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<Collection<T>> collectionFill(final T element, final Expression<Integer> elementCountExpression) {
        return this.criteriaBuilder.collectionFill(element, elementCountExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<Collection<T>> collectionFill(final T element, final Integer elementCount) {
        return this.criteriaBuilder.collectionFill(element, elementCount);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<String> collectionToString(final Expression<? extends Collection<?>> collectionExpression, final Expression<String> separatorExpression) {
        return this.criteriaBuilder.collectionToString(collectionExpression, separatorExpression);
    }
    
    @Incubating
    @Override
    public <T> JpaExpression<String> collectionToString(final Expression<? extends Collection<?>> collectionExpression, final String separator) {
        return this.criteriaBuilder.collectionToString(collectionExpression, separator);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionContains(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends E> elementExpression) {
        return this.criteriaBuilder.collectionContains((Expression<? extends Collection<Object>>)collectionExpression, (Expression<?>)elementExpression);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionContains(final Expression<? extends Collection<E>> collectionExpression, final E element) {
        return this.criteriaBuilder.collectionContains(collectionExpression, element);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionContains(final Collection<E> collection, final Expression<E> elementExpression) {
        return this.criteriaBuilder.collectionContains(collection, elementExpression);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionContainsNullable(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends E> elementExpression) {
        return this.criteriaBuilder.collectionContainsNullable((Expression<? extends Collection<Object>>)collectionExpression, (Expression<?>)elementExpression);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionContainsNullable(final Expression<? extends Collection<E>> collectionExpression, final E element) {
        return this.criteriaBuilder.collectionContainsNullable(collectionExpression, element);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionContainsNullable(final Collection<E> collection, final Expression<E> elementExpression) {
        return this.criteriaBuilder.collectionContainsNullable(collection, elementExpression);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionContainsAll(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.criteriaBuilder.collectionContainsAll((Expression<? extends Collection<Object>>)collectionExpression, (Expression<? extends Collection<?>>)subCollectionExpression);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionContainsAll(final Expression<? extends Collection<E>> collectionExpression, final Collection<? extends E> subCollection) {
        return this.criteriaBuilder.collectionContainsAll((Expression<? extends Collection<Object>>)collectionExpression, (Collection<?>)subCollection);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionContainsAll(final Collection<E> collection, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.criteriaBuilder.collectionContainsAll(collection, subCollectionExpression);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionContainsAllNullable(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.criteriaBuilder.collectionContainsAllNullable((Expression<? extends Collection<Object>>)collectionExpression, (Expression<? extends Collection<?>>)subCollectionExpression);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionContainsAllNullable(final Expression<? extends Collection<E>> collectionExpression, final Collection<? extends E> subCollection) {
        return this.criteriaBuilder.collectionContainsAllNullable((Expression<? extends Collection<Object>>)collectionExpression, (Collection<?>)subCollection);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionContainsAllNullable(final Collection<E> collection, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.criteriaBuilder.collectionContainsAllNullable(collection, subCollectionExpression);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIncludes(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.criteriaBuilder.collectionIncludes((Expression<? extends Collection<Object>>)collectionExpression, (Expression<? extends Collection<?>>)subCollectionExpression);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIncludes(final Expression<? extends Collection<E>> collectionExpression, final Collection<? extends E> subCollection) {
        return this.criteriaBuilder.collectionIncludes((Expression<? extends Collection<Object>>)collectionExpression, (Collection<?>)subCollection);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIncludes(final Collection<E> collection, final Expression<? extends Collection<? extends E>> subArrayExpression) {
        return this.criteriaBuilder.collectionIncludes(collection, subArrayExpression);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIncludesNullable(final Expression<? extends Collection<E>> collectionExpression, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.criteriaBuilder.collectionIncludesNullable((Expression<? extends Collection<Object>>)collectionExpression, (Expression<? extends Collection<?>>)subCollectionExpression);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIncludesNullable(final Expression<? extends Collection<E>> collectionExpression, final Collection<? extends E> subCollection) {
        return this.criteriaBuilder.collectionIncludesNullable((Expression<? extends Collection<Object>>)collectionExpression, (Collection<?>)subCollection);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIncludesNullable(final Collection<E> collection, final Expression<? extends Collection<? extends E>> subCollectionExpression) {
        return this.criteriaBuilder.collectionIncludesNullable(collection, subCollectionExpression);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionOverlaps(final Expression<? extends Collection<E>> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.criteriaBuilder.collectionOverlaps((Expression<? extends Collection<Object>>)collectionExpression1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionOverlaps(final Expression<? extends Collection<E>> collectionExpression1, final Collection<? extends E> collection2) {
        return this.criteriaBuilder.collectionOverlaps((Expression<? extends Collection<Object>>)collectionExpression1, (Collection<?>)collection2);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionOverlaps(final Collection<E> collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.criteriaBuilder.collectionOverlaps(collection1, collectionExpression2);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionOverlapsNullable(final Expression<? extends Collection<E>> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.criteriaBuilder.collectionOverlapsNullable((Expression<? extends Collection<Object>>)collectionExpression1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionOverlapsNullable(final Expression<? extends Collection<E>> collectionExpression1, final Collection<? extends E> collection2) {
        return this.criteriaBuilder.collectionOverlapsNullable((Expression<? extends Collection<Object>>)collectionExpression1, (Collection<?>)collection2);
    }
    
    @Deprecated(forRemoval = true)
    @Incubating
    @Override
    public <E> JpaPredicate collectionOverlapsNullable(final Collection<E> collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.criteriaBuilder.collectionOverlapsNullable(collection1, collectionExpression2);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIntersects(final Expression<? extends Collection<E>> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.criteriaBuilder.collectionIntersects((Expression<? extends Collection<Object>>)collectionExpression1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIntersects(final Expression<? extends Collection<E>> collectionExpression1, final Collection<? extends E> collection2) {
        return this.criteriaBuilder.collectionIntersects((Expression<? extends Collection<Object>>)collectionExpression1, (Collection<?>)collection2);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIntersects(final Collection<E> collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.criteriaBuilder.collectionIntersects(collection1, collectionExpression2);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIntersectsNullable(final Expression<? extends Collection<E>> collectionExpression1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.criteriaBuilder.collectionIntersectsNullable((Expression<? extends Collection<Object>>)collectionExpression1, (Expression<? extends Collection<?>>)collectionExpression2);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIntersectsNullable(final Expression<? extends Collection<E>> collectionExpression1, final Collection<? extends E> collection2) {
        return this.criteriaBuilder.collectionIntersectsNullable((Expression<? extends Collection<Object>>)collectionExpression1, (Collection<?>)collection2);
    }
    
    @Incubating
    @Override
    public <E> JpaPredicate collectionIntersectsNullable(final Collection<E> collection1, final Expression<? extends Collection<? extends E>> collectionExpression2) {
        return this.criteriaBuilder.collectionIntersectsNullable(collection1, collectionExpression2);
    }
}
