// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.function.Function;

public class SqmSelfRenderingExpression<T> extends AbstractSqmExpression<T>
{
    private final Function<SemanticQueryWalker, ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression> renderer;
    
    public SqmSelfRenderingExpression(final Function<SemanticQueryWalker, ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression> renderer, final SqmExpressible<T> type, final NodeBuilder criteriaBuilder) {
        super(type, criteriaBuilder);
        this.renderer = renderer;
    }
    
    @Override
    public SqmSelfRenderingExpression<T> copy(final SqmCopyContext context) {
        final SqmSelfRenderingExpression<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmSelfRenderingExpression<T> expression = context.registerCopy(this, new SqmSelfRenderingExpression(this.renderer, this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return (X)this.renderer.apply(walker);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        throw new UnsupportedOperationException();
    }
}
