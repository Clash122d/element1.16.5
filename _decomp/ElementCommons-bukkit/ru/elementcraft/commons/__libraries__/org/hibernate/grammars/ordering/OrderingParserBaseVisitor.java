// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.ordering;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.RuleNode;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.AbstractParseTreeVisitor;

public class OrderingParserBaseVisitor<T> extends AbstractParseTreeVisitor<T> implements OrderingParserVisitor<T>
{
    @Override
    public T visitOrderByFragment(final OrderingParser.OrderByFragmentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSortSpecification(final OrderingParser.SortSpecificationContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFunctionExpression(final OrderingParser.FunctionExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIdentifierExpression(final OrderingParser.IdentifierExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDotIdentifierExpression(final OrderingParser.DotIdentifierExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFunction(final OrderingParser.FunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSimpleFunction(final OrderingParser.SimpleFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPackagedFunction(final OrderingParser.PackagedFunctionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFunctionArguments(final OrderingParser.FunctionArgumentsContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFunctionArgument(final OrderingParser.FunctionArgumentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitLiteral(final OrderingParser.LiteralContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCollationSpecification(final OrderingParser.CollationSpecificationContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDirection(final OrderingParser.DirectionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitNullsPrecedence(final OrderingParser.NullsPrecedenceContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIdentifier(final OrderingParser.IdentifierContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDotIdentifier(final OrderingParser.DotIdentifierContext ctx) {
        return this.visitChildren(ctx);
    }
}
