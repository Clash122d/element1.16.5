// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime.tree;

import com.sk89q.worldedit.antlr4.runtime.Parser;
import com.sk89q.worldedit.antlr4.runtime.RuleContext;

public interface ParseTree extends SyntaxTree
{
    ParseTree getParent();
    
    ParseTree getChild(final int p0);
    
    void setParent(final RuleContext p0);
    
     <T> T accept(final ParseTreeVisitor<? extends T> p0);
    
    String getText();
    
    String toStringTree(final Parser p0);
}
