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

public class SqmCollation extends SqmLiteral<String>
{
    public SqmCollation(final String value, final SqmExpressible<String> inherentType, final NodeBuilder nodeBuilder) {
        super(value, inherentType, nodeBuilder);
    }
    
    @Override
    public SqmCollation copy(final SqmCopyContext context) {
        final SqmCollation existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCollation expression = context.registerCopy(this, new SqmCollation(this.getLiteralValue(), this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Override
    public <R> R accept(final SemanticQueryWalker<R> walker) {
        return walker.visitCollation(this);
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.getLiteralValue());
    }
}
