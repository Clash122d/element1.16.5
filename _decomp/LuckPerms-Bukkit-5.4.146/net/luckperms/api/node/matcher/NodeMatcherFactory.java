// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.matcher;

import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.types.MetaNode;
import net.luckperms.api.node.NodeEqualityPredicate;
import net.luckperms.api.node.Node;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public interface NodeMatcherFactory
{
    NodeMatcher<Node> key(final String p0);
    
     <T extends Node> NodeMatcher<T> key(final T p0);
    
    NodeMatcher<Node> keyStartsWith(final String p0);
    
     <T extends Node> NodeMatcher<T> equals(final T p0, final NodeEqualityPredicate p1);
    
    NodeMatcher<MetaNode> metaKey(final String p0);
    
     <T extends Node> NodeMatcher<T> type(final NodeType<? extends T> p0);
}
