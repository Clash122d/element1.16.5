// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Path;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;

public class SqmTreatedEntityValuedSimplePath<T, S extends T> extends SqmEntityValuedSimplePath<S> implements SqmSimplePath<S>, SqmTreatedPath<T, S>
{
    private final EntityDomainType<S> treatTarget;
    private final SqmPath<T> wrappedPath;
    
    public SqmTreatedEntityValuedSimplePath(final SqmPluralValuedSimplePath<T> wrappedPath, final EntityDomainType<S> treatTarget, final NodeBuilder nodeBuilder) {
        super(wrappedPath.getNavigablePath().treatAs(treatTarget.getHibernateEntityName()), wrappedPath.getReferencedPathSource(), wrappedPath.getLhs(), nodeBuilder);
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    public SqmTreatedEntityValuedSimplePath(final SqmPath<T> wrappedPath, final EntityDomainType<S> treatTarget, final NodeBuilder nodeBuilder) {
        super(wrappedPath.getNavigablePath().treatAs(treatTarget.getHibernateEntityName()), wrappedPath.getReferencedPathSource(), wrappedPath.getLhs(), nodeBuilder);
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    private SqmTreatedEntityValuedSimplePath(final NavigablePath navigablePath, final SqmPath<T> wrappedPath, final EntityDomainType<S> treatTarget, final NodeBuilder nodeBuilder) {
        super(navigablePath, wrappedPath.getReferencedPathSource(), wrappedPath.getLhs(), nodeBuilder);
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    @Override
    public SqmTreatedEntityValuedSimplePath<T, S> copy(final SqmCopyContext context) {
        final SqmTreatedEntityValuedSimplePath<T, S> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmTreatedEntityValuedSimplePath<T, S> path = context.registerCopy(this, new SqmTreatedEntityValuedSimplePath(this.getNavigablePath(), (SqmPath<Object>)this.wrappedPath.copy(context), this.getTreatTarget(), this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public EntityDomainType<S> getTreatTarget() {
        return this.treatTarget;
    }
    
    @Override
    public SqmPath<T> getWrappedPath() {
        return this.wrappedPath;
    }
    
    @Override
    public EntityDomainType<S> getNodeType() {
        return this.treatTarget;
    }
    
    @Override
    public SqmPathSource<S> getReferencedPathSource() {
        return this.treatTarget;
    }
    
    @Override
    public SqmPathSource<?> getResolvedModel() {
        return this.treatTarget;
    }
    
    @Override
    public <S1 extends S> SqmTreatedEntityValuedSimplePath<S, S1> treatAs(final Class<S1> treatJavaType) throws PathException {
        return super.treatAs(treatJavaType);
    }
    
    @Override
    public SqmPath<?> get(final String attributeName) {
        return this.resolvePath(attributeName, this.treatTarget.getSubPathSource(attributeName));
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitTreatedPath(this);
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
