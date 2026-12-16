// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Block;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Node;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Statement;

abstract class StatementTreeImpl extends TreeImpl implements StatementTree
{
    StatementTreeImpl(final Statement stat) {
        super(stat);
    }
    
    StatementTreeImpl(final Block stat) {
        super(stat);
    }
}
