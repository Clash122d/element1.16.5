// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Selection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaSelection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnknownPathException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import java.math.BigInteger;
import java.math.BigDecimal;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.predicate.SqmPredicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.QueryException;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class SqmFieldLiteral<T> implements SqmExpression<T>, SqmExpressible<T>, SqmSelectableNode<T>, SemanticPathPart
{
    private final T value;
    private final JavaType<T> fieldJavaType;
    private final String fieldName;
    private final NodeBuilder nodeBuilder;
    private SqmExpressible<T> expressible;
    
    public SqmFieldLiteral(final Field field, final JavaType<T> fieldJavaType, final NodeBuilder nodeBuilder) {
        this(extractValue(field), (JavaType<Object>)fieldJavaType, field.getName(), nodeBuilder);
    }
    
    public SqmFieldLiteral(final T value, final JavaType<T> fieldJavaType, final String fieldName, final NodeBuilder nodeBuilder) {
        this.value = value;
        this.fieldJavaType = fieldJavaType;
        this.fieldName = fieldName;
        this.nodeBuilder = nodeBuilder;
        this.expressible = this;
    }
    
    private static <T> T extractValue(final Field field) {
        try {
            return (T)field.get(null);
        }
        catch (final IllegalAccessException e) {
            throw new QueryException("Could not access Field value for SqmFieldLiteral", e);
        }
    }
    
    @Override
    public SqmFieldLiteral<T> copy(final SqmCopyContext context) {
        final SqmFieldLiteral<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        return context.registerCopy(this, new SqmFieldLiteral(this.value, (JavaType<Object>)this.fieldJavaType, this.fieldName, this.nodeBuilder()));
    }
    
    public T getValue() {
        return this.value;
    }
    
    public String getFieldName() {
        return this.fieldName;
    }
    
    public NodeBuilder getNodeBuilder() {
        return this.nodeBuilder;
    }
    
    @Override
    public SqmExpressible<T> getNodeType() {
        return this.expressible;
    }
    
    @Override
    public void applyInferableType(final SqmExpressible<?> type) {
    }
    
    @Override
    public JavaType<T> getExpressibleJavaType() {
        if (this.expressible == this) {
            return this.fieldJavaType;
        }
        return this.expressible.getExpressibleJavaType();
    }
    
    @Override
    public JavaType<T> getJavaTypeDescriptor() {
        return this.getExpressibleJavaType();
    }
    
    @Override
    public Class<T> getBindableJavaType() {
        return this.getJavaTypeDescriptor().getJavaTypeClass();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitFieldLiteral(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        SqmLiteral.appendHqlString(sb, this.getJavaTypeDescriptor(), this.getValue());
    }
    
    @Override
    public NodeBuilder nodeBuilder() {
        return this.nodeBuilder;
    }
    
    @Override
    public SqmPredicate isNull() {
        return this.nodeBuilder().isNull((Expression<?>)this);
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
    public SqmPredicate isNotNull() {
        return this.nodeBuilder().isNotNull((Expression<?>)this);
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
    public SqmExpression<Long> asLong() {
        return (SqmExpression<Long>)this;
    }
    
    @Override
    public SqmExpression<Integer> asInteger() {
        return (SqmExpression<Integer>)this;
    }
    
    @Override
    public SqmExpression<Float> asFloat() {
        return (SqmExpression<Float>)this;
    }
    
    @Override
    public SqmExpression<Double> asDouble() {
        return (SqmExpression<Double>)this;
    }
    
    @Override
    public SqmExpression<BigDecimal> asBigDecimal() {
        return (SqmExpression<BigDecimal>)this;
    }
    
    @Override
    public SqmExpression<BigInteger> asBigInteger() {
        return (SqmExpression<BigInteger>)this;
    }
    
    @Override
    public SqmExpression<String> asString() {
        return (SqmExpression<String>)this;
    }
    
    @Override
    public <X> SqmExpression<X> as(final Class<X> type) {
        return null;
    }
    
    @Override
    public SemanticPathPart resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        throw new UnknownPathException(String.format(Locale.ROOT, "Static field reference [%s#%s] cannot be de-referenced", this.fieldJavaType.getTypeName(), this.fieldName));
    }
    
    @Override
    public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        throw new UnknownPathException(String.format(Locale.ROOT, "Static field reference [%s#%s] cannot be de-referenced", this.fieldJavaType.getTypeName(), this.fieldName));
    }
    
    @Override
    public boolean isCompoundSelection() {
        return false;
    }
    
    @Override
    public List<? extends JpaSelection<?>> getSelectionItems() {
        throw new IllegalStateException("Not a compound selection");
    }
    
    @Override
    public JpaSelection<T> alias(final String name) {
        return null;
    }
    
    @Override
    public String getAlias() {
        return null;
    }
    
    @Override
    public DomainType<T> getSqmType() {
        return null;
    }
}
