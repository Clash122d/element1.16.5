// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes;

import java.util.Iterator;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.DumperOptions;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.error.Mark;
import java.util.List;

public class SequenceNode extends CollectionNode<Node>
{
    private final List<Node> value;
    
    public SequenceNode(final Tag tag, final boolean resolved, final List<Node> value, final Mark startMark, final Mark endMark, final DumperOptions.FlowStyle flowStyle) {
        super(tag, startMark, endMark, flowStyle);
        if (value == null) {
            throw new NullPointerException("value in a Node is required.");
        }
        this.value = value;
        this.resolved = resolved;
    }
    
    public SequenceNode(final Tag tag, final List<Node> value, final DumperOptions.FlowStyle flowStyle) {
        this(tag, true, value, null, null, flowStyle);
    }
    
    @Override
    public NodeId getNodeId() {
        return NodeId.sequence;
    }
    
    @Override
    public List<Node> getValue() {
        return this.value;
    }
    
    public void setListType(final Class<?> listType) {
        for (final Node node : this.value) {
            node.setType(listType);
        }
    }
    
    @Override
    public String toString() {
        final StringBuilder buf = new StringBuilder();
        for (final Node node : this.getValue()) {
            if (node instanceof CollectionNode) {
                buf.append(System.identityHashCode(node));
            }
            else {
                buf.append(node.toString());
            }
            buf.append(",");
        }
        if (buf.length() > 0) {
            buf.deleteCharAt(buf.length() - 1);
        }
        return "<" + this.getClass().getName() + " (tag=" + this.getTag() + ", value=[" + (Object)buf + "])>";
    }
}
