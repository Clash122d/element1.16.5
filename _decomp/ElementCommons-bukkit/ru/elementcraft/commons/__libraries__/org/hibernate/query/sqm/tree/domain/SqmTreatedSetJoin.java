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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SetPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.TreatableDomainType;

public class SqmTreatedSetJoin<O, T, S extends T> extends SqmSetJoin<O, S> implements SqmTreatedPath<T, S>
{
    private final SqmSetJoin<O, T> wrappedPath;
    private final TreatableDomainType<S> treatTarget;
    
    public SqmTreatedSetJoin(final SqmSetJoin<O, T> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias) {
        this(wrappedPath, treatTarget, alias, false);
    }
    
    public SqmTreatedSetJoin(final SqmSetJoin<O, T> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias, final boolean fetched) {
        super((SqmFrom<?, O>)wrappedPath.getLhs(), wrappedPath.getNavigablePath().append(CollectionPart.Nature.ELEMENT.getName()).treatAs(treatTarget.getTypeName(), alias), (SetPersistentAttribute<O, S>)wrappedPath.getAttribute(), alias, wrappedPath.getSqmJoinType(), fetched, wrappedPath.nodeBuilder());
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    private SqmTreatedSetJoin(final NavigablePath navigablePath, final SqmSetJoin<O, T> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias, final boolean fetched) {
        super((SqmFrom<?, O>)wrappedPath.getLhs(), navigablePath, (SetPersistentAttribute<O, S>)wrappedPath.getAttribute(), alias, wrappedPath.getSqmJoinType(), fetched, wrappedPath.nodeBuilder());
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    @Override
    public SqmTreatedSetJoin<O, T, S> copy(final SqmCopyContext context) {
        final SqmTreatedSetJoin<O, T, S> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmTreatedSetJoin<O, T, S> path = context.registerCopy(this, new SqmTreatedSetJoin(this.getNavigablePath(), (SqmSetJoin<Object, Object>)this.wrappedPath.copy(context), (TreatableDomainType<Object>)this.treatTarget, this.getExplicitAlias(), this.isFetched()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmSetJoin<O, T> getWrappedPath() {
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
        return (SqmAttributeJoin<O, S>)new SqmTreatedSetJoin((SqmSetJoin<Object, Object>)this.wrappedPath, (TreatableDomainType<Object>)this.treatTarget, this.getAlias());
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
