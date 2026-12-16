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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.TreatableDomainType;

public class SqmTreatedSingularJoin<O, T, S extends T> extends SqmSingularJoin<O, S> implements SqmTreatedPath<T, S>
{
    private final SqmSingularJoin<O, T> wrappedPath;
    private final TreatableDomainType<S> treatTarget;
    
    public SqmTreatedSingularJoin(final SqmSingularJoin<O, T> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias) {
        this(wrappedPath, treatTarget, alias, false);
    }
    
    public SqmTreatedSingularJoin(final SqmSingularJoin<O, T> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias, final boolean fetched) {
        super(wrappedPath.getLhs(), wrappedPath.getNavigablePath().treatAs(treatTarget.getTypeName(), alias), (SingularPersistentAttribute<O, S>)wrappedPath.getAttribute(), alias, wrappedPath.getSqmJoinType(), fetched, wrappedPath.nodeBuilder());
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    private SqmTreatedSingularJoin(final NavigablePath navigablePath, final SqmSingularJoin<O, T> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias, final boolean fetched) {
        super(wrappedPath.getLhs(), navigablePath, (SingularPersistentAttribute<O, S>)wrappedPath.getAttribute(), alias, wrappedPath.getSqmJoinType(), fetched, wrappedPath.nodeBuilder());
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    @Override
    public SqmTreatedSingularJoin<O, T, S> copy(final SqmCopyContext context) {
        final SqmTreatedSingularJoin<O, T, S> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmTreatedSingularJoin<O, T, S> path = context.registerCopy(this, new SqmTreatedSingularJoin(this.getNavigablePath(), (SqmSingularJoin<Object, Object>)this.wrappedPath.copy(context), (TreatableDomainType<Object>)this.treatTarget, this.getExplicitAlias(), this.isFetched()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmSingularJoin<O, T> getWrappedPath() {
        return this.wrappedPath;
    }
    
    @Override
    public TreatableDomainType<S> getTreatTarget() {
        return this.treatTarget;
    }
    
    @Override
    public SqmPathSource<S> getNodeType() {
        return this.treatTarget;
    }
    
    @Override
    public TreatableDomainType<S> getReferencedPathSource() {
        return this.treatTarget;
    }
    
    @Override
    public SqmPathSource<?> getResolvedModel() {
        return this.treatTarget;
    }
    
    @Override
    public SqmAttributeJoin<O, S> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        return new SqmTreatedSingularJoin<O, Object, S>(this.wrappedPath, this.treatTarget, this.getAlias());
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
