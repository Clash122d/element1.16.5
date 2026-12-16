// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import java.util.Collection;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;

public interface JpaExpression<T> extends JpaSelection<T>, Expression<T>
{
    JpaExpression<Long> asLong();
    
    JpaExpression<Integer> asInteger();
    
    JpaExpression<Float> asFloat();
    
    JpaExpression<Double> asDouble();
    
    JpaExpression<BigDecimal> asBigDecimal();
    
    JpaExpression<BigInteger> asBigInteger();
    
    JpaExpression<String> asString();
    
     <X> JpaExpression<X> as(final Class<X> p0);
    
    JpaPredicate isNull();
    
    JpaPredicate isNotNull();
    
    JpaPredicate in(final Object... p0);
    
    JpaPredicate in(final Expression<?>... p0);
    
    JpaPredicate in(final Collection<?> p0);
    
    JpaPredicate in(final Expression<Collection<?>> p0);
    
    JpaPredicate equalTo(final Expression<T> p0);
    
    JpaPredicate equalTo(final T p0);
    
     <X> JpaExpression<X> cast(final Class<X> p0);
}
