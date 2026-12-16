// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.script;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.TerminalNode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTree;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.importsql.SqlScriptParser;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.grammars.importsql.SqlScriptParserBaseVisitor;

public class SqlScriptVisitor extends SqlScriptParserBaseVisitor<Object>
{
    private final Dialect dialect;
    
    public SqlScriptVisitor(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public List<String> visitScript(final SqlScriptParser.ScriptContext ctx) {
        final List<ParseTree> children = ctx.children;
        if (children == null) {
            return Collections.emptyList();
        }
        final ArrayList<String> commands = new ArrayList<String>(children.size());
        final StringBuilder commandBuffer = new StringBuilder();
        for (int i = 0; i < children.size(); ++i) {
            final ParseTree parseTree = children.get(i);
            if (parseTree instanceof SqlScriptParser.CommandBlockContext) {
                commandBuffer.setLength();
                final SqlScriptParser.CommandBlockContext blockContext = (SqlScriptParser.CommandBlockContext)parseTree;
                final List<ParseTree> terminalNodes = blockContext.command().children;
                for (int j = 0; j < terminalNodes.size(); ++j) {
                    final TerminalNode terminalNode = terminalNodes.get(j);
                    switch (terminalNode.getSymbol().getType()) {
                        case 3:
                        case 4:
                        case 5: {
                            commandBuffer.append(terminalNode.getText());
                            break;
                        }
                        case 8: {
                            commandBuffer.append(this.dialect.quote(terminalNode.getText()));
                            break;
                        }
                        case 6: {
                            commandBuffer.append(' ');
                            break;
                        }
                        default: {
                            throw new IllegalArgumentException("Unsupported token: " + terminalNode);
                        }
                    }
                }
                commands.add(commandBuffer.toString());
            }
        }
        return commands;
    }
}
