// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface ConditionalExpressionTree extends ExpressionTree
{
    ExpressionTree getCondition();
    
    ExpressionTree getTrueExpression();
    
    ExpressionTree getFalseExpression();
}
