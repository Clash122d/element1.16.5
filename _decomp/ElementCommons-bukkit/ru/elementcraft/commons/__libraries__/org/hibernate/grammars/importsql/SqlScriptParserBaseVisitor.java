// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.importsql;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.RuleNode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.AbstractParseTreeVisitor;

public class SqlScriptParserBaseVisitor<T> extends AbstractParseTreeVisitor<T> implements SqlScriptParserVisitor<T>
{
    @Override
    public T visitScript(final SqlScriptParser.ScriptContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCommandBlock(final SqlScriptParser.CommandBlockContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCommand(final SqlScriptParser.CommandContext ctx) {
        return this.visitChildren(ctx);
    }
}
