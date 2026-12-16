// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.hpastar;

public class HPAGraphEdge
{
    final HPAGraphNode from;
    final HPAGraphNode to;
    final EdgeType type;
    final float weight;
    
    public HPAGraphEdge(final HPAGraphNode from, final HPAGraphNode to, final EdgeType type, final float weight) {
        this.from = from;
        this.to = to;
        this.type = type;
        this.weight = weight;
    }
    
    public enum EdgeType
    {
        INTER, 
        INTRA;
    }
}
