// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import java.util.List;

public interface SwitchTree extends StatementTree
{
    ExpressionTree getExpression();
    
    List<? extends CaseTree> getCases();
}
