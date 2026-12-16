// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface ForInLoopTree extends LoopTree
{
    ExpressionTree getVariable();
    
    ExpressionTree getExpression();
    
    StatementTree getStatement();
    
    boolean isForEach();
}
