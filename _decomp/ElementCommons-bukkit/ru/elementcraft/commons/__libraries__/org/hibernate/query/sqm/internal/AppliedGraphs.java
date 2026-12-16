// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.SubGraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AttributeNodeImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.AppliedGraph;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;

public class AppliedGraphs
{
    private AppliedGraphs() {
    }
    
    public static boolean containsCollectionFetches(final QueryOptions queryOptions) {
        final AppliedGraph appliedGraph = queryOptions.getAppliedGraph();
        return appliedGraph != null && appliedGraph.getGraph() != null && containsCollectionFetches(appliedGraph.getGraph());
    }
    
    private static boolean containsCollectionFetches(final GraphImplementor<?> graph) {
        for (final AttributeNodeImplementor<?> attributeNodeImplementor : graph.getAttributeNodeImplementors()) {
            if (attributeNodeImplementor.getAttributeDescriptor().isCollection()) {
                return true;
            }
            for (final SubGraphImplementor<?> subGraph : attributeNodeImplementor.getSubGraphMap().values()) {
                if (containsCollectionFetches(subGraph)) {
                    return true;
                }
            }
        }
        return false;
    }
}
