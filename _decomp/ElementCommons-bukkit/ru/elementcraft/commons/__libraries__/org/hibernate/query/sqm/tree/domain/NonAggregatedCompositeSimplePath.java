// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class NonAggregatedCompositeSimplePath<T> extends SqmEntityValuedSimplePath<T>
{
    public NonAggregatedCompositeSimplePath(final NavigablePath navigablePath, final SqmPathSource<T> referencedPathSource, final SqmPath<?> lhs, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedPathSource, lhs, nodeBuilder);
        assert referencedPathSource.getSqmPathType() instanceof EntityType;
    }
    
    @Override
    public NonAggregatedCompositeSimplePath<T> copy(final SqmCopyContext context) {
        final NonAggregatedCompositeSimplePath<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmPath<?> lhsCopy = this.getLhs().copy(context);
        final NonAggregatedCompositeSimplePath<T> path = context.registerCopy(this, new NonAggregatedCompositeSimplePath(this.getNavigablePathCopy(lhsCopy), this.getModel(), lhsCopy, this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitNonAggregatedCompositeValuedPath(this);
    }
    
    @Override
    public <S extends T> SqmTreatedPath<T, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        throw new FunctionArgumentException("Non-aggregate composite paths cannot be TREAT-ed");
    }
}
