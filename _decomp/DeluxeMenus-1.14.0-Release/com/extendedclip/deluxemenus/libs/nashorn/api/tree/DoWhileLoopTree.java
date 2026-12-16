// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface DoWhileLoopTree extends ConditionalLoopTree
{
    ExpressionTree getCondition();
    
    StatementTree getStatement();
}
