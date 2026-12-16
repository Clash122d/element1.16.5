// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface ForLoopTree extends ConditionalLoopTree
{
    ExpressionTree getInitializer();
    
    ExpressionTree getCondition();
    
    ExpressionTree getUpdate();
    
    StatementTree getStatement();
}
