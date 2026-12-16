// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnknownPathException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class SqmEnumLiteral<E extends Enum<E>> extends SqmLiteral<E> implements SqmExpressible<E>, SemanticPathPart
{
    private final E enumValue;
    private final EnumJavaType<E> referencedEnumTypeDescriptor;
    private final String enumValueName;
    
    public SqmEnumLiteral(final E enumValue, final EnumJavaType<E> referencedEnumTypeDescriptor, final String enumValueName, final NodeBuilder nodeBuilder) {
        super(null, nodeBuilder);
        this.enumValue = enumValue;
        this.referencedEnumTypeDescriptor = referencedEnumTypeDescriptor;
        this.enumValueName = enumValueName;
        this.setExpressibleType(this);
    }
    
    @Override
    public SqmEnumLiteral<E> copy(final SqmCopyContext context) {
        final SqmEnumLiteral<E> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmEnumLiteral<E> expression = context.registerCopy(this, new SqmEnumLiteral(this.enumValue, (EnumJavaType<Enum>)this.referencedEnumTypeDescriptor, this.enumValueName, this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Override
    public SqmExpressible<E> getExpressible() {
        return this;
    }
    
    @Override
    public DomainType<E> getSqmType() {
        return null;
    }
    
    public E getEnumValue() {
        return this.enumValue;
    }
    
    @Override
    public EnumJavaType<E> getExpressibleJavaType() {
        return this.referencedEnumTypeDescriptor;
    }
    
    @Override
    public Class<E> getBindableJavaType() {
        return this.getJavaTypeDescriptor().getJavaTypeClass();
    }
    
    @Override
    public SemanticPathPart resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        throw new UnknownPathException(String.format(Locale.ROOT, "Static enum reference [%s#%s] cannot be de-referenced", this.referencedEnumTypeDescriptor.getTypeName(), this.enumValueName));
    }
    
    @Override
    public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        throw new UnknownPathException(String.format(Locale.ROOT, "Static enum reference [%s#%s] cannot be de-referenced", this.referencedEnumTypeDescriptor.getTypeName(), this.enumValueName));
    }
    
    @Override
    public SqmExpression<Long> asLong() {
        return this.nodeBuilder().literal(Long.valueOf((long)this.getExpressibleJavaType().toOrdinal(this.enumValue)));
    }
    
    @Override
    public SqmExpression<Integer> asInteger() {
        return this.nodeBuilder().literal(this.getExpressibleJavaType().toOrdinal(this.enumValue));
    }
    
    @Override
    public SqmExpression<Float> asFloat() {
        return this.nodeBuilder().literal(Float.valueOf((float)this.getExpressibleJavaType().toOrdinal(this.enumValue)));
    }
    
    @Override
    public SqmExpression<Double> asDouble() {
        return this.nodeBuilder().literal(Double.valueOf((double)this.getExpressibleJavaType().toOrdinal(this.enumValue)));
    }
    
    @Override
    public SqmExpression<BigDecimal> asBigDecimal() {
        throw new UnsupportedOperationException("Enum literal cannot be cast to BigDecimal");
    }
    
    @Override
    public SqmExpression<BigInteger> asBigInteger() {
        throw new UnsupportedOperationException("Enum literal cannot be cast to BigInteger");
    }
    
    @Override
    public SqmExpression<String> asString() {
        return this.nodeBuilder().literal(this.getExpressibleJavaType().toName(this.enumValue));
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitEnumLiteral(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.enumValue.getDeclaringClass().getTypeName());
        sb.append('.');
        sb.append(this.enumValueName);
    }
}
