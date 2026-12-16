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
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.MapPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.TreatableDomainType;

public class SqmTreatedMapJoin<O, K, V, S extends V> extends SqmMapJoin<O, K, S> implements SqmTreatedPath<V, S>
{
    private final SqmMapJoin<O, K, V> wrappedPath;
    private final TreatableDomainType<S> treatTarget;
    
    public SqmTreatedMapJoin(final SqmMapJoin<O, K, V> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias) {
        this(wrappedPath, treatTarget, alias, false);
    }
    
    public SqmTreatedMapJoin(final SqmMapJoin<O, K, V> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias, final boolean fetched) {
        super((SqmFrom<?, O>)wrappedPath.getLhs(), wrappedPath.getNavigablePath().append(CollectionPart.Nature.ELEMENT.getName()).treatAs(treatTarget.getTypeName(), alias), (MapPersistentAttribute<O, K, S>)wrappedPath.getModel(), alias, wrappedPath.getSqmJoinType(), fetched, wrappedPath.nodeBuilder());
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    private SqmTreatedMapJoin(final NavigablePath navigablePath, final SqmMapJoin<O, K, V> wrappedPath, final TreatableDomainType<S> treatTarget, final String alias, final boolean fetched) {
        super((SqmFrom<?, O>)wrappedPath.getLhs(), navigablePath, (MapPersistentAttribute<O, K, S>)wrappedPath.getModel(), alias, wrappedPath.getSqmJoinType(), fetched, wrappedPath.nodeBuilder());
        this.treatTarget = treatTarget;
        this.wrappedPath = wrappedPath;
    }
    
    @Override
    public SqmTreatedMapJoin<O, K, V, S> copy(final SqmCopyContext context) {
        final SqmTreatedMapJoin<O, K, V, S> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmTreatedMapJoin<O, K, V, S> path = context.registerCopy(this, new SqmTreatedMapJoin(this.getNavigablePath(), (SqmMapJoin<Object, Object, Object>)this.wrappedPath.copy(context), (TreatableDomainType<Object>)this.treatTarget, this.getExplicitAlias(), this.isFetched()));
        this.copyTo(path, context);
        return path;
    }
    
    @Override
    public SqmMapJoin<O, K, V> getWrappedPath() {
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
    public SqmMapJoin<O, K, S> makeCopy(final SqmCreationProcessingState creationProcessingState) {
        return new SqmTreatedMapJoin<O, K, Object, S>(this.wrappedPath, this.treatTarget, this.getAlias());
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
