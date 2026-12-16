// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.query.meta;

import net.luckperms.api.node.types.MetaNode;
import net.luckperms.api.cacheddata.Result;
import java.util.List;
import net.luckperms.api.query.OptionKey;

public interface MetaValueSelector
{
    public static final OptionKey<MetaValueSelector> KEY = OptionKey.of("metavalueselector", MetaValueSelector.class);
    
    Result<String, MetaNode> selectValue(final String p0, final List<? extends Result<String, MetaNode>> p1);
}
