// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphNodeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.Graph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.CannotContainSubGraphException;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.SubGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.SubGraphImplementor;

public class SubGraphImpl<J> extends AbstractGraph<J> implements SubGraphImplementor<J>
{
    public SubGraphImpl(final ManagedDomainType<J> managedType, final boolean mutable) {
        super(managedType, mutable);
    }
    
    public SubGraphImpl(final AbstractGraph<J> original, final boolean mutable) {
        super(original, mutable);
    }
    
    @Override
    public SubGraphImplementor<J> makeCopy(final boolean mutable) {
        return new SubGraphImpl((AbstractGraph<Object>)this, mutable);
    }
    
    @Override
    public SubGraphImplementor<J> makeSubGraph(final boolean mutable) {
        return (!mutable && !this.isMutable()) ? this : this.makeCopy(true);
    }
    
    @Override
    public <AJ> SubGraphImplementor<AJ> addKeySubGraph(final String attributeName) {
        return super.addKeySubGraph(attributeName);
    }
}
