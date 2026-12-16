// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

import com.sk89q.worldedit.antlr4.runtime.ParserRuleContext;
import com.sk89q.worldedit.antlr.ExpressionParser;
import java.util.HashSet;
import java.util.Collection;
import java.util.Set;
import com.sk89q.worldedit.antlr.ExpressionBaseListener;

class ExpressionValidator extends ExpressionBaseListener
{
    private final Set<String> variableNames;
    private final Functions functions;
    
    ExpressionValidator(final Collection<String> variableNames, final Functions functions) {
        (this.variableNames = new HashSet<String>()).addAll(variableNames);
        this.functions = functions;
    }
    
    private void bindVariable(final String name) {
        this.variableNames.add(name);
    }
    
    @Override
    public void enterAssignment(final ExpressionParser.AssignmentContext ctx) {
        this.bindVariable(ctx.target.getText());
    }
    
    @Override
    public void enterSimpleForStatement(final ExpressionParser.SimpleForStatementContext ctx) {
        this.bindVariable(ctx.counter.getText());
    }
    
    @Override
    public void enterIdExpr(final ExpressionParser.IdExprContext ctx) {
        final String text = ctx.source.getText();
        ExpressionHelper.check(this.variableNames.contains(text), (ParserRuleContext)ctx, "Variable '" + text + "' is not bound");
    }
    
    @Override
    public void enterFunctionCall(final ExpressionParser.FunctionCallContext ctx) {
        ExpressionHelper.resolveFunction(this.functions, ctx);
    }
}
