// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.snakeyaml.nodes;

public class AnchorNode extends Node
{
    private final Node realNode;
    
    public AnchorNode(final Node realNode) {
        super(realNode.getTag(), realNode.getStartMark(), realNode.getEndMark());
        this.realNode = realNode;
    }
    
    @Override
    public NodeId getNodeId() {
        return NodeId.anchor;
    }
    
    public Node getRealNode() {
        return this.realNode;
    }
}
