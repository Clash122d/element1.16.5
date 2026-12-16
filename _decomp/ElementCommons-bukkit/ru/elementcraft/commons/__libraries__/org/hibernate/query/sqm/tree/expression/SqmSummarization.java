// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import java.util.List;

public class SqmSummarization<T> extends AbstractSqmExpression<T>
{
    private final Kind kind;
    private final List<SqmExpression<?>> groupings;
    
    public SqmSummarization(final Kind kind, final List<SqmExpression<?>> groupings, final NodeBuilder criteriaBuilder) {
        super(null, criteriaBuilder);
        this.kind = kind;
        this.groupings = groupings;
    }
    
    @Override
    public SqmSummarization<T> copy(final SqmCopyContext context) {
        final SqmSummarization<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final List<SqmExpression<?>> groupings = new ArrayList<SqmExpression<?>>(this.groupings.size());
        for (final SqmExpression<?> grouping : this.groupings) {
            groupings.add(grouping.copy(context));
        }
        final SqmSummarization<T> expression = context.registerCopy(this, new SqmSummarization(this.kind, groupings, this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    public Kind getKind() {
        return this.kind;
    }
    
    public List<SqmExpression<?>> getGroupings() {
        return this.groupings;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitSummarization(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.kind);
        sb.append(" (");
        this.groupings.get(0).appendHqlString(sb);
        for (int i = 1; i < this.groupings.size(); ++i) {
            sb.append(", ");
            this.groupings.get(i).appendHqlString(sb);
        }
        sb.append(')');
    }
    
    public enum Kind
    {
        ROLLUP, 
        CUBE;
    }
}
