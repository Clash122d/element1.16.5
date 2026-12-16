// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import java.util.List;

public interface ClassDeclarationTree extends StatementTree
{
    IdentifierTree getName();
    
    ExpressionTree getClassHeritage();
    
    PropertyTree getConstructor();
    
    List<? extends PropertyTree> getClassElements();
}
