// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.matcher;

import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.types.MetaNode;
import net.luckperms.api.node.NodeEqualityPredicate;
import net.luckperms.api.LuckPermsProvider;
import org.jetbrains.annotations.ApiStatus;
import java.util.function.Predicate;
import net.luckperms.api.node.Node;

@ApiStatus.NonExtendable
public interface NodeMatcher<T extends Node> extends Predicate<Node>
{
    default NodeMatcher<Node> key(final String key) {
        return LuckPermsProvider.get().getNodeMatcherFactory().key(key);
    }
    
    default <T extends Node> NodeMatcher<T> key(final T node) {
        return LuckPermsProvider.get().getNodeMatcherFactory().key(node);
    }
    
    default NodeMatcher<Node> keyStartsWith(final String startingWith) {
        return LuckPermsProvider.get().getNodeMatcherFactory().keyStartsWith(startingWith);
    }
    
    default <T extends Node> NodeMatcher<T> equals(final T other, final NodeEqualityPredicate equalityPredicate) {
        return LuckPermsProvider.get().getNodeMatcherFactory().equals(other, equalityPredicate);
    }
    
    default NodeMatcher<MetaNode> metaKey(final String metaKey) {
        return LuckPermsProvider.get().getNodeMatcherFactory().metaKey(metaKey);
    }
    
    default NodeMatcher<MetaNode> metaKey(final MetaNode metaNode) {
        return metaKey(metaNode.getMetaKey());
    }
    
    default <T extends Node> NodeMatcher<T> type(final NodeType<? extends T> type) {
        return LuckPermsProvider.get().getNodeMatcherFactory().type(type);
    }
    
    boolean test(final Node p0);
}
