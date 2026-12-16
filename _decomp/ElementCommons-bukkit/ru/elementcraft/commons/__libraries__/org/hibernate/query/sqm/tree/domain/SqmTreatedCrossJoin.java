// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmRoot;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmCrossJoin;

public class SqmTreatedCrossJoin<T, S extends T> extends SqmCrossJoin<S> implements SqmTreatedPath<T, S>
{
    private final SqmCrossJoin<T> wrappedPath;
    private final EntityDomainType<S> treatTarget;
    
    public SqmTreatedCrossJoin(final SqmCrossJoin<T> wrappedPath, final EntityDomainType<S> treatTarget, final String alias) {
        super(wrappedPath.getNavigablePath().treatAs(treatTarget.getHibernateEntityName(), alias), (EntityDomainType)wrappedPath.getReferencedPathSource().getSqmPathType(), alias, wrappedPath.getRoot());
        this.wrappedPath = wrappedPath;
        this.treatTarget = treatTarget;
    }
    
    private SqmTreatedCrossJoin(final NavigablePath navigablePath, final SqmCrossJoin<T> wrappedPath, final EntityDomainType<S> treatTarget, final String alias) {
        super(navigablePath, (EntityDomainType)wrappedPath.getReferencedPathSource().getSqmPathType(), alias, wrappedPath.getRoot());
        this.wrappedPath = wrappedPath;
        this.treatTarget = treatTarget;
    }
    
    @Override
    public SqmTreatedCrossJoin<T, S> copy(final SqmCopyContext context) {
        final SqmTreatedCrossJoin<T, S> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmTreatedCrossJoin<T, S> path = context.registerCopy(this, new SqmTreatedCrossJoin(this.getNavigablePath(), (SqmCrossJoin<Object>)this.wrappedPath.copy(context), (EntityDomainType<Object>)this.treatTarget, this.getExplicitAlias()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public EntityDomainType<S> getTreatTarget() {
        return this.treatTarget;
    }
    
    @Override
    public EntityDomainType<S> getModel() {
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
        return this.treatTarget;
    }
    
    @Override
    public SqmPathSource<?> getResolvedModel() {
        return this.treatTarget;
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
