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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;

public class SqmCollectionSize extends AbstractSqmExpression<Integer>
{
    private final SqmPath<?> pluralPath;
    
    public SqmCollectionSize(final SqmPath<?> pluralPath, final NodeBuilder nodeBuilder) {
        this(pluralPath, nodeBuilder.getIntegerType(), nodeBuilder);
    }
    
    public SqmCollectionSize(final SqmPath<?> pluralPath, final SqmExpressible<Integer> sizeType, final NodeBuilder nodeBuilder) {
        super(sizeType, nodeBuilder);
        this.pluralPath = pluralPath;
    }
    
    @Override
    public SqmCollectionSize copy(final SqmCopyContext context) {
        final SqmCollectionSize existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmCollectionSize expression = context.registerCopy(this, new SqmCollectionSize(this.pluralPath.copy(context), this.getNodeType(), this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    public SqmPath<?> getPluralPath() {
        return this.pluralPath;
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitPluralAttributeSizeFunction(this);
    }
    
    @Override
    public String asLoggableText() {
        return "SIZE(" + this.pluralPath.asLoggableText();
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("size(");
        this.pluralPath.appendHqlString(sb);
        sb.append(')');
    }
}
