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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameExclusion;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSortSpecification;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class SqmOver<T> extends AbstractSqmExpression<T>
{
    private final SqmExpression<T> expression;
    private final SqmWindow window;
    
    public SqmOver(final SqmExpression<T> expression, final SqmWindow window) {
        super(expression.getNodeType(), expression.nodeBuilder());
        this.expression = expression;
        this.window = window;
    }
    
    public SqmOver(final SqmExpression<T> expression, final List<SqmExpression<?>> partitions, final List<SqmSortSpecification> orderList, final FrameMode mode, final FrameKind startKind, final SqmExpression<?> startExpression, final FrameKind endKind, final SqmExpression<?> endExpression, final FrameExclusion exclusion) {
        this(expression, new SqmWindow(expression.nodeBuilder(), partitions, orderList, mode, startKind, startExpression, endKind, endExpression, exclusion));
    }
    
    @Override
    public SqmOver<T> copy(final SqmCopyContext context) {
        final SqmOver<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmOver<T> over = context.registerCopy(this, new SqmOver((SqmExpression<Object>)this.expression.copy(context), this.window.copy(context)));
        this.copyTo(over, context);
        return over;
    }
    
    public SqmExpression<T> getExpression() {
        return this.expression;
    }
    
    public SqmWindow getWindow() {
        return this.window;
    }
    
    @Override
    public SqmExpressible<T> getNodeType() {
        return this.expression.getNodeType();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitOver(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.expression.appendHqlString(sb);
        sb.append(" over (");
        this.window.appendHqlString(sb);
        sb.append(')');
    }
}
