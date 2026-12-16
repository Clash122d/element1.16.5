// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;

public class SqmTreatedRoot<T, S extends T> extends SqmRoot<S> implements SqmTreatedPath<T, S>
{
    private final SqmRoot<T> wrappedPath;
    private final EntityDomainType<S> treatTarget;
    
    public SqmTreatedRoot(final SqmRoot<T> wrappedPath, final EntityDomainType<S> treatTarget) {
        super(wrappedPath.getNavigablePath().treatAs(treatTarget.getHibernateEntityName()), (EntityDomainType)wrappedPath.getReferencedPathSource(), null, wrappedPath.nodeBuilder());
        this.wrappedPath = wrappedPath;
        this.treatTarget = treatTarget;
    }
    
    private SqmTreatedRoot(final NavigablePath navigablePath, final SqmRoot<T> wrappedPath, final EntityDomainType<S> treatTarget) {
        super(navigablePath, (EntityDomainType)wrappedPath.getReferencedPathSource(), null, wrappedPath.nodeBuilder());
        this.wrappedPath = wrappedPath;
        this.treatTarget = treatTarget;
    }
    
    @Override
    public SqmRoot<S> copy(final SqmCopyContext context) {
        final SqmTreatedRoot<T, S> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmTreatedRoot<T, S> path = context.registerCopy(this, new SqmTreatedRoot(this.getNavigablePath(), (SqmRoot<Object>)this.wrappedPath.copy(context), (EntityDomainType<Object>)this.treatTarget));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public EntityDomainType<S> getTreatTarget() {
        return this.treatTarget;
    }
    
    @Override
    public EntityDomainType<S> getManagedType() {
        return this.getTreatTarget();
    }
    
    @Override
    public SqmPath<T> getWrappedPath() {
        return (SqmPath<T>)this.wrappedPath;
    }
    
    @Override
    public SqmPathSource<S> getNodeType() {
        return this.treatTarget;
    }
    
    @Override
    public EntityDomainType<S> getReferencedPathSource() {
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
        sb.append(this.treatTarget.getName());
        sb.append(')');
    }
}
