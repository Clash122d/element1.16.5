// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar;

import java.util.Iterator;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;

public class AStarMachine<N extends AStarNode, P extends Plan>
{
    private Supplier<AStarStorage> storageSupplier;
    
    private AStarMachine(final Supplier<AStarStorage> storage) {
        this.storageSupplier = storage;
    }
    
    private void f(final AStarGoal<N> goal, final N node, final N neighbour) {
        final float g = node.g + goal.g(node, neighbour);
        final float h = goal.h(neighbour);
        neighbour.g = g;
        neighbour.h = h;
    }
    
    private AStarStorage getInitialisedStorage(final AStarGoal<N> goal, final N start) {
        final AStarStorage storage = (AStarStorage)this.storageSupplier.get();
        storage.open(start);
        start.g = goal.getInitialCost(start);
        start.h = 0.0f;
        return storage;
    }
    
    public AStarState getStateFor(final AStarGoal<N> goal, final N start) {
        return new AStarState((AStarGoal)goal, (AStarNode)start, this.getInitialisedStorage(goal, start));
    }
    
    public P run(final AStarState state) {
        return this.run(state, -1);
    }
    
    public P run(final AStarState state, final int maxIterations) {
        return this.run(state.storage, state.goal, state.start, maxIterations);
    }
    
    private P run(final AStarStorage storage, final AStarGoal<N> goal, final N start, final int maxIterations) {
        Preconditions.checkNotNull((Object)goal);
        Preconditions.checkNotNull((Object)start);
        Preconditions.checkNotNull((Object)storage);
        int iterations = 0;
        do {
            final N node = (N)storage.removeBestNode();
            if (node == null) {
                return null;
            }
            if (goal.isFinished(node)) {
                return (P)node.buildPlan();
            }
            storage.close(node);
            for (final AStarNode neighbour : node.getNeighbours()) {
                this.f((AStarGoal<AStarNode>)goal, node, neighbour);
                if (!storage.shouldExamine(neighbour)) {
                    continue;
                }
                storage.open(neighbour);
                neighbour.parent = node;
            }
        } while (maxIterations < 0 || iterations++ < maxIterations);
        return null;
    }
    
    public P runFully(final AStarGoal<N> goal, final N start) {
        return this.runFully(goal, start, -1);
    }
    
    public P runFully(final AStarGoal<N> goal, final N start, final int iterations) {
        return this.run(this.getInitialisedStorage(goal, start), goal, start, iterations);
    }
    
    public void setStorageSupplier(final Supplier<AStarStorage> newSupplier) {
        this.storageSupplier = newSupplier;
    }
    
    public static <N extends AStarNode, P extends Plan> AStarMachine<N, P> createWithDefaultStorage() {
        return createWithStorage(SimpleAStarStorage.FACTORY);
    }
    
    public static <N extends AStarNode, P extends Plan> AStarMachine<N, P> createWithStorage(final Supplier<AStarStorage> storageSupplier) {
        return new AStarMachine<N, P>(storageSupplier);
    }
    
    public class AStarState
    {
        private final AStarGoal<N> goal;
        private final N start;
        private final AStarStorage storage;
        
        private AStarState(final AStarGoal<N> goal, final N start, final AStarStorage storage) {
            this.goal = goal;
            this.start = start;
            this.storage = storage;
        }
        
        public N getBestNode() {
            return (N)this.storage.getBestNode();
        }
        
        public boolean isEmpty() {
            return this.storage.getBestNode() == null;
        }
    }
}
