// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface PropertyTree extends Tree
{
    ExpressionTree getKey();
    
    ExpressionTree getValue();
    
    FunctionExpressionTree getGetter();
    
    FunctionExpressionTree getSetter();
    
    boolean isStatic();
    
    boolean isComputed();
}
