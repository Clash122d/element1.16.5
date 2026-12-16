// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.nodes;

import java.util.List;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.error.Mark;
import com.earth2me.essentials.libs.configurate.yaml.internal.snakeyaml.DumperOptions;

public abstract class CollectionNode<T> extends Node
{
    private DumperOptions.FlowStyle flowStyle;
    
    public CollectionNode(final Tag tag, final Mark startMark, final Mark endMark, final DumperOptions.FlowStyle flowStyle) {
        super(tag, startMark, endMark);
        this.setFlowStyle(flowStyle);
    }
    
    public abstract List<T> getValue();
    
    public DumperOptions.FlowStyle getFlowStyle() {
        return this.flowStyle;
    }
    
    public void setFlowStyle(final DumperOptions.FlowStyle flowStyle) {
        if (flowStyle == null) {
            throw new NullPointerException("Flow style must be provided.");
        }
        this.flowStyle = flowStyle;
    }
    
    public void setEndMark(final Mark endMark) {
        this.endMark = endMark;
    }
}
