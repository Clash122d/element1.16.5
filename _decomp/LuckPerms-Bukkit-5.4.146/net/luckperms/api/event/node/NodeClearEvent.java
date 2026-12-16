// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.node;

import java.util.Collections;
import java.util.Collection;
import java.util.HashSet;
import net.luckperms.api.event.util.Param;
import net.luckperms.api.node.Node;
import java.util.Set;

public interface NodeClearEvent extends NodeMutateEvent
{
    @Param(3)
    Set<Node> getNodes();
    
    default Set<Node> getDataBefore() {
        final Set<Node> nodes = new HashSet<Node>(this.getDataAfter());
        nodes.addAll(this.getNodes());
        return Collections.unmodifiableSet((Set<? extends Node>)nodes);
    }
}
