// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface CatchTree extends Tree
{
    ExpressionTree getParameter();
    
    BlockTree getBlock();
    
    ExpressionTree getCondition();
}
