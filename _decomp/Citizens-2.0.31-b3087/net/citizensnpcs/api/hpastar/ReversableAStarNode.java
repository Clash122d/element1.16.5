// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.hpastar;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class ReversableAStarNode implements Comparable<ReversableAStarNode>
{
    float g;
    float h;
    ReversableAStarNode parent;
    
    @Override
    public int compareTo(final ReversableAStarNode o) {
        return Float.compare(this.g + this.h, o.g + o.h);
    }
    
    public List<ReversableAStarNode> reconstructSolution() {
        final List<ReversableAStarNode> parents = new ArrayList<ReversableAStarNode>();
        for (ReversableAStarNode start = this; start != null; start = start.parent) {
            parents.add(start);
        }
        Collections.reverse(parents);
        return parents;
    }
}
