// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import java.math.BigInteger;
import java.math.BigDecimal;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;

public interface SqmExpression<T> extends SqmSelectableNode<T>, JpaExpression<T>
{
    SqmExpressible<T> getNodeType();
    
    @Internal
    void applyInferableType(final SqmExpressible<?> p0);
    
    default void visitSubSelectableNodes(final Consumer<SqmSelectableNode<?>> jpaSelectionConsumer) {
        jpaSelectionConsumer.accept(this);
    }
    
    SqmExpression<Long> asLong();
    
    SqmExpression<Integer> asInteger();
    
    SqmExpression<Float> asFloat();
    
    SqmExpression<Double> asDouble();
    
    SqmExpression<BigDecimal> asBigDecimal();
    
    SqmExpression<BigInteger> asBigInteger();
    
    SqmExpression<String> asString();
    
     <X> SqmExpression<X> as(final Class<X> p0);
    
    SqmPredicate isNull();
    
    SqmPredicate isNotNull();
    
    SqmPredicate equalTo(final Expression<T> p0);
    
    SqmPredicate equalTo(final T p0);
    
    SqmPredicate in(final Object... p0);
    
    SqmPredicate in(final Expression<?>... p0);
    
    SqmPredicate in(final Collection<?> p0);
    
    SqmPredicate in(final Expression<Collection<?>> p0);
    
    SqmExpression<T> copy(final SqmCopyContext p0);
    
    default <X> SqmExpression<X> castAs(final DomainType<X> type) {
        if (this.getNodeType() == type) {
            return (SqmExpression<X>)this;
        }
        final QueryEngine queryEngine = this.nodeBuilder().getQueryEngine();
        final SqmCastTarget<T> target = new SqmCastTarget<T>((ReturnableType)type, this.nodeBuilder());
        return (SqmExpression<X>)queryEngine.getSqmFunctionRegistry().findFunctionDescriptor("cast").generateSqmExpression(Arrays.asList(this, target), (ReturnableType<Object>)(ReturnableType)type, queryEngine);
    }
    
    default <X> SqmExpression<X> cast(final Class<X> type) {
        return this.castAs(this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(type));
    }
}
