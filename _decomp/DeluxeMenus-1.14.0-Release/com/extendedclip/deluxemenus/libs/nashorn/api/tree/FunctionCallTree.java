// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import java.util.List;

public interface FunctionCallTree extends ExpressionTree
{
    ExpressionTree getFunctionSelect();
    
    List<? extends ExpressionTree> getArguments();
}
