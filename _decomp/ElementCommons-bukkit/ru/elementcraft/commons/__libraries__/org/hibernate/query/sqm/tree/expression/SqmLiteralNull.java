// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class SqmLiteralNull<T> extends SqmLiteral<T>
{
    private static final SqmExpressible<Object> NULL_TYPE;
    
    public SqmLiteralNull(final NodeBuilder nodeBuilder) {
        this(SqmLiteralNull.NULL_TYPE, nodeBuilder);
    }
    
    public SqmLiteralNull(final SqmExpressible<T> expressibleType, final NodeBuilder nodeBuilder) {
        super(expressibleType, nodeBuilder);
    }
    
    @Override
    public SqmLiteralNull<T> copy(final SqmCopyContext context) {
        final SqmLiteralNull<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmLiteralNull<T> expression = context.registerCopy(this, new SqmLiteralNull(this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitLiteral(this);
    }
    
    @Override
    public String asLoggableText() {
        return "<literal-null>";
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("null");
    }
    
    static {
        NULL_TYPE = NullSqmExpressible.NULL_SQM_EXPRESSIBLE;
    }
}
