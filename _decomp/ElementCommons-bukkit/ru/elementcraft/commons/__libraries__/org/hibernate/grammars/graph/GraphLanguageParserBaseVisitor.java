// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.graph;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.RuleNode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.AbstractParseTreeVisitor;

public class GraphLanguageParserBaseVisitor<T> extends AbstractParseTreeVisitor<T> implements GraphLanguageParserVisitor<T>
{
    @Override
    public T visitGraph(final GraphLanguageParser.GraphContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAttributeList(final GraphLanguageParser.AttributeListContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAttributeNode(final GraphLanguageParser.AttributeNodeContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAttributePath(final GraphLanguageParser.AttributePathContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAttributeQualifier(final GraphLanguageParser.AttributeQualifierContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSubGraph(final GraphLanguageParser.SubGraphContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSubType(final GraphLanguageParser.SubTypeContext ctx) {
        return this.visitChildren(ctx);
    }
}
