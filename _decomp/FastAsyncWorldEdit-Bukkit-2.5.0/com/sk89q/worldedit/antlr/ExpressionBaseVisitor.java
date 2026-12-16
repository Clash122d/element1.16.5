// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr;

import com.sk89q.worldedit.antlr4.runtime.tree.RuleNode;
import com.sk89q.worldedit.antlr4.runtime.tree.AbstractParseTreeVisitor;

public class ExpressionBaseVisitor<T> extends AbstractParseTreeVisitor<T> implements ExpressionVisitor<T>
{
    @Override
    public T visitAllStatements(final ExpressionParser.AllStatementsContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitStatements(final ExpressionParser.StatementsContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitStatement(final ExpressionParser.StatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitBlock(final ExpressionParser.BlockContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIfStatement(final ExpressionParser.IfStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitWhileStatement(final ExpressionParser.WhileStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDoStatement(final ExpressionParser.DoStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitForStatement(final ExpressionParser.ForStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSimpleForStatement(final ExpressionParser.SimpleForStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitBreakStatement(final ExpressionParser.BreakStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitContinueStatement(final ExpressionParser.ContinueStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitReturnStatement(final ExpressionParser.ReturnStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitSwitchStatement(final ExpressionParser.SwitchStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCase(final ExpressionParser.CaseContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitDefault(final ExpressionParser.DefaultContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitExpressionStatement(final ExpressionParser.ExpressionStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEmptyStatement(final ExpressionParser.EmptyStatementContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitExpression(final ExpressionParser.ExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAssignmentExpression(final ExpressionParser.AssignmentExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAssignment(final ExpressionParser.AssignmentContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAssignmentOperator(final ExpressionParser.AssignmentOperatorContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCEFallthrough(final ExpressionParser.CEFallthroughContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitTernaryExpr(final ExpressionParser.TernaryExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCOFallthrough(final ExpressionParser.COFallthroughContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitConditionalOrExpr(final ExpressionParser.ConditionalOrExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitCAFallthrough(final ExpressionParser.CAFallthroughContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitConditionalAndExpr(final ExpressionParser.ConditionalAndExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEqualityExpr(final ExpressionParser.EqualityExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitEqFallthrough(final ExpressionParser.EqFallthroughContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitReFallthrough(final ExpressionParser.ReFallthroughContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitRelationalExpr(final ExpressionParser.RelationalExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitShFallthrough(final ExpressionParser.ShFallthroughContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitShiftExpr(final ExpressionParser.ShiftExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAddExpr(final ExpressionParser.AddExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitAdFallthrough(final ExpressionParser.AdFallthroughContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitMultiplicativeExpr(final ExpressionParser.MultiplicativeExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitMuFallthrough(final ExpressionParser.MuFallthroughContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPowerExpr(final ExpressionParser.PowerExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPwFallthrough(final ExpressionParser.PwFallthroughContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPreCrementExpr(final ExpressionParser.PreCrementExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPlusMinusExpr(final ExpressionParser.PlusMinusExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitUaFallthrough(final ExpressionParser.UaFallthroughContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitComplementExpr(final ExpressionParser.ComplementExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitNotExpr(final ExpressionParser.NotExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPostfixExpr(final ExpressionParser.PostfixExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPoFallthrough(final ExpressionParser.PoFallthroughContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitPostCrementExpr(final ExpressionParser.PostCrementExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFunctionCallExpr(final ExpressionParser.FunctionCallExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitConstantExpr(final ExpressionParser.ConstantExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitIdExpr(final ExpressionParser.IdExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitWrappedExpr(final ExpressionParser.WrappedExprContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitConstantExpression(final ExpressionParser.ConstantExpressionContext ctx) {
        return this.visitChildren(ctx);
    }
    
    @Override
    public T visitFunctionCall(final ExpressionParser.FunctionCallContext ctx) {
        return this.visitChildren(ctx);
    }
}
