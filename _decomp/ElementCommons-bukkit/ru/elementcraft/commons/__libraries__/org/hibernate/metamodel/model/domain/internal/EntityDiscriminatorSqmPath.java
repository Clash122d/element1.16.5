// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.AbstractSqmPath;

public class EntityDiscriminatorSqmPath<T> extends AbstractSqmPath<T> implements DiscriminatorSqmPath<T>
{
    private final EntityDomainType entityDomainType;
    private final EntityMappingType entityDescriptor;
    
    protected EntityDiscriminatorSqmPath(final NavigablePath navigablePath, final SqmPathSource referencedPathSource, final SqmPath<?> lhs, final EntityDomainType entityDomainType, final EntityMappingType entityDescriptor, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedPathSource, lhs, nodeBuilder);
        this.entityDomainType = entityDomainType;
        this.entityDescriptor = entityDescriptor;
    }
    
    public EntityDomainType getEntityDomainType() {
        return this.entityDomainType;
    }
    
    public EntityMappingType getEntityDescriptor() {
        return this.entityDescriptor;
    }
    
    @Override
    public EntityDiscriminatorSqmPathSource getExpressible() {
        return (EntityDiscriminatorSqmPathSource)this.getNodeType();
    }
    
    @Override
    public EntityDiscriminatorSqmPath copy(final SqmCopyContext context) {
        final EntityDiscriminatorSqmPath existing = context.getCopy(this);
        if (existing != null) {
            return existing;
        }
        return context.registerCopy(this, (EntityDiscriminatorSqmPath)this.getLhs().copy(context).type());
    }
    
    @Override
    public <X> X accept(final SemanticQueryWalker<X> walker) {
        if (!this.entityDescriptor.hasSubclasses()) {
            return walker.visitEntityTypeLiteralExpression(new SqmLiteralEntityType<Object>(this.entityDomainType, this.nodeBuilder()));
        }
        return walker.visitDiscriminatorPath(this);
    }
}
