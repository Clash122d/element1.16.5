// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Subgraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphNodeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.CannotBecomeEntityGraphException;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.RootGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.Graph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.SubGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.SubGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;

public class RootGraphImpl<J> extends AbstractGraph<J> implements RootGraphImplementor<J>
{
    private final String name;
    
    public RootGraphImpl(final String name, final EntityDomainType<J> entityType, final boolean mutable) {
        super(entityType, mutable);
        this.name = name;
    }
    
    public RootGraphImpl(final String name, final EntityDomainType<J> entityType) {
        this(name, entityType, true);
    }
    
    public RootGraphImpl(final String name, final GraphImplementor<J> original, final boolean mutable) {
        super(original, mutable);
        this.name = name;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public RootGraphImplementor<J> makeCopy(final boolean mutable) {
        return new RootGraphImpl(null, (GraphImplementor<Object>)this, mutable);
    }
    
    @Override
    public SubGraphImplementor<J> makeSubGraph(final boolean mutable) {
        return new SubGraphImpl<J>(this, mutable);
    }
    
    @Override
    public RootGraphImplementor<J> makeRootGraph(final String name, final boolean mutable) {
        return (!mutable && !this.isMutable()) ? this : super.makeRootGraph(name, mutable);
    }
    
    @Override
    public <T1> SubGraph<? extends T1> addSubclassSubgraph(final Class<? extends T1> type) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean appliesTo(final EntityDomainType<?> entityType) {
        return GraphHelper.appliesTo(this, entityType);
    }
}
