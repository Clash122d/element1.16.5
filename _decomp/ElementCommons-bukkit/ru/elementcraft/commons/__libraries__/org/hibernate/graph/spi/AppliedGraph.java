// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphSemantic;

public interface AppliedGraph
{
    RootGraphImplementor<?> getGraph();
    
    GraphSemantic getSemantic();
}
