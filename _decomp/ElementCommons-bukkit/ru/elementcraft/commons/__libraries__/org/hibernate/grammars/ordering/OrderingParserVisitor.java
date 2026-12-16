// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.ordering;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeVisitor;

public interface OrderingParserVisitor<T> extends ParseTreeVisitor<T>
{
    T visitOrderByFragment(final OrderingParser.OrderByFragmentContext p0);
    
    T visitSortSpecification(final OrderingParser.SortSpecificationContext p0);
    
    T visitFunctionExpression(final OrderingParser.FunctionExpressionContext p0);
    
    T visitIdentifierExpression(final OrderingParser.IdentifierExpressionContext p0);
    
    T visitDotIdentifierExpression(final OrderingParser.DotIdentifierExpressionContext p0);
    
    T visitFunction(final OrderingParser.FunctionContext p0);
    
    T visitSimpleFunction(final OrderingParser.SimpleFunctionContext p0);
    
    T visitPackagedFunction(final OrderingParser.PackagedFunctionContext p0);
    
    T visitFunctionArguments(final OrderingParser.FunctionArgumentsContext p0);
    
    T visitFunctionArgument(final OrderingParser.FunctionArgumentContext p0);
    
    T visitLiteral(final OrderingParser.LiteralContext p0);
    
    T visitCollationSpecification(final OrderingParser.CollationSpecificationContext p0);
    
    T visitDirection(final OrderingParser.DirectionContext p0);
    
    T visitNullsPrecedence(final OrderingParser.NullsPrecedenceContext p0);
    
    T visitIdentifier(final OrderingParser.IdentifierContext p0);
    
    T visitDotIdentifier(final OrderingParser.DotIdentifierContext p0);
}
