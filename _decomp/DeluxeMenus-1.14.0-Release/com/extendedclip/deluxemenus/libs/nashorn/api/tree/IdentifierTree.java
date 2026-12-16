// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface IdentifierTree extends ExpressionTree
{
    String getName();
    
    boolean isRestParameter();
    
    boolean isSuper();
    
    boolean isThis();
    
    boolean isStar();
    
    boolean isDefault();
    
    boolean isStarDefaultStar();
}
