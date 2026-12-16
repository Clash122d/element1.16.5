// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.event.node;

import java.util.Collections;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import net.luckperms.api.event.util.Param;
import net.luckperms.api.node.Node;

public interface NodeRemoveEvent extends NodeMutateEvent
{
    @Param(3)
    Node getNode();
    
    default Set<Node> getDataBefore() {
        final Set<Node> nodes = new HashSet<Node>(this.getDataAfter());
        nodes.add(this.getNode());
        return Collections.unmodifiableSet((Set<? extends Node>)nodes);
    }
}
