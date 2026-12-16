// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.hpastar;

public class HPAGraphAStarNode extends ReversableAStarNode
{
    private final HPAGraphEdge edge;
    final HPAGraphNode node;
    
    public HPAGraphAStarNode(final HPAGraphNode node, final HPAGraphEdge edge) {
        this.node = node;
        this.edge = edge;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final HPAGraphAStarNode other = (HPAGraphAStarNode)obj;
        return this.node.x == other.node.x && this.node.z == other.node.z;
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 + this.node.x) + this.node.z;
    }
    
    @Override
    public String toString() {
        return ((this.edge != null) ? this.edge.from.toString() : "") + "->" + this.node.toString();
    }
}
