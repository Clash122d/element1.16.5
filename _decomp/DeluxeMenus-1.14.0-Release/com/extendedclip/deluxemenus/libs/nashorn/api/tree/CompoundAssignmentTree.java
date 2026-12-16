// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface CompoundAssignmentTree extends ExpressionTree
{
    ExpressionTree getVariable();
    
    ExpressionTree getExpression();
}
