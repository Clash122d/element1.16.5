// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmQualifiedJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmPathRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.NotIndexedCollectionException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.MapPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ListPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public class SqmPluralValuedSimplePath<C> extends AbstractSqmSimplePath<C>
{
    public SqmPluralValuedSimplePath(final NavigablePath navigablePath, final PluralPersistentAttribute<?, C, ?> referencedNavigable, final SqmPath<?> lhs, final NodeBuilder nodeBuilder) {
        this(navigablePath, referencedNavigable, lhs, null, nodeBuilder);
    }
    
    public SqmPluralValuedSimplePath(final NavigablePath navigablePath, final PluralPersistentAttribute<?, C, ?> referencedNavigable, final SqmPath<?> lhs, final String explicitAlias, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedNavigable, lhs, explicitAlias, nodeBuilder);
    }
    
    @Override
    public SqmPluralValuedSimplePath<C> copy(final SqmCopyContext context) {
        final SqmPluralValuedSimplePath<C> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmPath<?> lhsCopy = this.getLhs().copy(context);
        final SqmPluralValuedSimplePath<C> path = context.registerCopy(this, new SqmPluralValuedSimplePath(this.getNavigablePathCopy(lhsCopy), (PluralPersistentAttribute<?, Object, ?>)(PluralPersistentAttribute)this.getModel(), lhsCopy, this.getExplicitAlias(), this.nodeBuilder()));
        this.copyTo(path, context);
        return path;
    }
    
    public PluralPersistentAttribute<?, C, ?> getPluralAttribute() {
        return (PluralPersistentAttribute)this.getModel();
    }
    
    @Override
    public JavaType<C> getJavaTypeDescriptor() {
        return this.getPluralAttribute().getAttributeJavaType();
    }
    
    @Override
    public <T> T accept(final SemanticQueryWalker<T> walker) {
        return walker.visitPluralValuedPath(this);
    }
    
    @Override
    public SqmPath<?> resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        final CollectionPart.Nature nature = CollectionPart.Nature.fromNameExact(name);
        if (nature == null) {
            throw new PathException("Plural path '" + this.getNavigablePath() + "' refers to a collection and so element attribute '" + name + "' may not be referenced directly (use element() function)");
        }
        final SqmPath<?> sqmPath = this.get(name);
        creationState.getProcessingStateStack().getCurrent().getPathRegistry().register(sqmPath);
        return sqmPath;
    }
    
    @Override
    public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        final SqmPathRegistry pathRegistry = creationState.getCurrentProcessingState().getPathRegistry();
        final String alias = selector.toHqlString();
        final NavigablePath navigablePath = this.getNavigablePath().getParent().append(this.getNavigablePath().getLocalName(), alias).append(CollectionPart.Nature.ELEMENT.getName());
        final SqmFrom<?, ?> indexedPath = pathRegistry.findFromByPath(navigablePath);
        if (indexedPath != null) {
            return indexedPath;
        }
        SqmFrom<?, ?> path = pathRegistry.findFromByPath(navigablePath.getParent());
        if (path == null) {
            final SqmPathSource<C> referencedPathSource = this.getReferencedPathSource();
            final SqmFrom<?, Object> parent = pathRegistry.resolveFrom(this.getLhs());
            SqmQualifiedJoin<Object, ?> join;
            SqmExpression<?> index;
            if (referencedPathSource instanceof ListPersistentAttribute) {
                join = (SqmQualifiedJoin<Object, ?>)new SqmListJoin(parent, (ListPersistentAttribute)referencedPathSource, alias, SqmJoinType.INNER, false, parent.nodeBuilder());
                index = ((SqmListJoin)join).index();
            }
            else {
                if (!(referencedPathSource instanceof MapPersistentAttribute)) {
                    throw new NotIndexedCollectionException("Index operator applied to path '" + this.getNavigablePath() + "' which is not a list or map");
                }
                join = (SqmQualifiedJoin<Object, ?>)new SqmMapJoin(parent, (MapPersistentAttribute<Object, Object, Object>)(MapPersistentAttribute)referencedPathSource, alias, SqmJoinType.INNER, false, parent.nodeBuilder());
                index = ((SqmMapJoin)join).key();
            }
            join.setJoinPredicate(creationState.getCreationContext().getNodeBuilder().equal((Expression<?>)index, (Expression<?>)selector));
            parent.addSqmJoin(join);
            pathRegistry.register(path = join);
        }
        final SqmIndexedCollectionAccessPath<Object> result = new SqmIndexedCollectionAccessPath<Object>(navigablePath, path, selector);
        pathRegistry.register(result);
        return result;
    }
    
    @Override
    public SqmExpression<Class<? extends C>> type() {
        throw new UnsupportedOperationException("Cannot access the type of plural valued simple paths");
    }
    
    @Override
    public <S extends C> SqmTreatedPath<C, S> treatAs(final Class<S> treatJavaType) throws PathException {
        throw new UnsupportedOperationException("Cannot treat plural valued simple paths");
    }
    
    @Override
    public <S extends C> SqmTreatedEntityValuedSimplePath<C, S> treatAs(final EntityDomainType<S> treatTarget) throws PathException {
        throw new UnsupportedOperationException("Cannot treat plural valued simple paths");
    }
}
