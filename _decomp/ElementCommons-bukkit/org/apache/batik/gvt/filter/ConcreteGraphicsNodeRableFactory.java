// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.gvt.filter;

import org.apache.batik.gvt.GraphicsNode;

public class ConcreteGraphicsNodeRableFactory implements GraphicsNodeRableFactory
{
    @Override
    public GraphicsNodeRable createGraphicsNodeRable(final GraphicsNode node) {
        return (GraphicsNodeRable)node.getGraphicsNodeRable(true);
    }
}
