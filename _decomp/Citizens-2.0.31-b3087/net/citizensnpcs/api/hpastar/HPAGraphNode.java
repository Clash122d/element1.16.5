// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.hpastar;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class HPAGraphNode
{
    final List<List<HPAGraphEdge>> edges;
    final int x;
    final int y;
    final int z;
    
    public HPAGraphNode(final int x, final int y, final int z) {
        this.edges = new ArrayList<List<HPAGraphEdge>>();
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    public void connect(final int level, final HPAGraphNode to, final HPAGraphEdge.EdgeType type, final float weight) {
        while (level >= this.edges.size()) {
            this.edges.add(new ArrayList<HPAGraphEdge>());
        }
        while (level >= to.edges.size()) {
            to.edges.add(new ArrayList<HPAGraphEdge>());
        }
        this.edges.get(level).add(new HPAGraphEdge(this, to, type, weight));
        to.edges.get(level).add(new HPAGraphEdge(to, this, type, weight));
    }
    
    public double distance(final HPAGraphNode dest) {
        return Math.sqrt(Math.pow(this.x - dest.x, 2.0) + Math.pow(this.y - dest.y, 2.0) + Math.pow(this.z - dest.z, 2.0));
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final HPAGraphNode other = (HPAGraphNode)obj;
        return this.x == other.x && this.y == other.y && this.z == other.z;
    }
    
    public List<HPAGraphEdge> getEdges(final int level) {
        if (level >= this.edges.size()) {
            return Collections.emptyList();
        }
        return this.edges.get(level);
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * (31 + this.x) + this.y) + this.z;
    }
    
    @Override
    public String toString() {
        return this.x + "," + this.y + "," + this.z;
    }
}
