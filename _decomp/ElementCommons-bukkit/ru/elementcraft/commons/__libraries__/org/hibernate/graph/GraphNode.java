// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.graph;

public interface GraphNode<J>
{
    boolean isMutable();
    
    GraphNode<J> makeCopy(final boolean p0);
}
