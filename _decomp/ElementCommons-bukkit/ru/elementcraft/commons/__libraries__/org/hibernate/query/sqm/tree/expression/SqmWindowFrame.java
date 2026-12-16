// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.FrameKind;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaWindowFrame;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;

@Incubating
public class SqmWindowFrame extends AbstractSqmNode implements JpaWindowFrame
{
    private final FrameKind kind;
    private final SqmExpression<?> expression;
    
    public SqmWindowFrame(final NodeBuilder nodeBuilder, final FrameKind kind) {
        this(nodeBuilder, kind, null);
    }
    
    public SqmWindowFrame(final NodeBuilder nodeBuilder, final FrameKind kind, final SqmExpression<?> expression) {
        super(nodeBuilder);
        this.kind = kind;
        this.expression = expression;
    }
    
    @Override
    public FrameKind getKind() {
        return this.kind;
    }
    
    @Override
    public SqmExpression<?> getExpression() {
        return this.expression;
    }
    
    @Override
    public SqmWindowFrame copy(final SqmCopyContext context) {
        final SqmWindowFrame existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        return context.registerCopy(this, new SqmWindowFrame(this.nodeBuilder(), this.kind, (this.expression == null) ? null : this.expression.copy(context)));
    }
}
