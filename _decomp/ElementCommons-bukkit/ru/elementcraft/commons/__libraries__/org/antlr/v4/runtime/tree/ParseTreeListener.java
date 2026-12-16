// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ParserRuleContext;

public interface ParseTreeListener
{
    void visitTerminal(final TerminalNode p0);
    
    void visitErrorNode(final ErrorNode p0);
    
    void enterEveryRule(final ParserRuleContext p0);
    
    void exitEveryRule(final ParserRuleContext p0);
}
