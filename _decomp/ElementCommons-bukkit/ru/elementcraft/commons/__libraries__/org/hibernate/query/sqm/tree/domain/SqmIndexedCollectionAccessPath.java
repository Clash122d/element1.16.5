// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public class SqmIndexedCollectionAccessPath<T> extends AbstractSqmPath<T> implements SqmPath<T>
{
    private final SqmExpression<?> selectorExpression;
    
    public SqmIndexedCollectionAccessPath(final NavigablePath navigablePath, final SqmPath<?> pluralDomainPath, final SqmExpression<?> selectorExpression) {
        super(navigablePath, ((PluralPersistentAttribute)pluralDomainPath.getReferencedPathSource()).getElementPathSource(), pluralDomainPath, pluralDomainPath.nodeBuilder());
        this.selectorExpression = selectorExpression;
    }
    
    @Override
    public SqmIndexedCollectionAccessPath<T> copy(final SqmCopyContext context) {
        final SqmIndexedCollectionAccessPath<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmPath<?> lhsCopy = this.getLhs().copy(context);
        final SqmIndexedCollectionAccessPath<T> path = context.registerCopy(this, new SqmIndexedCollectionAccessPath(this.getNavigablePathCopy(lhsCopy), lhsCopy, this.selectorExpression.copy(context)));
        this.copyTo(path, context);
        return path;
    }
    
    public SqmExpression<?> getSelectorExpression() {
        return this.selectorExpression;
    }
    
    public PluralPersistentAttribute<?, ?, T> getPluralAttribute() {
        return (PluralPersistentAttribute)this.getLhs().getReferencedPathSource();
    }
    
    @Override
    public SqmPath<?> resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        final SqmPath<?> sqmPath = this.get(name);
        creationState.getProcessingStateStack().getCurrent().getPathRegistry().register(sqmPath);
        return sqmPath;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitIndexedPluralAccessPath(this);
    }
    
    @Override
    public <S extends T> SqmTreatedPath<T, S> treatAs(final Class<S> treatJavaType) throws PathException {
        return this.treatAs((EntityDomainType<S>)this.nodeBuilder().getDomainModel().entity((Class<S>)treatJavaType));
    }
    
    @Override
    public <S extends T> SqmTreatedPath<T, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        if (this.getReferencedPathSource().getSqmPathType() instanceof EntityDomainType) {
            return this.getTreatedPath(treatTarget);
        }
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        this.getLhs().appendHqlString(sb);
        sb.append('[');
        this.selectorExpression.appendHqlString(sb);
        sb.append(']');
    }
}
