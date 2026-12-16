// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node;

import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Optional;
import net.luckperms.api.node.types.ChatMetaNode;
import net.luckperms.api.node.types.DisplayNameNode;
import net.luckperms.api.node.types.WeightNode;
import net.luckperms.api.node.types.MetaNode;
import net.luckperms.api.node.types.SuffixNode;
import net.luckperms.api.node.types.PrefixNode;
import net.luckperms.api.node.types.InheritanceNode;
import net.luckperms.api.node.types.RegexPermissionNode;
import net.luckperms.api.node.types.PermissionNode;

public interface NodeType<T extends Node>
{
    public static final NodeType<PermissionNode> PERMISSION = new SimpleNodeType<PermissionNode>("PERMISSION", n -> n instanceof PermissionNode, n -> n);
    public static final NodeType<RegexPermissionNode> REGEX_PERMISSION = new SimpleNodeType<RegexPermissionNode>("REGEX_PERMISSION", n -> n instanceof RegexPermissionNode, n -> n);
    public static final NodeType<InheritanceNode> INHERITANCE = new SimpleNodeType<InheritanceNode>("INHERITANCE", n -> n instanceof InheritanceNode, n -> n);
    public static final NodeType<PrefixNode> PREFIX = new SimpleNodeType<PrefixNode>("PREFIX", n -> n instanceof PrefixNode, n -> n);
    public static final NodeType<SuffixNode> SUFFIX = new SimpleNodeType<SuffixNode>("SUFFIX", n -> n instanceof SuffixNode, n -> n);
    public static final NodeType<MetaNode> META = new SimpleNodeType<MetaNode>("META", n -> n instanceof MetaNode, n -> n);
    public static final NodeType<WeightNode> WEIGHT = new SimpleNodeType<WeightNode>("WEIGHT", n -> n instanceof WeightNode, n -> n);
    public static final NodeType<DisplayNameNode> DISPLAY_NAME = new SimpleNodeType<DisplayNameNode>("DISPLAY_NAME", n -> n instanceof DisplayNameNode, n -> n);
    public static final NodeType<ChatMetaNode<?, ?>> CHAT_META = new SimpleNodeType<ChatMetaNode<?, ?>>("CHAT_META", n -> n instanceof ChatMetaNode, n -> n);
    public static final NodeType<Node> META_OR_CHAT_META = new SimpleNodeType<Node>("META_OR_CHAT_META", n -> NodeType.META.matches(n) || NodeType.CHAT_META.matches(n), Function.identity());
    
    String name();
    
    boolean matches(final Node p0);
    
    T cast(final Node p0);
    
    default Optional<T> tryCast(final Node node) {
        Objects.requireNonNull(node, "node");
        if (!this.matches(node)) {
            return Optional.empty();
        }
        return Optional.of(this.cast(node));
    }
    
    default Predicate<Node> predicate() {
        return this::matches;
    }
    
    default Predicate<Node> predicate(final Predicate<? super T> and) {
        return node -> this.matches(node) && and.test(this.cast(node));
    }
}
