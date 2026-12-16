// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.hpastar;

import com.google.common.collect.Lists;
import org.bukkit.util.Vector;
import java.util.Collection;
import java.util.List;

public class AStarSolution
{
    final float cost;
    private final List<ReversableAStarNode> path;
    
    public AStarSolution(final List<ReversableAStarNode> path, final float cost) {
        this.path = path;
        this.cost = cost;
    }
    
    public Collection<Vector> convertToVectors() {
        return Lists.transform((List)this.path, input -> {
            final HPAGraphNode node = ((HPAGraphAStarNode)input).node;
            return new Vector(node.x, node.y, node.z);
        });
    }
}
