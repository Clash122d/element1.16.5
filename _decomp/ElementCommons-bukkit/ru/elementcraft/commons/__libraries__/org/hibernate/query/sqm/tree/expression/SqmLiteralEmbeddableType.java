// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.HqlInterpretationException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa.AbstractJpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.DiscriminatorHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;

public class SqmLiteralEmbeddableType<T> extends AbstractSqmExpression<T> implements SqmSelectableNode<T>, SemanticPathPart
{
    final EmbeddableDomainType<T> embeddableDomainType;
    
    public SqmLiteralEmbeddableType(final EmbeddableDomainType<T> embeddableDomainType, final NodeBuilder nodeBuilder) {
        super(DiscriminatorHelper.getDiscriminatorType(embeddableDomainType, nodeBuilder), nodeBuilder);
        this.embeddableDomainType = embeddableDomainType;
    }
    
    public EmbeddableDomainType<T> getEmbeddableDomainType() {
        return this.embeddableDomainType;
    }
    
    @Override
    public SqmLiteralEmbeddableType<T> copy(final SqmCopyContext context) {
        final SqmLiteralEmbeddableType<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmLiteralEmbeddableType<T> expression = context.registerCopy(this, new SqmLiteralEmbeddableType((EmbeddableDomainType<Object>)this.embeddableDomainType, this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    public void internalApplyInferableType(final SqmExpressible<?> type) {
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitEmbeddableTypeLiteralExpression(this);
    }
    
    @Override
    public String asLoggableText() {
        return "TYPE(" + this.embeddableDomainType;
    }
    
    @Override
    public SemanticPathPart resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        throw new HqlInterpretationException("Cannot dereference an embeddable name");
    }
    
    @Override
    public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        throw new HqlInterpretationException("Cannot dereference an embeddable name");
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.embeddableDomainType.getTypeName());
    }
}
