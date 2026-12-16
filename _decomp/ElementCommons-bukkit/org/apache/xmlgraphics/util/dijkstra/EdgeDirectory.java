// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.dijkstra;

import java.util.Iterator;

public interface EdgeDirectory
{
    int getPenalty(final Vertex p0, final Vertex p1);
    
    Iterator getDestinations(final Vertex p0);
}
