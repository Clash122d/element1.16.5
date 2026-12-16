// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.grammars.ordering;

import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.tree.ParseTreeListener;

public interface OrderingParserListener extends ParseTreeListener
{
    void enterOrderByFragment(final OrderingParser.OrderByFragmentContext p0);
    
    void exitOrderByFragment(final OrderingParser.OrderByFragmentContext p0);
    
    void enterSortSpecification(final OrderingParser.SortSpecificationContext p0);
    
    void exitSortSpecification(final OrderingParser.SortSpecificationContext p0);
    
    void enterFunctionExpression(final OrderingParser.FunctionExpressionContext p0);
    
    void exitFunctionExpression(final OrderingParser.FunctionExpressionContext p0);
    
    void enterIdentifierExpression(final OrderingParser.IdentifierExpressionContext p0);
    
    void exitIdentifierExpression(final OrderingParser.IdentifierExpressionContext p0);
    
    void enterDotIdentifierExpression(final OrderingParser.DotIdentifierExpressionContext p0);
    
    void exitDotIdentifierExpression(final OrderingParser.DotIdentifierExpressionContext p0);
    
    void enterFunction(final OrderingParser.FunctionContext p0);
    
    void exitFunction(final OrderingParser.FunctionContext p0);
    
    void enterSimpleFunction(final OrderingParser.SimpleFunctionContext p0);
    
    void exitSimpleFunction(final OrderingParser.SimpleFunctionContext p0);
    
    void enterPackagedFunction(final OrderingParser.PackagedFunctionContext p0);
    
    void exitPackagedFunction(final OrderingParser.PackagedFunctionContext p0);
    
    void enterFunctionArguments(final OrderingParser.FunctionArgumentsContext p0);
    
    void exitFunctionArguments(final OrderingParser.FunctionArgumentsContext p0);
    
    void enterFunctionArgument(final OrderingParser.FunctionArgumentContext p0);
    
    void exitFunctionArgument(final OrderingParser.FunctionArgumentContext p0);
    
    void enterLiteral(final OrderingParser.LiteralContext p0);
    
    void exitLiteral(final OrderingParser.LiteralContext p0);
    
    void enterCollationSpecification(final OrderingParser.CollationSpecificationContext p0);
    
    void exitCollationSpecification(final OrderingParser.CollationSpecificationContext p0);
    
    void enterDirection(final OrderingParser.DirectionContext p0);
    
    void exitDirection(final OrderingParser.DirectionContext p0);
    
    void enterNullsPrecedence(final OrderingParser.NullsPrecedenceContext p0);
    
    void exitNullsPrecedence(final OrderingParser.NullsPrecedenceContext p0);
    
    void enterIdentifier(final OrderingParser.IdentifierContext p0);
    
    void exitIdentifier(final OrderingParser.IdentifierContext p0);
    
    void enterDotIdentifier(final OrderingParser.DotIdentifierContext p0);
    
    void exitDotIdentifier(final OrderingParser.DotIdentifierContext p0);
}
