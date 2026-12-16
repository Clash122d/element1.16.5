// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.QueryLiteralHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class SqmLiteral<T> extends AbstractSqmExpression<T>
{
    private final T value;
    
    public SqmLiteral(final T value, final SqmExpressible<? super T> inherentType, final NodeBuilder nodeBuilder) {
        super(inherentType, nodeBuilder);
        assert value != null && (inherentType == null || inherentType.getExpressibleJavaType().isInstance(value));
        this.value = value;
    }
    
    protected SqmLiteral(final SqmExpressible<T> inherentType, final NodeBuilder nodeBuilder) {
        super(inherentType, nodeBuilder);
        this.value = null;
    }
    
    @Override
    public SqmLiteral<T> copy(final SqmCopyContext context) {
        final SqmLiteral<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmLiteral<T> expression = context.registerCopy(this, new SqmLiteral(this.getLiteralValue(), this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    public T getLiteralValue() {
        return this.value;
    }
    
    @Override
    public <R> R accept(final SemanticQueryWalker<R> walker) {
        return walker.visitLiteral(this);
    }
    
    @Override
    public String asLoggableText() {
        return "Literal( " + this.getLiteralValue();
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        appendHqlString(sb, this.getJavaTypeDescriptor(), this.getLiteralValue());
    }
    
    public static <T> void appendHqlString(final StringBuilder sb, final JavaType<T> javaType, final T value) {
        if (value == null) {
            sb.append("null");
        }
        else {
            final String string = javaType.toString(value);
            if (javaType.getJavaTypeClass() == String.class) {
                QueryLiteralHelper.appendStringLiteral(sb, string);
            }
            else {
                sb.append(string);
            }
        }
    }
}
