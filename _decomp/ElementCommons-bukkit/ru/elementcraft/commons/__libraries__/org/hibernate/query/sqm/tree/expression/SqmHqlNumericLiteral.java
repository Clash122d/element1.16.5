// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.math.BigInteger;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;

public class SqmHqlNumericLiteral<N extends Number> extends SqmLiteral<N>
{
    private final String literalValue;
    private final NumericTypeCategory typeCategory;
    
    public SqmHqlNumericLiteral(final String literalValue, final BasicDomainType<N> type, final NodeBuilder criteriaBuilder) {
        this(literalValue, interpretCategory(literalValue, type), type, criteriaBuilder);
    }
    
    public SqmHqlNumericLiteral(final String literalValue, final NumericTypeCategory typeCategory, final BasicDomainType<N> type, final NodeBuilder criteriaBuilder) {
        super(type, criteriaBuilder);
        this.literalValue = literalValue;
        this.typeCategory = typeCategory;
    }
    
    public String getUnparsedLiteralValue() {
        return this.literalValue;
    }
    
    @Override
    public N getLiteralValue() {
        return this.typeCategory.parseLiteralValue(this.literalValue);
    }
    
    public NumericTypeCategory getTypeCategory() {
        return this.typeCategory;
    }
    
    @Override
    public BasicDomainType<N> getNodeType() {
        return NullnessUtil.castNonNull(super.getNodeType());
    }
    
    @Override
    public BasicDomainType<N> getExpressible() {
        return this.getNodeType();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitHqlNumericLiteral((SqmHqlNumericLiteral<Number>)this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.literalValue);
        switch (this.typeCategory) {
            case BIG_DECIMAL: {
                sb.append("bd");
                break;
            }
            case FLOAT: {
                sb.append("f");
                break;
            }
            case BIG_INTEGER: {
                sb.append("bi");
                break;
            }
            case LONG: {
                sb.append("l");
                break;
            }
        }
    }
    
    @Override
    public String asLoggableText() {
        final StringBuilder stringBuilder = new StringBuilder();
        this.appendHqlString(stringBuilder);
        return stringBuilder.toString();
    }
    
    @Override
    public SqmHqlNumericLiteral<N> copy(final SqmCopyContext context) {
        return new SqmHqlNumericLiteral<N>(this.literalValue, this.typeCategory, this.getExpressible(), this.nodeBuilder());
    }
    
    private static <N extends Number> NumericTypeCategory interpretCategory(final String literalValue, final SqmExpressible<N> type) {
        assert type != null;
        final JavaType<N> javaTypeDescriptor = type.getExpressibleJavaType();
        assert javaTypeDescriptor != null;
        final Class<N> javaTypeClass = javaTypeDescriptor.getJavaTypeClass();
        if (BigDecimal.class.equals(javaTypeClass)) {
            return NumericTypeCategory.BIG_DECIMAL;
        }
        if (Double.class.equals(javaTypeClass)) {
            return NumericTypeCategory.DOUBLE;
        }
        if (Float.class.equals(javaTypeClass)) {
            return NumericTypeCategory.FLOAT;
        }
        if (BigInteger.class.equals(javaTypeClass)) {
            return NumericTypeCategory.BIG_INTEGER;
        }
        if (Long.class.equals(javaTypeClass)) {
            return NumericTypeCategory.LONG;
        }
        if (Short.class.equals(javaTypeClass) || Integer.class.equals(javaTypeClass)) {
            return NumericTypeCategory.INTEGER;
        }
        throw new TypeException(literalValue, javaTypeClass);
    }
    
    public static class TypeException extends HibernateException
    {
        public TypeException(final String literalValue, final Class<?> javaType) {
            super(String.format(Locale.ROOT, "Unexpected Java type [%s] for numeric literal - %s", javaType.getTypeName(), literalValue));
        }
    }
}
