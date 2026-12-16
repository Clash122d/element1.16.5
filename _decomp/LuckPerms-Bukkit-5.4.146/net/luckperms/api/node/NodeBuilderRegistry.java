// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node;

import net.luckperms.api.node.types.DisplayNameNode;
import net.luckperms.api.node.types.WeightNode;
import net.luckperms.api.node.types.MetaNode;
import net.luckperms.api.node.types.SuffixNode;
import net.luckperms.api.node.types.PrefixNode;
import net.luckperms.api.node.types.InheritanceNode;
import net.luckperms.api.node.types.RegexPermissionNode;
import net.luckperms.api.node.types.PermissionNode;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public interface NodeBuilderRegistry
{
    NodeBuilder<?, ?> forKey(final String p0);
    
    PermissionNode.Builder forPermission();
    
    RegexPermissionNode.Builder forRegexPermission();
    
    InheritanceNode.Builder forInheritance();
    
    PrefixNode.Builder forPrefix();
    
    SuffixNode.Builder forSuffix();
    
    MetaNode.Builder forMeta();
    
    WeightNode.Builder forWeight();
    
    DisplayNameNode.Builder forDisplayName();
}
