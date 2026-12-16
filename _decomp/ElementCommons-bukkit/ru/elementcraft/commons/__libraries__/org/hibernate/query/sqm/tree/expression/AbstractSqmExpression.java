// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmTreeCreationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmCriteriaNodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaSelection;

public abstract class AbstractSqmExpression<T> extends AbstractJpaSelection<T> implements SqmExpression<T>
{
    public AbstractSqmExpression(final SqmExpressible<? super T> type, final NodeBuilder criteriaBuilder) {
        super(type, criteriaBuilder);
    }
    
    @Override
    public SqmCriteriaNodeBuilder nodeBuilder() {
        return (SqmCriteriaNodeBuilder)super.nodeBuilder();
    }
    
    @Override
    public void applyInferableType(final SqmExpressible<?> type) {
    }
    
    protected void internalApplyInferableType(final SqmExpressible<?> newType) {
        SqmTreeCreationLogger.LOGGER.debugf("Applying inferable type to SqmExpression [%s] : %s -> %s", this, this.getExpressible(), newType);
        this.setExpressibleType(QueryHelper.highestPrecedenceType2(newType, this.getExpressible()));
    }
    
    private <B> SqmExpression<B> castToBasicType(final Class<B> javaType) {
        return this.castAs(this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(javaType));
    }
    
    @Override
    public SqmExpression<Long> asLong() {
        return this.castToBasicType(Long.class);
    }
    
    @Override
    public SqmExpression<Integer> asInteger() {
        return this.castToBasicType(Integer.class);
    }
    
    @Override
    public SqmExpression<Float> asFloat() {
        return this.castToBasicType(Float.class);
    }
    
    @Override
    public SqmExpression<Double> asDouble() {
        return this.castToBasicType(Double.class);
    }
    
    @Override
    public SqmExpression<BigDecimal> asBigDecimal() {
        return this.castToBasicType(BigDecimal.class);
    }
    
    @Override
    public SqmExpression<BigInteger> asBigInteger() {
        return this.castToBasicType(BigInteger.class);
    }
    
    @Override
    public SqmExpression<String> asString() {
        return this.castToBasicType(String.class);
    }
    
    @Override
    public <X> SqmExpression<X> as(final Class<X> type) {
        final BasicType<X> basicTypeForJavaType = this.nodeBuilder().getTypeConfiguration().getBasicTypeForJavaType(type);
        if (basicTypeForJavaType == null) {
            throw new IllegalArgumentException("Can't cast expression to unknown type: " + type.getCanonicalName());
        }
        return new AsWrapperSqmExpression<X>(basicTypeForJavaType, this);
    }
    
    @Override
    public SqmPredicate isNull() {
        return this.nodeBuilder().isNull((Expression<?>)this);
    }
    
    @Override
    public SqmPredicate isNotNull() {
        return this.nodeBuilder().isNotNull((Expression<?>)this);
    }
    
    @Override
    public SqmPredicate equalTo(final Expression<T> that) {
        return this.nodeBuilder().equal((Expression<?>)this, (Expression<?>)that);
    }
    
    @Override
    public SqmPredicate equalTo(final T that) {
        return this.nodeBuilder().equal((Expression<?>)this, (Object)that);
    }
    
    @Override
    public SqmPredicate in(final Object... values) {
        return this.nodeBuilder().in((Expression<?>)this, values);
    }
    
    @Override
    public SqmPredicate in(final Expression<?>... values) {
        return this.nodeBuilder().in((Expression<?>)this, values);
    }
    
    @Override
    public SqmPredicate in(final Collection<?> values) {
        return this.nodeBuilder().in((Expression<?>)this, values);
    }
    
    @Override
    public SqmPredicate in(final Expression<Collection<?>> values) {
        return this.nodeBuilder().in((Expression<?>)this, (Expression<?>[])new Expression[] { values });
    }
    
    @Override
    public JavaType<T> getJavaTypeDescriptor() {
        return (this.getNodeType() == null) ? null : this.getNodeType().getExpressibleJavaType();
    }
}
