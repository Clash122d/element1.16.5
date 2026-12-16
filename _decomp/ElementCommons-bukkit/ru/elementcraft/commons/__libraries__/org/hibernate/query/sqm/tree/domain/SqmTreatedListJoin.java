// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ListPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.TreatableDomainType;

public class SqmTreatedListJoin<O, T, S extends T> extends SqmListJoin<O, S> implements SqmTreatedPath<T, S>
{
    private final SqmListJoin<O, T> wrappedPath;
    private final TreatableDomainType<S> treatTarget;
    
    public SqmTreatedListJoin(final SqmListJoin<O, T> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias) {
        this(wrappedPath, treatTarget, alias, false);
    }
    
    public SqmTreatedListJoin(final SqmListJoin<O, T> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias, final boolean fetched) {
        super((SqmFrom<?, O>)wrappedPath.getLhs(), wrappedPath.getNavigablePath().append(CollectionPart.Nature.ELEMENT.getName()).treatAs(treatTarget.getTypeName(), alias), (ListPersistentAttribute<O, S>)wrappedPath.getAttribute(), alias, wrappedPath.getSqmJoinType(), fetched, wrappedPath.nodeBuilder());
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    private SqmTreatedListJoin(final NavigablePath navigablePath, final SqmListJoin<O, T> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias, final boolean fetched) {
        super((SqmFrom<?, O>)wrappedPath.getLhs(), navigablePath, (ListPersistentAttribute<O, S>)wrappedPath.getAttribute(), alias, wrappedPath.getSqmJoinType(), fetched, wrappedPath.nodeBuilder());
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    @Override
    public SqmTreatedListJoin<O, T, S> copy(final SqmCopyContext context) {
        final SqmTreatedListJoin<O, T, S> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmTreatedListJoin<O, T, S> path = context.registerCopy(this, new SqmTreatedListJoin(this.getNavigablePath(), (SqmListJoin<Object, Object>)this.wrappedPath.copy(context), (TreatableDomainType<Object>)this.treatTarget, this.getExplicitAlias(), this.isFetched()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmListJoin<O, T> getWrappedPath() {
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
    public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        return this.getWrappedPath().resolveIndexedAccess(selector, isTerminal, creationState);
    }
    
    @Override
    public SqmAttributeJoin<O, S> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        return (SqmAttributeJoin<O, S>)new SqmTreatedListJoin((SqmListJoin<Object, Object>)this.wrappedPath, (TreatableDomainType<Object>)this.treatTarget, this.getAlias());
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
