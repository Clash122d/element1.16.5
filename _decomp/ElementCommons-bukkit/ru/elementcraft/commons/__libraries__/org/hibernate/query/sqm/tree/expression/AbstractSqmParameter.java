// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public abstract class AbstractSqmParameter<T> extends AbstractSqmExpression<T> implements SqmParameter<T>
{
    private boolean canBeMultiValued;
    
    public AbstractSqmParameter(final boolean canBeMultiValued, final SqmExpressible<T> inherentType, final NodeBuilder nodeBuilder) {
        super(inherentType, nodeBuilder);
        this.canBeMultiValued = canBeMultiValued;
    }
    
    @Override
    public void applyInferableType(final SqmExpressible<?> type) {
        if (type != null) {
            if (type instanceof PluralPersistentAttribute) {
                final PluralPersistentAttribute<?, ?, ?> pluralPersistentAttribute = (PluralPersistentAttribute)type;
                this.internalApplyInferableType(pluralPersistentAttribute.getElementType());
            }
            else {
                this.internalApplyInferableType(type);
            }
        }
    }
    
    @Override
    public String getName() {
        return null;
    }
    
    @Override
    public Integer getPosition() {
        return null;
    }
    
    @Override
    public boolean allowMultiValuedBinding() {
        return this.canBeMultiValued;
    }
    
    public void disallowMultiValuedBinding() {
        this.canBeMultiValued = false;
    }
    
    @Override
    public BindableType<T> getAnticipatedType() {
        return this.getNodeType();
    }
    
    @Override
    public Class<T> getParameterType() {
        return this.getNodeType().getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public Integer getTupleLength() {
        return null;
    }
}
