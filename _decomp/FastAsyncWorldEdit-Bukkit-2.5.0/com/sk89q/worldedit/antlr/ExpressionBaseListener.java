// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr;

import com.sk89q.worldedit.antlr4.runtime.tree.ErrorNode;
import com.sk89q.worldedit.antlr4.runtime.tree.TerminalNode;
import com.sk89q.worldedit.antlr4.runtime.ParserRuleContext;

public class ExpressionBaseListener implements ExpressionListener
{
    @Override
    public void enterAllStatements(final ExpressionParser.AllStatementsContext ctx) {
    }
    
    @Override
    public void exitAllStatements(final ExpressionParser.AllStatementsContext ctx) {
    }
    
    @Override
    public void enterStatements(final ExpressionParser.StatementsContext ctx) {
    }
    
    @Override
    public void exitStatements(final ExpressionParser.StatementsContext ctx) {
    }
    
    @Override
    public void enterStatement(final ExpressionParser.StatementContext ctx) {
    }
    
    @Override
    public void exitStatement(final ExpressionParser.StatementContext ctx) {
    }
    
    @Override
    public void enterBlock(final ExpressionParser.BlockContext ctx) {
    }
    
    @Override
    public void exitBlock(final ExpressionParser.BlockContext ctx) {
    }
    
    @Override
    public void enterIfStatement(final ExpressionParser.IfStatementContext ctx) {
    }
    
    @Override
    public void exitIfStatement(final ExpressionParser.IfStatementContext ctx) {
    }
    
    @Override
    public void enterWhileStatement(final ExpressionParser.WhileStatementContext ctx) {
    }
    
    @Override
    public void exitWhileStatement(final ExpressionParser.WhileStatementContext ctx) {
    }
    
    @Override
    public void enterDoStatement(final ExpressionParser.DoStatementContext ctx) {
    }
    
    @Override
    public void exitDoStatement(final ExpressionParser.DoStatementContext ctx) {
    }
    
    @Override
    public void enterForStatement(final ExpressionParser.ForStatementContext ctx) {
    }
    
    @Override
    public void exitForStatement(final ExpressionParser.ForStatementContext ctx) {
    }
    
    @Override
    public void enterSimpleForStatement(final ExpressionParser.SimpleForStatementContext ctx) {
    }
    
    @Override
    public void exitSimpleForStatement(final ExpressionParser.SimpleForStatementContext ctx) {
    }
    
    @Override
    public void enterBreakStatement(final ExpressionParser.BreakStatementContext ctx) {
    }
    
    @Override
    public void exitBreakStatement(final ExpressionParser.BreakStatementContext ctx) {
    }
    
    @Override
    public void enterContinueStatement(final ExpressionParser.ContinueStatementContext ctx) {
    }
    
    @Override
    public void exitContinueStatement(final ExpressionParser.ContinueStatementContext ctx) {
    }
    
    @Override
    public void enterReturnStatement(final ExpressionParser.ReturnStatementContext ctx) {
    }
    
    @Override
    public void exitReturnStatement(final ExpressionParser.ReturnStatementContext ctx) {
    }
    
    @Override
    public void enterSwitchStatement(final ExpressionParser.SwitchStatementContext ctx) {
    }
    
    @Override
    public void exitSwitchStatement(final ExpressionParser.SwitchStatementContext ctx) {
    }
    
    @Override
    public void enterCase(final ExpressionParser.CaseContext ctx) {
    }
    
    @Override
    public void exitCase(final ExpressionParser.CaseContext ctx) {
    }
    
    @Override
    public void enterDefault(final ExpressionParser.DefaultContext ctx) {
    }
    
    @Override
    public void exitDefault(final ExpressionParser.DefaultContext ctx) {
    }
    
    @Override
    public void enterExpressionStatement(final ExpressionParser.ExpressionStatementContext ctx) {
    }
    
    @Override
    public void exitExpressionStatement(final ExpressionParser.ExpressionStatementContext ctx) {
    }
    
    @Override
    public void enterEmptyStatement(final ExpressionParser.EmptyStatementContext ctx) {
    }
    
    @Override
    public void exitEmptyStatement(final ExpressionParser.EmptyStatementContext ctx) {
    }
    
    @Override
    public void enterExpression(final ExpressionParser.ExpressionContext ctx) {
    }
    
    @Override
    public void exitExpression(final ExpressionParser.ExpressionContext ctx) {
    }
    
    @Override
    public void enterAssignmentExpression(final ExpressionParser.AssignmentExpressionContext ctx) {
    }
    
    @Override
    public void exitAssignmentExpression(final ExpressionParser.AssignmentExpressionContext ctx) {
    }
    
    @Override
    public void enterAssignment(final ExpressionParser.AssignmentContext ctx) {
    }
    
    @Override
    public void exitAssignment(final ExpressionParser.AssignmentContext ctx) {
    }
    
    @Override
    public void enterAssignmentOperator(final ExpressionParser.AssignmentOperatorContext ctx) {
    }
    
    @Override
    public void exitAssignmentOperator(final ExpressionParser.AssignmentOperatorContext ctx) {
    }
    
    @Override
    public void enterCEFallthrough(final ExpressionParser.CEFallthroughContext ctx) {
    }
    
    @Override
    public void exitCEFallthrough(final ExpressionParser.CEFallthroughContext ctx) {
    }
    
    @Override
    public void enterTernaryExpr(final ExpressionParser.TernaryExprContext ctx) {
    }
    
    @Override
    public void exitTernaryExpr(final ExpressionParser.TernaryExprContext ctx) {
    }
    
    @Override
    public void enterCOFallthrough(final ExpressionParser.COFallthroughContext ctx) {
    }
    
    @Override
    public void exitCOFallthrough(final ExpressionParser.COFallthroughContext ctx) {
    }
    
    @Override
    public void enterConditionalOrExpr(final ExpressionParser.ConditionalOrExprContext ctx) {
    }
    
    @Override
    public void exitConditionalOrExpr(final ExpressionParser.ConditionalOrExprContext ctx) {
    }
    
    @Override
    public void enterCAFallthrough(final ExpressionParser.CAFallthroughContext ctx) {
    }
    
    @Override
    public void exitCAFallthrough(final ExpressionParser.CAFallthroughContext ctx) {
    }
    
    @Override
    public void enterConditionalAndExpr(final ExpressionParser.ConditionalAndExprContext ctx) {
    }
    
    @Override
    public void exitConditionalAndExpr(final ExpressionParser.ConditionalAndExprContext ctx) {
    }
    
    @Override
    public void enterEqualityExpr(final ExpressionParser.EqualityExprContext ctx) {
    }
    
    @Override
    public void exitEqualityExpr(final ExpressionParser.EqualityExprContext ctx) {
    }
    
    @Override
    public void enterEqFallthrough(final ExpressionParser.EqFallthroughContext ctx) {
    }
    
    @Override
    public void exitEqFallthrough(final ExpressionParser.EqFallthroughContext ctx) {
    }
    
    @Override
    public void enterReFallthrough(final ExpressionParser.ReFallthroughContext ctx) {
    }
    
    @Override
    public void exitReFallthrough(final ExpressionParser.ReFallthroughContext ctx) {
    }
    
    @Override
    public void enterRelationalExpr(final ExpressionParser.RelationalExprContext ctx) {
    }
    
    @Override
    public void exitRelationalExpr(final ExpressionParser.RelationalExprContext ctx) {
    }
    
    @Override
    public void enterShFallthrough(final ExpressionParser.ShFallthroughContext ctx) {
    }
    
    @Override
    public void exitShFallthrough(final ExpressionParser.ShFallthroughContext ctx) {
    }
    
    @Override
    public void enterShiftExpr(final ExpressionParser.ShiftExprContext ctx) {
    }
    
    @Override
    public void exitShiftExpr(final ExpressionParser.ShiftExprContext ctx) {
    }
    
    @Override
    public void enterAddExpr(final ExpressionParser.AddExprContext ctx) {
    }
    
    @Override
    public void exitAddExpr(final ExpressionParser.AddExprContext ctx) {
    }
    
    @Override
    public void enterAdFallthrough(final ExpressionParser.AdFallthroughContext ctx) {
    }
    
    @Override
    public void exitAdFallthrough(final ExpressionParser.AdFallthroughContext ctx) {
    }
    
    @Override
    public void enterMultiplicativeExpr(final ExpressionParser.MultiplicativeExprContext ctx) {
    }
    
    @Override
    public void exitMultiplicativeExpr(final ExpressionParser.MultiplicativeExprContext ctx) {
    }
    
    @Override
    public void enterMuFallthrough(final ExpressionParser.MuFallthroughContext ctx) {
    }
    
    @Override
    public void exitMuFallthrough(final ExpressionParser.MuFallthroughContext ctx) {
    }
    
    @Override
    public void enterPowerExpr(final ExpressionParser.PowerExprContext ctx) {
    }
    
    @Override
    public void exitPowerExpr(final ExpressionParser.PowerExprContext ctx) {
    }
    
    @Override
    public void enterPwFallthrough(final ExpressionParser.PwFallthroughContext ctx) {
    }
    
    @Override
    public void exitPwFallthrough(final ExpressionParser.PwFallthroughContext ctx) {
    }
    
    @Override
    public void enterPreCrementExpr(final ExpressionParser.PreCrementExprContext ctx) {
    }
    
    @Override
    public void exitPreCrementExpr(final ExpressionParser.PreCrementExprContext ctx) {
    }
    
    @Override
    public void enterPlusMinusExpr(final ExpressionParser.PlusMinusExprContext ctx) {
    }
    
    @Override
    public void exitPlusMinusExpr(final ExpressionParser.PlusMinusExprContext ctx) {
    }
    
    @Override
    public void enterUaFallthrough(final ExpressionParser.UaFallthroughContext ctx) {
    }
    
    @Override
    public void exitUaFallthrough(final ExpressionParser.UaFallthroughContext ctx) {
    }
    
    @Override
    public void enterComplementExpr(final ExpressionParser.ComplementExprContext ctx) {
    }
    
    @Override
    public void exitComplementExpr(final ExpressionParser.ComplementExprContext ctx) {
    }
    
    @Override
    public void enterNotExpr(final ExpressionParser.NotExprContext ctx) {
    }
    
    @Override
    public void exitNotExpr(final ExpressionParser.NotExprContext ctx) {
    }
    
    @Override
    public void enterPostfixExpr(final ExpressionParser.PostfixExprContext ctx) {
    }
    
    @Override
    public void exitPostfixExpr(final ExpressionParser.PostfixExprContext ctx) {
    }
    
    @Override
    public void enterPoFallthrough(final ExpressionParser.PoFallthroughContext ctx) {
    }
    
    @Override
    public void exitPoFallthrough(final ExpressionParser.PoFallthroughContext ctx) {
    }
    
    @Override
    public void enterPostCrementExpr(final ExpressionParser.PostCrementExprContext ctx) {
    }
    
    @Override
    public void exitPostCrementExpr(final ExpressionParser.PostCrementExprContext ctx) {
    }
    
    @Override
    public void enterFunctionCallExpr(final ExpressionParser.FunctionCallExprContext ctx) {
    }
    
    @Override
    public void exitFunctionCallExpr(final ExpressionParser.FunctionCallExprContext ctx) {
    }
    
    @Override
    public void enterConstantExpr(final ExpressionParser.ConstantExprContext ctx) {
    }
    
    @Override
    public void exitConstantExpr(final ExpressionParser.ConstantExprContext ctx) {
    }
    
    @Override
    public void enterIdExpr(final ExpressionParser.IdExprContext ctx) {
    }
    
    @Override
    public void exitIdExpr(final ExpressionParser.IdExprContext ctx) {
    }
    
    @Override
    public void enterWrappedExpr(final ExpressionParser.WrappedExprContext ctx) {
    }
    
    @Override
    public void exitWrappedExpr(final ExpressionParser.WrappedExprContext ctx) {
    }
    
    @Override
    public void enterConstantExpression(final ExpressionParser.ConstantExpressionContext ctx) {
    }
    
    @Override
    public void exitConstantExpression(final ExpressionParser.ConstantExpressionContext ctx) {
    }
    
    @Override
    public void enterFunctionCall(final ExpressionParser.FunctionCallContext ctx) {
    }
    
    @Override
    public void exitFunctionCall(final ExpressionParser.FunctionCallContext ctx) {
    }
    
    @Override
    public void enterEveryRule(final ParserRuleContext ctx) {
    }
    
    @Override
    public void exitEveryRule(final ParserRuleContext ctx) {
    }
    
    @Override
    public void visitTerminal(final TerminalNode node) {
    }
    
    @Override
    public void visitErrorNode(final ErrorNode node) {
    }
}
