// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node;

import net.luckperms.api.node.types.SuffixNode;
import net.luckperms.api.node.types.PrefixNode;
import java.util.Locale;
import net.luckperms.api.node.types.ChatMetaNode;

public enum ChatMetaType
{
    PREFIX((NodeType)NodeType.PREFIX) {
        @Override
        public ChatMetaNode.Builder<?, ?> builder() {
            return PrefixNode.builder();
        }
        
        @Override
        public ChatMetaNode.Builder<?, ?> builder(final String prefix, final int priority) {
            return PrefixNode.builder(prefix, priority);
        }
    }, 
    SUFFIX((NodeType)NodeType.SUFFIX) {
        @Override
        public ChatMetaNode.Builder<?, ?> builder() {
            return SuffixNode.builder();
        }
        
        @Override
        public ChatMetaNode.Builder<?, ?> builder(final String suffix, final int priority) {
            return SuffixNode.builder(suffix, priority);
        }
    };
    
    private final String name;
    private final NodeType<? extends ChatMetaNode<?, ?>> nodeType;
    
    private ChatMetaType(final NodeType<? extends ChatMetaNode<?, ?>> nodeType) {
        this.name = nodeType.name().toLowerCase(Locale.ROOT);
        this.nodeType = nodeType;
    }
    
    public NodeType<? extends ChatMetaNode<?, ?>> nodeType() {
        return this.nodeType;
    }
    
    public abstract ChatMetaNode.Builder<?, ?> builder();
    
    public abstract ChatMetaNode.Builder<?, ?> builder(final String p0, final int p1);
    
    @Override
    public String toString() {
        return this.name;
    }
}
