// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.importsql;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor;

public interface SqlScriptParserVisitor<T> extends ParseTreeVisitor<T>
{
    T visitScript(final SqlScriptParser.ScriptContext p0);
    
    T visitCommandBlock(final SqlScriptParser.CommandBlockContext p0);
    
    T visitCommand(final SqlScriptParser.CommandContext p0);
}
