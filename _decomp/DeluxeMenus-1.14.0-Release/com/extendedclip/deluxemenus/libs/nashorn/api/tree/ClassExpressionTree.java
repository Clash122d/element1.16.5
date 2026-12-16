// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import java.util.List;

public interface ClassExpressionTree extends ExpressionTree
{
    IdentifierTree getName();
    
    ExpressionTree getClassHeritage();
    
    PropertyTree getConstructor();
    
    List<? extends PropertyTree> getClassElements();
}
