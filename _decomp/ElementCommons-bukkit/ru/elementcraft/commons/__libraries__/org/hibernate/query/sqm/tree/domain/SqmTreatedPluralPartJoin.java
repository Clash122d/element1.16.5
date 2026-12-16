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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;

public class SqmTreatedPluralPartJoin<O, T, S extends T> extends SqmPluralPartJoin<O, S> implements SqmTreatedPath<T, S>
{
    private final SqmPluralPartJoin<O, T> wrappedPath;
    private final EntityDomainType<S> treatTarget;
    
    public SqmTreatedPluralPartJoin(final SqmPluralPartJoin<O, T> wrappedPath, final EntityDomainType<S> treatTarget, final String alias) {
        super((SqmFrom)wrappedPath.getLhs(), wrappedPath.getNavigablePath().treatAs(treatTarget.getHibernateEntityName(), alias), wrappedPath.getReferencedPathSource(), alias, wrappedPath.getSqmJoinType(), wrappedPath.nodeBuilder());
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    private SqmTreatedPluralPartJoin(final NavigablePath navigablePath, final SqmPluralPartJoin<O, T> wrappedPath, final EntityDomainType<S> treatTarget, final String alias) {
        super((SqmFrom)wrappedPath.getLhs(), navigablePath, wrappedPath.getReferencedPathSource(), alias, wrappedPath.getSqmJoinType(), wrappedPath.nodeBuilder());
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    @Override
    public SqmTreatedPluralPartJoin<O, T, S> copy(final SqmCopyContext context) {
        final SqmTreatedPluralPartJoin<O, T, S> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmTreatedPluralPartJoin<O, T, S> path = context.registerCopy(this, new SqmTreatedPluralPartJoin(this.getNavigablePath(), (SqmPluralPartJoin<Object, Object>)this.wrappedPath.copy(context), (EntityDomainType<Object>)this.treatTarget, this.getExplicitAlias()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmPluralPartJoin<O, T> getWrappedPath() {
        return this.wrappedPath;
    }
    
    @Override
    public EntityDomainType<S> getTreatTarget() {
        return this.treatTarget;
    }
    
    @Override
    public SqmPathSource<S> getNodeType() {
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
    public void appendHqlString(final StringBuilder sb) {
        sb.append("treat(");
        this.wrappedPath.appendHqlString(sb);
        sb.append(" as ");
        sb.append(this.treatTarget.getName());
        sb.append(')');
    }
}
