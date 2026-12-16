// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr;

import com.sk89q.worldedit.antlr4.runtime.tree.ParseTreeListener;

public interface ExpressionListener extends ParseTreeListener
{
    void enterAllStatements(final ExpressionParser.AllStatementsContext ctx);
    
    void exitAllStatements(final ExpressionParser.AllStatementsContext ctx);
    
    void enterStatements(final ExpressionParser.StatementsContext ctx);
    
    void exitStatements(final ExpressionParser.StatementsContext ctx);
    
    void enterStatement(final ExpressionParser.StatementContext ctx);
    
    void exitStatement(final ExpressionParser.StatementContext ctx);
    
    void enterBlock(final ExpressionParser.BlockContext ctx);
    
    void exitBlock(final ExpressionParser.BlockContext ctx);
    
    void enterIfStatement(final ExpressionParser.IfStatementContext ctx);
    
    void exitIfStatement(final ExpressionParser.IfStatementContext ctx);
    
    void enterWhileStatement(final ExpressionParser.WhileStatementContext ctx);
    
    void exitWhileStatement(final ExpressionParser.WhileStatementContext ctx);
    
    void enterDoStatement(final ExpressionParser.DoStatementContext ctx);
    
    void exitDoStatement(final ExpressionParser.DoStatementContext ctx);
    
    void enterForStatement(final ExpressionParser.ForStatementContext ctx);
    
    void exitForStatement(final ExpressionParser.ForStatementContext ctx);
    
    void enterSimpleForStatement(final ExpressionParser.SimpleForStatementContext ctx);
    
    void exitSimpleForStatement(final ExpressionParser.SimpleForStatementContext ctx);
    
    void enterBreakStatement(final ExpressionParser.BreakStatementContext ctx);
    
    void exitBreakStatement(final ExpressionParser.BreakStatementContext ctx);
    
    void enterContinueStatement(final ExpressionParser.ContinueStatementContext ctx);
    
    void exitContinueStatement(final ExpressionParser.ContinueStatementContext ctx);
    
    void enterReturnStatement(final ExpressionParser.ReturnStatementContext ctx);
    
    void exitReturnStatement(final ExpressionParser.ReturnStatementContext ctx);
    
    void enterSwitchStatement(final ExpressionParser.SwitchStatementContext ctx);
    
    void exitSwitchStatement(final ExpressionParser.SwitchStatementContext ctx);
    
    void enterCase(final ExpressionParser.CaseContext ctx);
    
    void exitCase(final ExpressionParser.CaseContext ctx);
    
    void enterDefault(final ExpressionParser.DefaultContext ctx);
    
    void exitDefault(final ExpressionParser.DefaultContext ctx);
    
    void enterExpressionStatement(final ExpressionParser.ExpressionStatementContext ctx);
    
    void exitExpressionStatement(final ExpressionParser.ExpressionStatementContext ctx);
    
    void enterEmptyStatement(final ExpressionParser.EmptyStatementContext ctx);
    
    void exitEmptyStatement(final ExpressionParser.EmptyStatementContext ctx);
    
    void enterExpression(final ExpressionParser.ExpressionContext ctx);
    
    void exitExpression(final ExpressionParser.ExpressionContext ctx);
    
    void enterAssignmentExpression(final ExpressionParser.AssignmentExpressionContext ctx);
    
    void exitAssignmentExpression(final ExpressionParser.AssignmentExpressionContext ctx);
    
    void enterAssignment(final ExpressionParser.AssignmentContext ctx);
    
    void exitAssignment(final ExpressionParser.AssignmentContext ctx);
    
    void enterAssignmentOperator(final ExpressionParser.AssignmentOperatorContext ctx);
    
    void exitAssignmentOperator(final ExpressionParser.AssignmentOperatorContext ctx);
    
    void enterCEFallthrough(final ExpressionParser.CEFallthroughContext ctx);
    
    void exitCEFallthrough(final ExpressionParser.CEFallthroughContext ctx);
    
    void enterTernaryExpr(final ExpressionParser.TernaryExprContext ctx);
    
    void exitTernaryExpr(final ExpressionParser.TernaryExprContext ctx);
    
    void enterCOFallthrough(final ExpressionParser.COFallthroughContext ctx);
    
    void exitCOFallthrough(final ExpressionParser.COFallthroughContext ctx);
    
    void enterConditionalOrExpr(final ExpressionParser.ConditionalOrExprContext ctx);
    
    void exitConditionalOrExpr(final ExpressionParser.ConditionalOrExprContext ctx);
    
    void enterCAFallthrough(final ExpressionParser.CAFallthroughContext ctx);
    
    void exitCAFallthrough(final ExpressionParser.CAFallthroughContext ctx);
    
    void enterConditionalAndExpr(final ExpressionParser.ConditionalAndExprContext ctx);
    
    void exitConditionalAndExpr(final ExpressionParser.ConditionalAndExprContext ctx);
    
    void enterEqualityExpr(final ExpressionParser.EqualityExprContext ctx);
    
    void exitEqualityExpr(final ExpressionParser.EqualityExprContext ctx);
    
    void enterEqFallthrough(final ExpressionParser.EqFallthroughContext ctx);
    
    void exitEqFallthrough(final ExpressionParser.EqFallthroughContext ctx);
    
    void enterReFallthrough(final ExpressionParser.ReFallthroughContext ctx);
    
    void exitReFallthrough(final ExpressionParser.ReFallthroughContext ctx);
    
    void enterRelationalExpr(final ExpressionParser.RelationalExprContext ctx);
    
    void exitRelationalExpr(final ExpressionParser.RelationalExprContext ctx);
    
    void enterShFallthrough(final ExpressionParser.ShFallthroughContext ctx);
    
    void exitShFallthrough(final ExpressionParser.ShFallthroughContext ctx);
    
    void enterShiftExpr(final ExpressionParser.ShiftExprContext ctx);
    
    void exitShiftExpr(final ExpressionParser.ShiftExprContext ctx);
    
    void enterAddExpr(final ExpressionParser.AddExprContext ctx);
    
    void exitAddExpr(final ExpressionParser.AddExprContext ctx);
    
    void enterAdFallthrough(final ExpressionParser.AdFallthroughContext ctx);
    
    void exitAdFallthrough(final ExpressionParser.AdFallthroughContext ctx);
    
    void enterMultiplicativeExpr(final ExpressionParser.MultiplicativeExprContext ctx);
    
    void exitMultiplicativeExpr(final ExpressionParser.MultiplicativeExprContext ctx);
    
    void enterMuFallthrough(final ExpressionParser.MuFallthroughContext ctx);
    
    void exitMuFallthrough(final ExpressionParser.MuFallthroughContext ctx);
    
    void enterPowerExpr(final ExpressionParser.PowerExprContext ctx);
    
    void exitPowerExpr(final ExpressionParser.PowerExprContext ctx);
    
    void enterPwFallthrough(final ExpressionParser.PwFallthroughContext ctx);
    
    void exitPwFallthrough(final ExpressionParser.PwFallthroughContext ctx);
    
    void enterPreCrementExpr(final ExpressionParser.PreCrementExprContext ctx);
    
    void exitPreCrementExpr(final ExpressionParser.PreCrementExprContext ctx);
    
    void enterPlusMinusExpr(final ExpressionParser.PlusMinusExprContext ctx);
    
    void exitPlusMinusExpr(final ExpressionParser.PlusMinusExprContext ctx);
    
    void enterUaFallthrough(final ExpressionParser.UaFallthroughContext ctx);
    
    void exitUaFallthrough(final ExpressionParser.UaFallthroughContext ctx);
    
    void enterComplementExpr(final ExpressionParser.ComplementExprContext ctx);
    
    void exitComplementExpr(final ExpressionParser.ComplementExprContext ctx);
    
    void enterNotExpr(final ExpressionParser.NotExprContext ctx);
    
    void exitNotExpr(final ExpressionParser.NotExprContext ctx);
    
    void enterPostfixExpr(final ExpressionParser.PostfixExprContext ctx);
    
    void exitPostfixExpr(final ExpressionParser.PostfixExprContext ctx);
    
    void enterPoFallthrough(final ExpressionParser.PoFallthroughContext ctx);
    
    void exitPoFallthrough(final ExpressionParser.PoFallthroughContext ctx);
    
    void enterPostCrementExpr(final ExpressionParser.PostCrementExprContext ctx);
    
    void exitPostCrementExpr(final ExpressionParser.PostCrementExprContext ctx);
    
    void enterFunctionCallExpr(final ExpressionParser.FunctionCallExprContext ctx);
    
    void exitFunctionCallExpr(final ExpressionParser.FunctionCallExprContext ctx);
    
    void enterConstantExpr(final ExpressionParser.ConstantExprContext ctx);
    
    void exitConstantExpr(final ExpressionParser.ConstantExprContext ctx);
    
    void enterIdExpr(final ExpressionParser.IdExprContext ctx);
    
    void exitIdExpr(final ExpressionParser.IdExprContext ctx);
    
    void enterWrappedExpr(final ExpressionParser.WrappedExprContext ctx);
    
    void exitWrappedExpr(final ExpressionParser.WrappedExprContext ctx);
    
    void enterConstantExpression(final ExpressionParser.ConstantExpressionContext ctx);
    
    void exitConstantExpression(final ExpressionParser.ConstantExpressionContext ctx);
    
    void enterFunctionCall(final ExpressionParser.FunctionCallContext ctx);
    
    void exitFunctionCall(final ExpressionParser.FunctionCallContext ctx);
}
