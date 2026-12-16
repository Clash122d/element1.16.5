// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr;

import com.sk89q.worldedit.antlr4.runtime.tree.ParseTreeVisitor;

public interface ExpressionVisitor<T> extends ParseTreeVisitor<T>
{
    T visitAllStatements(final ExpressionParser.AllStatementsContext ctx);
    
    T visitStatements(final ExpressionParser.StatementsContext ctx);
    
    T visitStatement(final ExpressionParser.StatementContext ctx);
    
    T visitBlock(final ExpressionParser.BlockContext ctx);
    
    T visitIfStatement(final ExpressionParser.IfStatementContext ctx);
    
    T visitWhileStatement(final ExpressionParser.WhileStatementContext ctx);
    
    T visitDoStatement(final ExpressionParser.DoStatementContext ctx);
    
    T visitForStatement(final ExpressionParser.ForStatementContext ctx);
    
    T visitSimpleForStatement(final ExpressionParser.SimpleForStatementContext ctx);
    
    T visitBreakStatement(final ExpressionParser.BreakStatementContext ctx);
    
    T visitContinueStatement(final ExpressionParser.ContinueStatementContext ctx);
    
    T visitReturnStatement(final ExpressionParser.ReturnStatementContext ctx);
    
    T visitSwitchStatement(final ExpressionParser.SwitchStatementContext ctx);
    
    T visitCase(final ExpressionParser.CaseContext ctx);
    
    T visitDefault(final ExpressionParser.DefaultContext ctx);
    
    T visitExpressionStatement(final ExpressionParser.ExpressionStatementContext ctx);
    
    T visitEmptyStatement(final ExpressionParser.EmptyStatementContext ctx);
    
    T visitExpression(final ExpressionParser.ExpressionContext ctx);
    
    T visitAssignmentExpression(final ExpressionParser.AssignmentExpressionContext ctx);
    
    T visitAssignment(final ExpressionParser.AssignmentContext ctx);
    
    T visitAssignmentOperator(final ExpressionParser.AssignmentOperatorContext ctx);
    
    T visitCEFallthrough(final ExpressionParser.CEFallthroughContext ctx);
    
    T visitTernaryExpr(final ExpressionParser.TernaryExprContext ctx);
    
    T visitCOFallthrough(final ExpressionParser.COFallthroughContext ctx);
    
    T visitConditionalOrExpr(final ExpressionParser.ConditionalOrExprContext ctx);
    
    T visitCAFallthrough(final ExpressionParser.CAFallthroughContext ctx);
    
    T visitConditionalAndExpr(final ExpressionParser.ConditionalAndExprContext ctx);
    
    T visitEqualityExpr(final ExpressionParser.EqualityExprContext ctx);
    
    T visitEqFallthrough(final ExpressionParser.EqFallthroughContext ctx);
    
    T visitReFallthrough(final ExpressionParser.ReFallthroughContext ctx);
    
    T visitRelationalExpr(final ExpressionParser.RelationalExprContext ctx);
    
    T visitShFallthrough(final ExpressionParser.ShFallthroughContext ctx);
    
    T visitShiftExpr(final ExpressionParser.ShiftExprContext ctx);
    
    T visitAddExpr(final ExpressionParser.AddExprContext ctx);
    
    T visitAdFallthrough(final ExpressionParser.AdFallthroughContext ctx);
    
    T visitMultiplicativeExpr(final ExpressionParser.MultiplicativeExprContext ctx);
    
    T visitMuFallthrough(final ExpressionParser.MuFallthroughContext ctx);
    
    T visitPowerExpr(final ExpressionParser.PowerExprContext ctx);
    
    T visitPwFallthrough(final ExpressionParser.PwFallthroughContext ctx);
    
    T visitPreCrementExpr(final ExpressionParser.PreCrementExprContext ctx);
    
    T visitPlusMinusExpr(final ExpressionParser.PlusMinusExprContext ctx);
    
    T visitUaFallthrough(final ExpressionParser.UaFallthroughContext ctx);
    
    T visitComplementExpr(final ExpressionParser.ComplementExprContext ctx);
    
    T visitNotExpr(final ExpressionParser.NotExprContext ctx);
    
    T visitPostfixExpr(final ExpressionParser.PostfixExprContext ctx);
    
    T visitPoFallthrough(final ExpressionParser.PoFallthroughContext ctx);
    
    T visitPostCrementExpr(final ExpressionParser.PostCrementExprContext ctx);
    
    T visitFunctionCallExpr(final ExpressionParser.FunctionCallExprContext ctx);
    
    T visitConstantExpr(final ExpressionParser.ConstantExprContext ctx);
    
    T visitIdExpr(final ExpressionParser.IdExprContext ctx);
    
    T visitWrappedExpr(final ExpressionParser.WrappedExprContext ctx);
    
    T visitConstantExpression(final ExpressionParser.ConstantExpressionContext ctx);
    
    T visitFunctionCall(final ExpressionParser.FunctionCallContext ctx);
}
