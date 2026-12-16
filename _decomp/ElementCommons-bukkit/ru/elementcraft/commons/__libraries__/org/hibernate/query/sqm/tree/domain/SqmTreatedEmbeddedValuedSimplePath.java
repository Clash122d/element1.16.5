// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;

public class SqmTreatedEmbeddedValuedSimplePath<T, S extends T> extends SqmEmbeddedValuedSimplePath<S> implements SqmTreatedPath<T, S>
{
    private final SqmPath<T> wrappedPath;
    private final EmbeddableDomainType<S> treatTarget;
    
    public SqmTreatedEmbeddedValuedSimplePath(final SqmPath<T> wrappedPath, final EmbeddableDomainType<S> treatTarget) {
        super(wrappedPath.getNavigablePath().treatAs(treatTarget.getTypeName()), wrappedPath.getReferencedPathSource(), null, wrappedPath.nodeBuilder());
        this.wrappedPath = wrappedPath;
        this.treatTarget = treatTarget;
    }
    
    private SqmTreatedEmbeddedValuedSimplePath(final NavigablePath navigablePath, final SqmPath<T> wrappedPath, final EmbeddableDomainType<S> treatTarget) {
        super(navigablePath, wrappedPath.getReferencedPathSource(), null, wrappedPath.nodeBuilder());
        this.wrappedPath = wrappedPath;
        this.treatTarget = treatTarget;
    }
    
    @Override
    public SqmTreatedEmbeddedValuedSimplePath<T, S> copy(final SqmCopyContext context) {
        final SqmTreatedEmbeddedValuedSimplePath<T, S> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmTreatedEmbeddedValuedSimplePath<T, S> path = context.registerCopy(this, new SqmTreatedEmbeddedValuedSimplePath(this.getNavigablePath(), (SqmPath<Object>)this.wrappedPath.copy(context), (EmbeddableDomainType<Object>)this.treatTarget));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public EmbeddableDomainType<S> getTreatTarget() {
        return this.treatTarget;
    }
    
    @Override
    public SqmPath<T> getWrappedPath() {
        return this.wrappedPath;
    }
    
    @Override
    public SqmPathSource<S> getNodeType() {
        return this.treatTarget;
    }
    
    @Override
    public SqmPathSource<?> getResolvedModel() {
        return this.treatTarget;
    }
    
    @Override
    public EmbeddableDomainType<S> getReferencedPathSource() {
        return this.getTreatTarget();
    }
    
    @Override
    public SqmPath<?> getLhs() {
        return this.wrappedPath.getLhs();
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitTreatedPath(this);
    }
    
    @Override
    public SqmPath<?> resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        final SqmPath<?> sqmPath = this.get(name);
        creationState.getProcessingStateStack().getCurrent().getPathRegistry().register(sqmPath);
        return sqmPath;
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append("treat(");
        this.wrappedPath.appendHqlString(sb);
        sb.append(" as ");
        sb.append(this.treatTarget.getTypeName());
        sb.append(')');
    }
}
