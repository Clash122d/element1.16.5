// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

public interface LabeledStatementTree extends StatementTree
{
    String getLabel();
    
    StatementTree getStatement();
}
