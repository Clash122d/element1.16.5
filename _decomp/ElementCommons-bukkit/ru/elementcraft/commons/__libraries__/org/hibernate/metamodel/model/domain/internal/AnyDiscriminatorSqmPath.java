// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.AbstractSqmPath;

public class AnyDiscriminatorSqmPath<T> extends AbstractSqmPath<T> implements DiscriminatorSqmPath<T>
{
    protected AnyDiscriminatorSqmPath(final NavigablePath navigablePath, final SqmPathSource<T> referencedPathSource, final SqmPath<?> lhs, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedPathSource, lhs, nodeBuilder);
    }
    
    @Override
    public AnyDiscriminatorSqmPath<T> copy(final SqmCopyContext context) {
        final AnyDiscriminatorSqmPath<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        return context.registerCopy(this, (AnyDiscriminatorSqmPath)this.getLhs().copy(context).type());
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitAnyDiscriminatorTypeExpression(this);
    }
    
    @Override
    public AnyDiscriminatorSqmPathSource<T> getExpressible() {
        return (AnyDiscriminatorSqmPathSource)this.getNodeType();
    }
}
