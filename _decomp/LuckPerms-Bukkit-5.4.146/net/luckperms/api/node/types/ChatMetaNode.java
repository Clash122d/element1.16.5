// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.types;

import net.luckperms.api.node.NodeBuilder;
import net.luckperms.api.node.ChatMetaType;
import net.luckperms.api.node.ScopedNode;

public interface ChatMetaNode<N extends ChatMetaNode<N, B>, B extends Builder<N, B>> extends ScopedNode<N, B>
{
    int getPriority();
    
    String getMetaValue();
    
    ChatMetaType getMetaType();
    
    public interface Builder<N extends ChatMetaNode<N, B>, B extends Builder<N, B>> extends NodeBuilder<N, B>
    {
        B priority(final int p0);
    }
}
