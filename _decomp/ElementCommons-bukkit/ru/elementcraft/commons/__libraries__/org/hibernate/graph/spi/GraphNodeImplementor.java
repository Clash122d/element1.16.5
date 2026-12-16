// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.graph.GraphNode;

public interface GraphNodeImplementor<J> extends GraphNode<J>
{
    GraphNodeImplementor<J> makeCopy(final boolean p0);
}
