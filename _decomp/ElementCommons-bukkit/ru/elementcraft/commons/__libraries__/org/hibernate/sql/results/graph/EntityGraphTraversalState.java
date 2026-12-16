// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.graph.spi.GraphImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface EntityGraphTraversalState
{
    TraversalResult traverse(final FetchParent p0, final Fetchable p1, final boolean p2);
    
    void backtrack(final TraversalResult p0);
    
    public static class TraversalResult
    {
        private final GraphImplementor<?> previousContext;
        private final FetchStrategy fetchStrategy;
        
        public TraversalResult(final GraphImplementor<?> previousContext, final FetchStrategy fetchStrategy) {
            this.previousContext = previousContext;
            this.fetchStrategy = fetchStrategy;
        }
        
        public GraphImplementor<?> getGraph() {
            return this.previousContext;
        }
        
        public FetchStrategy getFetchStrategy() {
            return this.fetchStrategy;
        }
    }
    
    public static class FetchStrategy
    {
        private final FetchTiming fetchTiming;
        private final boolean joined;
        
        public FetchStrategy(final FetchTiming fetchTiming, final boolean joined) {
            assert fetchTiming != null;
            this.fetchTiming = fetchTiming;
            this.joined = joined;
        }
        
        public FetchTiming getFetchTiming() {
            return this.fetchTiming;
        }
        
        public boolean isJoined() {
            return this.joined;
        }
    }
}
