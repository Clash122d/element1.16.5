// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.RootGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;

@Deprecated(since = "6.0")
public class EntityGraphQueryHint implements AppliedGraph
{
    private final AppliedGraph delegate;
    
    public EntityGraphQueryHint(final AppliedGraph delegate) {
        this.delegate = delegate;
    }
    
    @Override
    public GraphSemantic getSemantic() {
        return this.delegate.getSemantic();
    }
    
    @Override
    public RootGraphImplementor<?> getGraph() {
        return this.delegate.getGraph();
    }
}
