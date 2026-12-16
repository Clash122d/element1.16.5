// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree;

public interface ParseTreeVisitor<T>
{
    T visit(final ParseTree p0);
    
    T visitChildren(final RuleNode p0);
    
    T visitTerminal(final TerminalNode p0);
    
    T visitErrorNode(final ErrorNode p0);
}
