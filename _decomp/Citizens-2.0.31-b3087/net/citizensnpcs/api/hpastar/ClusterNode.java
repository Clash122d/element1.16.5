// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.hpastar;

public class ClusterNode extends ReversableAStarNode
{
    int x;
    int z;
    
    public ClusterNode(final int x, final int z) {
        this.x = x;
        this.z = z;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final ClusterNode other = (ClusterNode)obj;
        return this.x == other.x && this.z == other.z;
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 + this.x) + this.z;
    }
}
