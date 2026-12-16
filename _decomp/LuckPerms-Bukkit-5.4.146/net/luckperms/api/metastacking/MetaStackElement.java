// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.metastacking;

import net.luckperms.api.node.types.ChatMetaNode;
import net.luckperms.api.node.ChatMetaType;

public interface MetaStackElement
{
    boolean shouldAccumulate(final ChatMetaType p0, final ChatMetaNode<?, ?> p1, final ChatMetaNode<?, ?> p2);
}
