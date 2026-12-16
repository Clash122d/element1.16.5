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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SemanticPathPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;

public class SqmAnyDiscriminatorValue<T> extends AbstractSqmExpression<T> implements SqmSelectableNode<T>, SemanticPathPart
{
    private final EntityDomainType value;
    private final BasicType domainType;
    private final String pathName;
    
    public SqmAnyDiscriminatorValue(final String pathName, final EntityDomainType entityValue, final BasicType<T> domainType, final NodeBuilder nodeBuilder) {
        super(domainType, nodeBuilder);
        this.value = entityValue;
        this.pathName = pathName;
        this.domainType = domainType;
    }
    
    public BasicType<T> getDomainType() {
        return this.domainType;
    }
    
    @Override
    public SqmAnyDiscriminatorValue<T> copy(final SqmCopyContext context) {
        final SqmAnyDiscriminatorValue<T> existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        final SqmAnyDiscriminatorValue<T> expression = context.registerCopy(this, new SqmAnyDiscriminatorValue(this.pathName, this.value, this.domainType, this.nodeBuilder()));
        this.copyTo(expression, context);
        return expression;
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        return walker.visitAnyDiscriminatorTypeValueExpression(this);
    }
    
    public EntityDomainType getEntityValue() {
        return this.value;
    }
    
    public String getPathName() {
        return this.pathName;
    }
    
    @Override
    public String asLoggableText() {
        return this.getEntityValue().getName();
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
        sb.append(this.getEntityValue().getName());
    }
}
