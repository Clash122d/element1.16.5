// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.jpa;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmCopyContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaTupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmVisitableNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.AbstractSqmNode;

public abstract class AbstractJpaTupleElement<T> extends AbstractSqmNode implements SqmVisitableNode, JpaTupleElement<T>
{
    private SqmExpressible<T> expressibleType;
    private String alias;
    
    protected AbstractJpaTupleElement(final SqmExpressible<? super T> expressibleType, final NodeBuilder criteriaBuilder) {
        super(criteriaBuilder);
        this.setExpressibleType(expressibleType);
    }
    
    protected void copyTo(final AbstractJpaTupleElement<T> target, final SqmCopyContext context) {
        target.alias = this.alias;
    }
    
    @Override
    public String getAlias() {
        return this.alias;
    }
    
    protected void setAlias(final String alias) {
        this.alias = alias;
    }
    
    public SqmExpressible<T> getNodeType() {
        return this.expressibleType;
    }
    
    protected final void setExpressibleType(final SqmExpressible<?> expressibleType) {
        this.expressibleType = (SqmExpressible<T>)expressibleType;
    }
}
