// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface VariableTree extends StatementTree
{
    ExpressionTree getBinding();
    
    ExpressionTree getInitializer();
    
    boolean isConst();
    
    boolean isLet();
}
