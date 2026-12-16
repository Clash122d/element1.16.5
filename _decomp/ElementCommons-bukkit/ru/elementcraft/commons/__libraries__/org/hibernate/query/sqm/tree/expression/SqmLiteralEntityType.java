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
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;

public class SqmLiteralEntityType<T> extends AbstractSqmExpression<T> implements SqmSelectableNode<T>, SemanticPathPart
{
    private final EntityDomainType<T> entityType;
    
    public SqmLiteralEntityType(final EntityDomainType<T> entityType, final NodeBuilder nodeBuilder) {
        super(DiscriminatorHelper.getDiscriminatorType(entityType, nodeBuilder), nodeBuilder);
        this.entityType = entityType;
    }
    
    @Override
    public SqmLiteralEntityType<T> copy(final SqmCopyContext context) {
        final SqmLiteralEntityType<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmLiteralEntityType<T> expression = context.registerCopy(this, new SqmLiteralEntityType((EntityDomainType<Object>)this.entityType, this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Override
    public EntityDomainType<T> getNodeType() {
        return this.entityType;
    }
    
    public void internalApplyInferableType(final SqmExpressible<?> type) {
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitEntityTypeLiteralExpression(this);
    }
    
    @Override
    public String asLoggableText() {
        return "TYPE(" + this.entityType;
    }
    
    @Override
    public SemanticPathPart resolvePathPart(final String name, final boolean isTerminal, final SqmCreationState creationState) {
        throw new HqlInterpretationException("Cannot dereference an entity name");
    }
    
    @Override
    public SqmPath<?> resolveIndexedAccess(final SqmExpression<?> selector, final boolean isTerminal, final SqmCreationState creationState) {
        throw new HqlInterpretationException("Cannot dereference an entity name");
    }
    
    @Override
    public void appendHqlString(final StringBuilder sb) {
        sb.append(this.entityType.getName());
    }
}
