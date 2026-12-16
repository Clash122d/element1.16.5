// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.types;

import net.luckperms.api.node.NodeBuilder;
import net.luckperms.api.LuckPermsProvider;
import java.util.regex.Pattern;
import java.util.Optional;
import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.ScopedNode;

public interface RegexPermissionNode extends ScopedNode<RegexPermissionNode, Builder>
{
    default NodeType<RegexPermissionNode> getType() {
        return NodeType.REGEX_PERMISSION;
    }
    
    String getPatternString();
    
    Optional<Pattern> getPattern();
    
    default Builder builder() {
        return LuckPermsProvider.get().getNodeBuilderRegistry().forRegexPermission();
    }
    
    default Builder builder(final String pattern) {
        return builder().pattern(pattern);
    }
    
    default Builder builder(final Pattern pattern) {
        return builder().pattern(pattern);
    }
    
    public interface Builder extends NodeBuilder<RegexPermissionNode, Builder>
    {
        Builder pattern(final String p0);
        
        Builder pattern(final Pattern p0);
    }
}
