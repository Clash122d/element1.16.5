// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import java.util.List;

public interface TryTree extends StatementTree
{
    BlockTree getBlock();
    
    List<? extends CatchTree> getCatches();
    
    BlockTree getFinallyBlock();
}
