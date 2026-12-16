// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.importsql;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeListener;

public interface SqlScriptParserListener extends ParseTreeListener
{
    void enterScript(final SqlScriptParser.ScriptContext p0);
    
    void exitScript(final SqlScriptParser.ScriptContext p0);
    
    void enterCommandBlock(final SqlScriptParser.CommandBlockContext p0);
    
    void exitCommandBlock(final SqlScriptParser.CommandBlockContext p0);
    
    void enterCommand(final SqlScriptParser.CommandContext p0);
    
    void exitCommand(final SqlScriptParser.CommandContext p0);
}
