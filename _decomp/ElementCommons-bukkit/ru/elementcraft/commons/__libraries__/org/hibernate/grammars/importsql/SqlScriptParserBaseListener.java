// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.importsql;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ErrorNode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.TerminalNode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.ParserRuleContext;

public class SqlScriptParserBaseListener implements SqlScriptParserListener
{
    @Override
    public void enterScript(final SqlScriptParser.ScriptContext ctx) {
    }
    
    @Override
    public void exitScript(final SqlScriptParser.ScriptContext ctx) {
    }
    
    @Override
    public void enterCommandBlock(final SqlScriptParser.CommandBlockContext ctx) {
    }
    
    @Override
    public void exitCommandBlock(final SqlScriptParser.CommandBlockContext ctx) {
    }
    
    @Override
    public void enterCommand(final SqlScriptParser.CommandContext ctx) {
    }
    
    @Override
    public void exitCommand(final SqlScriptParser.CommandContext ctx) {
    }
    
    @Override
    public void enterEveryRule(final ParserRuleContext ctx) {
    }
    
    @Override
    public void exitEveryRule(final ParserRuleContext ctx) {
    }
    
    @Override
    public void visitTerminal(final TerminalNode node) {
    }
    
    @Override
    public void visitErrorNode(final ErrorNode node) {
    }
}
