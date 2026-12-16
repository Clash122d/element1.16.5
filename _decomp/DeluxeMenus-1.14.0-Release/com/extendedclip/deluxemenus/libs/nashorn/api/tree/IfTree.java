// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface IfTree extends StatementTree
{
    ExpressionTree getCondition();
    
    StatementTree getThenStatement();
    
    StatementTree getElseStatement();
}
