// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime.tree;

import com.sk89q.worldedit.antlr4.runtime.ParserRuleContext;

public interface ParseTreeListener
{
    void visitTerminal(final TerminalNode p0);
    
    void visitErrorNode(final ErrorNode p0);
    
    void enterEveryRule(final ParserRuleContext p0);
    
    void exitEveryRule(final ParserRuleContext p0);
}
